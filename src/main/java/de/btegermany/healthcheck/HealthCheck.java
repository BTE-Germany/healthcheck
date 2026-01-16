package de.btegermany.healthcheck;

import de.btegermany.healthcheck.api.UptimeKumaClient;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.TimeUnit;

public final class HealthCheck extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Enabling HealthCheck plugin...");
        saveResource("config.yml", false);

        UptimeKumaClient uptimeKumaClient = new UptimeKumaClient(
                getConfig().getString("baseUrl"),
                getConfig().getString("pushKey")
        );

        int interval = getConfig().getInt("interval", 60);

        getServer().getAsyncScheduler().runAtFixedRate(
                this,
                (task) -> {
                    boolean success = uptimeKumaClient.sendHealthCheck();
                    if (success) {
                    } else {
                        getLogger().warning("Failed to send health check.");
                    }
                },
                0L,
                interval,
                TimeUnit.SECONDS
        );
    }

    @Override
    public void onDisable() {
        getLogger().info("Disabling HealthCheck plugin...");
    }
}
