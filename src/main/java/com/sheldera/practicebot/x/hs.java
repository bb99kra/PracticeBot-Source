/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class hs
extends AbstractPathStrategy {
    private final Entity bio;
    private final ht navigator;
    private final NavigatorParameters bip;
    private final Location biq;
    private static final /* synthetic */ String bir;
    private static final /* synthetic */ String bis;

    hs(NPC nPC, Iterable<Vector> iterable, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        ArrayList arrayList = Lists.newArrayList(iterable);
        this.biq = ((Vector)arrayList.get(arrayList.size() - 1)).toLocation(nPC.nr().getWorld());
        this.bip = navigatorParameters;
        this.bio = nPC.jw();
        this.navigator = lc.getTargetNavigator(nPC.jw(), arrayList, navigatorParameters);
    }

    hs(NPC nPC, Location location, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        if (!MinecraftBlockExaminer.a(location.getBlock())) {
            location = MinecraftBlockExaminer.b(location, 2);
        }
        this.biq = location;
        this.bip = navigatorParameters;
        this.bio = nPC.jw();
        this.navigator = lc.getTargetNavigator(this.bio, this.biq, navigatorParameters);
    }

    @Override
    public Location getCurrentDestination() {
        Location location = lc.getDestination(this.bio);
        return location != null ? location : this.biq.clone();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.navigator.getPath();
    }

    @Override
    public Location getTargetAsLocation() {
        return this.biq;
    }

    @Override
    public TargetType getTargetType() {
        return TargetType.LOCATION;
    }

    @Override
    public void stop() {
        this.navigator.stop();
    }

    public String toString() {
        return bir + this.biq + bis;
    }

    @Override
    public boolean update() {
        if (this.navigator.getCancelReason() != null) {
            this.setCancelReason(this.navigator.getCancelReason());
        }
        if (this.getCancelReason() != null) {
            return true;
        }
        boolean bl2 = this.navigator.update();
        if (this.bip.a(this.bio.getLocation(), this.biq)) {
            this.stop();
            return true;
        }
        if (this.navigator.getCancelReason() != null) {
            this.setCancelReason(this.navigator.getCancelReason());
            return true;
        }
        return bl2;
    }

    static {
        bir = nL.h("6ir1Rg2gg8kTBGJitOS0+Oub7eXL32Gbml0adUU=", 776221346);
        bis = nL.h("7Q==", 1303645368);
    }
}

