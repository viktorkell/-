package ru.viktor.dailyquests.commands;

import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.persistence.PersistentDataType;
import ru.viktor.dailyquests.DailyQuestsPlugin;

public class DailyNPCCommand implements CommandExecutor {

    private final DailyQuestsPlugin plugin;
    private final NamespacedKey npcKey;

    public DailyNPCCommand(DailyQuestsPlugin plugin) {
        this.plugin = plugin;
        this.npcKey = new NamespacedKey(plugin, "npc");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Только игроки могут использовать эту команду.");
            return true;
        }

        Player player = (Player) sender;
        if (!player.hasPermission("dailyquests.admin")) {
            player.sendMessage(ChatColor.RED + "У вас нет прав.");
            return true;
        }

        Villager npc = (Villager) player.getWorld().spawnEntity(player.getLocation(), EntityType.VILLAGER);
        npc.setCustomName("§e§lЕжедневные задания");
        npc.setCustomNameVisible(true);
        npc.setAI(false);
        npc.setInvulnerable(true);
        npc.setSilent(true);
        
        npc.getPersistentDataContainer().set(npcKey, PersistentDataType.STRING, "true");

        player.sendMessage(ChatColor.GREEN + "NPC Ежедневных заданий создан!");
        return true;
    }
}
