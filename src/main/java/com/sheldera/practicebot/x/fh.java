/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.eD;
import com.sheldera.practicebot.x.eG;
import com.sheldera.practicebot.x.eY;
import com.sheldera.practicebot.x.fH;
import com.sheldera.practicebot.x.fI;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

final class fh {
    final String abO;
    final String abP;
    final int abQ;
    final boolean abR;
    final long abS;
    final boolean abT;
    final long abU;
    final List<String> abV;
    final String abW;
    final EnumMap<Equipment$EquipmentSlot, ItemStack> abX;
    final boolean abY;
    final String abZ;
    final boolean aca;
    final boolean acb;
    final String acc;
    final boolean acd;
    final String ace;
    final String acf;
    final String acg;
    final String ach;
    final boolean aci;
    final boolean gravity;
    final String acj;
    final double ack;
    final List<String> acl;
    final int acm;
    final boolean acn;
    final String aco;
    final String acp;
    final String acq;
    final String acr;
    final boolean acs;
    final String act;
    final String acu;
    final String acv;
    final String acw;
    final boolean acx;
    final boolean acy;
    final boolean acz;
    final boolean acA;
    final int acB;
    final double acC;
    final boolean acD;
    final boolean acE;
    final boolean acF;
    final String acG;
    final boolean acH;
    final boolean acI;
    final String acJ;
    final int acK;
    final int acL;
    final boolean spawned;
    final String acM;
    final boolean acN;
    final boolean acO;
    final boolean acP;
    final boolean acQ;
    final boolean acR;
    final boolean acS;
    final String acT;
    final boolean acU;
    final boolean acV;
    final boolean acW;
    final EntityType acX;
    final String acY;
    final String acZ;
    final int ada;
    final String adb;
    final boolean adc;
    final boolean add;
    final boolean ade;
    final int adf;
    final int adg;
    final int adh;
    final boolean adi;
    final String adj;
    final EnumMap<Equipment$EquipmentSlot, String> adk;
    final String adl;
    private static final /* synthetic */ String adm;
    private static final /* synthetic */ String adn;
    private static final /* synthetic */ String ado;
    private static final /* synthetic */ String adp;
    private static final /* synthetic */ String adq;
    private static final /* synthetic */ String adr;
    private static final /* synthetic */ String ads;
    private static final /* synthetic */ String adt;
    private static final /* synthetic */ String adu;
    private static final /* synthetic */ String adv;
    private static final /* synthetic */ String adw;
    private static final /* synthetic */ String adx;
    private static final /* synthetic */ String ady;
    private static final /* synthetic */ String adz;
    private static final /* synthetic */ String adA;
    private static final /* synthetic */ String adB;
    private static final /* synthetic */ String adC;
    private static final /* synthetic */ String adD;

