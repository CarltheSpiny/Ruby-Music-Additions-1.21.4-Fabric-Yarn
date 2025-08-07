package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import com.carlthespiny.ruby_music_additions.client.Common;
import com.carlthespiny.ruby_music_additions.registries.SoundEventsRegistry;
import com.carlthespiny.ruby_music_additions.util.BossMusicHelper;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.*;
import net.minecraft.client.gui.screen.multiplayer.AddServerScreen;
import net.minecraft.client.gui.screen.multiplayer.DirectConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.realms.gui.screen.RealmsBackupScreen;
import net.minecraft.client.realms.gui.screen.RealmsScreen;
import net.minecraft.client.sound.MusicTracker;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.entity.vehicle.MinecartEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.MusicType;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DataPool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.*;

import java.util.Optional;

@Mixin(MinecraftClient.class)
@Environment(EnvType.CLIENT)
public abstract class MinecraftClientMixin {
    @Shadow
    static MinecraftClient instance;
    @Shadow @Final
    public InGameHud inGameHud;
    @Shadow @Final
    private MusicTracker musicTracker;
    @Shadow
    public ClientPlayerEntity player;
    @Shadow
    public Screen currentScreen;

    @Shadow public abstract MusicTracker getMusicTracker();

    @Unique
    final int skyYLevel = 256;
    @Unique
    int buildLimit;

