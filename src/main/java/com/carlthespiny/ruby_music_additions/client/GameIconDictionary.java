package com.carlthespiny.ruby_music_additions.client;

import java.util.HashMap;
import java.util.Map;

public class GameIconDictionary {
    public static Map<String, MusicIconInfo> gameIconMap = new HashMap<>();
    public static boolean hasMapBeenFilled = false;

    public static void putNamesInMap() {
        gameIconMap.put("Example Game", MusicIconInfo.MINECRAFT);
        gameIconMap.put("C418", MusicIconInfo.MINECRAFT);
        gameIconMap.put("Lena Raine", MusicIconInfo.MINECRAFT);
        gameIconMap.put("Plants vs Zombies 2", MusicIconInfo.PLANTS_VS_ZOMBIES);
        gameIconMap.put("Mario Kart 8", MusicIconInfo.MARIO);
        gameIconMap.put("???", MusicIconInfo.MINECRAFT);
        gameIconMap.put("Super Mario 3D Land", MusicIconInfo.MARIO);
        gameIconMap.put("Super Mario 64 DS", MusicIconInfo.MARIO);
        gameIconMap.put("Super Mario 3D World", MusicIconInfo.MARIO);
        gameIconMap.put("Super Mario Run", MusicIconInfo.MARIO);
        gameIconMap.put("Mario and Luigi Dream Team", MusicIconInfo.MARIO);
        gameIconMap.put("Kirby Triple Deluxe", MusicIconInfo.KIRBY);
        gameIconMap.put("Kirby Super Star Ultra", MusicIconInfo.KIRBY);
        gameIconMap.put("LOZ Twilight Princess", MusicIconInfo.LEGEND_OF_ZELDA);
        gameIconMap.put("Kirby Squeak Squad", MusicIconInfo.KIRBY);
        gameIconMap.put("Paper Mario TTYD", MusicIconInfo.MARIO);
        gameIconMap.put("Paper Mario Color Splash", MusicIconInfo.MARIO);
        gameIconMap.put("Sonic Runners", MusicIconInfo.SONIC);
        gameIconMap.put("Super Paper Mario", MusicIconInfo.MARIO);
        gameIconMap.put("Sonic Unleashed", MusicIconInfo.SONIC);
        gameIconMap.put("LOZ Majora's Mask", MusicIconInfo.LEGEND_OF_ZELDA);

        gameIconMap.put("minecraft", MusicIconInfo.MINECRAFT);
        gameIconMap.put("sonic", MusicIconInfo.SONIC);
        gameIconMap.put("super_mario", MusicIconInfo.MARIO);
        gameIconMap.put("kirby", MusicIconInfo.KIRBY);
        gameIconMap.put("fire_emblem", MusicIconInfo.FIRE_EMBLEM);
        gameIconMap.put("undertale-deltarune", MusicIconInfo.UNDERTALE);
        gameIconMap.put("undertale", MusicIconInfo.UNDERTALE);
        gameIconMap.put("deltarune", MusicIconInfo.UNDERTALE);
        gameIconMap.put("animal_crossing", MusicIconInfo.ANIMAL_CROSSING);
        gameIconMap.put("legend_of_zelda", MusicIconInfo.LEGEND_OF_ZELDA);
        gameIconMap.put("plants_vs_zombies", MusicIconInfo.PLANTS_VS_ZOMBIES);
        gameIconMap.put("mother", MusicIconInfo.MOTHER);
        gameIconMap.put("luigi", MusicIconInfo.OMORI);
        gameIconMap.put("luigis_mansion", MusicIconInfo.LUIGIS_MANSION);
        gameIconMap.put("olympic_games", MusicIconInfo.OLYMPIC_GAMES);
        gameIconMap.put("epic_mickey", MusicIconInfo.EPIC_MICKEY);
        gameIconMap.put("minecraft_dungeons", MusicIconInfo.MINECRAFT_DUNGEONS);
        gameIconMap.put("dungeons", MusicIconInfo.MINECRAFT_DUNGEONS);
        gameIconMap.put("ducktales", MusicIconInfo.DUCKTALES);
        gameIconMap.put("omori", MusicIconInfo.OMORI);
        gameIconMap.put("angry_birds", MusicIconInfo.ANGRY_BIRDS);
        gameIconMap.put("bomberman", MusicIconInfo.BOMBERMAN);
        gameIconMap.put("octopath", MusicIconInfo.OCTOPATH);
        gameIconMap.put("mariokart", MusicIconInfo.MARIOKART);
        gameIconMap.put("mario_kart", MusicIconInfo.MARIOKART);
        gameIconMap.put("thomas", MusicIconInfo.THOMAS);
        gameIconMap.put("thomas_and_friends", MusicIconInfo.THOMAS);
        gameIconMap.put("modern_sonic", MusicIconInfo.MODERN_SONIC);

        gameIconMap.put("empty", MusicIconInfo.EMPTY);
        gameIconMap.put("placeholder", MusicIconInfo.EMPTY);

        hasMapBeenFilled = true;
    }

}
