/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Set;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBarPacket<V>
extends Facet$BossBar<V> {
    public static final int ACTION_ADD = 0;
    public static final int ACTION_REMOVE = 1;
    public static final int ACTION_HEALTH = 2;
    public static final int ACTION_TITLE = 3;
    public static final int ACTION_STYLE = 4;
    public static final int ACTION_FLAG = 5;

    default public int createColor(BossBar$Color bossBar$Color) {
        if (bossBar$Color == BossBar$Color.PURPLE) {
            return 5;
        }
        if (bossBar$Color == BossBar$Color.PINK) {
            return 0;
        }
        if (bossBar$Color == BossBar$Color.BLUE) {
            return 1;
        }
        if (bossBar$Color == BossBar$Color.RED) {
            return 2;
        }
        if (bossBar$Color == BossBar$Color.GREEN) {
            return 3;
        }
        if (bossBar$Color == BossBar$Color.YELLOW) {
            return 4;
        }
        if (bossBar$Color == BossBar$Color.WHITE) {
            return 6;
        }
        Knob.logUnsupported(this, (Object)bossBar$Color);
        return 5;
    }

    default public int createOverlay(BossBar$Overlay bossBar$Overlay) {
        if (bossBar$Overlay == BossBar$Overlay.PROGRESS) {
            return 0;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_6) {
            return 1;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_10) {
            return 2;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_12) {
            return 3;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_20) {
            return 4;
        }
        Knob.logUnsupported(this, (Object)bossBar$Overlay);
        return 0;
    }

    default public byte createFlag(byte by2, @NotNull Set<BossBar$Flag> set, @NotNull Set<BossBar$Flag> set2) {
        byte by3 = by2;
        for (BossBar$Flag bossBar$Flag : set) {
            if (bossBar$Flag == BossBar$Flag.DARKEN_SCREEN) {
                by3 = (byte)(by3 | 1);
                continue;
            }
            if (bossBar$Flag == BossBar$Flag.PLAY_BOSS_MUSIC) {
                by3 = (byte)(by3 | 2);
                continue;
            }
            if (bossBar$Flag == BossBar$Flag.CREATE_WORLD_FOG) {
                by3 = (byte)(by3 | 4);
                continue;
            }
            Knob.logUnsupported(this, (Object)bossBar$Flag);
        }
        for (BossBar$Flag bossBar$Flag : set2) {
            if (bossBar$Flag == BossBar$Flag.DARKEN_SCREEN) {
                by3 = (byte)(by3 & 0xFFFFFFFE);
                continue;
            }
            if (bossBar$Flag == BossBar$Flag.PLAY_BOSS_MUSIC) {
                by3 = (byte)(by3 & 0xFFFFFFFD);
                continue;
            }
            if (bossBar$Flag == BossBar$Flag.CREATE_WORLD_FOG) {
                by3 = (byte)(by3 & 0xFFFFFFFB);
                continue;
            }
            Knob.logUnsupported(this, (Object)bossBar$Flag);
        }
        return by3;
    }
}

