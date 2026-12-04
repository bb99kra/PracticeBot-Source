/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.nexusnpc.core.trait.SleepTrait;
import com.sheldera.nexusnpc.core.trait.SneakTrait;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.li;
import com.sheldera.practicebot.x.lj;
import com.sheldera.practicebot.x.nL;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

public final class lh
extends Enum<lh> {
    public static final /* enum */ lh ARM_SWING;
    public static final /* enum */ lh ARM_SWING_OFFHAND;
    public static final /* enum */ lh CRIT;
    public static final /* enum */ lh EAT_FOOD;
    public static final /* enum */ lh HURT;
    public static final /* enum */ lh LEAVE_BED;
    public static final /* enum */ lh MAGIC_CRIT;
    public static final /* enum */ lh SIT;
    public static final /* enum */ lh SLEEP;
    public static final /* enum */ lh SNEAK;
    public static final /* enum */ lh START_ELYTRA;
    public static final /* enum */ lh START_USE_MAINHAND_ITEM;
    public static final /* enum */ lh START_USE_OFFHAND_ITEM;
    public static final /* enum */ lh STOP_ELYTRA;
    public static final /* enum */ lh STOP_SITTING;
    public static final /* enum */ lh STOP_SLEEPING;
    public static final /* enum */ lh STOP_SNEAKING;
    public static final /* enum */ lh STOP_USE_ITEM;
    private static final Set<Material> BAD_ITEMS_TO_USE;
    private static final /* synthetic */ lh[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;
    private static final /* synthetic */ String $e$d;
    private static final /* synthetic */ String $e$e;
    private static final /* synthetic */ String $e$f;
    private static final /* synthetic */ String $e$10;
    private static final /* synthetic */ String $e$11;
    private static final /* synthetic */ String $e$12;
    private static final /* synthetic */ String $e$13;
    private static final /* synthetic */ String $e$14;
    private static final /* synthetic */ String $e$15;

    public static lh[] values() {
        return (lh[])$VALUES.clone();
    }

    public static lh valueOf(String string) {
        return Enum.valueOf(lh.class, string);
    }

    public void play(Player player) {
        this.play(player, 64);
    }

    public void play(Player player, int n2) {
        this.play(player, () -> Lists.newArrayList(NexusCoreAPI.ii().b(player.getLocation(), (double)n2)));
    }

    public void play(Player player, Iterable<Player> iterable) {
        this.play(player, () -> iterable);
    }

    public void play(Player player, Player player2) {
        this.play(player, () -> ImmutableList.of((Object)player2));
    }

    public void play(Player player, Supplier<Iterable<Player>> supplier) {
        if (this == SNEAK) {
            if (player instanceof hz) {
                ((hz)player).getNPC().l(SneakTrait.class).setSneaking(true);
                return;
            }
        } else if (this == STOP_SNEAKING) {
            if (player instanceof hz) {
                ((hz)player).getNPC().l(SneakTrait.class).setSneaking(false);
                return;
            }
        } else {
            if (this == SIT) {
                if (player instanceof hz) {
                    ((hz)player).getNPC().l(SitTrait.class).setSitting(player.getLocation());
                    return;
                }
                player.setMetadata($e$0, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)true));
                NPC nPC = NexusCoreAPI.ip().a(EntityType.ARMOR_STAND, "");
                nPC.l(ArmorStandTrait.class).setAsPointEntity();
                nPC.i(player.getLocation());
                new li(this, nPC, player).a(NexusCoreAPI.im(), nPC.jw(), null, 0L, 1L);
                return;
            }
            if (this == STOP_SITTING) {
                if (player instanceof hz) {
                    ((hz)player).getNPC().l(SitTrait.class).setSitting(null);
                    return;
                }
                player.setMetadata($e$0, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)false));
                lc.mount((Entity)player, null);
                return;
            }
            if (this == SLEEP) {
                if (player instanceof hz) {
                    ((hz)player).getNPC().l(SleepTrait.class).setSleeping(player.getLocation());
                } else {
                    lc.sleep(player, true);
                }
                return;
            }
            if (this == STOP_SLEEPING) {
                if (player instanceof hz) {
                    ((hz)player).getNPC().l(SleepTrait.class).setSleeping(null);
                } else {
                    lc.sleep(player, false);
                }
                return;
            }
            if (this == STOP_USE_ITEM || this == START_USE_MAINHAND_ITEM || this == START_USE_OFFHAND_ITEM) {
                SchedulerTask schedulerTask;
                lc.playAnimation(this, player, supplier.get());
                if (player.hasMetadata($e$1)) {
                    schedulerTask = (SchedulerTask)((MetadataValue)player.getMetadata($e$1).get(0)).value();
                    schedulerTask.cancel();
                    player.removeMetadata($e$1, NexusCoreAPI.im());
                }
                if (this == STOP_USE_ITEM) {
                    return;
                }
                Object object = schedulerTask = this == START_USE_MAINHAND_ITEM ? player.getItemInHand() : player.getInventory().getItemInOffHand();
                if (schedulerTask != null && BAD_ITEMS_TO_USE.contains(schedulerTask.getType()) && player.hasMetadata($e$2)) {
                    int n2 = ((MetadataValue)player.getMetadata($e$2).get(0)).asInt();
                    new lj(this, player, supplier).a(NexusCoreAPI.im(), (Entity)player, null, (long)Math.max(0, n2 + 1), (long)Math.max(1, n2 + 1));
                }
                return;
            }
        }
        lc.playAnimation(this, player, supplier.get());
    }

    private static /* synthetic */ lh[] $values() {
        return new lh[]{ARM_SWING, ARM_SWING_OFFHAND, CRIT, EAT_FOOD, HURT, LEAVE_BED, MAGIC_CRIT, SIT, SLEEP, SNEAK, START_ELYTRA, START_USE_MAINHAND_ITEM, START_USE_OFFHAND_ITEM, STOP_ELYTRA, STOP_SITTING, STOP_SLEEPING, STOP_SNEAKING, STOP_USE_ITEM};
    }

    static {
        $e$0 = nL.h("qjuqUTDogmx60vPH/mTNsw==", -923287724);
        $e$1 = nL.h("SC6UCvp5glCSt+3pG/iAwAhBMQ==", -689340189);
        $e$2 = nL.h("IFZPIupLFjk8qTlzBrydm59LAT+Qlm/+BQrjMgxKnb2UPBQ=", -646717529);
        $e$3 = nL.h("zM9mT7Nl5Q0B", -612726696);
        $e$4 = nL.h("imguIwr6Grak9UJm5ZIKdLY=", 1766050234);
        $e$5 = nL.h("aAquFg==", -2100455274);
        $e$6 = nL.h("QHDwVAom2jA=", 372595598);
        $e$7 = nL.h("/UYIpg==", -1417668501);
        $e$8 = nL.h("xSNjyZhrP4Zv", 1733198467);
        $e$9 = nL.h("u8jSO4G4fOKmBQ==", -867754971);
        $e$a = nL.h("7ngR", -1128206440);
        $e$b = nL.h("8b5T5ZY=", 226372602);
        $e$c = nL.h("1A3ZKks=", -787365641);
        $e$d = nL.h("EMdYsV2yraz1kXXH", -1138089989);
        $e$e = nL.h("AYE/kIpKN7XPXsEpq/MYCSbUF3my1ZE=", 870675396);
        $e$f = nL.h("Ql3XCRswuxfJJR+mQhQwpmCq/5l7aA==", 914989374);
        $e$10 = nL.h("hcHMO90LCf7CPu4=", -548498113);
        $e$11 = nL.h("MG5qp1u/9B1N7u38", 1237610186);
        $e$12 = nL.h("hvf250T/QIFaHqexLQ==", 1935020030);
        $e$13 = nL.h("myjwlm1Y/myRgHAH/Q==", 1784644890);
        $e$14 = nL.h("9iz+4xG9muXXNmYm+g==", -353610023);
        $e$15 = nL.h("ZzXsLQFO5eo=", 1853657974);
        ARM_SWING = new lh();
        ARM_SWING_OFFHAND = new lh();
        CRIT = new lh();
        EAT_FOOD = new lh();
        HURT = new lh();
        LEAVE_BED = new lh();
        MAGIC_CRIT = new lh();
        SIT = new lh();
        SLEEP = new lh();
        SNEAK = new lh();
        START_ELYTRA = new lh();
        START_USE_MAINHAND_ITEM = new lh();
        START_USE_OFFHAND_ITEM = new lh();
        STOP_ELYTRA = new lh();
        STOP_SITTING = new lh();
        STOP_SLEEPING = new lh();
        STOP_SNEAKING = new lh();
        STOP_USE_ITEM = new lh();
        $VALUES = lh.$values();
        BAD_ITEMS_TO_USE = EnumSet.noneOf(Material.class);
        try {
            BAD_ITEMS_TO_USE.add(Material.valueOf((String)$e$15));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
    }
}

