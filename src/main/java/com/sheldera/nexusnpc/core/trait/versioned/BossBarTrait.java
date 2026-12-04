/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.primitives.Doubles
 *  org.bukkit.Bukkit
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.boss.BarColor
 *  org.bukkit.boss.BarFlag
 *  org.bukkit.boss.BarStyle
 *  org.bukkit.boss.BossBar
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

@TraitName(value="bossbar")
public class BossBarTrait
extends Trait {
    private BossBar activeBar;
    @Persist
    private BarColor color = BarColor.PURPLE;
    @Persist
    private List<BarFlag> flags = new ArrayList<BarFlag>();
    private Supplier<Double> progressProvider;
    @Persist
    private int range = -1;
    @Persist
    private BarStyle style = BarStyle.SOLID;
    @Persist
    private String title = "";
    @Persist
    private String track;
    @Persist
    private String viewPermission;
    @Persist
    private boolean visible = true;
    private static boolean SUPPORT_ATTRIBUTES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public BossBarTrait() {
        super($e$0);
    }

    private BossBar getBar() {
        if (this.npc.nv() && this.isBoss(this.npc.jw()) && lc.getBossBar(this.npc.jw()) != null) {
            return (BossBar)lc.getBossBar(this.npc.jw());
        }
        if (this.activeBar == null) {
            this.activeBar = Bukkit.getServer().createBossBar(this.npc.mX(), this.color, this.style, this.flags.toArray(new BarFlag[0]));
        }
        return this.activeBar;
    }

    public BarColor getColor() {
        return this.color;
    }

    public List<BarFlag> getFlags() {
        return this.flags;
    }

    public int getRange() {
        return this.range;
    }

    public BarStyle getStyle() {
        return this.style;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTrackingVariable() {
        return this.track;
    }

    public String getViewPermission() {
        return this.viewPermission;
    }

    private boolean isBoss(Entity entity) {
        boolean bl2;
        boolean bl3 = bl2 = entity.getType() == EntityType.ENDER_DRAGON || entity.getType() == EntityType.WITHER;
        if (bl2) {
            this.onDespawn();
        }
        return bl2;
    }

    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void onDespawn() {
        if (this.activeBar == null) {
            return;
        }
        this.activeBar.removeAll();
        this.activeBar.hide();
        this.activeBar = null;
    }

    @Override
    public void onRemove() {
        this.onDespawn();
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        BossBar bossBar = this.getBar();
        if (bossBar == null) {
            return;
        }
        if (this.track != null && !this.track.isEmpty()) {
            if (this.track.equalsIgnoreCase($e$1)) {
                if (this.npc.jw() instanceof LivingEntity) {
                    var2_2 = (LivingEntity)this.npc.jw();
                    double d2 = var2_2.getMaxHealth();
                    if (SUPPORT_ATTRIBUTES) {
                        d2 = var2_2.getAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, $e$2, $e$3)).getValue();
                    }
                    bossBar.setProgress(var2_2.getHealth() / d2);
                }
            } else {
                var2_2 = Placeholders.a(this.track, this.npc.jw() instanceof Player ? (Player)this.npc.jw() : null);
                Double d3 = Doubles.tryParse((String)var2_2);
                if (d3 == null) {
                    return;
                }
                if (d3 >= 1.0 && d3 <= 100.0) {
                    d3 = d3 / 100.0;
                }
                bossBar.setProgress(Math.max(0.0, Math.min(1.0, d3)));
            }
        }
        bossBar.setTitle(this.title);
        bossBar.setVisible(this.visible);
        if (this.progressProvider != null) {
            bossBar.setProgress(this.progressProvider.get().doubleValue());
        }
        if (this.style != null) {
            bossBar.setStyle(this.style);
        }
        if (this.color != null) {
            bossBar.setColor(this.color);
        }
        for (BarFlag barFlag : BarFlag.values()) {
            bossBar.removeFlag(barFlag);
        }
        for (BarFlag barFlag : this.flags) {
            bossBar.addFlag(barFlag);
        }
        bossBar.removeAll();
        for (Player player : NexusCoreAPI.ii().b(this.npc.jw().getLocation(), this.range > 0 ? (double)this.range : (double)gw.BOSSBAR_RANGE.asInt())) {
            if (this.viewPermission != null && !player.hasPermission(this.viewPermission)) continue;
            bossBar.addPlayer(player);
        }
    }

    public void setColor(BarColor barColor) {
        this.color = barColor;
    }

    public void setFlags(Collection<BarFlag> collection) {
        this.flags = Lists.newArrayList(collection);
    }

    public void setFlags(List<BarFlag> list) {
        this.flags = list;
    }

    public void setProgressProvider(Supplier<Double> supplier) {
        this.progressProvider = supplier;
    }

    public void setRange(int n2) {
        this.range = n2;
    }

    public void setStyle(BarStyle barStyle) {
        this.style = barStyle;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    public void setTrackVariable(String string) {
        this.track = string;
    }

    public void setViewPermission(String string) {
        this.viewPermission = string;
    }

    public void setVisible(boolean bl2) {
        this.visible = bl2;
    }

    @Command(km={"npc"}, kv="bossbar --style [style] --color [color] --title [title] --visible [visible] --viewpermission [permission] --flags [flags] --track [health | placeholder] --range [range]", kn="", ks={"bossbar"}, kr=1, kq=1, fO="nexusnpc.npc.bossbar")
    @Requirements(kQ=true, kP=true)
    public static void bossbar(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"style"}) BarStyle barStyle, @Flag(kL={"track"}) String string, @Flag(kL={"color"}) BarColor barColor, @Flag(kL={"visible"}) Boolean bl2, @Flag(kL={"range"}) Integer n2, @Flag(kL={"title"}) String string2, @Flag(kL={"flags"}) String string3, @Flag(kL={"viewpermission"}) String string4) {
        BossBarTrait bossBarTrait = nPC.l(BossBarTrait.class);
        if (barStyle != null) {
            bossBarTrait.setStyle(barStyle);
        }
        if (barColor != null) {
            bossBarTrait.setColor(barColor);
        }
        if (string != null) {
            bossBarTrait.setTrackVariable(string);
        }
        if (string2 != null) {
            bossBarTrait.setTitle(Messaging.H(string2));
        }
        if (bl2 != null) {
            bossBarTrait.setVisible(bl2);
        }
        if (n2 != null && commandSender.hasPermission($e$4)) {
            bossBarTrait.setRange(n2);
        }
        if (string4 != null) {
            bossBarTrait.setViewPermission(string4);
        }
        if (string3 != null) {
            ArrayList<BarFlag> arrayList = new ArrayList<BarFlag>();
            for (String string5 : Splitter.on((char)',').omitEmptyStrings().trimResults().split((CharSequence)string3)) {
                BarFlag barFlag = (BarFlag)lp.a((Enum[])BarFlag.values(), (String)string5);
                if (barFlag == null) continue;
                arrayList.add(barFlag);
            }
            bossBarTrait.setFlags((List<BarFlag>)arrayList);
        }
    }

    static {
        $e$0 = nL.h("Xm3gZ/hpyA==", -954872214);
        $e$1 = nL.h("BbtUPheu", 505490451);
        $e$2 = nL.h("lVqM/1pjefHngX7Rjoiju/IO", 29076211);
        $e$3 = nL.h("E2JaxN9+8xXZVw==", -1829603904);
        $e$4 = nL.h("IayiDAPeUy4z0lRGygPY4eU97Gxju6mVr9k=", -1072429682);
        $e$5 = nL.h("seL1g5dcdazljQeqviPXZt49FmdMIpbHT3aMG912", -1311059659);
        SUPPORT_ATTRIBUTES = true;
        try {
            Class.forName($e$5);
        }
        catch (ClassNotFoundException classNotFoundException) {
            SUPPORT_ATTRIBUTES = false;
        }
    }
}

