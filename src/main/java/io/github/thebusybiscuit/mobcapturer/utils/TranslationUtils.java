package io.github.thebusybiscuit.mobcapturer.utils;

import javax.annotation.Nonnull;

import org.bukkit.entity.EntityType;

import io.github.thebusybiscuit.slimefun4.utils.ChatUtils;

import lombok.experimental.UtilityClass;

@UtilityClass
public final class TranslationUtils {

    @Nonnull
    public static String getEntityName(@Nonnull EntityType type) {
        return switch (type) {
            case ALLAY -> "悦灵";
            case ARMADILLO -> "犰狳";
            case AXOLOTL -> "美西螈";
            case BAT -> "蝙蝠";
            case BEE -> "蜜蜂";
            case BLAZE -> "烈焰人";
            case BOGGED -> "沼骸";
            case BREEZE -> "旋风人";
            case CAMEL -> "骆驼";
            case CAT -> "猫";
            case CAVE_SPIDER -> "洞穴蜘蛛";
            case CHICKEN -> "鸡";
            case COD -> "鳕鱼";
            case COW -> "牛";
            case CREEPER -> "苦力怕";
            case DOLPHIN -> "海豚";
            case DONKEY -> "驴";
            case DROWNED -> "溺尸";
            case ELDER_GUARDIAN -> "远古守卫者";
            case ENDERMAN -> "末影人";
            case ENDERMITE -> "末影螨";
            case EVOKER -> "唤魔者";
            case FOX -> "狐狸";
            case FROG -> "青蛙";
            case GHAST -> "恶魂";
            case GLOW_SQUID -> "发光鱿鱼";
            case GOAT -> "山羊";
            case GUARDIAN -> "守卫者";
            case HOGLIN -> "疣猪兽";
            case HORSE -> "马";
            case HUSK -> "尸壳";
            case ILLUSIONER -> "幻术师";
            case IRON_GOLEM -> "铁傀儡";
            case LLAMA -> "羊驼";
            case MAGMA_CUBE -> "岩浆怪";
            case MOOSHROOM -> "哞菇";
            case MULE -> "骡";
            case OCELOT -> "豹猫";
            case PANDA -> "熊猫";
            case PARROT -> "鹦鹉";
            case PHANTOM -> "幻翼";
            case PIG -> "猪";
            case PIGLIN -> "猪灵";
            case PIGLIN_BRUTE -> "猪灵蛮兵";
            case PILLAGER -> "掠夺者";
            case POLAR_BEAR -> "北极熊";
            case PUFFERFISH -> "河豚";
            case RABBIT -> "兔子";
            case RAVAGER -> "劫掠兽";
            case SALMON -> "鲑鱼";
            case SHEEP -> "羊";
            case SHULKER -> "潜影贝";
            case SILVERFISH -> "蠹虫";
            case SKELETON -> "骷髅";
            case SKELETON_HORSE -> "骷髅马";
            case SLIME -> "史莱姆";
            case SNIFFER -> "嗅探兽";
            case SNOW_GOLEM -> "雪傀儡";
            case SPIDER -> "蜘蛛";
            case SQUID -> "鱿鱼";
            case STRAY -> "流浪者";
            case STRIDER -> "炽足兽";
            case TADPOLE -> "蝌蚪";
            case TRADER_LLAMA -> "行商羊驼";
            case TROPICAL_FISH -> "热带鱼";
            case TURTLE -> "海龟";
            case VEX -> "恼鬼";
            case VINDICATOR -> "卫道士";
            case WITCH -> "女巫";
            case WITHER_SKELETON -> "凋灵骷髅";
            case WOLF -> "狼";
            case ZOGLIN -> "僵尸疣猪兽";
            case ZOMBIE -> "僵尸";
            case ZOMBIE_HORSE -> "僵尸马";
            case ZOMBIE_VILLAGER -> "僵尸村民";
            case ZOMBIFIED_PIGLIN -> "僵尸猪灵";
            default -> ChatUtils.humanize(type.name());
        };
    }
}
