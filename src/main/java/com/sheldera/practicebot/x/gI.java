/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.ChunkBlockSource;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kx;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Requirements(kP=true, kQ=true)
public class gI {
    private static final /* synthetic */ String beE;
    private static final /* synthetic */ String beF;
    private static final /* synthetic */ String beG;
    private static final /* synthetic */ String beH;
    private static final /* synthetic */ String beI;
    private static final /* synthetic */ String beJ;
    private static final /* synthetic */ String beK;

    @Command(km={"waypoints", "wp"}, kv="add [x] [y] [z] (world) (--index idx)", kn="", ks={"add"}, kr=4, kq=5, fO="nexusnpc.waypoints.add")
    public void c(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"index"}) Integer n2) {
        World world;
        kx kx2 = nPC.l(Waypoints.class).getCurrentProvider();
        if (!(kx2 instanceof kl)) {
            throw new CommandException();
        }
        List list = (List)((kl)kx2).rO();
        World world2 = world = commandContext.ky() > 4 ? Bukkit.getWorld((String)commandContext.getString(4)) : nPC.nr().getWorld();
        if (world == null) {
            throw new CommandException(beE);
        }
        Location location = new Location(world, (double)commandContext.D(1), (double)commandContext.D(2), (double)commandContext.D(3));
        if (n2 == null) {
            n2 = list.size();
        }
        if (n2 > list.size() || n2 < 0) {
            throw new CommandException(beF + list.size());
        }
        list.add(n2, new kv(location));
        Messaging.b(commandSender, beG, lp.x(location), n2);
    }

    @Command(km={"waypoints", "wp"}, kv="hpa", kn="", ks={"hpa"}, kr=1, kq=1, fO="nexusnpc.admin")
    public void am(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        if (commandSender.isOp()) {
            HPAGraph hPAGraph = new HPAGraph(new ChunkBlockSource(nPC.nr(), 16.0f), nPC.nr().getBlockX(), nPC.nr().getBlockY(), nPC.nr().getBlockZ());
            hPAGraph.ab(nPC.nr().getBlockX(), nPC.nr().getBlockZ());
            System.out.println(hPAGraph.b(nPC.nr(), ((Player)commandSender).getLocation()));
        }
    }

    @Command(km={"waypoints", "wp"}, kv="provider [provider name]", kn="", ks={"provider"}, kr=1, kq=2, fO="nexusnpc.waypoints.provider")
    public void an(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        boolean bl2;
        Waypoints waypoints = nPC.l(Waypoints.class);
        if (commandContext.ky() == 1) {
            Messaging.b(commandSender, beH, waypoints.getCurrentProviderName());
            waypoints.describeProviders(commandSender);
            return;
        }
        if (commandSender instanceof Player && gR.r((Player)commandSender)) {
            gR.s((Player)commandSender);
        }
        if (!(bl2 = waypoints.setWaypointProvider(commandContext.getString(1)))) {
            throw new CommandException(beI);
        }
        Messaging.b(commandSender, beJ, commandContext.getString(1));
    }

    @Command(km={"waypoints", "wp"}, kv="remove (x y z world) (--index idx)", kn="", ks={"remove"}, kr=1, kq=5, fO="nexusnpc.waypoints.remove")
    public void d(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"index"}) Integer n2) {
        kx kx2 = nPC.l(Waypoints.class).getCurrentProvider();
        if (!(kx2 instanceof kl)) {
            throw new CommandException();
        }
        List list = (List)((kl)kx2).rO();
        if (n2 != null && n2 >= 0 && n2 < list.size()) {
            list.remove(n2);
            Messaging.b(commandSender, beK, n2);
        } else {
            World world;
            if (commandContext.ky() < 4) {
                throw new CommandUsageException();
            }
            World world2 = world = commandContext.ky() > 4 ? Bukkit.getWorld((String)commandContext.getString(4)) : nPC.nr().getWorld();
            if (world == null) {
                throw new CommandException(beE);
            }
            Location location = new Location(world, (double)commandContext.D(1), (double)commandContext.D(2), (double)commandContext.D(3));
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                kv kv2 = (kv)iterator.next();
                if (!kv2.getLocation().equals((Object)location)) continue;
                iterator.remove();
            }
            Messaging.b(commandSender, beK, lp.x(location));
        }
    }

    static {
        beE = nL.h("uA7L9AuaQTXUYWdI1B3vQ4hNesVa6ccwDEDqRk8dtfoLLXROt9E=", 1242777958);
        beF = nL.h("83qRCiQ7A54trY6sdVeGThLTja26m1QZ6/XZBLdQvgdifFtSY9mU", -116309429);
        beG = nL.h("ZY9AhBkihgoTKV8y+mzANW6eKvn1WWoYVycd21+H+6rv+8dZyrB77m+2iGTnmA==", 1139258530);
        beH = nL.h("fmkMG/S92mBrbH6wBkvjgZACsIAFWBb7Tpem3FBMv3rmfQlT6pFpOqgbiIU=", -753947942);
        beI = nL.h("VUKbxGCIMqwecE8n96I1IyzC6w==", -2062889153);
        beJ = nL.h("Fmfpa8B6dFsx82DLgRpk1ttNo3PGAUxvWnINBE/vB/lPdnV8DhiRkQ==", -2066697221);
        beK = nL.h("Bj58PsmAvMvdzwGLk9j6Mju9OmmjyErwb6WGv0Me6pkR6HJs0aVOKdnlO6A=", -1217395618);
    }
}

