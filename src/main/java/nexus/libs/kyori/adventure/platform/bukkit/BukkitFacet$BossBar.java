/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.boss.BarColor
 *  org.bukkit.boss.BarFlag
 *  org.bukkit.boss.BarStyle
 *  org.bukkit.boss.BossBar
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import java.util.Set;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$BossBar
extends BukkitFacet$Message<Player>
implements Facet$BossBar<Player> {
    protected final BossBar bar = Bukkit.createBossBar((String)"", (BarColor)BarColor.PINK, (BarStyle)BarStyle.SOLID, (BarFlag[])new BarFlag[0]);

    protected BukkitFacet$BossBar(@NotNull Collection<Player> collection) {
        super(Player.class);
        this.bar.setVisible(false);
        for (Player player : collection) {
            this.bar.addPlayer(player);
        }
    }

    @Override
    public void bossBarInitialized(nexus.libs.kyori.adventure.bossbar.BossBar bossBar) {
        Facet$BossBar.super.bossBarInitialized(bossBar);
        this.bar.setVisible(true);
    }

    @Override
    public void bossBarNameChanged(nexus.libs.kyori.adventure.bossbar.BossBar bossBar, @NotNull Component component, @NotNull Component component2) {
        if (!this.bar.getPlayers().isEmpty()) {
            this.bar.setTitle(this.createMessage((Player)this.bar.getPlayers().get(0), component2));
        }
    }

    @Override
    public void bossBarProgressChanged(nexus.libs.kyori.adventure.bossbar.BossBar bossBar, float f2, float f3) {
        this.bar.setProgress((double)f3);
    }

    @Override
    public void bossBarColorChanged(nexus.libs.kyori.adventure.bossbar.BossBar bossBar, BossBar$Color bossBar$Color, BossBar$Color bossBar$Color2) {
        BarColor barColor = this.color(bossBar$Color2);
        if (barColor != null) {
            this.bar.setColor(barColor);
        }
    }

    @Nullable
    private BarColor color(BossBar$Color bossBar$Color) {
        if (bossBar$Color == BossBar$Color.PINK) {
            return BarColor.PINK;
        }
        if (bossBar$Color == BossBar$Color.BLUE) {
            return BarColor.BLUE;
        }
        if (bossBar$Color == BossBar$Color.RED) {
            return BarColor.RED;
        }
        if (bossBar$Color == BossBar$Color.GREEN) {
            return BarColor.GREEN;
        }
        if (bossBar$Color == BossBar$Color.YELLOW) {
            return BarColor.YELLOW;
        }
        if (bossBar$Color == BossBar$Color.PURPLE) {
            return BarColor.PURPLE;
        }
        if (bossBar$Color == BossBar$Color.WHITE) {
            return BarColor.WHITE;
        }
        Knob.logUnsupported(this, (Object)bossBar$Color);
        return null;
    }

    @Override
    public void bossBarOverlayChanged(nexus.libs.kyori.adventure.bossbar.BossBar bossBar, BossBar$Overlay bossBar$Overlay, BossBar$Overlay bossBar$Overlay2) {
        BarStyle barStyle = this.style(bossBar$Overlay2);
        if (barStyle != null) {
            this.bar.setStyle(barStyle);
        }
    }

    @Nullable
    private BarStyle style(BossBar$Overlay bossBar$Overlay) {
        if (bossBar$Overlay == BossBar$Overlay.PROGRESS) {
            return BarStyle.SOLID;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_6) {
            return BarStyle.SEGMENTED_6;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_10) {
            return BarStyle.SEGMENTED_10;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_12) {
            return BarStyle.SEGMENTED_12;
        }
        if (bossBar$Overlay == BossBar$Overlay.NOTCHED_20) {
            return BarStyle.SEGMENTED_20;
        }
        Knob.logUnsupported(this, (Object)bossBar$Overlay);
        return null;
    }

    @Override
    public void bossBarFlagsChanged(nexus.libs.kyori.adventure.bossbar.BossBar bossBar, @NotNull Set<BossBar$Flag> set, @NotNull Set<BossBar$Flag> set2) {
        BarFlag barFlag;
        for (BossBar$Flag bossBar$Flag : set2) {
            barFlag = this.flag(bossBar$Flag);
            if (barFlag == null) continue;
            this.bar.removeFlag(barFlag);
        }
        for (BossBar$Flag bossBar$Flag : set) {
            barFlag = this.flag(bossBar$Flag);
            if (barFlag == null) continue;
            this.bar.addFlag(barFlag);
        }
    }

    @Nullable
    private BarFlag flag(BossBar$Flag bossBar$Flag) {
        if (bossBar$Flag == BossBar$Flag.DARKEN_SCREEN) {
            return BarFlag.DARKEN_SKY;
        }
        if (bossBar$Flag == BossBar$Flag.PLAY_BOSS_MUSIC) {
            return BarFlag.PLAY_BOSS_MUSIC;
        }
        if (bossBar$Flag == BossBar$Flag.CREATE_WORLD_FOG) {
            return BarFlag.CREATE_FOG;
        }
        Knob.logUnsupported(this, (Object)bossBar$Flag);
        return null;
    }

    @Override
    public void addViewer(@NotNull Player player) {
        this.bar.addPlayer(player);
    }

    @Override
    public void removeViewer(@NotNull Player player) {
        this.bar.removePlayer(player);
    }

    @Override
    public boolean isEmpty() {
        return !this.bar.isVisible() || this.bar.getPlayers().isEmpty();
    }

    @Override
    public void close() {
        this.bar.removeAll();
    }
}

