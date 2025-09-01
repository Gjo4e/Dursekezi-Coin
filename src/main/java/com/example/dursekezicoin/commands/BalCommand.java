
package com.example.dursekezicoin.commands;

import com.example.dursekezicoin.DursekeziCoin;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BalCommand implements CommandExecutor {

    private final DursekeziCoin plugin;

    public BalCommand(DursekeziCoin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use this command.");
            return true;
        }
        Player player = (Player) sender;
        if (!player.hasPermission("dursekezicoin.bal")) {
            player.sendMessage(ChatColor.RED + "You don't have permission.");
            return true;
        }
        long bal = plugin.getBalanceStorage().getBalance(player.getUniqueId());
        player.sendMessage(ChatColor.GOLD + "Your Dursekezi Coin balance: " + ChatColor.YELLOW + bal);
        return true;
    }
}
