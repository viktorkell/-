package ru.viktor.dailyquests.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.viktor.dailyquests.DailyQuestsPlugin;

public class DailyCommand implements CommandExecutor {

    private final DailyQuestsPlugin plugin;

    public DailyCommand(DailyQuestsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Только игроки могут использовать эту команду.");
            return true;
        }

        Player player = (Player) sender;
        plugin.getQuestManager().openQuestMenu(player);
        return true;
    }
}
