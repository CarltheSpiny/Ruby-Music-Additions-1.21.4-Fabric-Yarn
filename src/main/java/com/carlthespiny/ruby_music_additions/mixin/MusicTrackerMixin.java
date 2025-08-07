package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import com.carlthespiny.ruby_music_additions.client.Common;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.MusicTracker;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.SoundEvent;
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
    private int timeUntilNextSong = 100;

    /**
     * @author CarltheSpiny
     * @reason removes delay between music
     */
    @Overwrite
    public void tick() {
        MusicSound musicInstance = this.client.getMusicType();
        // Skip music when key is pressed
        if (Common.skip) {
            RubyMusicAdditions.LOGGER.debug("skipping");
            this.client.getSoundManager().stop(this.current);
            this.current = null;
            this.timeUntilNextSong = 0;
            Common.skip = false;
        }

        if (musicInstance == null) {
            RubyMusicAdditions.LOGGER.debug("removing wait");
            this.timeUntilNextSong = Math.max(this.timeUntilNextSong, 100);
        } else {
            if (this.current != null) {
                if (!((SoundEvent)musicInstance.getSound().value()).getId().equals(this.current.getId()) && musicInstance.shouldReplaceCurrentMusic()) {
                    RubyMusicAdditions.LOGGER.debug("music requested to replace current");
                    this.client.getSoundManager().stop(this.current);
                    this.timeUntilNextSong = MathHelper.nextInt(this.random, 0, musicInstance.getMinDelay() / 2);
                }

                if (!this.client.getSoundManager().isPlaying(this.current)) {
                    RubyMusicAdditions.LOGGER.debug("manager is not playing current, reducing wait time");
                    this.current = null;
                    this.timeUntilNextSong = Math.min(this.timeUntilNextSong, MathHelper.nextInt(this.random, musicInstance.getMinDelay(), musicInstance.getMaxDelay()));
                }
            }

            this.timeUntilNextSong = Math.min(this.timeUntilNextSong, 0);

            if (this.current == null) {
                RubyMusicAdditions.LOGGER.debug("playing ticked music");
                this.play(musicInstance);
            }

        }
    }

    @Shadow
    public void play(MusicSound music) {}

}
