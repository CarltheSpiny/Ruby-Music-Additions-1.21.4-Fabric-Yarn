package com.carlthespiny.ruby_music_additions.client;

import com.carlthespiny.ruby_music_additions.RubyMusicAdditions;
import net.minecraft.client.realms.gui.screen.RealmsConfirmScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class RubySoundEvent {
    private MusicIconInfo gameInfo = null;
    private MusicContext musicContext = null;
    private String songTitle;
    private String gameTitle;

    public RubySoundEvent(String gameTitle, String songTitle) {
        this.gameInfo = null;
        this.gameTitle = gameTitle;
        this.songTitle = songTitle;
        this.setMusicInfo();
    }

    public RubySoundEvent(Identifier soundLocation, MusicContext context) {
        this(context.getGameTitle(), context.getSongTitle());
        this.musicContext = context;
    }

    private void setMusicInfo() {
        if (GameIconDictionary.hasMapBeenFilled) {
            RubyMusicAdditions.LOGGER.debug("Looking for a match in the Dictionary: " + this.gameTitle);
            this.gameInfo = GameIconDictionary.gameIconMap.getOrDefault(this.getGameTitle(), MusicIconInfo.EMPTY);
        }

        if (this.gameInfo == MusicIconInfo.EMPTY)
            RubyMusicAdditions.LOGGER.debug("MusicInfo was set to Empty");
    }

    public MusicIconInfo getIconInfo() {
        if (this.musicContext.getStringForContext() != null) {
            this.gameInfo = GameIconDictionary.gameIconMap.getOrDefault(this.musicContext.getStringForContext(), MusicIconInfo.EMPTY);
            return this.gameInfo;
        } else {
            this.gameInfo = MusicIconInfo.EMPTY;
            RubyMusicAdditions.LOGGER.debug("Could not find an entry for " + this.musicContext.getStringForContext());
        }

        return this.gameInfo;
    }

    public MusicContext getMusicContext() {
        return this.musicContext;
    }

    public String getGameTitle() {
        return this.gameTitle;
    }

    public String getGameTitle(MusicIconInfo iconInfo) {
        return iconInfo.getGameID();
    }

    public String getSongTitle() {
        return this.songTitle;
    }

    public Text getGameTitleComponent() {
        return Text.translatable("ui." + this.getGameTitle().toLowerCase().replace(' ', '_') + ".game_title");
    }

    public Text getGameTitleComponent(MusicIconInfo iconInfo) {
        return Text.translatable("ui." + this.getGameTitle(iconInfo).toLowerCase().replace(' ', '_') + ".game_title");
    }

    public Text getSongTitleComponent(String input) {
        return Text.literal("");
    }

    public Text getSongTitleComponent() {
        // return new TranslatableComponent("ui." + this.getSongTitle().toLowerCase().replace(' ', '_') + ".song_title");
        return Text.literal(formatString(this.getSongTitle()));
    }

    public static String formatString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        // If there are no underscores, just capitalize the first character
        if (!input.contains("_")) {
            return Character.toUpperCase(input.charAt(0)) + input.substring(1);
        }

        // Replace underscores with spaces
        String[] words = input.split("_");

        // Capitalize the first character of each word
        StringBuilder formattedString = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                formattedString.append(Character.toUpperCase(words[i].charAt(0)))
                        .append(words[i].substring(1));
            }
            if (i < words.length - 1) {
                formattedString.append(" ");
            }
        }

        return formattedString.toString();
    }

}
