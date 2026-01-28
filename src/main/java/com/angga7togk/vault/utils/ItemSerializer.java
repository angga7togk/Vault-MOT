package com.angga7togk.vault.utils;

import cn.nukkit.item.Item;
import cn.nukkit.item.StringItem;
import cn.nukkit.utils.Binary;

public class ItemSerializer {

    // ================= ITEM -> STRING =================

    public static String itemToString(Item item) {

        if (item == null || item.getId() == Item.AIR) {
            return "AIR";
        }

        String id = item instanceof StringItem ? item.getNamespaceId() : String.valueOf(item.getId());
        int damage = item.getDamage();
        int count = item.getCount();

        String nbtHex = "";

        if (item.hasCompoundTag()) {
            byte[] nbtBytes = item.getCompoundTag();
            nbtHex = Binary.bytesToHexString(nbtBytes);
        }

        return id + ";" + damage + ";" + count + ";" + nbtHex;
    }

    // ================= STRING -> ITEM =================

    public static Item stringToItem(String data) {

        if (data == null || data.equals("AIR")) {
            return Item.AIR_ITEM.clone();
        }

        try {
            String[] split = data.split(";", 4);

            String id = split[0];
            int damage = Integer.parseInt(split[1]);
            int count = Integer.parseInt(split[2]);
            String nbtHex = split.length >= 4 ? split[3] : "";

            Item item = Item.fromString(id);
            item.setDamage(damage);
            item.setCount(count);

            if (!nbtHex.isEmpty()) {
                byte[] nbtBytes = Binary.hexStringToBytes(nbtHex);
                item.setCompoundTag(nbtBytes);
            }

            return item;

        } catch (Exception e) {
            e.printStackTrace();
            return Item.AIR_ITEM.clone();
        }
    }
}
