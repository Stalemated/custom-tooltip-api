package com.stalemated.customtooltips.core.frame;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.stalemated.lib.util.ResourceIds;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class FrameDefinitionReader {
    private static final String TEXTURE = "texture";
    public static final String TEXTURE_FOLDER = "textures/gui/tooltip_frames";
    private static final List<String> REGION_KEYS = List.of("u", "v", "width", "height", "x", "y");
    private static final Map<String, Integer> MINIMUM_BY_REQUIRED_KEY = Map.of("u", 0, "v", 0, "width", 1, "height", 1);

    private FrameDefinitionReader() {
    }

    public static FrameDefinition read(ResourceLocation frameId, JsonElement json) {
        if (!json.isJsonObject()) throw new IllegalArgumentException("a frame must be a JSON object, got " + json);

        ResourceLocation texture = defaultTexture(frameId);
        Map<FramePiece, FramePieceRegion> pieces = new EnumMap<>(FramePiece.class);
        for (Map.Entry<String, JsonElement> member : json.getAsJsonObject().entrySet()) {
            String key = member.getKey();
            if (key.equals(TEXTURE)) {
                texture = texture(member.getValue());
                continue;
            }
            FramePiece piece = FramePiece.byKey(key).orElseThrow(() -> new IllegalArgumentException("unknown key '" + key + "', expected texture or one of " + FramePiece.keys()));
            pieces.put(piece, region(key, member.getValue()));
        }
        if (pieces.isEmpty()) throw new IllegalArgumentException("a frame needs at least one of " + FramePiece.keys());
        return new FrameDefinition(texture, Collections.unmodifiableMap(pieces));
    }

    public static ResourceLocation defaultTexture(ResourceLocation frameId) {
        return ResourceIds.of(frameId.getNamespace(), TEXTURE_FOLDER + "/" + frameId.getPath() + ".png");
    }

    private static ResourceLocation texture(JsonElement value) {
        boolean text = value.isJsonPrimitive() && value.getAsJsonPrimitive().isString();
        if (!text || !ResourceIds.isValid(value.getAsString())) throw new IllegalArgumentException("texture must be a resource location like mymod:textures/gui/tooltip_frames/relic.png, got " + value);
        return ResourceIds.parse(value.getAsString());
    }

    private static FramePieceRegion region(String piece, JsonElement value) {
        if (!value.isJsonObject()) throw new IllegalArgumentException(piece + " must be an object with u, v, width and height, got " + value);

        JsonObject region = value.getAsJsonObject();
        for (String key : region.keySet()) {
            if (!REGION_KEYS.contains(key)) throw new IllegalArgumentException("unknown key '" + key + "' in " + piece + ", expected one of " + REGION_KEYS);
        }
        return new FramePieceRegion(
                required(region, piece, "u"), required(region, piece, "v"),
                required(region, piece, "width"), required(region, piece, "height"),
                optional(region, piece, "x"), optional(region, piece, "y")
        );
    }

    private static int required(JsonObject region, String piece, String key) {
        if (!region.has(key)) throw new IllegalArgumentException(piece + " needs '" + key + "'");

        int value = wholeNumber(region.get(key), piece, key);
        int minimum = MINIMUM_BY_REQUIRED_KEY.get(key);
        if (value < minimum) throw new IllegalArgumentException(piece + "." + key + " must be " + minimum + " or more, got " + value);
        return value;
    }

    private static int optional(JsonObject region, String piece, String key) {
        return region.has(key) ? wholeNumber(region.get(key), piece, key) : 0;
    }

    private static int wholeNumber(JsonElement value, String piece, String key) {
        boolean number = value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber();
        double asDouble = number ? value.getAsDouble() : Double.NaN;
        if (asDouble != Math.rint(asDouble) || Math.abs(asDouble) > Integer.MAX_VALUE) throw new IllegalArgumentException(piece + "." + key + " must be a whole number, got " + value);
        return (int) asDouble;
    }
}
