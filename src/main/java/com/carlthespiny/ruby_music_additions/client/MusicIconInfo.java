package com.carlthespiny.ruby_music_additions.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;

public enum MusicIconInfo {
    MINECRAFT(0, 0, "Minecraft", Identifier.of("ruby_music_additions", "toasts/minecraft")),
    SONIC(1, 0, "Sonic the Hedgehog", Identifier.of("ruby_music_additions", "toasts/sonic")),
    MARIO(2, 0, "Super Mario", Identifier.of("ruby_music_additions", "toasts/super_mario")),
    KIRBY(3, 0, "Kirby", Identifier.of("ruby_music_additions", "toasts/kirby")),

    FIRE_EMBLEM(0, 1, "Fire Emblem", Identifier.of("ruby_music_additions", "toasts/fire_emblem")),
    UNDERTALE(1, 1, "Undertale", Identifier.of("ruby_music_additions", "toasts/undertale")),
    ANIMAL_CROSSING(2, 1, "Animal Crossing", Identifier.of("ruby_music_additions", "toasts/animal_crossing")),
    LEGEND_OF_ZELDA(3, 1, "Legend of Zelda", Identifier.of("ruby_music_additions", "toasts/legend_of_zelda")),

    PLANTS_VS_ZOMBIES(0, 2, "Plants vs Zombies", Identifier.of("ruby_music_additions", "toasts/pvz")),
    MOTHER(1, 2, "Mother", Identifier.of("ruby_music_additions", "toasts/mother")),
    LUIGIS_MANSION(2, 2, "Luigi's Mansion", Identifier.of("ruby_music_additions", "toasts/luigis_mansion")),
    OLYMPIC_GAMES(3, 2, "Olympic Games", Identifier.of("ruby_music_additions", "toasts/olympic_games")),

    EPIC_MICKEY(0, 3, "Epic Mickey", Identifier.of("ruby_music_additions", "toasts/epic_mickey")),
    BANJO_KAZOOIE(1, 3, "Banjo & Kazooie", Identifier.of("ruby_music_additions", "toasts/banjo_kazzoie")),
    MINECRAFT_DUNGEONS(2, 3, "Minecraft Dungeons", Identifier.of("ruby_music_additions", "toasts/dungeons")),
    DUCKTALES(3, 3, "Ducktales", Identifier.of("ruby_music_additions", "toasts/ducktales")),

    OMORI(0, 4, "OMORI", Identifier.of("ruby_music_additions", "toasts/omori")),
    ANGRY_BIRDS(1, 4, "Angry Birds", Identifier.of("ruby_music_additions", "toasts/angry_birds")),
    BOMBERMAN(2, 4, "Bomberman", Identifier.of("ruby_music_additions", "toasts/bomberman")),
    OCTOPATH(3, 4, "OCTOPATH", Identifier.of("ruby_music_additions", "toasts/octopath")),

    MARIOKART(0, 5, "Mario Kart", Identifier.of("ruby_music_additions", "toasts/mariokart")),
    THOMAS(1, 5, "Thomas and Friends", Identifier.of("ruby_music_additions", "toasts/thomas")),
    MODERN_SONIC(2, 5, "Sonic the Hedgehog", Identifier.of("ruby_music_additions", "toasts/modern_sonic")),

    EMPTY(3, 11, "Unknown", Identifier.of("ruby_music_additions", "toasts/minecraft"));

    private final int x; // Column
    private final int y; // Row
    private final String gameID;
    private final Identifier textureLocation;

    private MusicIconInfo(int xPos, int yPos, String gameID, Identifier resourceLocation) {
        this.x = xPos;
        this.y = yPos;
        this.gameID = gameID;
        this.textureLocation = resourceLocation;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getGameID() {
        return gameID;
    }

    public Identifier getTextureLocation() {
        return textureLocation;
    }

    public void renderIcon(DrawContext context) {
        RenderSystem.enableBlend();
        context.drawGuiTexture(RenderLayer::getGuiTextured, this.textureLocation, 6, 6, 20, 20);
        RenderSystem.enableBlend();
    }
}
