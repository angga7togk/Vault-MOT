package com.angga7togk.vault.commands;

import com.angga7togk.vault.manager.VaultManager;
import com.angga7togk.vault.menu.VaultMenu;

import cn.nukkit.Player;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;

public class VaultCommand extends Command {

    public VaultCommand() {
        super("vault", "Open your vaults", "/vault <number> [target]");
    }

    @Override
    public boolean execute(CommandSender sender, String commandLabel, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("This command can only be used in-game.");
            return true;
        }

        int vaultNumber = 1;
        if (args.length > 0) {
            try {
                vaultNumber = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                player.sendMessage("§cInvalid vault number.");
                return false;
            }

            if (args.length > 1 && player.hasPermission("vault.others")) {
                String targetName = args[1];
                if (!VaultManager.playerHasVaultFile(targetName)) {
                    player.sendMessage("§cPlayer " + targetName + " does not have a vault.");
                    return false;
                }

                if (!VaultManager.playerHasVault(targetName, vaultNumber)) {
                    player.sendMessage("§cPlayer " + targetName + " does not have vault #" + vaultNumber + ".");
                    return false;
                }

                VaultMenu.openOther(player, vaultNumber, targetName);
                return true;
            }
        }

        if (!player.hasPermission("vault." + vaultNumber)) {
            player.sendMessage("§cYou don't have permission to access this vault.");
            return false;
        }

        VaultMenu.open(player, vaultNumber);
        return true;
    }

}
