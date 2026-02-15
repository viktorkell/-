package ru.viktor.dailyquests.manager;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.viktor.dailyquests.DailyQuestsPlugin;
import ru.viktor.dailyquests.model.DailyQuest;
import ru.viktor.dailyquests.model.DailyQuest.QuestType;

import java.util.*;

public class QuestManager {
    private final DailyQuestsPlugin plugin;
    private final List<DailyQuest> quests = new ArrayList<>();
    private final Map<UUID, Map<String, Integer>> playerProgress = new HashMap<>();
    private final Map<UUID, Set<String>> completedQuests = new HashMap<>();

    public QuestManager(DailyQuestsPlugin plugin) {
        this.plugin = plugin;
        loadQuests();
    }

    private void loadQuests() {
        quests.add(new DailyQuest(
            "mine_stone", 
            "§eШахтёр дня", 
            "§7Добудьте 32 камня.", 
            Material.STONE_PICKAXE, 
            32, 
            QuestType.MINE, 
            Material.STONE,
            Collections.singletonList(new ItemStack(Material.DIAMOND, 1))
        ));

        quests.add(new DailyQuest(
            "kill_zombies", 
            "§cОхотник на зомби", 
            "§7Убейте 10 зомби.", 
            Material.IRON_SWORD, 
            10, 
            QuestType.KILL_MOB, 
            EntityType.ZOMBIE,
            Collections.singletonList(new ItemStack(Material.GOLDEN_APPLE, 2))
        ));

        quests.add(new DailyQuest(
            "eat_bread", 
            "§aЛюбитель хлеба", 
            "§7Съешьте 5 хлеба.", 
            Material.BREAD, 
            5, 
            QuestType.EAT, 
            Material.BREAD,
            Collections.singletonList(new ItemStack(Material.EMERALD, 5))
        ));
    }

    public List<DailyQuest> getQuests() {
        return quests;
    }

    public void openQuestMenu(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8Ежедневные задания");

        for (int i = 0; i < quests.size(); i++) {
            DailyQuest quest = quests.get(i);
            ItemStack item = new ItemStack(quest.getIcon());
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(quest.getName());
            
            List<String> lore = new ArrayList<>();
            lore.add(quest.getDescription());
            lore.add("");
            
            int current = getProgress(player, quest.getId());
            boolean completed = isCompleted(player, quest.getId());
            
            if (completed) {
                lore.add("§a✔ Выполнено!");
            } else {
                lore.add("§7Прогресс: §e" + current + "/" + quest.getTargetAmount());
                
                if (!quest.getRewards().isEmpty()) {
                    ItemStack reward = quest.getRewards().get(0);
                    lore.add("§7Награда: §f" + reward.getAmount() + "x " + formatMaterialName(reward.getType()));
                }
            }
            
            meta.setLore(lore);
            item.setItemMeta(meta);
            
            inv.setItem(11 + i, item);
        }

        player.openInventory(inv);
    }

    private String formatMaterialName(Material material) {
        String name = material.name().toLowerCase().replace("_", " ");
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    public int getProgress(Player player, String questId) {
        return playerProgress.getOrDefault(player.getUniqueId(), new HashMap<>()).getOrDefault(questId, 0);
    }

    public boolean isCompleted(Player player, String questId) {
        return completedQuests.getOrDefault(player.getUniqueId(), new HashSet<>()).contains(questId);
    }

    public void addProgress(Player player, QuestType type, Object target, int amount) {
        for (DailyQuest quest : quests) {
            if (quest.getType() == type) {
                boolean match = false;
                if (type == QuestType.MINE && target.equals(quest.getTarget())) match = true;
                if (type == QuestType.EAT && target.equals(quest.getTarget())) match = true;
                if (type == QuestType.KILL_MOB && target.equals(quest.getTarget())) match = true;

                if (match && !isCompleted(player, quest.getId())) {
                    int current = getProgress(player, quest.getId());
                    int newProgress = current + amount;
                    
                    Map<String, Integer> pProgress = playerProgress.computeIfAbsent(player.getUniqueId(), k -> new HashMap<>());
                    pProgress.put(quest.getId(), newProgress);
                    
                    if (newProgress >= quest.getTargetAmount()) {
                        completeQuest(player, quest);
                    }
                }
            }
        }
    }

    private void completeQuest(Player player, DailyQuest quest) {
        Set<String> completed = completedQuests.computeIfAbsent(player.getUniqueId(), k -> new HashSet<>());
        if (!completed.contains(quest.getId())) {
            completed.add(quest.getId());
            player.sendMessage("§aЗадание '" + quest.getName() + "' выполнено!");
            player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
            for (ItemStack reward : quest.getRewards()) {
                player.getInventory().addItem(reward);
            }
        }
    }
}
