/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class kB
implements kN {
    @Persist(required=true)
    private List<String> lines;
    @Persist
    private double radius = -1.0;
    private static final /* synthetic */ String bxr;
    private static final /* synthetic */ String bxs;

    public kB() {
    }

    public kB(double d2, Collection<String> collection) {
        this.radius = d2;
        this.lines = Lists.newArrayList(collection);
    }

    @Override
    public String fM() {
        return String.format(bxr, this.radius, Joiner.on((String)bxs).join(this.lines));
    }

    @Override
    public void g(NPC nPC, Location location) {
        if (!nPC.nv()) {
            return;
        }
        if (this.radius <= 0.0) {
            for (Player player : nPC.jw().getWorld().getPlayers()) {
                for (String string : this.lines) {
                    Messaging.a((CommandSender)player, string);
                }
            }
        } else {
            for (Player player : NexusCoreAPI.ii().a(nPC.jw(), this.radius)) {
                for (String string : this.lines) {
                    Messaging.a((CommandSender)player, string);
                }
            }
        }
    }

    static {
        bxr = nL.h("EHVY2FHSh9BcNocJmfsqhxFx33D90MfV", 1644696647);
        bxs = nL.h("9t8=", -1956793309);
    }
}

