
package com.example.dursekezicoin.commands;

import com.example.dursekezicoin.DursekeziCoin;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;

public class ExchangeCommand implements CommandExecutor {

    private final DursekeziCoin plugin;

    public ExchangeCommand(DursekeziCoin plugin) {
        this.plugin = plugin;
    }

    private ItemStack createCoinItem() {
        ItemStack item = new ItemStack(Material.SUNFLOWER, 1);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.GOLD + "Dursekezi Coin");
        meta.setLore(Arrays.asList(ChatColor.GRAY + "Right-click to deposit", ChatColor.DARK_GRAY + "Worth: 1 DC"));
        // Add enchant for the glint and hide it
        meta.addEnchant(Enchantment.LUCK, 1, true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        // Tag with PDC
        NamespacedKey key = plugin.getCoinKey();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        pdc.set(key, PersistentDataType.BYTE, (byte)1);
        item.setItemMeta(meta);
        return item;
    }

    private boolean hasAtLeast64Diamonds(Player player) {
        int total = 0;
        for (ItemStack is : player.getInventory().getContents()) {
            if (is != null && is.getType() == Material.DIAMOND) {
                total += is.getAmount();
                if (total >= 64) return true;
            }
        }
        return false;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use this command.");
            return true;
        }
        Player player = (Player) sender;
        if (!player.hasPermission("dursekezicoin.exchange")) {
            player.sendMessage(ChatColor.RED + "You don't have permission.");
            return true;
        }

        if (!hasAtLeast64Diamonds(player)) {
            player.sendMessage(ChatColor.RED + "You need at least 64 diamonds to exchange for 1 Dursekezi Coin.");
            return true;
        }

        // Remove 64 diamonds
        ItemStack toRemove = new ItemStack(Material.DIAMOND, 64);
        PlayerInventory inv = player.getInventory();
        inv.removeItem(toRemove);

        // Give the coin
        ItemStack coin = createCoinItem();
        inv.addItem(coin);
        player.sendMessage(ChatColor.GREEN + "Exchanged 64 diamonds for " + ChatColor.GOLD + "1 Dursekezi Coin" + ChatColor.GREEN + ".");
        return true;
    }
}
