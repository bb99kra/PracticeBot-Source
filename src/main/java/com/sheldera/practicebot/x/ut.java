/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.core.trait.ChunkTicketTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.jB;
import com.sheldera.practicebot.x.uu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

final class ut
implements TraitFactory,
Listener {
    private final List<TraitInfo> doS = new ArrayList<TraitInfo>();
    private final Map<String, TraitInfo> doT = new HashMap<String, TraitInfo>();
    final AtomicInteger doU = new AtomicInteger();
    private final ClassValue<Integer> doV = new uu(this);
    private final Plugin doW;

    ut(Plugin plugin, jB jB2) {
        this.doW = plugin;
        this.b(TraitInfo.x(MobType.class).nQ());
        this.b(TraitInfo.x(ChunkTicketTrait.class).nQ());
        this.b(TraitInfo.x(CurrentLocation.class));
        this.b(TraitInfo.x(Spawned.class));
        this.b(TraitInfo.x(Inventory.class));
        this.b(TraitInfo.x(FollowTrait.class));
        this.b(TraitInfo.x(LookClose.class));
        this.b(TraitInfo.x(RotationTrait.class));
        this.b(TraitInfo.x(SkinTrait.class));
        this.b(TraitInfo.x(HologramTrait.class));
        this.b(TraitInfo.x(ScoreboardTrait.class).l(() -> new ScoreboardTrait(jB2.rl())));
    }

    @Override
    public void a(TraitInfo traitInfo) {
        if (traitInfo == null) {
            return;
        }
        this.doS.remove(traitInfo);
        this.doT.values().remove(traitInfo);
        this.doV.remove(traitInfo.lG());
    }

    @Override
    public int w(Class<? extends Trait> clazz) {
        return this.doV.get(clazz);
    }

    @Override
    public Collection<TraitInfo> nP() {
        return List.copyOf(this.doT.values());
    }

    @Override
    public TraitTemplateParser v1(String string) {
        TraitInfo traitInfo = this.eK(string);
        return traitInfo == null ? null : traitInfo.nS();
    }

    @Override
    public <T extends Trait> T m(Class<T> clazz) {
        for (TraitInfo traitInfo : this.doT.values()) {
            if (traitInfo.lG() != clazz) continue;
            return traitInfo.nX();
        }
        return null;
    }

    @Override
    public <T extends Trait> T w0(String string) {
        TraitInfo traitInfo = this.eK(string);
        return traitInfo == null ? null : (T)traitInfo.nX();
    }

    @Override
    public Class<? extends Trait> w1(String string) {
        TraitInfo traitInfo = this.eK(string);
        return traitInfo == null ? null : traitInfo.lG();
    }

    @Override
    public void b(TraitInfo traitInfo) {
        Objects.requireNonNull(traitInfo, "info");
        traitInfo.nR();
        String string = Objects.requireNonNull(traitInfo.nT(), "trait name").toLowerCase(Locale.ROOT);
        if (this.doT.putIfAbsent(string, traitInfo) != null) {
            throw new IllegalArgumentException("Trait name " + string + " already registered");
        }
        if (traitInfo.nU()) {
            this.doS.add(traitInfo);
        }
        traitInfo.a(this.doW);
    }

    @EventHandler(ignoreCancelled=true)
    public void onNpcCreate(NPCCreateEvent nPCCreateEvent) {
        for (TraitInfo traitInfo : this.doS) {
            if (nPCCreateEvent.getNPC().o(traitInfo.lG())) continue;
            nPCCreateEvent.getNPC().a((Trait)traitInfo.nX());
        }
    }

    private TraitInfo eK(String string) {
        return string == null ? null : this.doT.get(string.toLowerCase(Locale.ROOT));
    }
}

