/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.iU;
import com.sheldera.practicebot.x.iV;
import com.sheldera.practicebot.x.iX;
import com.sheldera.practicebot.x.iY;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

@TraitName(value="rotationtrait")
public class RotationTrait
extends Trait {
    @Persist(nG=true)
    private final iX globalParameters = new iX();
    private final iY globalSession = new iY(this, this.globalParameters);
    private List<iV> packetSessions = Lists.newCopyOnWriteArrayList();
    private final Map<UUID, iV> packetSessionsByUUID = Maps.newConcurrentMap();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public RotationTrait() {
        super($e$0);
    }

    public void clearPacketSessions() {
        this.packetSessions.clear();
        this.packetSessionsByUUID.clear();
    }

    public iV createPacketSession(iX iX2) {
        if (iX2.filter == null) {
            throw new IllegalStateException();
        }
        iY iY2 = new iY(this, iX2);
        iV iV2 = new iV(iY2);
        if (iX2.bpp != null) {
            for (UUID uUID : iX2.bpp) {
                this.packetSessionsByUUID.put(uUID, iV2);
            }
        } else {
            this.packetSessions.add(iV2);
        }
        return iV2;
    }

    public Location getEyeLocation() {
        return this.npc.jw() instanceof LivingEntity ? ((LivingEntity)this.npc.jw()).getEyeLocation() : this.npc.jw().getLocation();
    }

    public iX getGlobalParameters() {
        return this.globalParameters;
    }

    public iV getPacketSession(Player player) {
        iV iV2 = this.packetSessionsByUUID.get(player.getUniqueId());
        if (iV2 != null && iV2.bpk != null) {
            return iV2;
        }
        for (iV iV3 : this.packetSessions) {
            if (!iV3.ab(player) || iV3.bpk == null) continue;
            return iV3;
        }
        return null;
    }

    public iY getPhysicalSession() {
        return this.globalSession;
    }

    public void resetPlayerToPhysicalSession(UUID uUID) {
        iV iV2 = this.packetSessionsByUUID.remove(uUID);
        if (iV2 == null || !this.npc.nv()) {
            return;
        }
        iV2.px();
        Player player = Bukkit.getPlayer((UUID)uUID);
        if (player == null) {
            return;
        }
        lc.b(this.npc.jw(), (Iterable<Player>)ImmutableList.of((Object)player));
        Messaging.d($e$1, uUID);
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        if (this.npc.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false).booleanValue()) {
            lc.setPitch(this.npc.jw(), 0.0f);
        }
        HashSet hashSet = Sets.newHashSet();
        for (iV iV3 : Iterables.concat(this.packetSessions, this.packetSessionsByUUID.values())) {
            if (hashSet.contains(iV3)) continue;
            hashSet.add(iV3);
            iV3.k(this.npc.jw());
        }
        this.packetSessions = this.packetSessions.stream().filter(iV2 -> iV2.isActive()).collect(Collectors.toCollection(CopyOnWriteArrayList::new));
        this.packetSessionsByUUID.values().removeIf(iV2 -> !iV2.isActive());
        if (this.npc.jn().isNavigating()) {
            return;
        }
        this.globalSession.a(new iU(this.npc.jw()));
    }

    public static float clamp(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    public static /* synthetic */ NPC access$000(RotationTrait rotationTrait) {
        return rotationTrait.npc;
    }

    static {
        $e$0 = nL.h("fHbWs/1KDQ8mbqKlKg==", -108248470);
        $e$1 = nL.h("5KzsXg8HHYQSOqtsdHS4FrHy49bnq5Wc", 2002109826);
    }
}

