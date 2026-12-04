/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.conversations.Conversation
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.kM;
import com.sheldera.practicebot.x.ke;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

class kn
extends kw {
    Conversation buX;
    boolean bvG = true;
    ke<kv> buY;
    private final Player bvH;
    private kv bvI;
    private boolean bvJ = true;
    final /* synthetic */ kl bvK;
    private static final /* synthetic */ String bvL;
    private static final /* synthetic */ String bvM;
    private static final /* synthetic */ String bvN;
    private static final /* synthetic */ String bvO;
    private static final /* synthetic */ String bvP;
    private static final /* synthetic */ String bvQ;
    private static final /* synthetic */ String bvR;
    private static final /* synthetic */ String bvS;
    private static final /* synthetic */ String bvT;
    private static final /* synthetic */ String bvU;
    private static final /* synthetic */ String bvV;
    private static final /* synthetic */ String bvW;
    private static final /* synthetic */ String bvX;
    private static final /* synthetic */ String bvY;
    private static final /* synthetic */ String bvZ;
    private static final /* synthetic */ String bwa;
    private static final /* synthetic */ String bwb;
    private static final /* synthetic */ String bwc;
    private static final /* synthetic */ String bwd;
    private static final /* synthetic */ String bwe;
    private static final /* synthetic */ String bwf;

    kn(kl kl2, Player player) {
        this.bvK = kl2;
        this.bvH = player;
        this.buY = new ke();
    }

    private void q(Location location) {
        kv kv2 = new kv(location);
        int n2 = this.bvK.waypoints.size();
        if (this.bvK.waypoints.indexOf(this.bvI) != -1) {
            n2 = this.bvK.waypoints.indexOf(this.bvI);
            this.bvK.waypoints.add(n2, kv2);
        } else {
            this.bvK.waypoints.add(kv2);
        }
        if (this.bvJ) {
            this.buY.a(kv2, kv2.getLocation().clone());
        }
        Messaging.b((CommandSender)this.bvH, bvL, this.r(location), this.bvK.waypoints.size());
    }

    @Override
    public void pw() {
        Messaging.b((CommandSender)this.bvH, bvM, new Object[0]);
        if (this.bvJ) {
            this.rP();
        }
    }

    private void rY() {
        this.bvK.waypoints.clear();
        this.sa();
        this.buY.rM();
        Messaging.b((CommandSender)this.bvH, bvN, new Object[0]);
    }

    private void rP() {
        for (int i2 = 0; i2 < this.bvK.waypoints.size(); ++i2) {
            this.buY.a(this.bvK.waypoints.get(i2), this.bvK.waypoints.get(i2).getLocation());
        }
    }

    @Override
    public void px() {
        if (!this.bvG) {
            return;
        }
        this.bvG = false;
        if (this.buX != null) {
            this.buX.abandon();
        }
        Messaging.b((CommandSender)this.bvH, bvO, new Object[0]);
        this.buY.rM();
    }

    private String r(Location location) {
        return String.format(bvP, location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }

    @Override
    public kv rQ() {
        if (this.bvK.waypoints.size() == 0 || !this.bvG) {
            return null;
        }
        return this.bvI == null ? this.bvK.waypoints.get(this.bvK.waypoints.size() - 1) : this.bvI;
    }

    private Location rZ() {
        if (this.bvK.waypoints.size() <= 1) {
            return null;
        }
        return this.bvK.waypoints.get(this.bvK.waypoints.size() - 1).getLocation();
    }

    @EventHandler
    public void onNPCDespawn(NPCDespawnEvent nPCDespawnEvent) {
        if (nPCDespawnEvent.getNPC().equals(this.bvK.npc)) {
            gR.s(this.bvH);
        }
    }

    @EventHandler
    public void onNPCRemove(NPCRemoveEvent nPCRemoveEvent) {
        if (nPCRemoveEvent.getNPC().equals(this.bvK.npc)) {
            gR.s(this.bvH);
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!asyncPlayerChatEvent.getPlayer().equals((Object)this.bvH)) {
            return;
        }
        String string = asyncPlayerChatEvent.getMessage();
        if (string.equalsIgnoreCase(bvQ)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), () -> {
                this.buX = kM.a(this.bvH, this);
                this.buX.addConversationAbandonedListener(conversationAbandonedEvent -> {
                    this.bvK.q(false);
                    this.buX = null;
                });
                this.bvK.q(true);
            });
        } else if (string.equalsIgnoreCase(bvR)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), this::rY);
        } else if (string.equalsIgnoreCase(bvS) || string.equalsIgnoreCase(bvT)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), this::rR);
        } else if (string.equalsIgnoreCase(bvU)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), () -> {
                this.bvK.cycle = !this.bvK.cycle;
                Messaging.b((CommandSender)asyncPlayerChatEvent.getPlayer(), this.bvK.cycle ? bwe : bwf, new Object[0]);
            });
        } else if (string.equalsIgnoreCase(bvV)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), () -> {
                this.bvK.pathfind = !this.bvK.pathfind;
                Messaging.b((CommandSender)asyncPlayerChatEvent.getPlayer(), this.bvK.pathfind ? bwc : bwd, new Object[0]);
            });
        } else if (string.equalsIgnoreCase(bvW)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().b((Entity)asyncPlayerChatEvent.getPlayer(), () -> this.q(this.bvH.getLocation()));
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (!playerInteractEvent.getPlayer().equals((Object)this.bvH) || playerInteractEvent.getAction() == Action.PHYSICAL || !this.bvK.npc.nv() || playerInteractEvent.getPlayer().getWorld() != this.bvK.npc.jw().getWorld() || lp.c(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK || playerInteractEvent.getAction() == Action.LEFT_CLICK_AIR) {
            double d2;
            double d3;
            if (playerInteractEvent.getClickedBlock() == null) {
                return;
            }
            playerInteractEvent.setCancelled(true);
            Location location = playerInteractEvent.getClickedBlock().getLocation().add(0.0, 1.0, 0.0);
            Location location2 = this.rZ();
            if (location2 != null && location2.getWorld() == location.getWorld() && (d3 = location.distance(location2)) > (d2 = (double)this.bvK.npc.jn().iI().jf())) {
                Messaging.a((CommandSender)this.bvH, bvX, d3, d2, ChatColor.RED);
                return;
            }
            this.q(location);
        } else if (this.bvK.waypoints.size() > 0 && !playerInteractEvent.getPlayer().isSneaking()) {
            playerInteractEvent.setCancelled(true);
            kv kv2 = this.aM(this.bvK.waypoints.size() - 1);
            if (kv2.equals(this.bvI)) {
                this.bvI = null;
            }
            Messaging.b((CommandSender)this.bvH, bvY, this.bvK.waypoints.size());
        }
        this.sa();
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        if (!this.bvH.equals((Object)playerInteractEntityEvent.getPlayer()) || !this.bvJ || lp.a(playerInteractEntityEvent)) {
            return;
        }
        int n2 = -1;
        double d2 = Double.MAX_VALUE;
        for (int i2 = 0; i2 < this.bvK.waypoints.size(); ++i2) {
            kv kv2 = this.bvK.waypoints.get(i2);
            double d3 = kv2.getLocation().distanceSquared(playerInteractEntityEvent.getRightClicked().getLocation().add(0.0, -1.0, 0.0));
            if (!(d2 > d3)) continue;
            d2 = d3;
            n2 = i2;
        }
        if (n2 == -1) {
            return;
        }
        if (this.bvI != null && this.bvK.waypoints.get(n2) == this.bvI) {
            this.aM(n2);
            Messaging.b((CommandSender)this.bvH, bvY, this.bvK.waypoints.size());
            return;
        }
        this.bvI = this.bvK.waypoints.get(n2);
        Messaging.b((CommandSender)this.bvH, bvZ, this.r(this.bvI.getLocation()));
    }

    private void sa() {
        if (this.bvK.bvC != null) {
            this.bvK.bvC.rT();
        }
        if (this.buX != null && this.rQ() != null) {
            this.rQ().q((CommandSender)this.bvH);
        }
    }

    private kv aM(int n2) {
        kv kv2 = this.bvK.waypoints.remove(n2);
        if (this.bvJ) {
            this.buY.an(kv2);
        }
        if (kv2 == this.bvI) {
            this.bvI = null;
        }
        return kv2;
    }

    private void rR() {
        boolean bl2 = this.bvJ = !this.bvJ;
        if (this.bvJ) {
            this.rP();
            Messaging.b((CommandSender)this.bvH, bwa, new Object[0]);
        } else {
            this.buY.rM();
            Messaging.b((CommandSender)this.bvH, bwb, new Object[0]);
        }
    }

    static {
        bvL = nL.h("ZWyaTvU9RmcwnHTy6DgkKS64z47LCuZDhArJ/4p8YqHyYULXsnuaiq4zsrdWHcAn", -2099892776);
        bvM = nL.h("/pmtGBR1+FKPs8zrBkq3Z7tz8DAy5K1trkb6d04dJbJ4H0Lt9sJq", 1960337265);
        bvN = nL.h("X4qLa8UC94rZikphg0tvc4HEcE9X9Q+blNuHgtfnZEAfVX8Lo2pYRnzudcrndsg96lPf", 2033187120);
        bvO = nL.h("YS7d6tZz9qUiE33Ah7ZvgUx4nt26tSuGooRlMXJzJtAmIxboCw==", 1180883558);
        bvP = nL.h("LKtdz9FfV+OD+g1P4nW2sJaa2MNi3g==", -711225632);
        bvQ = nL.h("MAQGlUAwuw4=", -1068629581);
        bvR = nL.h("VMXwdLI=", 2100764163);
        bvS = nL.h("+iwWiKstlEcRtaM=", -462809494);
        bvT = nL.h("X0k0tmghkw==", 1018127289);
        bvU = nL.h("pbxgA8o=", 279770028);
        bvV = nL.h("zZmJzmmnUOI=", -150688708);
        bvW = nL.h("4MTvBQ==", -382030941);
        bvX = nL.h("zsJTYgD7zH4kc4ezSV92sF95IazwYyMG4XpuFbfhx7uolo0o6YdmTCba6Iu4idZA", 1395194008);
        bvY = nL.h("tiuYwx2r9lXbqVeytWmsWDk16nalNtYddXdSU3T+iZRf7qZWIsCj/wsR8uxNxGUjHDM=", -964531916);
        bvZ = nL.h("x+dvvdzPEATZOxG9IWzGBRoBaWiei5hMwDzcTVvhuI9CHs21YIEgK6JhKTi3BDV5ZtPN", -1856627615);
        bwa = nL.h("0VNlID5PNF+rwFEKRtang/ZRgLgLHnEcJfBSB6EmwJMFC9dcR55SV2+ILwCKCQmlEw==", -1023741610);
        bwb = nL.h("Xn5wKhxHWibxglAHSbLgvlocPmKtdnVJz8r57WqBLQE7YSyaltAe1nFsdVWLGTj6bBw/DAo=", 1742692025);
        bwc = nL.h("HcY517dhJnMJJqVTty+cLnCdLR6E3bNnNVO6QvOXUO8g6GoxGgY6TmeSQmk0CA==", -352284391);
        bwd = nL.h("iYo0XmiaZHZlAoIVjllbC5/PjtnUpXo06jaj3bgZJBkuyYU5qNIjFCKLLx544Xqk", 2136963427);
        bwe = nL.h("y6H47cfDXrrd92Zx63jP4neoqI833xrt03HbwD+jhOxQQn9aGHXN09KoJw==", -1673290556);
        bwf = nL.h("Gu7DOvNoHzlUTsb66+kBJuQmQh43SH8uKsP2XuWdoYER8PuYHMrkgl58+7Bv", 2076660510);
    }
}

