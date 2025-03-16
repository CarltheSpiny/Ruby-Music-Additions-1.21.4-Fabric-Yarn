package com.carlthespiny.ruby_music_additions.client;

public class Common {
    public static boolean skip = false;
    public static int delay = 0;

    public static int getTimer() {
        return delay;
    }

    public static void setTimer(int timer) {
        delay = timer;
    }
}
