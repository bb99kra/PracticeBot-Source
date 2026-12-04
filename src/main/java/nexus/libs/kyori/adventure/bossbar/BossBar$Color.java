/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.bossbar;

import nexus.libs.kyori.adventure.util.Index;

public enum BossBar$Color {
    PINK("pink"),
    BLUE("blue"),
    RED("red"),
    GREEN("green"),
    YELLOW("yellow"),
    PURPLE("purple"),
    WHITE("white");

    public static final Index<String, BossBar$Color> NAMES;
    private final String name;

    private BossBar$Color(String string2) {
        this.name = string2;
    }

    static {
        NAMES = Index.create(BossBar$Color.class, bossBar$Color -> bossBar$Color.name);
    }
}

