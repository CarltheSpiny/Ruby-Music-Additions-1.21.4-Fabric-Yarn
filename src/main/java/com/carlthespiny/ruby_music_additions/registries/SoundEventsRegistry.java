package com.carlthespiny.ruby_music_additions.registries;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SoundEventsRegistry {

    public SoundEventsRegistry() {}
    
    // Player Sounds
    public static final SoundEvent ENTITY_PLAYER_JUMP = registerSound("entity.player.jump");

    public static final SoundEvent ENTITY_PLAYER_FIRST_JUMP = registerSound("entity.player.jump.first");

    public static final SoundEvent ENTITY_PLAYER_SECOND_JUMP = registerSound("entity.player.jump.second");

    public static final SoundEvent ENTITY_PLAYER_THIRD_JUMP = registerSound("entity.player.jump.third");

    public static final SoundEvent ENTITY_PLAYER_SPRINT = registerSound("entity.player.dash");

    public static final SoundEvent ENTITY_PLAYER_RESPAWN = registerSound("entity.player.respawn");

    public static final SoundEvent ENTITY_PLAYER_ENTER_WORLD = registerSound("entity.player.enter_world");

    public static final SoundEvent ENTITY_PLAYER_SMALL_HEAL = registerSound("entity.player.small_heal");

    public static final SoundEvent ENTITY_PLAYER_MEDIUM_HEAL = registerSound("entity.player.mid_heal");

    public static final SoundEvent ENTITY_PLAYER_BIG_HEAL = registerSound("entity.player.big_heal");

    public static final SoundEvent ENTITY_PLAYER_LOW_HEALTH = registerSound("entity.player.low_health");

    public static final SoundEvent ENTITY_PLAYER_CRITICAL_HEALTH = registerSound("entity.player.critical_health");

    public static final SoundEvent ENTITY_PLAYER_ELYTRA_DASH = registerSound("entity.player.elytra_dash");

    public static final SoundEvent ENTITY_PLAYER_GOOD_EFFECT_ADDED = registerSound("entity.player.good_effect_start");

    public static final SoundEvent ENTITY_PLAYER_BAD_EFFECT_ADDED = registerSound("entity.player.bad_effect_start");

    public static final SoundEvent ENTITY_PLAYER_EFFECT_ENDED = registerSound("entity.player.effect_ended");

    public static final SoundEvent ENTITY_PLAYER_EFFECT_CLEARED = registerSound("entity.player.effect_cleared");

    public static final SoundEvent ENTITY_PLAYER_MID_FALL = registerSound("entity.player.mid_fall");

    public static final SoundEvent ENTITY_PLAYER_FALL_DEATH = registerSound("entity.player.fall_death");

    public static final SoundEvent ENTITY_PLAYER_FIRE_DEATH = registerSound("entity.player.fire_death");

    public static final SoundEvent ENTITY_PLAYER_MAGIC_DEATH = registerSound("entity.player.magic_death");

    public static final SoundEvent ENTITY_PLAYER_FREEZE_DEATH = registerSound("entity.player.freeze_death");

    public static final SoundEvent ENTITY_PLAYER_DROWN_DEATH = registerSound("entity.player.drown_death");

    public static final SoundEvent ENTITY_PLAYER_OUT_OF_WORLD_DEATH = registerSound("entity.player.out_of_world_death");

    // Actions
    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_ELYTRA = registerMusicSound("music.action.elytra");

    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_MINECART = registerMusicSound("music.action.minecart");

    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_RIDING = registerMusicSound("music.action.riding");

    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_BOAT = registerMusicSound("music.action.boat");

    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_SLEEP = registerMusicSound("music.action.sleep");

    public static final RegistryEntry<SoundEvent> MUSIC_ACTION_DROWNING = registerMusicSound("music.action.drowning");

    // Menu
    public static final RegistryEntry<SoundEvent> MUSIC_MENU_TITLE = registerMusicSound("music.menu.title");

    public static final RegistryEntry<SoundEvent> MUSIC_MENU_TITLE_FULL = registerMusicSound("music.menu.title_full");

    public static final RegistryEntry<SoundEvent> MUSIC_MENU_REALMS = registerMusicSound("music.menu.realms");

    public static final RegistryEntry<SoundEvent> MUSIC_MENU_MULTIPLAYER = registerMusicSound("music.menu.multiplayer");

    public static final RegistryEntry<SoundEvent> MUSIC_MENU_GAME_OVER = registerMusicSound("music.menu.game_over");

    public static final RegistryEntry<SoundEvent> MUSIC_MENU_CONTINUE = registerMusicSound("music.menu.continue");

    // Boss
    public static final RegistryEntry<SoundEvent> MUSIC_BOSS = registerMusicSound("music.boss");

    public static final RegistryEntry<SoundEvent> MUSIC_BOSS_PINCH = registerMusicSound("music.boss.pinch");

    public static final RegistryEntry<SoundEvent> MUSIC_BOSS_SILENCE = registerMusicSound("music.boss.silence");

    public static final RegistryEntry<SoundEvent> MUSIC_BOSS_DEFEAT = registerMusicSound("music.boss.defeat");

    public static final RegistryEntry<SoundEvent> MUSIC_BOSS_VICTORY = registerMusicSound("music.boss.victory");

    public static final RegistryEntry<SoundEvent> GAME = registerMusicSound("music.game");

    // Plains
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PLAINS = registerMusicSound("music.overworld.plains");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PLAINS_DAY = registerMusicSound("music.overworld.plains.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PLAINS_NIGHT = registerMusicSound("music.overworld.plains.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PLAINS_RAIN = registerMusicSound("music.overworld.plains.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PLAINS_UNDERGROUND = registerMusicSound("music.overworld.plains.underground");

    // Swamp
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SWAMP = registerMusicSound("music.overworld.swamp");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SWAMP_DAY = registerMusicSound("music.overworld.swamp.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SWAMP_NIGHT = registerMusicSound("music.overworld.swamp.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SWAMP_RAIN = registerMusicSound("music.overworld.swamp.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SWAMP_UNDERGROUND = registerMusicSound("music.overworld.swamp.underground");

    // Forest
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FOREST = registerMusicSound("music.overworld.forest");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FOREST_DAY = registerMusicSound("music.overworld.forest.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FOREST_NIGHT = registerMusicSound("music.overworld.forest.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FOREST_RAIN = registerMusicSound("music.overworld.forest.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FOREST_UNDERGROUND = registerMusicSound("music.overworld.forest.underground");

    // Jungle
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JUNGLE = registerMusicSound("music.overworld.jungle");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JUNGLE_DAY = registerMusicSound("music.overworld.jungle.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JUNGLE_NIGHT = registerMusicSound("music.overworld.jungle.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JUNGLE_RAIN = registerMusicSound("music.overworld.jungle.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JUNGLE_UNDERGROUND = registerMusicSound("music.overworld.jungle.underground");

    // River
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_RIVER = registerMusicSound("music.overworld.river");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_RIVER_DAY = registerMusicSound("music.overworld.river.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_RIVER_NIGHT = registerMusicSound("music.overworld.river.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_RIVER_RAIN = registerMusicSound("music.overworld.river.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_RIVER_UNDERGROUND = registerMusicSound("music.overworld.river.underground");

    // Beach
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BEACH = registerMusicSound("music.overworld.beach");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BEACH_DAY = registerMusicSound("music.overworld.beach.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BEACH_NIGHT = registerMusicSound("music.overworld.beach.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BEACH_RAIN = registerMusicSound("music.overworld.beach.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BEACH_UNDERGROUND = registerMusicSound("music.overworld.beach.underground");

    // Windswept Hills
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS = registerMusicSound("music.overworld.windswept_hills");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS_DAY = registerMusicSound("music.overworld.windswept_hills.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS_NIGHT = registerMusicSound("music.overworld.windswept_hills.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS_RAIN = registerMusicSound("music.overworld.windswept_hills.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS_SNOW = registerMusicSound("music.overworld.windswept_hills.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_WINDSWEPT_HILLS_UNDERGROUND = registerMusicSound("music.overworld.windswept_hills.underground");

    // Snowy Plains
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOW_PLAINS = registerMusicSound("music.overworld.snow_plains");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOW_PLAINS_DAY = registerMusicSound("music.overworld.snow_plains.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOW_PLAINS_NIGHT = registerMusicSound("music.overworld.snow_plains.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOW_PLAINS_SNOW = registerMusicSound("music.overworld.snow_plains.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOW_PLAINS_UNDERGROUND = registerMusicSound("music.overworld.snow_plains.underground");

    // Desert
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DESERT = registerMusicSound("music.overworld.desert");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DESERT_DAY = registerMusicSound("music.overworld.desert.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DESERT_NIGHT = registerMusicSound("music.overworld.desert.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DESERT_RAIN = registerMusicSound("music.overworld.desert.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DESERT_UNDERGROUND = registerMusicSound("music.overworld.desert.underground");

    // Badlands
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BADLANDS = registerMusicSound("music.overworld.badlands");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BADLANDS_DAY = registerMusicSound("music.overworld.badlands.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BADLANDS_NIGHT = registerMusicSound("music.overworld.badlands.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BADLANDS_RAIN = registerMusicSound("music.overworld.badlands.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_BADLANDS_UNDERGROUND = registerMusicSound("music.overworld.badlands.underground");

    // Savanna
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SAVANNA = registerMusicSound("music.overworld.savanna");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SAVANNA_DAY = registerMusicSound("music.overworld.savanna.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SAVANNA_NIGHT = registerMusicSound("music.overworld.savanna.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SAVANNA_RAIN = registerMusicSound("music.overworld.savanna.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SAVANNA_UNDERGROUND = registerMusicSound("music.overworld.savanna.underground");

    // Mushroom Fields
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MUSHROOM_FIELDS = registerMusicSound("music.overworld.mushroom_fields");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MUSHROOM_FIELDS_DAY = registerMusicSound("music.overworld.mushroom_fields.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MUSHROOM_FIELDS_NIGHT = registerMusicSound("music.overworld.mushroom_fields.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MUSHROOM_FIELDS_RAIN = registerMusicSound("music.overworld.mushroom_fields.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MUSHROOM_FIELDS_UNDERGROUND = registerMusicSound("music.overworld.mushroom_fields.underground");

    // Roofed Forest
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_ROOFED_FOREST = registerMusicSound("music.overworld.roofed_forest");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_ROOFED_FOREST_DAY = registerMusicSound("music.overworld.roofed_forest.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_ROOFED_FOREST_NIGHT = registerMusicSound("music.overworld.roofed_forest.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_ROOFED_FOREST_RAIN = registerMusicSound("music.overworld.roofed_forest.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_ROOFED_FOREST_UNDERGROUND = registerMusicSound("music.overworld.roofed_forest.underground");

    // Ocean
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN = registerMusicSound("music.overworld.ocean");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN_DAY = registerMusicSound("music.overworld.ocean.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN_NIGHT = registerMusicSound("music.overworld.ocean.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN_RAIN = registerMusicSound("music.overworld.ocean.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN_SNOW = registerMusicSound("music.overworld.ocean.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_OCEAN_UNDERGROUND = registerMusicSound("music.overworld.ocean.underground");

    // Sky
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY = registerMusicSound("music.overworld.sky");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY_DAY = registerMusicSound("music.overworld.sky.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY_NIGHT = registerMusicSound("music.overworld.sky.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY_RAIN = registerMusicSound("music.overworld.sky.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY_SNOW = registerMusicSound("music.overworld.sky.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SKY_UNDERGROUND = registerMusicSound("music.overworld.sky.underground");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_VOID = registerMusicSound("music.overworld.void");

    // Minecraft Additions
    // Game
    public static final RegistryEntry<SoundEvent> MUSIC_GAME_DAY = registerMusicSound("music.game.day");

    public static final RegistryEntry<SoundEvent> MUSIC_GAME_NIGHT = registerMusicSound("music.game.night");

    public static final RegistryEntry<SoundEvent> MUSIC_GAME_RAIN = registerMusicSound("music.game.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_GAME_SNOW = registerMusicSound("music.game.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_GAME_UNDERGROUND = registerMusicSound("music.game.underground");

    // Meadow
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MEADOW_DAY = registerMusicSound("music.overworld.meadow.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MEADOW_NIGHT = registerMusicSound("music.overworld.meadow.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MEADOW_RAIN = registerMusicSound("music.overworld.meadow.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MEADOW_UNDERGROUND = registerMusicSound("music.overworld.meadow.underground");

    // Grove
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_GROVE_DAY = registerMusicSound("music.overworld.grove.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_GROVE_NIGHT = registerMusicSound("music.overworld.grove.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_GROVE_SNOW = registerMusicSound("music.overworld.grove.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_GROVE_RAIN = registerMusicSound("music.overworld.grove.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_GROVE_UNDERGROUND = registerMusicSound("music.overworld.grove.underground");

    // Snowy Slopes
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOWY_SLOPES_DAY = registerMusicSound("music.overworld.snowy_slopes.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOWY_SLOPES_NIGHT = registerMusicSound("music.overworld.snowy_slopes.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOWY_SLOPES_RAIN = registerMusicSound("music.overworld.snowy_slopes.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOWY_SLOPES_SNOW = registerMusicSound("music.overworld.snowy_slopes.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_SNOWY_SLOPES_UNDERGROUND = registerMusicSound("music.overworld.snowy_slopes.underground");

    // Frozen Peaks
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FROZEN_PEAKS_DAY = registerMusicSound("music.overworld.frozen_peaks.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FROZEN_PEAKS_NIGHT = registerMusicSound("music.overworld.frozen_peaks.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FROZEN_PEAKS_RAIN = registerMusicSound("music.overworld.frozen_peaks.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FROZEN_PEAKS_SNOW = registerMusicSound("music.overworld.frozen_peaks.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_FROZEN_PEAKS_UNDERGROUND = registerMusicSound("music.overworld.frozen_peaks.underground");

    // Jagged Peaks
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JAGGED_PEAKS_DAY = registerMusicSound("music.overworld.jagged_peaks.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JAGGED_PEAKS_NIGHT = registerMusicSound("music.overworld.jagged_peaks.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JAGGED_PEAKS_RAIN = registerMusicSound("music.overworld.jagged_peaks.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JAGGED_PEAKS_SNOW = registerMusicSound("music.overworld.jagged_peaks.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_JAGGED_PEAKS_UNDERGROUND = registerMusicSound("music.overworld.jagged_peaks.underground");

    // Stony Peaks
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_STONY_PEAKS_DAY = registerMusicSound("music.overworld.stony_peaks.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_STONY_PEAKS_NIGHT = registerMusicSound("music.overworld.stony_peaks.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_STONY_PEAKS_RAIN = registerMusicSound("music.overworld.stony_peaks.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_STONY_PEAKS_SNOW = registerMusicSound("music.overworld.stony_peaks.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_STONY_PEAKS_UNDERGROUND = registerMusicSound("music.overworld.stony_peaks.underground");

    // Cherry Grove		
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_CHERRY_GROVE_DAY = registerMusicSound("music.overworld.cherry_grove.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_CHERRY_GROVE_NIGHT = registerMusicSound("music.overworld.cherry_grove.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_CHERRY_GROVE_RAIN = registerMusicSound("music.overworld.cherry_grove.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_CHERRY_GROVE_SNOW = registerMusicSound("music.overworld.cherry_grove.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_CHERRY_GROVE_UNDERGROUND = registerMusicSound("music.overworld.cherry_grove.underground");

    // Mangrove Swamp
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP = registerMusicSound("music.overworld.mangrove_swamp");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP_DAY = registerMusicSound("music.overworld.mangrove_swamp.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP_NIGHT = registerMusicSound("music.overworld.mangrove_swamp.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP_RAIN = registerMusicSound("music.overworld.mangrove_swamp.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP_SNOW = registerMusicSound("music.overworld.mangrove_swamp.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_MANGROVE_SWAMP_UNDERGROUND = registerMusicSound("music.overworld.mangrove_swamp.underground");

    // Pale Gardens
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN = registerMusicSound("music.overworld.pale_garden");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN_DAY = registerMusicSound("music.overworld.pale_garden.day");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN_NIGHT = registerMusicSound("music.overworld.pale_garden.night");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN_RAIN = registerMusicSound("music.overworld.pale_garden.rain");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN_SNOW = registerMusicSound("music.overworld.pale_garden.snow");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_PALE_GARDEN_UNDERGROUND = registerMusicSound("music.overworld.pale_garden.underground");

    // Underground Fix
    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DRIPSTONE_CAVES = registerMusicSound("music.overworld.dripstone_caves");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_LUSH_CAVES = registerMusicSound("music.overworld.lush_caves");

    public static final RegistryEntry<SoundEvent> MUSIC_OVERWORLD_DEEP_DARK = registerMusicSound("music.overworld.deep_dark");

    // Nether
    public static final RegistryEntry<SoundEvent> MUSIC_NETHER = registerMusicSound("music.nether");

    // Structures
    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_BASTION_REMNANT = registerMusicSound("music.structures.bastion_remnant");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_DESERT_PYRAMID = registerMusicSound("music.structures.desert_pyramid");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_END_CITY = registerMusicSound("music.structures.end_city");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_IGLOO = registerMusicSound("music.structures.igloo");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_JUNGLE_TEMPLE = registerMusicSound("music.structures.jungle_temple");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_MINESHAFT = registerMusicSound("music.structures.mineshaft");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_NETHER_BRIDGE = registerMusicSound("music.structures.nether_bridge");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_OCEAN_MONUMENT = registerMusicSound("music.structures.ocean_monument");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_OCEAN_RUINS = registerMusicSound("music.structures.ocean_ruins");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_PILLAGER_OUTPOST = registerMusicSound("music.structures.pillager_outpost");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_RUINED_PORTAL = registerMusicSound("music.structures.ruined_portal");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_SHIPWRECK = registerMusicSound("music.structures.shipwreck");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_STRONGHOLD = registerMusicSound("music.structures.stronghold");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_WOODLAND_MANSION = registerMusicSound("music.structures.woodland_mansion");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_SWAMP_HUT = registerMusicSound("music.structures.swamp_hut");

    // Structures - Villages
    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE = registerMusicSound("music.structures.village");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE_ICY = registerMusicSound("music.structures.village.icy");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE_TAIGA = registerMusicSound("music.structures.village.taiga");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE_DESERT = registerMusicSound("music.structures.village.desert");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE_PLAINS = registerMusicSound("music.structures.village.plains");

    public static final RegistryEntry<SoundEvent> MUSIC_STRUCTURES_VILLAGE_SAVANNA = registerMusicSound("music.structures.village.savanna");

    // Music Discs
    public static final RegistryEntry<SoundEvent> MUSIC_DISC_CITY = registerMusicSound("music_disc.city");

    public static final RegistryEntry<SoundEvent> MUSIC_DISC_BATTLE = registerMusicSound("music_disc.battle");

    public static final RegistryEntry<SoundEvent> MUSIC_DISC_RACING = registerMusicSound("music_disc.racing");

    public static final RegistryEntry<SoundEvent> UI_MUSIC_STARTS = registerMusicSound("ui.toast.music_start");

    // actual registration of all the custom SoundEvents
    private static SoundEvent registerSound(String id) {
        Identifier identifier = Identifier.of(RubyMusicAdditions.MOD_ID, id);
        return Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    private static RegistryEntry<SoundEvent> registerMusicSound(String id) {
        Identifier identifier = Identifier.of(RubyMusicAdditions.MOD_ID, id);
        return Registry.registerReference(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    // This static method starts class initialization, which then initializes
    // the static class variables (e.g. ITEM_METAL_WHISTLE).
    public static void initialize() {
        RubyMusicAdditions.LOGGER.info("Registering " + RubyMusicAdditions.MOD_ID + " Sounds");
        // Technically this method can stay empty, but some developers like to notify
        // the console, that certain parts of the mod have been successfully initialized
    }
}
