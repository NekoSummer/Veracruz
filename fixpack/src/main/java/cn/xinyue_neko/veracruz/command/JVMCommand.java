package cn.xinyue_neko.veracruz.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class JVMCommand extends Command {

    public JVMCommand(String name) {
        super(name);
        this.description = "Check the JVM version.";
        this.usageMessage = "/jvm";
        this.setPermission("veracruz.command.jvm");
    }

    @Override
    public boolean execute(CommandSender sender, String commandLabel, String[] args) {
        if (!testPermission(sender))
            return true;

        String javaVersion = System.getProperty("java.version");
        sender.sendMessage("Java version: " + ChatColor.RED + javaVersion + ChatColor.RESET);

        return true;
    }
}
