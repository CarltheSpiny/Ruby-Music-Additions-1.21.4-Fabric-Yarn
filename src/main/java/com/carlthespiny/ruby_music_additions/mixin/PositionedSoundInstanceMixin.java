package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.client.MusicToast;
import com.carlthespiny.ruby_music_additions.registries.SoundEventsRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.world.Difficulty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PositionedSoundInstance.class)
@Environment(EnvType.CLIENT)
public class PositionedSoundInstanceMixin {

    /***
     * @author carlthespiny
     * @reason To allow pitching music without removing it from the sound manager
     *
     */
    @Overwrite
    public static PositionedSoundInstance music(SoundEvent sound) {
        if (MinecraftClient.getInstance().player != null) {
            if (MinecraftClient.getInstance().player.clientWorld.getLevelProperties().isHardcore() || MinecraftClient.getInstance().player.clientWorld.getLevelProperties().getDifficulty() == Difficulty.HARD) {
                if (shouldPitchSound(sound)) {
                    return new PositionedSoundInstance(sound.getId(), SoundCategory.MUSIC, 1.0F, 0.5F, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
                } else
                    return new PositionedSoundInstance(sound.getId(), SoundCategory.MUSIC, 1.0F, 1.0F, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
            }
        }
        return new PositionedSoundInstance(sound.getId(), SoundCategory.MUSIC, 1.0F, 1.0F, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
    }

    /**
     * @author CarltheSpiny
     * @reason Removes the in/out sound that plays when music related toasts are on screen
     */
    @Overwrite
    public static PositionedSoundInstance master(SoundEvent sound, float pitch, float volume) {
        MusicToast musicToast = MinecraftClient.getInstance().getToastManager().getToast(MusicToast.class, MusicToast.MUSIC_TOKEN);
        if (musicToast != null) {
            if (sound.getId().getPath().contains("ui.toast.in")) {
                return new PositionedSoundInstance(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP.getId(), SoundCategory.MASTER, volume, pitch, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
            } else if (sound.getId().getPath().contains("ui.toast.in")) {
                return new PositionedSoundInstance(SoundEvents.UI_TOAST_OUT.getId(), SoundCategory.MASTER, volume, pitch, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
            }

        }
        return new PositionedSoundInstance(sound.getId(), SoundCategory.MASTER, volume, pitch, SoundInstance.createRandom(), false, 0, SoundInstance.AttenuationType.NONE, (double)0.0F, (double)0.0F, (double)0.0F, true);
    }

    @Unique
    private static boolean shouldPitchSound(SoundEvent sound) {
        Identifier soundLocation = sound.getId();
        if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.menu.title"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.menu.realms"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.menu.multiplayer"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.menu.game_over"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.elytra"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.riding"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.minecart"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.continue"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.drowning"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.action.sleep"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.boss.pinch"))) {
            return false;
        } else if (soundLocation.equals(Identifier.of("ruby_music_additions", "music.boss.victory"))) {
            return false;
        } else if (soundLocation.equals(SoundEvents.MUSIC_DRAGON.value().getId())) {
            return false;
        } else {
            return true;
        }
    }

}
