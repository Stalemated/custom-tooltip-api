package com.stalemated.customtooltips.mixin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.stalemated.customtooltips.CustomTooltips;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
//? if emi && jei && rei && simply_tooltips
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
//? if emi && jei && rei && simply_tooltips
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
//? if emi && jei && rei && simply_tooltips
import org.spongepowered.asm.mixin.Mixin;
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
    //? if emi && jei && rei && simply_tooltips {
    private static final String MIXIN = Type.getDescriptor(Mixin.class);
    private static final List<String> OPTIONAL_HOOKS = List.of(
            //? if ae2
            "com.stalemated.customtooltips.mixin.client.compat.ae2.MEStorageScreenMixin",
            "com.stalemated.customtooltips.mixin.client.compat.emi.EmiRenderHelperMixin",
            "com.stalemated.customtooltips.mixin.client.compat.emi.SlotWidgetMixin",
            "com.stalemated.customtooltips.mixin.client.compat.jei.JeiRenderHelperMixin",
            "com.stalemated.customtooltips.mixin.client.compat.modernfix.SimpleItemModelViewMixin",
            "com.stalemated.customtooltips.mixin.client.compat.rei.ReiOverlayMixin",
            "com.stalemated.customtooltips.mixin.client.compat.simplytooltips.SimplyTooltipsRendererMixin");
    //?}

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
            for (MethodNode method : classNode(mixin, ClassReader.SKIP_CODE).methods) {
                if (needsModPrefix(method) && !method.name.startsWith(MOD_PREFIX)) unprefixed.add(mixin + "." + method.name);
            }
        }

        assertEquals(List.of(), unprefixed);
    }

    //? if emi && jei && rei && simply_tooltips {
    @Test
    void everyOptionalHookExistsInTheOtherMod() throws Exception {
        List<String> withoutMethod = new ArrayList<>();
        for (String mixin : OPTIONAL_HOOKS) {
            ClassNode node = classNode(mixin, 0);
            ClassNode otherMod = classNode(targetOnClasspath(node), 0);
            hooks(node).filter(hook -> otherMod.methods.stream().noneMatch(hook::fits)).forEach(hook -> withoutMethod.add(otherMod.name + ": " + hook));
        }

        assertEquals(List.of(), withoutMethod);
    }

    @Test
    void theGameStartsWithoutTheHooksThatNoLongerFit() throws Exception {
        List<String> required = new ArrayList<>();
        for (String mixin : OPTIONAL_HOOKS) {
            injectors(classNode(mixin, ClassReader.SKIP_CODE))
                    .filter(injector -> !List.of(0).equals(values(injector, "require").toList()))
                    .forEach(injector -> required.add(mixin + ": " + strings(injector, "method").toList()));
        }

        assertEquals(List.of(), required, "each hook needs require = 0");
    }

    private static String targetOnClasspath(ClassNode mixin) {
        return mixin.invisibleAnnotations.stream()
                .filter(annotation -> MIXIN.equals(annotation.desc))
                .flatMap(annotation -> strings(annotation, "targets"))
                .filter(target -> classFile(target) != null)
                .findFirst()
                .orElseThrow(() -> new AssertionError(mixin.name + " has no target class on the test classpath"));
    }

    private static Stream<OptionalHook> hooks(ClassNode mixin) {
        return injectors(mixin).flatMap(injector -> strings(injector, "method").map(method -> new OptionalHook(method, calledMethod(injector))));
    }

    private static Stream<AnnotationNode> injectors(ClassNode mixin) {
        return mixin.methods.stream()
                .filter(method -> method.visibleAnnotations != null)
                .flatMap(method -> method.visibleAnnotations.stream())
                .filter(annotation -> strings(annotation, "method").findAny().isPresent());
    }

    private static String calledMethod(AnnotationNode hook) {
        return values(hook, "at").map(AnnotationNode.class::cast).flatMap(at -> values(at, "target")).map(String.class::cast).findFirst().orElse(null);
    }

    private static Stream<String> strings(AnnotationNode annotation, String key) {
        return values(annotation, key).map(String.class::cast);
    }

    private static Stream<?> values(AnnotationNode annotation, String key) {
        int index = annotation.values != null ? annotation.values.indexOf(key) : -1;
        if (index < 0) return Stream.empty();

        Object value = annotation.values.get(index + 1);
        return value instanceof List<?> list ? list.stream() : Stream.of(value);
    }

    private record OptionalHook(String method, String calledMethod) {
        private boolean fits(MethodNode otherMethod) {
            boolean everyOverload = this.method.endsWith("*");
            String expected = everyOverload ? this.method.substring(0, this.method.length() - 1) : this.method;
            String actual = everyOverload ? otherMethod.name : otherMethod.name + otherMethod.desc;
            return expected.equals(actual) && (this.calledMethod == null || calls(otherMethod));
        }

        private boolean calls(MethodNode otherMethod) {
            return Stream.of(otherMethod.instructions.toArray())
                    .filter(MethodInsnNode.class::isInstance)
                    .map(MethodInsnNode.class::cast)
                    .anyMatch(call -> this.calledMethod.equals("L" + call.owner + ";" + call.name + call.desc));
        }
    }
    //?}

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

    private static ClassNode classNode(String className, int parsing) throws IOException {
        URL file = Objects.requireNonNull(classFile(className), className + " is listed in a mixin config but does not exist");
        ClassNode node = new ClassNode();
        try (InputStream bytes = file.openStream()) {
            new ClassReader(bytes).accept(node, parsing);
        }
        return node;
    }

    private static URL classFile(String className) {
        return MixinConfigTest.class.getClassLoader().getResource(className.replace('.', '/') + ".class");
    }
}
