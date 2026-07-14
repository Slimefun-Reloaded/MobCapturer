package io.github.thebusybiscuit.mobcapturer.setup;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.libraries.commons.lang.Validate;
import io.github.thebusybiscuit.mobcapturer.utils.TranslationUtils;

import lombok.experimental.UtilityClass;

/**
 * All the {@link SlimefunItemStack}s in MobCapturer.
 *
 * @author TheBusyBiscuit
 * @author ybw0014
 */
@UtilityClass
public final class ItemStacks {

    public static final SlimefunItemStack MOB_CANNON = new SlimefunItemStack(
        "MOB_CANNON",
        Material.BLAZE_ROD,
        "&6生物捕获炮",
        "",
        "&e右键点击 &7发射一枚 &f生物捕获弹"
    );
    public static final SlimefunItemStack MOB_CAPTURING_PELLET = new SlimefunItemStack(
        "MOB_CAPTURING_PELLET",
        "983b30e9d135b05190eea2c3ac61e2ab55a2d81e1a58dbb26983a14082664",
        "&f生物捕获弹",
        "",
        "&7这些弹丸可作为",
        "&6生物捕获炮&7的弹药"
    );

    @Nonnull
    @ParametersAreNonnullByDefault
    public static SlimefunItemStack buildMobEgg(EntityType type, String eggTexture) {
        Validate.notNull(type, "实体类型不能为空");
        Validate.notNull(eggTexture, "生物蛋纹理不能为空");

        return new SlimefunItemStack(
            "MOB_EGG_" + type,
            eggTexture,
            "&a生物蛋 &7(" + TranslationUtils.getEntityName(type) + ")",
            "",
            "&7右键点击方块",
            "&7释放捕获的生物"
        );
    }
}
