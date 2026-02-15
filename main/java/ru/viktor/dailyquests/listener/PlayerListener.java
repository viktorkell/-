package ru.viktor.dailyquests.listener;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.persistence.PersistentDataType;
import ru.viktor.dailyquests.DailyQuestsPlugin;
import ru.viktor.dailyquests.commands.DailyNPCCommand;
import ru.viktor.dailyquests.model.DailyQuest.QuestType;

public class PlayerListener implements Listener {

    private final DailyQuestsPlugin plugin;
    private final NamespacedKey npcKey; 

    public PlayerListener(DailyQuestsPlugin plugin) {
        this.plugin = plugin;
        this.npcKey = new NamespacedKey(plugin, "npc");
    }

    @EventHandler
    public void onNPCInteract(PlayerInteractEntityEvent event) {
        if (event.getRightClicked() instanceof Villager) {
            Villager villager = (Villager) event.getRightClicked();
            if (villager.getPersistentDataContainer().has(npcKey, PersistentDataType.STRING)) {
                event.setCancelled(true);
                plugin.getQuestManager().openQuestMenu(event.getPlayer());
            }
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().getTitle().equals("§8Ежедневные задания")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        plugin.getQuestManager().addProgress(event.getPlayer(), QuestType.MINE, event.getBlock().getType(), 1);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityDeath(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null) {
            plugin.getQuestManager().addProgress(killer, QuestType.KILL_MOB, event.getEntity().getType(), 1);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onConsume(PlayerItemConsumeEvent event) {
        plugin.getQuestManager().addProgress(event.getPlayer(), QuestType.EAT, event.getItem().getType(), 1);
    }
}
