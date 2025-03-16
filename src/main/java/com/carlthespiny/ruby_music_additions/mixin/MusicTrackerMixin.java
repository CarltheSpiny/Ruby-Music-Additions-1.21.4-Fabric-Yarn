package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.client.Common;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.MusicInstance;
import net.minecraft.client.sound.MusicTracker;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.MusicSound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(MusicTracker.class)
@Environment(EnvType.CLIENT)
public class MusicTrackerMixin {
    @Shadow @Final
    private Random random = Random.create();
    @Shadow @Final
    private MinecraftClient client;
    @Nullable @Shadow
    private SoundInstance current;
    @Shadow
    private float volume = 1.0F;
    @Shadow
    private int timeUntilNextSong = 100;

    /**
     * @author CarltheSpiny
     * @reason removes delay between music
     */
    @Overwrite
    public void tick() {
        MusicInstance musicInstance = this.client.getMusicInstance();
        float f = musicInstance.volume();
        // Skip music when key is pressed
        if (Common.skip) {
            this.client.getSoundManager().stop(this.current);
            this.current = null;
            this.timeUntilNextSong = 0;
            Common.skip = false;
        }

        if (this.current != null && this.volume != f) {
            boolean bl = this.canFadeTowardsVolume(f);
            if (!bl) {
                return;
            }
        }

        MusicSound musicSound = musicInstance.music();
        if (musicSound == null) {
            this.timeUntilNextSong = Math.max(this.timeUntilNextSong, 100);
        } else {
            if (this.current != null) {
                if (musicInstance.shouldReplace(this.current)) {
                    this.client.getSoundManager().stop(this.current);
                    this.timeUntilNextSong = MathHelper.nextInt(this.random, 0, musicSound.getMinDelay() / 2);
                }

                if (!this.client.getSoundManager().isPlaying(this.current)) {
                    this.current = null;
                    this.timeUntilNextSong = Math.min(this.timeUntilNextSong, MathHelper.nextInt(this.random, musicSound.getMinDelay(), musicSound.getMaxDelay()));
                }
            }

            this.timeUntilNextSong = Math.min(this.timeUntilNextSong, 0);

            if (this.current == null) {
                this.play(musicInstance);
            }

        }
    }

    @Shadow
    public void play(MusicInstance music) {}

    @Shadow
    private boolean canFadeTowardsVolume(float volume) {
        return false;
    }
}
