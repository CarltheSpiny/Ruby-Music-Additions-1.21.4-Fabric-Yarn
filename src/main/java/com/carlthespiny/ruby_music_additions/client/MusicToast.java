package com.carlthespiny.ruby_music_additions.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class MusicToast implements Toast {
    private static final Identifier DAY_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/day_banner");
    private static final Identifier NIGHT_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/night_banner");
    private static final Identifier RAIN_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/rain_banner");
    private static final Identifier SNOW_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/snow_banner");
    private static final Identifier UNDERGROUND_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/underground_banner");
    private static final Identifier NETHER_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/nether_banner");
    private static final Identifier END_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/end_banner");
    private static final Identifier UNDERWATER_BACKGROUND = Identifier.of("ruby_music_additions", "toasts/underwater_banner");
    private static final Identifier TEXTURE = Identifier.ofVanilla("toast/advancement");

    private boolean soundPlayed;
    private final AdvancementFrame frame = AdvancementFrame.TASK;
    private final RubySoundEvent rubySoundEvent;
    private boolean showToast = false;

    public static final int DEFAULT_DURATION_MS = 5000;
    private Toast.Visibility visibility = Visibility.HIDE;
    public static final Object MUSIC_TOKEN = new MusicToastToken("music");
    public Object currentToken;

    public MusicToast(RubySoundEvent soundEvent) {
        this.rubySoundEvent = soundEvent;
        this.currentToken = MUSIC_TOKEN;
    }

    public Toast.Visibility getVisibility() {
        return this.visibility;
    }

    @Override
    public Object getType() {
        return this.currentToken;
    }

    @Override
    public void update(ToastManager manager, long time) {
        AdvancementDisplay advancementDisplay = this.getDisplay(this.rubySoundEvent.getIconInfo());
        if (advancementDisplay == null) {
            this.visibility = Visibility.HIDE;
        } else {
            if (!this.soundPlayed && time > 0L) {
                this.soundPlayed = true;
//                if (advancementDisplay.getFrame() == AdvancementFrame.CHALLENGE) {
//                    manager.getClient().getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, 1.0F, 1.0F));
//                }
            }

            this.visibility = (double)time >= (double)5000.0F * manager.getNotificationDisplayTimeMultiplier() ? Visibility.HIDE : Visibility.SHOW;
        }
    }

    @Override
    public void draw(DrawContext context, TextRenderer textRenderer, long startTime) {
        AdvancementDisplay advancementDisplay = this.getDisplay(this.rubySoundEvent.getIconInfo());
        drawToastBanner(this.rubySoundEvent.getMusicContext(), context);
        this.rubySoundEvent.getIconInfo().renderIcon(context);
        context.drawText(textRenderer, this.rubySoundEvent.getGameTitleComponent(this.rubySoundEvent.getIconInfo()), 32, 7, -256, false);
        context.drawText(textRenderer, this.rubySoundEvent.getSongTitleComponent(), 32, 18, -256, false);
        if (!this.soundPlayed && startTime > 0L) {
            this.soundPlayed = true;
        }

        if (Common.skip)
            this.visibility = Visibility.HIDE;
        else
            this.visibility = startTime >= 2500L ? Visibility.HIDE : Visibility.SHOW;
    }

    public void drawToastBanner(MusicContext musicContext, DrawContext drawContext) {
        if (musicContext != null) {
            if (musicContext.isFinalized()) {
                if (musicContext.isInEnd()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, END_BACKGROUND, 0, 0, 160, 32);
                } else if (musicContext.isInNether()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, NETHER_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isUnderwater()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, UNDERWATER_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isUnderground()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, UNDERGROUND_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isSnowy()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, SNOW_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isRainy()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, RAIN_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isDayTime()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, DAY_BACKGROUND, 0, 0, 160, 32);

                } else if (musicContext.isNightTime()) {
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, NIGHT_BACKGROUND, 0, 0, 160, 32);

                } else {
                    // render day here
                    drawContext.drawGuiTexture(RenderLayer::getGuiTextured, DAY_BACKGROUND, 0, 0, 160, 32);
                }
            } else {
                // render day here
                drawContext.drawGuiTexture(RenderLayer::getGuiTextured, DAY_BACKGROUND, 0, 0, 160, 32);
            }
        } else {
            // render minecraft here
            drawContext.drawGuiTexture(RenderLayer::getGuiTextured, TEXTURE, 6, 6, 20, 20);
        }
    }

    public AdvancementDisplay getDisplay(MusicIconInfo info) {
        return new AdvancementDisplay(null, this.rubySoundEvent.getSongTitleComponent(), this.rubySoundEvent.getGameTitleComponent(), null, this.frame, false, showToast, false);
    }

    public static class MusicToastToken {
        String id;
        public MusicToastToken(String id) {
            this.id = id;
        }

        public String getId() {
            return id;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof MusicToastToken token) {
                return token.getId().equals(this.getId());
            } else
                return false;
        }
    }
}
