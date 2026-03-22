package de.twin.invisible;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerCommandSendEvent;

public class InvisibleListener implements Listener {

    @EventHandler
    public void onCommandPreprocess(PlayerCommandPreprocessEvent event) {
        String msg = event.getMessage().toLowerCase().trim();
        if (msg.equals("/pl") || msg.equals("/plugins")
                || msg.startsWith("/pl ") || msg.startsWith("/plugins ")
                || msg.equals("/bukkit:plugins") || msg.equals("/bukkit:pl")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onCommandSend(PlayerCommandSendEvent event) {
        event.getCommands().clear();
    }
}