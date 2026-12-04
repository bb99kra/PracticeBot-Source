/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  javax.annotation.Nullable
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hU;
import com.sheldera.practicebot.x.hV;
import com.sheldera.practicebot.x.hW;
import com.sheldera.practicebot.x.hX;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class hT {
    final Map<hZ, Void> bmg = Collections.synchronizedMap(new WeakHashMap(25));
    final Map<UUID, hX> bmh = new ConcurrentHashMap<UUID, hX>(Math.max(128, Math.min(1024, Bukkit.getMaxPlayers() / 2)));
    final hW bmi = new hW();
    private static final float bmj = 70.0f;
    private static final int bmk = 25;
    static boolean bml;
    private static final /* synthetic */ String bmm;
    private static final /* synthetic */ String bmn;
    private static final /* synthetic */ String bmo;

    public hT() {
        this.bmi.a(NexusCoreAPI.im(), 1L, 1L);
        new hV(this).a(NexusCoreAPI.im(), 3L, 7L);
    }

    private boolean a(Player player, hZ hZ2, boolean bl2) {
        Location location;
        LivingEntity livingEntity = hZ2.getBukkitEntity();
        if (livingEntity == null || !player.canSee((Entity)livingEntity) || !player.getWorld().equals((Object)livingEntity.getWorld())) {
            return false;
        }
        Location location2 = player.getLocation();
        if (location2.distance(location = livingEntity.getLocation()) > (double)hZ2.getNPC().mU().a(NPC$Metadata.TRACKING_RANGE, gw.NPC_SKIN_VIEW_DISTANCE.asInt()).intValue()) {
            return false;
        }
        if (bl2) {
            double d2 = location.getX() - location2.getX();
            double d3 = location.getZ() - location2.getZ();
            double d4 = Math.atan2(d2, d3);
            float f2 = lp.o(-((float)Math.toDegrees(d4)));
            float f3 = lp.o(location2.getYaw());
            float f4 = lp.o(f3 + 70.0f);
            float f5 = lp.o(f3 - 70.0f);
            if ((double)f4 == -180.0 && f3 > 0.0f) {
                f4 = 0.0f;
            }
            boolean bl3 = f3 - 90.0f < -180.0f || f3 + 90.0f > 180.0f ? f2 > f5 && f2 < f4 : f2 < f5 || f2 > f4;
            return bl3;
        }
        return true;
    }

    private Iterable<NPC> oT() {
        return Iterables.filter((Iterable)Iterables.concat(NexusCoreAPI.ik()), Objects::nonNull);
    }

    List<hZ> a(Player player, boolean bl2, boolean bl3) {
        ArrayList<hZ> arrayList = new ArrayList<hZ>();
        hX hX2 = this.a(player, bl2);
        for (NPC nPC : this.oT()) {
            hZ hZ2 = this.bq(nPC);
            if (hZ2 == null || bl3 && hX2.bmB.contains(hZ2) || !this.a(player, hZ2, bl3)) continue;
            arrayList.add(hZ2);
        }
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void a(Player player, Collection<hZ> collection) {
        ArrayList<hZ> arrayList;
        hX hX2 = this.a(player, false);
        Map<hZ, Void> map = this.bmg;
        synchronized (map) {
            arrayList = new ArrayList<hZ>(this.bmg.keySet());
        }
        for (hZ hZ2 : arrayList) {
            if (hX2.bmB.contains(hZ2) || !this.a(player, hZ2, true)) continue;
            collection.add(hZ2);
        }
    }

    @Nullable
    private hZ bq(NPC nPC) {
        Entity entity = nPC.getCosmeticEntity();
        if (entity == null || entity.getType().name().equals(bmm)) {
            return null;
        }
        return entity instanceof hZ ? (hZ)entity : null;
    }

    hX a(Player player, boolean bl2) {
        hX hX2 = this.bmh.computeIfAbsent(player.getUniqueId(), uUID -> new hX(player));
        if (bl2) {
            hX2.y(player);
        }
        return hX2;
    }

    public void br(NPC nPC) {
        Objects.requireNonNull(nPC);
        this.bmh.remove(nPC.iE());
        hZ hZ2 = this.bq(nPC);
        if (hZ2 == null) {
            return;
        }
        this.bmg.remove(hZ2);
        for (hX hX2 : this.bmh.values()) {
            hX2.bmB.remove(hZ2);
        }
    }

    public void bs(NPC nPC) {
        Objects.requireNonNull(nPC);
        hZ hZ2 = this.bq(nPC);
        if (hZ2 == null) {
            return;
        }
        this.bmg.put(hZ2, null);
    }

    public void bt(NPC nPC) {
        Objects.requireNonNull(nPC);
        hZ hZ2 = this.bq(nPC);
        if (hZ2 == null) {
            return;
        }
        this.bmg.remove(hZ2);
    }

    public void bu(NPC nPC) {
        hZ hZ2 = this.bq(nPC);
        if (hZ2 == null) {
            return;
        }
        this.e(hZ2);
    }

    public void x(Player player) {
        hX hX2 = this.bmh.get(player.getUniqueId());
        if (hX2 == null || !hX2.aa(player)) {
            return;
        }
        this.a(player, 10L, false);
    }

    public void removePlayer(UUID uUID) {
        Objects.requireNonNull(uUID);
        this.bmh.remove(uUID);
    }

    public void reset() {
        this.bmg.clear();
        this.bmh.clear();
    }

    private void e(hZ hZ2) {
        LivingEntity livingEntity = hZ2.getBukkitEntity();
        if (livingEntity == null || !livingEntity.isValid()) {
            return;
        }
        double d2 = hZ2.getNPC().mU().a(NPC$Metadata.TRACKING_RANGE, gw.NPC_SKIN_VIEW_DISTANCE.asInt()).intValue();
        Location location = livingEntity.getLocation();
        List list = livingEntity.getWorld().getPlayers();
        for (Player player : list) {
            hX hX2;
            Location location2;
            if (player.hasMetadata(bmn) || (location2 = player.getLocation()).getWorld() != location.getWorld() || location2.distance(location) > d2 || (hX2 = this.bmh.get(player.getUniqueId())) == null) continue;
            hX2.y(player);
        }
    }

    public void a(Player player, long l2, boolean bl2) {
        if (player.hasMetadata(bmn)) {
            return;
        }
        new hU(this, player, bl2, l2).a(NexusCoreAPI.im(), (Entity)player, null, l2);
    }

    static {
        bmm = nL.h("lAOOJNOho5dA", -647674574);
        bmn = nL.h("rxhB", 2099972127);
        bmo = nL.h("9Oq6rUrXGFb92raOBw==", -479219451);
        bml = false;
        try {
            Location.class.getMethod(bmo, new Class[0]);
            bml = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
    }
}