    private fh(NPC nPC, eD eD2, eY eY2, fH fH2) {
        Object object;
        this.acM = fI.s(nPC);
        String string = ChatColor.stripColor((String)nPC.jx());
        this.abW = string == null || string.trim().isEmpty() ? this.acM : string;
        MobType mobType = nPC.n(MobType.class);
        this.acX = mobType == null ? EntityType.PLAYER : mobType.getType();
        this.spawned = nPC.nv();
        Entity entity = this.spawned ? nPC.jw() : null;
        this.aci = entity != null && entity.isGlowing();
        this.abR = nPC.mU().a(NPC$Metadata.COLLIDABLE, !nPC.nt());
        this.acV = this.acX == EntityType.PLAYER && !nPC.nw() && !nPC.nx();
        this.acY = nPC.mU().b(adm, adn);
        Integer n2 = (Integer)nPC.mU().a(NPC$Metadata.TRACKING_RANGE);
        this.acZ = n2 == null ? ado : String.valueOf(n2);
        Integer n3 = (Integer)nPC.mU().a(NPC$Metadata.ACTIVATION_RANGE);
        this.abO = n3 == null ? ado : String.valueOf(n3);
        LookClose lookClose = nPC.n(LookClose.class);
        this.acD = lookClose != null && lookClose.isEnabled();
        this.acC = lookClose == null ? 5.0 : lookClose.getRange();
        FollowTrait followTrait = nPC.n(FollowTrait.class);
        this.aca = followTrait != null && followTrait.isEnabled();
        this.acc = followTrait == null || followTrait.getFollowingUUID() == null ? adp : followTrait.getFollowingUUID().toString();
        this.abZ = followTrait == null || followTrait.getFollowingMargin() <= 0.0 ? ado : followTrait.getFollowingMargin() + adq;
        this.acb = followTrait != null && followTrait.isProtecting();
        ForcefieldTrait forcefieldTrait = nPC.n(ForcefieldTrait.class);
        this.acd = forcefieldTrait != null;
        this.ach = forcefieldTrait == null ? adr : fh.b(forcefieldTrait.getConfiguredWidth(), adr);
        this.ace = forcefieldTrait == null ? ads : fh.b(forcefieldTrait.getConfiguredHeight(), ads);
        this.acf = forcefieldTrait == null ? adt : fh.b(forcefieldTrait.getConfiguredStrength(), adt);
        this.acg = forcefieldTrait == null ? adu : fh.b(forcefieldTrait.getConfiguredVerticalStrength(), adu);
        BoundingBoxTrait boundingBoxTrait = nPC.n(BoundingBoxTrait.class);
        this.acs = boundingBoxTrait != null && boundingBoxTrait.isEnabled();
        this.acv = boundingBoxTrait == null ? ado : fh.b(boundingBoxTrait.getConfiguredScale(), ado);
        this.acw = boundingBoxTrait == null ? ado : fh.b(boundingBoxTrait.getConfiguredWidth(), ado);
        this.act = boundingBoxTrait == null ? ado : fh.b(boundingBoxTrait.getConfiguredHeight(), ado);
        Vector vector = boundingBoxTrait == null ? new Vector() : boundingBoxTrait.getConfiguredOffset();
        this.acu = fh.g(vector.getX()) + adv + fh.g(vector.getY()) + adv + fh.g(vector.getZ());
        EntityPoseTrait entityPoseTrait = nPC.n(EntityPoseTrait.class);
        this.acJ = entityPoseTrait == null || entityPoseTrait.getPoseName() == null ? ado : entityPoseTrait.getPoseName();
        this.abS = eD2.b(nPC);
        this.abQ = eD2.b(nPC, eG.ANY_CLICK).size();
        this.acB = eD2.b(nPC, eG.LEFT_CLICK).size();
        this.acL = eD2.b(nPC, eG.RIGHT_CLICK).size();
        this.abV = new ArrayList<String>(eY2.f(nPC));
        this.abU = eY2.b(nPC);
        HologramTrait hologramTrait = nPC.n(HologramTrait.class);
        this.acl = hologramTrait == null ? new ArrayList<String>() : new ArrayList<String>(hologramTrait.getLines());
        this.ack = hologramTrait == null ? 0.3 : hologramTrait.getLineHeight();
        this.acm = hologramTrait == null ? -1 : hologramTrait.getViewRange();
        HomeTrait homeTrait = nPC.n(HomeTrait.class);
        Location location = homeTrait == null ? null : homeTrait.getHomeLocation();
        this.acn = location != null && location.getWorld() != null;
        this.acq = this.acn ? location.getWorld().getName() + adv + location.getBlockX() + adv + location.getBlockY() + adv + location.getBlockZ() : adw;
        this.acr = homeTrait == null ? adx : homeTrait.getReturnStrategy().name().toLowerCase(Locale.ROOT);
        this.acp = homeTrait == null || homeTrait.getDistanceBlocks() < 0.0 ? ady : homeTrait.getDistanceBlocks() + adq;
        this.aco = homeTrait == null || homeTrait.getDelayTicks() < 0 ? adz : homeTrait.getDelayTicks() + adA;
        this.acK = nPC.mU().a(NPC$Metadata.RESPAWN_DELAY, -1);
        this.acF = nPC.jn().isNavigating();
        this.acE = nPC.ny();
        Gravity gravity = nPC.n(Gravity.class);
        this.gravity = gravity == null || gravity.hasGravity();
        this.abY = nPC.ns();
        this.acx = nPC.nt();
        TargetableTrait targetableTrait = nPC.n(TargetableTrait.class);
        this.acW = targetableTrait == null || targetableTrait.isTargetable();
        this.abT = nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, true);
        this.acI = nPC.mU().a(NPC$Metadata.PICKUP_ITEMS, !nPC.nt());
        this.acU = nPC.mU().a(NPC$Metadata.SWIM, true);
        this.acz = nPC.mU().a(NPC$Metadata.KNOCKBACK, true);
        this.acA = nPC.mU().a(NPC$Metadata.LEASH_PROTECTED, nPC.nt()) == false;
        this.acy = nPC.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false);
        this.acH = nPC.o(PacketNPC.class);
        this.acN = nPC.mU().a(NPC$Metadata.SILENT, false);
        this.abP = fh.ap((String)nPC.mU().a(NPC$Metadata.AMBIENT_SOUND));
        this.acT = fh.ap((String)nPC.mU().a(NPC$Metadata.HURT_SOUND));
        this.acj = fh.ap((String)nPC.mU().a(NPC$Metadata.DEATH_SOUND));
        Owner owner = nPC.n(Owner.class);
        this.acG = owner == null || owner.getOwnerId() == null ? adB : owner.getOwnerId().toString();
        SkinLayers skinLayers = nPC.n(SkinLayers.class);
        this.acO = skinLayers == null || skinLayers.isVisible(jo.CAPE);
        this.acP = skinLayers == null || skinLayers.isVisible(jo.HAT);
        this.acQ = skinLayers == null || skinLayers.isVisible(jo.JACKET);
        this.acS = skinLayers == null || skinLayers.isVisible(jo.LEFT_SLEEVE) && skinLayers.isVisible(jo.RIGHT_SLEEVE);
        this.acR = skinLayers == null || skinLayers.isVisible(jo.LEFT_PANTS) && skinLayers.isVisible(jo.RIGHT_PANTS);
        Waypoints waypoints = nPC.n(Waypoints.class);
        this.adj = waypoints == null ? adC : waypoints.getCurrentProviderName();
        int n4 = 0;
        boolean bl2 = false;
        ks ks2 = null;
        if (waypoints != null && waypoints.getCurrentProvider() instanceof kl) {
            object = (kl)waypoints.getCurrentProvider();
            for (kv kv2 : ((kl)object).rO()) {
                ++n4;
            }
            bl2 = ((kl)object).iH();
        } else if (waypoints != null && waypoints.getCurrentProvider() instanceof ks) {
            ks2 = (ks)waypoints.getCurrentProvider();
            bl2 = ks2.iH();
        }
        this.adh = n4;
        this.adi = bl2;
        this.adc = ks2 != null;
        this.ade = ks2 != null && ks2.iH();
        this.add = ks2 == null || ks2.sp();
        this.adf = ks2 == null ? 25 : ks2.sn();
        this.adg = ks2 == null ? 3 : ks2.so();
        this.adb = ks2 == null || ks2.sk() < 0 ? ado : ks2.sk() + adA;
        this.ada = ks2 == null ? 0 : ks2.sl().size();
        this.abX = new EnumMap(Equipment$EquipmentSlot.class);
        this.adk = new EnumMap(Equipment$EquipmentSlot.class);
        object = nPC.n(Equipment.class);
        if (object != null) {
            Equipment$EquipmentSlot[] equipment$EquipmentSlotArray = Equipment$EquipmentSlot.values();
            int n5 = equipment$EquipmentSlotArray.length;
            for (int i2 = 0; i2 < n5; ++i2) {
                Equipment$EquipmentSlot equipment$EquipmentSlot;
                ItemStack itemStack = ((Equipment)object).get(equipment$EquipmentSlot = equipment$EquipmentSlotArray[i2]);
                this.abX.put(equipment$EquipmentSlot, itemStack == null ? null : itemStack.clone());
                this.adk.put(equipment$EquipmentSlot, fH2.b(nPC, equipment$EquipmentSlot));
            }
        } else {
            for (Equipment$EquipmentSlot equipment$EquipmentSlot : Equipment$EquipmentSlot.values()) {
                this.adk.put(equipment$EquipmentSlot, fH2.b(nPC, equipment$EquipmentSlot));
            }
        }
        this.adl = fH2.o(nPC);
    }

    static fh a(NPC nPC, eD eD2, eY eY2, fH fH2) {
        return new fh(nPC, eD2, eY2, fH2);
    }

    private static String ap(String string) {
        return string == null ? ado : (string.isEmpty() ? adp : string);
    }

    private static String b(Double d2, String string) {
        return d2 == null ? string : fh.g(d2);
    }

    private static String b(float f2, String string) {
        return f2 < 0.0f ? string : fh.g(f2);
    }

    private static String g(double d2) {
        if (d2 == Math.rint(d2)) {
            return String.valueOf((long)d2);
        }
        String string = String.format(Locale.ROOT, adD, d2);
        while (string.endsWith(adu)) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    static {
        adm = nL.h("EbNUBZZPjgcAYqGwHEgXWD3fUQ==", -1640841815);
        adn = nL.h("9/1W", -109918774);
        ado = nL.h("50qTO8meoQ==", 1870581352);
        adp = nL.h("Hp4ReQ==", -1148119712);
        adq = nL.h("FTwf1amvNQ==", -1972070182);
        adr = nL.h("IcCpO/GFkwy8yV0O", -196629782);
        ads = nL.h("fHnOuHdXZNsbmKF6/A==", -630683698);
        adt = nL.h("IKrt", 1262530674);
        adu = nL.h("dw==", -1308964930);
        adv = nL.h("pg==", -686089273);
        adw = nL.h("zY5yIncBEgd2A4M0vDk=", 1496505782);
        adx = nL.h("SUto5Z4VpOk=", -668116134);
        ady = nL.h("WdrN3iye4Ba/hSm2JS5PwQ==", -1269013456);
        adz = nL.h("mn9wei6xt7yv", -912890996);
        adA = nL.h("9xfY97Pc", -727861049);
        adB = nL.h("gY/WkQTC", 675717044);
        adC = nL.h("itMmo9ey", -50180517);
        adD = nL.h("DrI6xA==", 962491111);
    }
}