    /**
     * @author CarltheSpiny
     * @reason Changes the music so it returns the correct situational one
     */
    @Overwrite
    public MusicSound getMusicType() {
        if (this.currentScreen instanceof CreditsScreen) {
            return MusicType.CREDITS;
        } else if (this.currentScreen instanceof TitleScreen) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_TITLE, true);
        } else if (currentScreen instanceof RealmsScreen || currentScreen instanceof RealmsBackupScreen) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_REALMS, true);
        } else if (currentScreen instanceof MultiplayerScreen || currentScreen instanceof AddServerScreen || currentScreen instanceof DirectConnectScreen) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_MULTIPLAYER, true);
        } else if (currentScreen instanceof DeathScreen && instance.player != null) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_GAME_OVER, true);
        } else if (this.player != null) {
            PlayerEntity player = this.player;
            World world = this.player.getWorld();
            boolean isUnderground = this.player.getMoodPercentage() * 100f > 1 && !world.isSkyVisible(player.getBlockPos());
            MusicSound drowningMusic = new MusicSound(SoundEventsRegistry.MUSIC_ACTION_DROWNING, 0, 0, false);

            boolean isDrowningPlaying = musicTracker.isPlayingType(drowningMusic);
            boolean isOutOfWater = (player.getAir() > 0);
            if (isDrowningPlaying && isOutOfWater)
                Common.skip = true;

            if (currentScreen instanceof ConfirmScreen) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_CONTINUE, true);

            } else if (instance.inGameHud.getBossBarHud() != null) {
                // for (Map<UUID, ClientBossBar> bossBarMap : inGameHud.getBossBarHud().)
                BossMusicHelper.setBossMusicBoolean(instance.inGameHud.getBossBarHud().shouldPlayDragonMusic());

                if (BossMusicHelper.getBossName().contains("ender_dragon")) {
                    System.out.println("Contained dragon");
                    BossMusicHelper.setBossName("none");
                    if (BossMusicHelper.getShouldBossPinchMusic() && BossMusicHelper.getShouldPlayBossMusic()) {
                        return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS_PINCH, true);
                    } else if (BossMusicHelper.getShouldPlayBossMusic() && BossMusicHelper.getShouldBossVictoryMusic() && BossMusicHelper.isBossDefeated()) {
                        return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS_SILENCE, true);
                    } else if (BossMusicHelper.getShouldPlayBossMusic() && !BossMusicHelper.isBossDefeated()) {
                        return MusicType.DRAGON;
                    } else {
                        return MusicType.END;
                    }
                } else if (BossMusicHelper.getBossName().contains("entity")) {
                    BossMusicHelper.setBossName("none");
                    return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS, true);
                } else if (BossMusicHelper.getBossName().contains("event.minecraft.raid.defeat")) {
                    BossMusicHelper.setBossName("none");
                    return this.createGameMusic(SoundEventsRegistry.MUSIC_MENU_GAME_OVER, true);
                } else if (BossMusicHelper.getBossName().contains("event.minecraft.raid.victory")) {
                    BossMusicHelper.setBossName("none");
                    return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS_VICTORY, true);
                } else if (BossMusicHelper.getBossName().contains("event.minecraft.raid")) {
                    BossMusicHelper.setBossName("none");
                    return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS, true);
                } else {
                    BossMusicHelper.setBossName("none");
                    return getActionOrCreative(world, player, isUnderground);
                }
            } else {
                System.out.println("Couldn't find boss bar");
                isDrowningPlaying = false;
                return getActionOrCreative(world, player, isUnderground);
            }
        } else {
            return MusicType.MENU;
        }
    }

    @Unique
    public MusicSound getActionOrCreative(World world, PlayerEntity player, boolean isUnderground) {
        // print out the key
        RegistryKey<DimensionType> worldKey = world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD);
        // RubyMusicAdditions.LOGGER.info("The key for this dimension or world is: " + worldKey.getValue().toTranslationKey());
        if (player.getActiveStatusEffects().containsKey(StatusEffects.TRIAL_OMEN)) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_BOSS, true);
        } else if (player.hasVehicle() || player.isSleeping()) {
            if (player.getVehicle() instanceof MinecartEntity) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_MINECART, true);
            } else if (player.getVehicle() instanceof BoatEntity) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_BOAT, true);

            } else if (player.getVehicle() instanceof LivingEntity) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_RIDING, true);

            } else if (player.isSleeping()) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_SLEEP, true);

            } else {
                return MusicType.GAME;
            }
        } else if (player.isFallFlying() && !player.isOnGround()) {
            return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_ELYTRA, true);

        } else if (player.getAir() <= 0 && player.isSubmergedInWater()) {
           return this.createGameMusic(SoundEventsRegistry.MUSIC_ACTION_DROWNING, true);

        } else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD) == DimensionTypes.THE_END) {
            return MusicType.END;
        } else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD).getValue().getPath().contains("moon")) {
            return MusicType.END;
        } else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD).getValue().getPath().contains("mars")) {
            return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of("minecraft:music.nether"))));
        } else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD).getValue().getPath().contains("venus")) {
            return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of("minecraft:music.nether"))));
        }  else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD).getValue().getPath().contains("jupiter")) {
            return MusicType.END;
        } else if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD).getValue().getPath().contains("europa")) {
            return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of("ruby_music_additions:music.overworld.snow_plains.night"))));
        } else {
            return getOverworldOrNether(world, player, isUnderground);
        }
    }

    @Unique
    public MusicSound getOverworldOrNether(World world, PlayerEntity player, boolean isUnderground) {
        buildLimit = player.getWorld().getTopY();
        boolean isInSky = player.getEyeY() >= skyYLevel;
        RegistryEntry<Biome> biomeEntry = world.getBiome(player.getBlockPos());
        Biome currentBiome = biomeEntry.value();
        RegistryKey<Biome> biomeKey = biomeEntry.getKey().orElse(BiomeKeys.PLAINS);
        // RubyMusicAdditions.LOGGER.info("The name/key of this biome canditate is: " + biomeKey.getValue().toString());
        // assert biomeKey != null;
        boolean isUndergroundBiome = biomeKey.equals(BiomeKeys.LUSH_CAVES) || biomeKey.equals(BiomeKeys.DRIPSTONE_CAVES) || biomeKey.equals(BiomeKeys.DEEP_DARK);
        boolean isWaterBiome = biomeKey.equals(BiomeKeys.OCEAN) || biomeKey.equals(BiomeKeys.DEEP_OCEAN) || biomeKey.equals(BiomeKeys.WARM_OCEAN)
                || biomeKey.equals(BiomeKeys.DEEP_LUKEWARM_OCEAN) || biomeKey.equals(BiomeKeys.LUKEWARM_OCEAN) || biomeKey.equals(BiomeKeys.COLD_OCEAN)
                || biomeKey.equals(BiomeKeys.DEEP_COLD_OCEAN) || biomeKey.equals(BiomeKeys.DEEP_FROZEN_OCEAN);

        boolean isActuallyRaining = world.hasRain(player.getBlockPos());
        boolean isActuallySnowing = (currentBiome.canSetSnow(world, player.getBlockPos())) || (currentBiome.getPrecipitation(player.getBlockPos()) == Biome.Precipitation.SNOW && world.isRaining());

        if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD) != DimensionTypes.THE_NETHER && !player.isSubmergedInWater() && !checkUndergroundSituations(player, world, biomeEntry, isUnderground)) {
            if (!world.isRaining() && !isUndergroundBiome && !player.isSubmergedInWater() && !player.isTouchingWater()) {
                if (getTimeOfDay(world).equals("day")) {
                    return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of(getIdentifier(biomeEntry, true, false, false, false, isInSky)))));
                } else if (getTimeOfDay(world).equals("night")) {
                    return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of(getIdentifier(biomeEntry, false, true, false, false, isInSky)))));
                }
                return MusicType.GAME;
            } else {
                if (!(currentBiome.getPrecipitation(player.getBlockPos()) == Biome.Precipitation.NONE)) {
                    if (isActuallySnowing) {
                        return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of(getIdentifier(biomeEntry, false, false, false, true, isInSky)))));

                    } else if (isActuallyRaining) {
                        return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of(getIdentifier(biomeEntry, false, false, true, false, isInSky)))));
                    }
                }

                RegistryEntry<Biome> registryEntry = this.player.getWorld().getBiome(this.player.getBlockPos());
                MusicSound biomeMusic = registryEntry.value().getMusic().orElse(MusicType.GAME);
                if (!registryEntry.isIn(BiomeTags.PLAYS_UNDERWATER_MUSIC)) {
                    return biomeMusic;
                } else {
                    return MusicType.GAME;
                }
            }
        } else {
            if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD) != DimensionTypes.THE_NETHER) {
                if (checkUndergroundSituations(player, world, biomeEntry, isUnderground)) {
                    return executeUndergroundChecks(biomeEntry);
                }

                if (player.isSubmergedInWater() || (player.isTouchingWater() && player.getAir() > 0)) {
                    if(biomeEntry.isIn(BiomeTags.PLAYS_UNDERWATER_MUSIC) || isWaterBiome) {
                        return MusicType.UNDERWATER;

                    } else if (checkUndergroundSituations(player, world, biomeEntry, isUnderground)) {
                        return executeUndergroundChecks(biomeEntry);
                    } else {
                        return this.createGameMusic(SoundEvents.MUSIC_UNDER_WATER);
                    }
                } else {
                    return MusicType.GAME;
                }
            } else {
                if (world.getDimensionEntry().getKey().orElse(DimensionTypes.OVERWORLD) == DimensionTypes.THE_NETHER) {
                    return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of("minecraft:music.nether." + getNetherBiomeString(biomeEntry)))));
                } else {
                    return MusicType.GAME;
                }
            }
        }
    }

    @Unique
    public String getIdentifier(RegistryEntry<Biome> biomeEntry, boolean isDay, boolean isNight, boolean isRaining, boolean isSnowing, boolean isSkyHigh) {
        RegistryKey<Biome> biomeKey = biomeEntry.getKey().orElse(null);

        if (isSkyHigh)
            return "ruby_music_additions:music.overworld.sky" + addOverworldContext(isDay, isNight, isRaining, isSnowing);
        else if (biomeKey != null) {
            if (isDay || isNight || isRaining) {
                return "ruby_music_additions:music." + createStringForBiome(biomeEntry) + addOverworldContext(isDay, isNight, isRaining, isSnowing);
            } else if (isSnowing) {
                if (biomeEntry.value().getPrecipitation(player.getBlockPos()) == Biome.Precipitation.SNOW) {
                    return "ruby_music_additions:music." + createStringForBiome(biomeEntry) + addOverworldContext(false, false, false, true);
                } else {
                    return "ruby_music_additions:music.overworld.snow_plains.snow";
                }
            }else {
                return "minecraft:music.game";
            }
        } else {
            return "minecraft:music.game";
        }
    }

    @Unique
    public String createStringForBiome(RegistryEntry<Biome> biomeEntry) {
        RegistryKey<Biome> biomeKey = biomeEntry.getKey().orElse(null);
        if (biomeKey != null) {
            if (biomeKey.equals(BiomeKeys.OCEAN) || biomeKey.equals(BiomeKeys.DEEP_OCEAN) || biomeKey.equals(BiomeKeys.WARM_OCEAN)
                    || biomeKey.equals(BiomeKeys.LUKEWARM_OCEAN) || biomeKey.equals(BiomeKeys.DEEP_LUKEWARM_OCEAN)) {
                return "overworld.ocean";

            }
            if (biomeKey.equals(BiomeKeys.PLAINS) || biomeKey.equals(BiomeKeys.SUNFLOWER_PLAINS)) {
                return "overworld.plains";

            }
            if (biomeKey.equals(BiomeKeys.DESERT)) {
                return "overworld.desert";

            }
            if (biomeKey.equals(BiomeKeys.WINDSWEPT_HILLS) || biomeKey.equals(BiomeKeys.STONY_SHORE) || biomeKey.equals(BiomeKeys.WINDSWEPT_GRAVELLY_HILLS)) {
                return "overworld.windswept_hills";

            }
            if (biomeKey.equals(BiomeKeys.FOREST) || biomeKey.equals(BiomeKeys.BIRCH_FOREST) || biomeKey.equals(BiomeKeys.WINDSWEPT_FOREST)
                    || biomeKey.equals(BiomeKeys.OLD_GROWTH_BIRCH_FOREST) || biomeKey.equals(BiomeKeys.FLOWER_FOREST)) {
                return "overworld.forest";

            }
            if (biomeKey.equals(BiomeKeys.CHERRY_GROVE)) {
                return "overworld.cherry_grove";

            }
            if (biomeKey.equals(BiomeKeys.TAIGA) || biomeKey.equals(BiomeKeys.OLD_GROWTH_PINE_TAIGA) || biomeKey.equals(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA)) {
                return "overworld.forest";

            }
            if (biomeKey.equals(BiomeKeys.SWAMP)) {
                return "overworld.swamp";

            }
            if (biomeKey.equals(BiomeKeys.RIVER)) {
                return "overworld.river";

            }
            if (biomeKey.equals(BiomeKeys.FROZEN_OCEAN) || biomeKey.equals(BiomeKeys.FROZEN_RIVER) || biomeKey.equals(BiomeKeys.SNOWY_PLAINS)
                    || biomeKey.equals(BiomeKeys.SNOWY_BEACH) || biomeKey.equals(BiomeKeys.SNOWY_TAIGA) || biomeKey.equals(BiomeKeys.COLD_OCEAN)
                    || biomeKey.equals(BiomeKeys.DEEP_COLD_OCEAN) || biomeKey.equals(BiomeKeys.DEEP_FROZEN_OCEAN) || biomeKey.equals(BiomeKeys.ICE_SPIKES)) {
                return "overworld.snow_plains";

            }
            if (biomeKey.equals(BiomeKeys.MUSHROOM_FIELDS)) {
                return "overworld.mushroom_fields";

            }
            if (biomeKey.equals(BiomeKeys.BEACH)) {
                return "overworld.beach";

            }
            if (biomeKey.equals(BiomeKeys.JUNGLE) || biomeKey.equals(BiomeKeys.SPARSE_JUNGLE) || biomeKey.equals(BiomeKeys.BAMBOO_JUNGLE)) {
                return "overworld.jungle";

            }
            if (biomeKey.equals(BiomeKeys.DARK_FOREST)) {
                return "overworld.roofed_forest";

            }
            if (biomeKey.equals(BiomeKeys.SAVANNA) || biomeKey.equals(BiomeKeys.SAVANNA_PLATEAU) || biomeKey.equals(BiomeKeys.WINDSWEPT_SAVANNA)) {
                return "overworld.savanna";

            }
            if (biomeKey.equals(BiomeKeys.BADLANDS) || biomeKey.equals(BiomeKeys.WOODED_BADLANDS) || biomeKey.equals(BiomeKeys.ERODED_BADLANDS)) {
                return "overworld.badlands";

            }
            if (biomeKey.equals(BiomeKeys.THE_VOID)) {
                return "overworld.void";

            }
            if (biomeKey.equals(BiomeKeys.GROVE)) {
                return "overworld.grove";

            }
            if (biomeKey.equals(BiomeKeys.SNOWY_SLOPES)) {
                return "overworld.snowy_slopes";

            }
            if (biomeKey.equals(BiomeKeys.JAGGED_PEAKS)) {
                return "overworld.jagged_peaks";

            }
            if (biomeKey.equals(BiomeKeys.FROZEN_PEAKS)) {
                return "overworld.frozen_peaks";

            }
            if (biomeKey.equals(BiomeKeys.STONY_PEAKS)) {
                return "overworld.stony_peaks";

            }
            if (biomeKey.equals(BiomeKeys.MEADOW)) {
                return "overworld.meadow";

            }
            if (biomeKey.equals(BiomeKeys.LUSH_CAVES)) {
                return "overworld.lush_caves";

            }
            if (biomeKey.equals(BiomeKeys.DRIPSTONE_CAVES)) {
                return "overworld.dripstone_caves";

            }
            if (biomeKey.equals(BiomeKeys.DEEP_DARK)) {
                return "overworld.deep_dark";

            }
            if (biomeKey.equals(BiomeKeys.MANGROVE_SWAMP)) {
                return "overworld.mangrove_swamp";

            }
            return "game";
        } else
            return "game";
    }

    @Unique
    public String addOverworldContext(boolean isDay, boolean isNight, boolean isRaining, boolean isSnowing) {
        if (isDay)
            return ".day";
        if (isNight)
            return ".night";
        if (isRaining)
            return ".rain";
        if (isSnowing)
            return ".snow";
        else
            return "";
    }

    @Unique
    public String getNetherBiomeString(RegistryEntry<Biome> biomeEntry) {
        RegistryKey<Biome> biomeKey = biomeEntry.getKey().orElse(null);
        if (biomeKey != null) {
            if (biomeKey.equals(BiomeKeys.NETHER_WASTES)) {
                return "nether_wastes";
            }
            if (biomeKey.equals(BiomeKeys.SOUL_SAND_VALLEY)) {
                return "soul_sand_valley";

            }
            if (biomeKey.equals(BiomeKeys.CRIMSON_FOREST)) {
                return "crimson_forest";

            }
            if (biomeKey.equals(BiomeKeys.WARPED_FOREST)) {
                return "warped_forest";

            }
            if (biomeKey.equals(BiomeKeys.BASALT_DELTAS)) {
                return "basalt_deltas";
            }

            return "";
        } else
            return "";
    }

    @Unique
    public String getTimeOfDay(World level) {
        double dayTime = (double)level.getTimeOfDay() / 24000.0;
        if (dayTime > 1) {
            dayTime = dayTime - (long)dayTime;
        }
        if (dayTime > 0d && dayTime < 0.54166666666d) {
            return "day";
        } else if (dayTime > 0.54166666666d && dayTime < 1d) {
            return "night";
        } else {
            return "day";
        }
    }

    @Unique
    public boolean checkUndergroundSituations(PlayerEntity player, World world, RegistryEntry<Biome> biome, boolean isMoodIncreasing) {
        // System.out.println("checking underground");
        boolean isTrulyUnderground = false;
        RegistryKey<Biome> biomeKey = biome.getKey().orElse(null);

        if (isMoodIncreasing) {
            isTrulyUnderground = true;
        }

        if (biomeKey != null) {
            if (biomeKey.equals(BiomeKeys.LUSH_CAVES) || biomeKey.equals(BiomeKeys.DEEP_DARK) || biomeKey.equals(BiomeKeys.DRIPSTONE_CAVES)) {
                isTrulyUnderground = true;
            }
        }

        for (int i =1; i < 4; i++) {
            BlockPos playerPos = new BlockPos((int)player.getX(), (int) player.getY() + i, (int)player.getBlockZ());
            if (world.getLightLevel(LightType.SKY, playerPos) < 1) {
                isTrulyUnderground = true;
            }
        }

        if (world.getLightLevel(LightType.SKY, player.getBlockPos()) > 0)
            isTrulyUnderground = false;

        if (player.getEyeY() < world.getSeaLevel()) {
            isTrulyUnderground = !player.isSubmergedInWater() || !player.isTouchingWater();
        }
        return isTrulyUnderground;
    }

    @Unique
    public MusicSound executeUndergroundChecks(RegistryEntry<Biome> biomeEntry) {
        Biome biome = biomeEntry.value();
        RegistryKey<Biome> biomeKey = biomeEntry.getKey().orElse(null);
        if (biomeKey != null) {
            if (biomeKey.equals(BiomeKeys.LUSH_CAVES)) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_OVERWORLD_LUSH_CAVES);
            } else if (biomeKey.equals(BiomeKeys.DRIPSTONE_CAVES)) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_OVERWORLD_DRIPSTONE_CAVES);
            } else if (biomeKey.equals(BiomeKeys.DEEP_DARK)) {
                return this.createGameMusic(SoundEventsRegistry.MUSIC_OVERWORLD_DEEP_DARK);
            } else {
                // biome checks
                String biomeString = "ruby_music_additions:music." + createStringForBiome(biomeEntry) + ".underground";
                return this.createGameMusic(RegistryEntry.of(SoundEvent.of(Identifier.of(biomeString))));
            }
        }
        return MusicType.GAME;
    }

    @Unique
    public MusicSound createGameMusic(RegistryEntry<SoundEvent> soundEntry) {
        return this.createGameMusic(soundEntry, false);
    }

    @Unique
    public MusicSound createGameMusic(RegistryEntry<SoundEvent> soundEntry, boolean shouldReplace) {
        return new MusicSound(soundEntry, 12000, 24000, shouldReplace);
    }
}
