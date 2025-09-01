
package com.example.dursekezicoin.storage;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class BalanceStorage {

    private final Plugin plugin;
    private final File file;
    private FileConfiguration data;

    public BalanceStorage(Plugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "balances.yml");
    }

    public void load() {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Could not create balances.yml: " + e.getMessage());
            }
        }
        data = YamlConfiguration.loadConfiguration(file);
    }

    public void save() {
        try {
            data.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save balances.yml: " + e.getMessage());
        }
    }

    public long getBalance(UUID uuid) {
        return data.getLong(uuid.toString(), 0L);
    }

    public void setBalance(UUID uuid, long amount) {
        data.set(uuid.toString(), amount);
    }

    public long addBalance(UUID uuid, long delta) {
        long current = getBalance(uuid);
        long updated = current + delta;
        setBalance(uuid, updated);
        return updated;
    }

    public Map<UUID, Long> getAll() {
        Map<UUID, Long> map = new HashMap<>();
        for (String key : data.getKeys(false)) {
            try {
                UUID uuid = UUID.fromString(key);
                long bal = data.getLong(key, 0L);
                map.put(uuid, bal);
            } catch (IllegalArgumentException ignored) {}
        }
        return map;
    }

    public List<Map.Entry<UUID, Long>> getTop(int limit) {
        return getAll().entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(limit)
                .collect(Collectors.toList());
    }
}
