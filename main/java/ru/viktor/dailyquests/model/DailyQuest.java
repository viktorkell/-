package ru.viktor.dailyquests.model;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import java.util.List;

public class DailyQuest {
    private final String id;
    private final String name;
    private final String description;
    private final Material icon;
    private final int targetAmount;
    private final QuestType type;
    private final Object target;
    private final List<ItemStack> rewards;

    public enum QuestType {
        MINE,
        KILL_MOB,
        EAT
    }

    public DailyQuest(String id, String name, String description, Material icon, int targetAmount, QuestType type, Object target, List<ItemStack> rewards) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.targetAmount = targetAmount;
        this.type = type;
        this.target = target;
        this.rewards = rewards;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Material getIcon() { return icon; }
    public int getTargetAmount() { return targetAmount; }
    public QuestType getType() { return type; }
    public Object getTarget() { return target; }
    public List<ItemStack> getRewards() { return rewards; }
}
