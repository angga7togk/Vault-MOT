package com.angga7togk.vault.manager;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import com.angga7togk.vault.Vault;
import com.angga7togk.vault.utils.ItemSerializer;

import cn.nukkit.item.Item;
import cn.nukkit.utils.Config;

public class VaultManager {

    // ================= FILE & CONFIG =================

    private static File getPlayerFile(String playerName) {

        Vault plugin = Vault.get();
        File folder = new File(plugin.getDataFolder(), "players");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        return new File(folder, playerName.toLowerCase() + ".yml");
    }

    private static Config getPlayerConfig(String playerName) {
        return new Config(getPlayerFile(playerName), Config.YAML);
    }

    public static boolean playerHasVaultFile(String playerName) {
        File playerFile = getPlayerFile(playerName);
        return playerFile.exists();
    }

    // ================= SAVE =================

    public static void saveVault(String playerName, int vaultNumber, Map<Integer, Item> contents) {

        Config config = getPlayerConfig(playerName);
        String base = "v" + vaultNumber;

        config.remove(base);

        for (Map.Entry<Integer, Item> entry : contents.entrySet()) {

            Item item = entry.getValue();
            if (item == null || item.getId() == Item.AIR)
                continue;

            String stringSlot = String.valueOf(entry.getKey());

            config.set(base + "." + stringSlot, ItemSerializer.itemToString(item));

        }

        config.save();
    }

    public static void saveVault(cn.nukkit.Player player, int vaultNumber, Map<Integer, Item> contents) {
        saveVault(player.getName(), vaultNumber, contents);
    }

    // ================= LOAD =================

    public static Map<Integer, Item> loadVault(String playerName, int vaultNumber) {

        Map<Integer, Item> contents = new HashMap<>();
        Config config = getPlayerConfig(playerName);
        String base = "v" + vaultNumber;

        if (!config.exists(base))
            return contents;

        for (String slot : config.getSection(base).getKeys(false)) {

            String path = base + "." + slot;

            Item item = ItemSerializer.stringToItem(config.getString(path));
            contents.put(Integer.parseInt(slot), item);
        }

        return contents;
    }

    public static Map<Integer, Item> loadVault(cn.nukkit.Player player, int vaultNumber) {
        return loadVault(player.getName(), vaultNumber);
    }

    public static boolean playerHasVault(String playerName, int vaultNumber) {
        Config config = getPlayerConfig(playerName);
        String base = "v" + vaultNumber;
        return config.exists(base);
    }
}
