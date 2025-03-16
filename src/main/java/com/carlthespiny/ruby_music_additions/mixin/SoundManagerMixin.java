package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import com.carlthespiny.ruby_music_additions.client.MusicContext;
import com.carlthespiny.ruby_music_additions.client.MusicToast;
import com.carlthespiny.ruby_music_additions.client.RubySoundEvent;
import com.google.common.collect.Multimap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundSystem.class)
@Environment(EnvType.CLIENT)
public abstract class SoundManagerMixin {

    @Shadow private boolean started;

    @Shadow public abstract void addPreloadedSound(Sound sound);

    @Shadow @Final private Multimap<SoundCategory, SoundInstance> sounds;

    @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)V", at = @At("TAIL"))
    private void play(SoundInstance sound, CallbackInfo info) {
        if (this.started) {
            Sound soundAlt = sound.getSound();
            MinecraftClient instance = MinecraftClient.getInstance();

//            if (soundAlt != SoundManager.INTENTIONALLY_EMPTY_SOUND && sound.getCategory() == SoundCategory.PLAYERS) {
//                try {
//                    double distance = distanceSqr(sound, instance.player);
//                    if (distance <= 144D) {
//                        float f = sound.getVolume();
//                        SoundCategory soundCategory = sound.getCategory();
//                        float h = this.getAdjustedVolume(f, soundCategory);
//                        SoundInstance.AttenuationType attenuationType = sound.getAttenuationType();
//                        sound = new PositionedSoundInstance(sound.getId(), soundCategory, h, 1f, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, sound.getX(), sound.getY(), sound.getZ(), sound.isRelative());
//
//                    }
//                } catch (Exception e) {
//                    System.err.println(e.getMessage());
//                    // Won't process the sound, plays normally with pitch
//                }
//            }

            if (soundAlt != SoundManager.INTENTIONALLY_EMPTY_SOUND) {
                if (soundAlt != null && soundAlt.isStreamed()) {
                    // handle toast
                    MusicContext musicContext = new MusicContext();
                    String fullMusicPath = soundAlt.getLocation().getPath();
                    int indexOfOgg = fullMusicPath.lastIndexOf(".ogg");
                    int indexOfLastSlash = fullMusicPath.lastIndexOf("/");
                    String actualTrackName = fullMusicPath.substring(indexOfLastSlash + 1, indexOfOgg); // Not the Dictionary Info
                    String musicPath = fullMusicPath.substring(0, indexOfLastSlash);
                    if (actualTrackName.equals("ambience"))
                        return;
                    if (musicPath.contains("ambient"))
                        return;

                    if (!actualTrackName.contains("underwater_ambience") || !fullMusicPath.contains("menu") || !musicPath.contains("action")
                            || !musicPath.contains("credits") || !musicPath.contains("ambience")) {
                        if (musicPath.contains("nether"))
                            musicContext.setInNether(true);
                        else if (musicPath.contains("/end") || musicPath.contains("/dragon"))
                            musicContext.setInEnd(true);
                        else if (musicPath.contains("/water") || musicPath.contains("/underwater") || musicPath.contains("river")
                                || musicPath.contains("/ocean"))
                            musicContext.setUnderwater(true);
                        else if (musicPath.contains("/underground"))
                            musicContext.setUnderground(true);
                        else if (musicPath.contains("/snow"))
                            musicContext.setSnowy(true);
                        else if (musicPath.contains("/rain"))
                            musicContext.setRainy(true);
                        else if (musicPath.contains("/day"))
                            musicContext.setDayTime(true);
                        else if (musicPath.contains("/night"))
                            musicContext.setNightTime(true);
                        addAdditionalContext(musicPath, musicContext);
                        musicContext.setGameTitle("Unknown Game");
                        musicContext.setSongTitle(actualTrackName);
                        musicContext.finalizeContext();
                        instance.getToastManager().add(new MusicToast(new RubySoundEvent(soundAlt.getLocation(), musicContext)));
                    }
                } else {
                    RubyMusicAdditions.LOGGER.debug("Sound was null");
                }

            }
        }
    }

    @Shadow
    private float getAdjustedVolume(float volume, SoundCategory category) {
        return 1;
    }

    @Unique
    private static double distanceSqr(SoundInstance soundInstance, LivingEntity livingEntity) {
        double d0 = livingEntity.getX() - soundInstance.getX();
        double d1 = livingEntity.getY() - soundInstance.getY();
        double d2 = livingEntity.getZ() - soundInstance.getZ();
        return d0 * d0 + d1 * d1 + d2 * d2;
    }

    @Unique
    private static void addAdditionalContext(String fullPath, MusicContext context) {
        int indexOfMusicIdentifier = fullPath.indexOf("music/");
        int lastIndexOfSlash = fullPath.lastIndexOf("/");
        String identifierString;
        if (indexOfMusicIdentifier != -1) identifierString = fullPath.substring(indexOfMusicIdentifier);
        else identifierString = "minecraft";
        String gameContextForIcon = fullPath.substring(lastIndexOfSlash + 1);
        RubyMusicAdditions.LOGGER.debug("Full Game Info Path: " + identifierString);

        if (identifierString.contains("overworld")) {
            // add biome information
        }

        if (identifierString.contains("structures")) {
            // add structure information
        }

        context.setStringForContext(gameContextForIcon);
        RubyMusicAdditions.LOGGER.debug("Game Context For Song: " + gameContextForIcon);

    }

}
