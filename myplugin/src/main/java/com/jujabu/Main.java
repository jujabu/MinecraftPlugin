package com.jujabu;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Main has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Main has been disabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        //return super.onCommand(sender, command, label, args);

        //Makes the player say "Yo".
        if (command.getName().equalsIgnoreCase("yo")) {

            if (sender instanceof Player) {

                Player p = (Player) sender;
                p.chat("Yo");
            }
        }

        //Sets a class for the player
        if (command.getName().equalsIgnoreCase("setclass")) {

            if (sender instanceof Player) {

                Player p = (Player) sender;

                if (args.length == 1) {

                    if (args[0].equalsIgnoreCase("warrior")) {

                        p.sendMessage("You are now a Warrior-class.");
                    }
                    else {
                        p.sendMessage("You are another class than Warrior.");
                    }
                }
                else {
                    p.sendMessage("Requires 1 argument. Sent " + args.length + ".");
                }
            }
        }
        return true;
    }
}
