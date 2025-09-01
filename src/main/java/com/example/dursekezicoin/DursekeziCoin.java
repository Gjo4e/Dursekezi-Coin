
package com.example.dursekezicoin;

import com.example.dursekezicoin.commands.BalCommand;
import com.example.dursekezicoin.commands.BalTopCommand;
import com.example.dursekezicoin.commands.ExchangeCommand;
import com.example.dursekezicoin.listeners.CoinUseListener;
import com.example.dursekezicoin.storage.BalanceStorage;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public class DursekeziCoin extends JavaPlugin {

    private static DursekeziCoin instance;
    private BalanceStorage balanceStorage;
    private NamespacedKey coinKey;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig(); // not used but keeps a config file present
        this.balanceStorage = new BalanceStorage(this);
        this.balanceStorage.load();
        this.coinKey = new NamespacedKey(this, "dursekezi_coin");

        // Register commands
        getCommand("bal").setExecutor(new BalCommand(this));
        getCommand("baltop").setExecutor(new BalTopCommand(this));
        getCommand("exchange").setExecutor(new ExchangeCommand(this));

        // Register listeners
        getServer().getPluginManager().registerEvents(new CoinUseListener(this), this);

        getLogger().info("DursekeziCoin enabled.");
    }

    @Override
    public void onDisable() {
        if (this.balanceStorage != null) {
            this.balanceStorage.save();
        }
        getLogger().info("DursekeziCoin disabled.");
    }

    public static DursekeziCoin getInstance() {
        return instance;
    }

    public BalanceStorage getBalanceStorage() {
        return balanceStorage;
    }

    public NamespacedKey getCoinKey() {
        return coinKey;
    }
}
