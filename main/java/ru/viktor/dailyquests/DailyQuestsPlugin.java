package ru.viktor.dailyquests;

import org.bukkit.plugin.java.JavaPlugin;
import ru.viktor.dailyquests.commands.DailyCommand;
import ru.viktor.dailyquests.commands.DailyNPCCommand;
import ru.viktor.dailyquests.listener.PlayerListener;
import ru.viktor.dailyquests.manager.QuestManager;

public class DailyQuestsPlugin extends JavaPlugin {

    private static DailyQuestsPlugin instance;
    private QuestManager questManager;

    @Override
    public void onEnable() {
        instance = this;
        
        this.questManager = new QuestManager(this);
        
        getCommand("daily").setExecutor(new DailyCommand(this));
        getCommand("dailynpc").setExecutor(new DailyNPCCommand(this));
        
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        
        getLogger().info("DailyQuests has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("DailyQuests has been disabled!");
    }

    public static DailyQuestsPlugin getInstance() {
        return instance;
    }

    public QuestManager getQuestManager() {
        return questManager;
    }
}
