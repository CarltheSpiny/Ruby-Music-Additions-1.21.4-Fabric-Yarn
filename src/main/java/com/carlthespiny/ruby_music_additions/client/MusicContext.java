package com.carlthespiny.ruby_music_additions.client;

public class MusicContext {
    private boolean isDayTime;
    private boolean isNightTime;
    private boolean isRainy;
    private boolean isSnowy;
    private boolean isUnderground;
    private boolean isUnderwater;
    private boolean isInNether;
    private boolean isInEnd;
    private boolean isFinalized;
    private String songTitle;
    private String gameTitle;
    private String stringForContext;

    public MusicContext() {
        init();
    }

    private void init() {
        this.setDayTime(false);
        this.setNightTime(false);
        this.setRainy(false);
        this.setSnowy(false);
        this.setUnderground(false);
        this.setUnderwater(false);
        this.setInNether(false);
        this.setInEnd(false);
        this.gameTitle = "Game Title";
        this.songTitle = "Song Title";
        this.isFinalized = false;
        this.stringForContext = null;
    }

    public boolean isFinalized() {
        return isFinalized;
    }

    public void finalizeContext() {
        this.isFinalized = true;
    }

    public boolean isDayTime() {
        return isDayTime;
    }

    public void setDayTime(boolean isDayTime) {
        this.isDayTime = isDayTime;
        //this.isNightTime = !isDayTime;
    }

    public boolean isNightTime() {
        return isNightTime;
    }

    public void setNightTime(boolean isNightTime) {
        this.isNightTime = isNightTime;
        //this.isNightTime = !isNightTime;
    }

    public boolean isRainy() {
        return isRainy;
    }

    public void setRainy(boolean isRainy) {
        this.isRainy = isRainy;
        //this.isSnowy = !isRainy;
    }

    public boolean isSnowy() {
        return isSnowy;
    }

    public void setSnowy(boolean isSnowy) {
        this.isSnowy = isSnowy;
        //this.isRainy = !isSnowy;
    }

    public boolean isUnderground() {
        return isUnderground;
    }

    public void setUnderground(boolean isUnderground) {
        this.isUnderground = isUnderground;
        //this.isSnowy = !isUnderground;
        //this.isRainy = !isUnderground;
    }

    public boolean isUnderwater() {
        return isUnderwater;
    }

    public void setUnderwater(boolean isUnderwater) {
        this.isUnderwater = isUnderwater;
        //this.isUnderground = !isUnderwater;
    }

    public boolean isInNether() {
        return isInNether;
    }

    public void setInNether(boolean isInNether) {
        this.isInNether = isInNether;
        //	this.isInEnd = !isInNether;
    }

    public boolean isInEnd() {
        return isInEnd;
    }

    public void setInEnd(boolean isInEnd) {
        this.isInEnd = isInEnd;
        //this.isInNether = !isInEnd;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    public String getSongTitle() {
        return songTitle;
    }

    public void setSongTitle(String songTitle) {
        this.songTitle = songTitle;
    }

    public String getStringForContext() {
        return stringForContext;
    }

    public void setStringForContext(String stringForContext) {
        this.stringForContext = stringForContext;
    }
}
