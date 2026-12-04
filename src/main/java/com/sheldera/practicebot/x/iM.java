/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.MountTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iN;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.Collections;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.joml.Vector3d;

public class iM
extends iN {
    private NPC boO;
    private static final /* synthetic */ String boP;
    private static final /* synthetic */ String boQ;
    private static final /* synthetic */ String boR;
    private static final /* synthetic */ String boS;

    @Override
    public iI qr() {
        return new iM();
    }

    @Override
    protected NPC a(NPC nPC, String string, Vector3d vector3d) {
        NPC nPC2 = this.qy().a(EntityType.ARMOR_STAND, "");
        nPC2.l(ArmorStandTrait.class).setAsPointEntity();
        Matcher matcher = HologramTrait.ITEM_MATCHER.matcher(string);
        matcher.find();
        Material material = SpigotUtil.oG() ? Material.matchMaterial((String)matcher.group(1), (boolean)false) : Material.matchMaterial((String)matcher.group(1));
        ItemStack itemStack = new ItemStack(material, 1);
        this.boO = this.qy().a(lp.b(boP, boQ), "", itemStack);
        this.boO.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
        if (matcher.group(2) != null) {
            String string2 = matcher.group(2).substring(1);
            ChatColor chatColor = null;
            for (ChatColor chatColor2 : ChatColor.values()) {
                if (!string2.equalsIgnoreCase(chatColor2.name())) continue;
                this.boO.l(ScoreboardTrait.class).setColor(chatColor2);
                chatColor = chatColor2;
                break;
            }
            if (chatColor == null) {
                ItemStack itemStack2 = Bukkit.getItemFactory().createItemStack(material + boR + string2 + boS);
                this.boO.k(() -> itemStack2.clone());
            }
        }
        this.boO.i(nPC.nr());
        this.boO.l(MountTrait.class).setMountedOn(nPC2.iE());
        return nPC2;
    }

    @Override
    public void mV() {
        super.mV();
        NPC nPC = this.boO;
        this.boO = null;
        iM.d(nPC, () -> {});
    }

    @Override
    public Collection<Entity> qt() {
        return this.boO != null && this.boO.jw() != null ? ImmutableList.of((Object)this.boT.jw(), (Object)this.boO.jw()) : Collections.emptyList();
    }

    @Override
    protected void a(NPC nPC, Vector3d vector3d) {
        SpigotUtil.b(this.boT.jw(), nPC.jw().getLocation().clone().add(vector3d.x, vector3d.y + lc.p(nPC.jw()), vector3d.z), PlayerTeleportEvent.TeleportCause.PLUGIN);
    }

    @Override
    public void k(NPC nPC, String string) {
        this.text = string;
    }

    static {
        boP = nL.h("5iNlaA==", 845155776);
        boQ = nL.h("qWq69/JWbc9eHNJ+", -193887020);
        boR = nL.h("ug==", -745173396);
        boS = nL.h("5g==", 416386030);
    }
}

