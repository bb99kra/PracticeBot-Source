/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.util.Index;

public enum Sound$Source {
    MASTER("master"),
    MUSIC("music"),
    RECORD("record"),
    WEATHER("weather"),
    BLOCK("block"),
    HOSTILE("hostile"),
    NEUTRAL("neutral"),
    PLAYER("player"),
    AMBIENT("ambient"),
    VOICE("voice"),
    UI("ui");

    public static final Index<String, Sound$Source> NAMES;
    private final String name;

    private Sound$Source(String string2) {
        this.name = string2;
    }

    static {
        NAMES = Index.create(Sound$Source.class, sound$Source -> sound$Source.name);
    }
}

