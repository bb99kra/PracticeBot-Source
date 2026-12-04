/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.npc.nexus.NexusNavigator$MaceGroundTargetStrategy;
import com.sheldera.practicebot.npc.nexus.NexusNavigatorParameters;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.ug;
import org.bukkit.Location;
import org.bukkit.entity.Player;

final class NexusNavigator
implements uf {
    private final NPC npc;
    private final Navigator delegate;

    NexusNavigator(NPC nPC) {
        this.npc = nPC;
        this.delegate = nPC.jn();
    }

    @Override
    public void cancelNavigation() {
        if (this.delegate.iH()) {
            this.delegate.q(false);
        }
        this.delegate.cancelNavigation();
    }

    @Override
    public ug getDefaultParameters() {
        return new NexusNavigatorParameters(this.delegate.iI());
    }

    @Override
    public ug getLocalParameters() {
        return new NexusNavigatorParameters(this.delegate.iK());
    }

    @Override
    public boolean isNavigating() {
        return this.delegate.isNavigating();
    }

    @Override
    public void setTarget(Location location) {
        this.delegate.setTarget(location);
    }

    @Override
    public void setMaceGroundTarget(Player player) {
        this.delegate.a(navigatorParameters -> new NexusNavigator$MaceGroundTargetStrategy(this.npc.jw(), player, (NavigatorParameters)navigatorParameters));
    }

    @Override
    public boolean isMaceGroundTarget(Player player) {
        NexusNavigator$MaceGroundTargetStrategy nexusNavigator$MaceGroundTargetStrategy;
        PathStrategy pathStrategy = this.delegate.iL();
        return pathStrategy instanceof NexusNavigator$MaceGroundTargetStrategy && (nexusNavigator$MaceGroundTargetStrategy = (NexusNavigator$MaceGroundTargetStrategy)pathStrategy).targets(player);
    }
}

