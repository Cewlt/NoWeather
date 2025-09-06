package me.colt.noWeather;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collection;

public final class NoWeather extends JavaPlugin implements Listener {
    private Collection<String> worlds;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        saveDefaultConfig();
        // no worries about stringlist being null because we have a default config assigned
        this.worlds = getConfig().getStringList("worlds");
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onWeatherChangeEvent(WeatherChangeEvent event) {
        if (!event.toWeatherState()) return;
        if (!this.worlds.contains(event.getWorld().getName())) return;
        event.setCancelled(true);
        event.getWorld().setWeatherDuration(0);
        event.getWorld().setThundering(false);
    }
}
