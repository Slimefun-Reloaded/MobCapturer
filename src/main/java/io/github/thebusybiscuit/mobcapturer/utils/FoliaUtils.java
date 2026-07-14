package io.github.thebusybiscuit.mobcapturer.utils;

import javax.annotation.Nonnull;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import io.github.thebusybiscuit.mobcapturer.MobCapturer;

import lombok.experimental.UtilityClass;

@UtilityClass
public final class FoliaUtils {

    public static boolean isFolia() {
        return "Folia".equalsIgnoreCase(Bukkit.getServer().getName());
    }

    public static void runAtEntity(@Nonnull Entity entity, @Nonnull Runnable task) {
        if (!isFolia() || Bukkit.getServer().isOwnedByCurrentRegion(entity)) {
            task.run();
            return;
        }

        entity.getScheduler().execute(MobCapturer.getInstance(), task, () -> {}, 1L);
    }

    public static void runAtLocation(@Nonnull Location location, @Nonnull Runnable task) {
        if (!isFolia() || Bukkit.getServer().isOwnedByCurrentRegion(location)) {
            task.run();
            return;
        }

        Bukkit.getServer().getRegionScheduler().execute(MobCapturer.getInstance(), location, task);
    }
}
