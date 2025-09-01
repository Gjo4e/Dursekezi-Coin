
package com.example.dursekezicoin.commands;

import com.example.dursekezicoin.DursekeziCoin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BalTopCommand implements CommandExecutor {

    private final DursekeziCoin plugin;

    public BalTopCommand(DursekeziCoin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("dursekezicoin.baltop")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission.");
            return true;
        }
        List<Map.Entry<UUID, Long>> top = plugin.getBalanceStorage().getTop(10);
        sender.sendMessage(ChatColor.GOLD + "===== Dursekezi Coin Top 10 =====");
        int i = 1;
        for (Map.Entry<UUID, Long> entry : top) {
            OfflinePlayer p = Bukkit.getOfflinePlayer(entry.getKey());
            String name = p.getName() != null ? p.getName() : entry.getKey().toString().substring(0, 8);
            sender.sendMessage(ChatColor.YELLOW + "" + i + ". " + ChatColor.AQUA + name + ChatColor.GRAY + " - " + ChatColor.GOLD + entry.getValue());
            i++;
        }
        if (top.isEmpty()) {
            sender.sendMessage(ChatColor.GRAY + "No data yet.");
        }
        return true;
    }
}
