/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.km;
import com.sheldera.practicebot.x.kn;
import com.sheldera.practicebot.x.ko;
import com.sheldera.practicebot.x.kq;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.ky;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class kl
implements ky {
    final Map<kq, Iterable<Vector>> bvB = new HashMap<kq, Iterable<Vector>>();
    @Persist
    boolean cachePaths = gw.DEFAULT_CACHE_WAYPOINT_PATHS.asBoolean();
    ko bvC;
    @Persist
    boolean cycle;
    NPC npc;
    @Persist
    boolean pathfind = true;
    @Persist(value="points", nG=true, nH=kv.class)
    final List<kv> waypoints = new ArrayList<kv>();
    private static final /* synthetic */ String bvD;
    private static final /* synthetic */ String bvE;

    public void f(kv kv2) {
        this.waypoints.add(kv2);
        if (this.bvC != null) {
            this.bvC.rT();
        }
    }

    public boolean rU() {
        return this.cachePaths;
    }

    @Override
    public kw a(CommandSender commandSender, CommandContext commandContext) {
        if (commandContext.a('h')) {
            try {
                if (commandContext.kC() != null) {
                    this.waypoints.add(new kv(commandContext.kC()));
                }
            }
            catch (CommandException commandException) {
                Messaging.c(commandSender, commandException.getMessage());
            }
            return null;
        }
        if (commandContext.bz(bvD)) {
            try {
                Location location = commandContext.d0(commandContext.bv(bvD));
                if (location != null) {
                    this.waypoints.add(new kv(location));
                }
            }
            catch (CommandException commandException) {
                Messaging.c(commandSender, commandException.getMessage());
            }
            return null;
        }
        if (commandContext.a('c')) {
            this.waypoints.clear();
            this.bvB.clear();
            return null;
        }
        if (commandContext.a('l')) {
            if (this.waypoints.size() > 0) {
                this.waypoints.remove(this.waypoints.size() - 1);
            }
            return null;
        }
        if (commandContext.a('p')) {
            this.q(!this.iH());
            return null;
        }
        if (commandContext.a('k')) {
            this.cachePaths = !this.cachePaths;
            return null;
        }
        if (commandContext.a('f')) {
            this.pathfind = !this.pathfind;
            return null;
        }
        if (!(commandSender instanceof Player)) {
            Messaging.a(commandSender, bvE, new Object[0]);
            return null;
        }
        return new kn(this, (Player)commandSender);
    }

    public boolean rV() {
        return this.cycle;
    }

    public kv rQ() {
        if (this.bvC != null && this.bvC.bwi != null) {
            return this.bvC.bwi;
        }
        return null;
    }

    @Override
    public boolean iH() {
        return this.bvC == null ? false : this.bvC.iH();
    }

    @Override
    public void load(DataKey dataKey) {
    }

    @Override
    public void onRemove() {
        if (this.bvC == null) {
            return;
        }
        this.bvC.rT();
        this.npc.mW().b(this.bvC);
        this.bvC = null;
    }

    @Override
    public void bx(NPC nPC) {
        this.npc = nPC;
        if (this.bvC == null) {
            this.bvC = new ko(this);
            nPC.mW().a(this.bvC);
        }
    }

    public boolean rW() {
        return this.pathfind;
    }

    @Override
    public void save(DataKey dataKey) {
    }

    public void at(boolean bl2) {
        this.cachePaths = bl2;
        if (this.bvC != null) {
            this.bvC.rT();
        }
    }

    public void au(boolean bl2) {
        this.cycle = bl2;
        if (this.bvC != null) {
            this.bvC.rT();
        }
    }

    public void v(boolean bl2) {
        this.pathfind = bl2;
    }

    @Override
    public void q(boolean bl2) {
        if (this.bvC != null) {
            this.bvC.q(bl2);
        }
    }

    @Override
    public Iterable<kv> rO() {
        return new km(this);
    }

    static {
        bvD = nL.h("n6Y=", 2066136683);
        bvE = nL.h("zMoXOm6twhfutJA8Wk4kH/ee6XDZbHlZyfevDUyvCFsMhyGPNcfWGLi8rvk4", 820933864);
    }
}

