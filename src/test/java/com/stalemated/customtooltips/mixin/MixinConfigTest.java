package com.stalemated.customtooltips.mixin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.stalemated.customtooltips.CustomTooltips;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.Shadow;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MixinConfigTest {
    private static final String MOD_PREFIX = CustomTooltips.MOD_ID + "$";
    private static final String CONFIG_SUFFIX = ".mixins.json";
    private static final List<String> LOADER_METADATA = List.of("fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml");
    private static final Pattern DECLARED_CONFIG = Pattern.compile("\"([^\"]+\\.mixins\\.json)\"");
    private static final List<String> MIXIN_LISTS = List.of("mixins", "client", "server");
    private static final String SHADOW = Type.getDescriptor(Shadow.class);

    @Test
    void everyPackagedMixinConfigIsDeclaredInTheLoaderMetadata() throws Exception {
        List<String> packaged = packagedConfigs().stream().map(config -> config.getFileName().toString()).sorted().toList();

        assertEquals(declaredConfigs(), packaged, "the loader metadata must declare exactly the mixin configs that are packaged");
    }

    @Test
    void everyListedMixinExists() throws Exception {
        List<String> missing = listedMixins().stream().filter(mixin -> classFile(mixin) == null).toList();

        assertEquals(List.of(), missing);
    }

    @Test
    void everyAccessorAndInjectedMethodCarriesTheModPrefix() throws Exception {
        List<String> unprefixed = new ArrayList<>();
        for (String mixin : listedMixins()) {
            for (MethodNode method : classNode(mixin).methods) {
                if (needsModPrefix(method) && !method.name.startsWith(MOD_PREFIX)) unprefixed.add(mixin + "." + method.name);
            }
        }

        assertEquals(List.of(), unprefixed);
    }

    private static boolean needsModPrefix(MethodNode method) {
        if (method.name.startsWith("<")) return false;
        if ((method.access & (Opcodes.ACC_SYNTHETIC | Opcodes.ACC_BRIDGE)) != 0) return false;
        return Stream.of(method.visibleAnnotations, method.invisibleAnnotations)
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .noneMatch(annotation -> SHADOW.equals(annotation.desc));
    }

    private static List<String> listedMixins() throws IOException, URISyntaxException {
        List<String> mixins = new ArrayList<>();
        for (Path config : packagedConfigs()) {
            JsonObject json = JsonParser.parseString(Files.readString(config)).getAsJsonObject();
            String mixinPackage = json.get("package").getAsString();
            for (String list : MIXIN_LISTS) {
                if (json.has(list)) json.getAsJsonArray(list).forEach(mixin -> mixins.add(mixinPackage + "." + mixin.getAsString()));
            }
        }
        return mixins;
    }

    private static List<String> declaredConfigs() throws IOException, URISyntaxException {
        List<String> declared = new ArrayList<>();
        for (Path directory : outputDirectories()) {
            for (String metadata : LOADER_METADATA) {
                Path file = directory.resolve(metadata);
                if (!Files.isRegularFile(file)) continue;
                Matcher config = DECLARED_CONFIG.matcher(Files.readString(file));
                while (config.find()) declared.add(config.group(1));
            }
        }
        Collections.sort(declared);
        return declared;
    }

    private static List<Path> packagedConfigs() throws IOException, URISyntaxException {
        List<Path> configs = new ArrayList<>();
        for (Path directory : outputDirectories()) {
            try (Stream<Path> files = Files.list(directory)) {
                files.filter(file -> file.getFileName().toString().endsWith(CONFIG_SUFFIX)).forEach(configs::add);
            }
        }
        return configs;
    }

    private static List<Path> outputDirectories() throws IOException, URISyntaxException {
        List<Path> directories = new ArrayList<>();
        for (URL root : Collections.list(MixinConfigTest.class.getClassLoader().getResources(""))) {
            if (!"file".equals(root.getProtocol())) continue;
            Path directory = Path.of(root.toURI());
            if (!directories.contains(directory)) directories.add(directory);
        }
        return directories;
    }

    private static ClassNode classNode(String className) throws IOException {
        URL file = Objects.requireNonNull(classFile(className), className + " is listed in a mixin config but does not exist");
        ClassNode node = new ClassNode();
        try (InputStream bytes = file.openStream()) {
            new ClassReader(bytes).accept(node, ClassReader.SKIP_CODE);
        }
        return node;
    }

    private static URL classFile(String className) {
        return MixinConfigTest.class.getClassLoader().getResource(className.replace('.', '/') + ".class");
    }
}
