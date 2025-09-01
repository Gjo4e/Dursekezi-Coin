
package com.example.dursekezicoin.listeners;

import com.example.dursekezicoin.DursekeziCoin;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class CoinUseListener implements Listener {

    private final DursekeziCoin plugin;

    public CoinUseListener(DursekeziCoin plugin) {
        this.plugin = plugin;
    }

    private boolean isCoin(ItemStack item) {
        if (item == null) return false;
        if (item.getType() != Material.SUNFLOWER) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        NamespacedKey key = plugin.getCoinKey();
        Byte val = pdc.get(key, PersistentDataType.BYTE);
        return val != null && val == (byte)1;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Action action = event.getAction();
        if (!(action == Action.RIGHT_CLICK_AIR || action == Action.RIGHT_CLICK_BLOCK)) {
            return;
        }

        // Ensure we only handle once (ignore off-hand to prevent double fire)
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        ItemStack item = event.getItem();
        if (!isCoin(item)) {
            return;
        }

        event.setCancelled(true); // prevent placing

        Player player = event.getPlayer();
        // Consume one coin
        item.setAmount(item.getAmount() - 1);
        if (item.getAmount() <= 0) {
            player.getInventory().setItemInMainHand(null);
        }

        // Add to balance
        long updated = plugin.getBalanceStorage().addBalance(player.getUniqueId(), 1L);
        player.sendMessage(ChatColor.GREEN + "Deposited " + ChatColor.GOLD + "1 Dursekezi Coin" + ChatColor.GREEN + ". New balance: " + ChatColor.YELLOW + updated);

        // Autosave for safety
        plugin.getBalanceStorage().save();
    }
}
