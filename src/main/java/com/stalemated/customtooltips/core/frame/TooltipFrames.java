package com.stalemated.customtooltips.core.frame;

import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import com.stalemated.lib.util.ResourceIds;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import static com.stalemated.customtooltips.CustomTooltips.LOGGER;

public final class TooltipFrames {
    public static final String FOLDER = "custom_tooltip_api/frames";
    private static final String EXTENSION = ".json";

    private static final Set<ResourceLocation> REPORTED_MISSING = ConcurrentHashMap.newKeySet();
    private static volatile Map<ResourceLocation, TooltipFrame> frames = Map.of();

    private TooltipFrames() {
    }

    public static void reload(ResourceManager resources) {
        Map<ResourceLocation, TooltipFrame> loaded = new TreeMap<>();
        resources.listResources(FOLDER, file -> file.getPath().endsWith(EXTENSION)).forEach((file, resource) -> {
            ResourceLocation frameId = frameIdOf(file);
            try {
                loaded.put(frameId, load(resources, frameId, resource));
            } catch (IOException | JsonParseException | IllegalArgumentException e) {
                LOGGER.warn("Skipping tooltip frame '{}' from {}: {}", frameId, file, e.getMessage());
            }
        });
        frames = Collections.unmodifiableMap(loaded);
        REPORTED_MISSING.clear();
    }

    public static TooltipFrame find(ResourceLocation frameId) {
        TooltipFrame frame = frames.get(frameId);
        if (frame == null && REPORTED_MISSING.add(frameId)) {
            LOGGER.warn("Tooltip frame '{}' does not exist, so it is not drawn. Frames load from assets/<namespace>/{}/<name>{} and from config/custom_tooltip_api/frames", frameId, FOLDER, EXTENSION);
        }
        return frame;
    }

    public static List<ResourceLocation> ids() {
        return List.copyOf(frames.keySet());
    }

    static ResourceLocation frameIdOf(ResourceLocation file) {
        String path = file.getPath();
        return ResourceIds.of(file.getNamespace(), path.substring(FOLDER.length() + 1, path.length() - EXTENSION.length()));
    }

    private static TooltipFrame load(ResourceManager resources, ResourceLocation frameId, Resource definitionFile) throws IOException {
        FrameDefinition definition = readDefinition(frameId, definitionFile);
        Resource texture = resources.getResource(definition.texture())
                .orElseThrow(() -> new IllegalArgumentException("texture " + definition.texture() + " does not exist"));
        try (InputStream png = texture.open(); NativeImage image = NativeImage.read(png)) {
            return definition.withTextureSize(image.getWidth(), image.getHeight());
        }
    }

    private static FrameDefinition readDefinition(ResourceLocation frameId, Resource definitionFile) throws IOException {
        try (Reader reader = definitionFile.openAsReader()) {
            return FrameDefinitionReader.read(frameId, JsonParser.parseReader(reader));
        }
    }
}
