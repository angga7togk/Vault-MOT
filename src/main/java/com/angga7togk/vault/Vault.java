package com.angga7togk.vault;

import cn.nukkit.plugin.PluginBase;

public class Vault extends PluginBase {

    private static Vault instance;

    public static Vault get() {
        return instance;
    }

    @Override
    public void onLoad() {
        instance = this;
    }
    
    @Override
    public void onEnable() {
        this.getServer().getCommandMap().register("vault", new com.angga7togk.vault.commands.VaultCommand());
    }
}
