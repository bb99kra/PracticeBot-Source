/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

public class kz
implements kN {
    @Persist(required=true)
    private List<lh> animations = new ArrayList<lh>();
    @Persist
    private Location at;
    private static final /* synthetic */ String bxa;
    private static final /* synthetic */ String bxb;

    public kz() {
    }

    public kz(Collection<lh> collection, Location location) {
        this.animations = Lists.newArrayList(collection);
        this.at = location;
    }

    @Override
    public String fM() {
        return String.format(bxa, Joiner.on((String)bxb).join(this.animations));
    }

    @Override
    public void g(NPC nPC, Location location) {
        if (!(nPC.jw() instanceof Player)) {
            return;
        }
        if (this.at != null) {
            nPC.a(this.at, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
        Player player = (Player)nPC.jw();
        for (lh lh2 : this.animations) {
            lh2.play(player);
        }
    }

    static {
        bxa = nL.h("VOVHjjoCOukGWn4UtRS6+SDBvK9LHwZ15K8=", 536602713);
        bxb = nL.h("dEU=", 450410237);
    }
}

