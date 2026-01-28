package com.angga7togk.vault.menu;

import com.angga7togk.vault.manager.VaultManager;

import cn.nukkit.Player;
import cn.nukkit.inventory.InventoryType;
import me.iwareq.fakeinventories.FakeInventory;

public class VaultMenu {

    public static void open(Player player, int numb) {
        FakeInventory inv = new FakeInventory(InventoryType.DOUBLE_CHEST);
        inv.setTitle("§l§dVault §l§d#" + numb);
        inv.setContents(VaultManager.loadVault(player, numb));
        inv.setCloseHandler((p) -> {
            VaultManager.saveVault(p, numb, inv.getContents());
        });
        player.addWindow(inv);
    }

    public static void openOther(Player player, int numb, String targetName) {
        FakeInventory inv = new FakeInventory(InventoryType.DOUBLE_CHEST);
        inv.setTitle("§l§dVault §l§d#" + numb + " §l§eof §l§6" + targetName);
        inv.setContents(VaultManager.loadVault(targetName, numb));

        inv.setCloseHandler((p) -> {
            VaultManager.saveVault(targetName, numb, inv.getContents());
        });
        player.addWindow(inv);
    }
}
