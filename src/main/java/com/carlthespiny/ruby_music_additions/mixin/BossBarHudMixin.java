package com.carlthespiny.ruby_music_additions.mixin;

import com.carlthespiny.ruby_music_additions.util.BossMusicHelper;
import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.text.Text;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Mixin(BossBarHud.class)
@Environment(EnvType.CLIENT)
public class BossBarHudMixin {
    @Final
    @Shadow
    Map<UUID, ClientBossBar> bossBars = Maps.newLinkedHashMap();

    @Shadow @Final
    private MinecraftClient client;

    /**
     * @author CarltheSpiny
     * @reason Adds the boss bar hook needed for music to work
     */
    @Overwrite
    public void render(DrawContext context) {
        if (!this.bossBars.isEmpty()) {
            Profiler profiler = Profilers.get();
            profiler.push("bossHealth");
            int i = context.getScaledWindowWidth();
            int j = 12;

            for(ClientBossBar clientBossBar : this.bossBars.values()) {
                int k = i / 2 - 91;

                float barProgress = clientBossBar.getPercent();
                BossMusicHelper.activeBossName = clientBossBar.getName().toString();

                if (barProgress >= 0.25f) {
                    BossMusicHelper.setBossPinchMusicBoolean(false);
                    BossMusicHelper.setBossVictoryMusicBoolean(false);
                    BossMusicHelper.setBossDefeated(false);
                }

                if (barProgress > 0 && barProgress < 0.25) {
                    BossMusicHelper.setBossPinchMusicBoolean(true);
                    BossMusicHelper.setBossVictoryMusicBoolean(false);
                }

                if (barProgress <= 0) {
                    BossMusicHelper.setBossPinchMusicBoolean(false);
                    BossMusicHelper.setBossVictoryMusicBoolean(true);
                    BossMusicHelper.setBossDefeated(true);
                }

                this.renderBossBar(context, k, j, clientBossBar);
                Text text = clientBossBar.getName();
                int m = this.client.textRenderer.getWidth(text);
                int n = i / 2 - m / 2;
                int o = j - 9;
                context.drawTextWithShadow(this.client.textRenderer, text, n, o, 16777215);
                Objects.requireNonNull(this.client.textRenderer);
                j += 10 + 9;
                if (j >= context.getScaledWindowHeight() / 3) {
                    break;
                }
            }

            profiler.pop();
        }
    }

    @Shadow
    private void renderBossBar(DrawContext context, int x, int y, BossBar bossBar) {}
}
