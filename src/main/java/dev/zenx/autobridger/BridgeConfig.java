package dev.zenx.autobridger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public final class BridgeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("zenx_autobridger.json");

    private static final Map<String, Boolean> MODES = new LinkedHashMap<>();

    static {
        MODES.put("Speed Bridge", true);
        MODES.put("Diagonal Bridge", true);
        MODES.put("Breezily", false);
        MODES.put("Godbridge", false);
        MODES.put("Telly", false);
        MODES.put("Ninja", true);
        MODES.put("Moonwalk", false);
        MODES.put("Eagle", true);
        load();
    }

    private BridgeConfig() {}

    public static synchronized Map<String, Boolean> getModes() {
        return new LinkedHashMap<>(MODES);
    }

    public static synchronized boolean isEnabled(String mode) {
        return MODES.getOrDefault(mode, false);
    }

    public static synchronized void toggle(String mode) {
        MODES.put(mode, !MODES.getOrDefault(mode, false));
        save();
    }

    public static synchronized void setEnabled(String mode, boolean enabled) {
        if (MODES.containsKey(mode)) {
            MODES.put(mode, enabled);
            save();
        }
    }

    private static void load() {
        if (!Files.exists(FILE)) return;
        try {
            JsonObject json = GSON.fromJson(Files.readString(FILE), JsonObject.class);
            if (json == null) return;
            for (String mode : MODES.keySet()) {
                if (json.has(mode) && json.get(mode).isJsonPrimitive()) {
                    MODES.put(mode, json.get(mode).getAsBoolean());
                }
            }
        } catch (Exception ignored) {
            // Keep safe defaults if the config is missing or invalid.
        }
    }

    private static void save() {
        JsonObject json = new JsonObject();
        MODES.forEach(json::addProperty);
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(json));
        } catch (IOException exception) {
            ZenxAutoBridgerClient.LOGGER.error("Could not save Auto Bridger config", exception);
        }
    }
}
