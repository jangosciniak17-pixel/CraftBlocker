package me.server.craftblocker;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.entity.Player;

import java.util.List;

public class CraftListener implements Listener {

    private final CraftBlocker plugin;
    private final List<String> blocked;

    public CraftListener(CraftBlocker plugin) {
        this.plugin = plugin;
        this.blocked = plugin.getConfig().getStringList("blocked-items");
    }

    private boolean isBlocked(ItemStack item) {
        return item != null && blocked.contains(item.getType().name());
    }

    private String color(String msg) {
        return ChatColor.translateAlternateColorCodes('&', msg);
    }

    @EventHandler
    public void onCraft(CraftItemEvent event) {
        Recipe recipe = event.getRecipe();
        if (recipe == null || recipe.getResult() == null) return;

        ItemStack result = recipe.getResult();
        if (!isBlocked(result)) return;

        event.setCancelled(true);

        if (event.getWhoClicked() instanceof Player player) {
            String msg = plugin.getConfig().getString("messages.player-craft");
            player.sendMessage(color(msg.replace("%item%", result.getType().name())));
        }
    }

    @EventHandler
    public void onCrafterClick(InventoryClickEvent event) {
        if (event.getInventory().getType() != InventoryType.CRAFTER) return;
        if (!(event.getInventory() instanceof CraftingInventory inv)) return;

        ItemStack result = inv.getResult();
        if (!isBlocked(result)) return;

        event.setCancelled(true);

        if (event.getWhoClicked() instanceof Player player) {
            String msg = plugin.getConfig().getString("messages.crafter-craft");
            player.sendMessage(color(msg.replace("%item%", result.getType().name())));
        }

        inv.setResult(null);
    }
}