package com.carlthespiny.ruby_music_additions.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BossMusicHelper {
    static boolean shouldPlayBossMusicInGeneral = false;
    static boolean shouldPlayPinchBossMusic = false;
    static boolean shouldPlayVictory = false;
    static boolean isBossDead = false;

    // Helper from Mixin
    public static String activeBossName = "None";

    public static void setBossName(String bossName) {
        BossMusicHelper.activeBossName = bossName;
    }

    public static String getBossName() {
        return activeBossName;
    }

    public static boolean getShouldPlayBossMusic() {
        return shouldPlayBossMusicInGeneral;
    }

    public static void setBossMusicBoolean(boolean shouldPlay) {
        shouldPlayBossMusicInGeneral = shouldPlay;
    }

    public static boolean getShouldBossPinchMusic() {
        return shouldPlayPinchBossMusic;
    }

    public static void setBossPinchMusicBoolean(boolean shouldPlay) {
        shouldPlayPinchBossMusic = shouldPlay;
    }

    public static boolean getShouldBossVictoryMusic() {
        return shouldPlayVictory;
    }

    public static void setBossVictoryMusicBoolean(boolean shouldPlay) {
        shouldPlayVictory = shouldPlay;
    }

    public static boolean isBossDefeated() {
        return isBossDead;
    }

    public static void setBossDefeated(boolean shouldPlay) {
        isBossDead = shouldPlay;
    }
}
