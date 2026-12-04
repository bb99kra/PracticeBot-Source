/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.practicebot.x.ub;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

final class NexusFollowTrait
implements ub {
    private final FollowTrait delegate;
    private final Navigator navigator;

    NexusFollowTrait(FollowTrait followTrait, Navigator navigator) {
        this.delegate = followTrait;
        this.navigator = navigator;
    }

    @Override
    public void follow(Entity entity) {
        if (entity == null) {
            this.navigator.iI().c((Function<Navigator, Location>)null);
        }
        this.delegate.follow(entity);
    }

    @Override
    public Entity getFollowing() {
        return this.delegate.getFollowing();
    }
}

