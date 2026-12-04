/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sk89q.worldedit.bukkit.BukkitAdapter
 *  com.sk89q.worldguard.WorldGuard
 *  com.sk89q.worldguard.protection.managers.RegionManager
 *  com.sk89q.worldguard.protection.regions.ProtectedRegion
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.ke;
import com.sheldera.practicebot.x.ks;
import com.sheldera.practicebot.x.kw;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

class kt
extends kw {
    boolean bws = false;
    ke<Location> buY = new ke();
    final /* synthetic */ CommandSender bwt;
    final /* synthetic */ ks bwu;
    private static final /* synthetic */ String bwv;
    private static final /* synthetic */ String bww;
    private static final /* synthetic */ String bwx;
    private static final /* synthetic */ String bwy;
    private static final /* synthetic */ String bwz;
    private static final /* synthetic */ String bwA;
    private static final /* synthetic */ String bwB;
    private static final /* synthetic */ String bwC;
    private static final /* synthetic */ String bwD;
    private static final /* synthetic */ String bwE;
    private static final /* synthetic */ String bwF;
    private static final /* synthetic */ String bwG;
    private static final /* synthetic */ String bwH;
    private static final /* synthetic */ String bwI;
    private static final /* synthetic */ String bwJ;
    private static final /* synthetic */ String bwK;
    private static final /* synthetic */ String bwL;
    private static final /* synthetic */ String bwM;
    private static final /* synthetic */ String bwN;
    private static final /* synthetic */ String bwO;
    private static final /* synthetic */ String bwP;

    kt(ks ks2, CommandSender commandSender) {
        this.bwt = commandSender;
        this.bwu = ks2;
    }

    @Override
    public void pw() {
        Messaging.b(this.bwt, bwv, this.bwu.pathfind ? bww : bwx);
        this.bwu.q(true);
    }

    @Override
    public void px() {
        Messaging.b(this.bwt, bwy, new Object[0]);
        this.bws = false;
        this.bwu.q(false);
        this.buY.rM();
    }

    private String r(Location location) {
        return String.format(bwz, location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!asyncPlayerChatEvent.getPlayer().equals((Object)this.bwt)) {
            return;
        }
        String string = asyncPlayerChatEvent.getMessage().toLowerCase();
        if (string.startsWith(bwA) || string.startsWith(bwB)) {
            asyncPlayerChatEvent.setCancelled(true);
            int n2 = 0;
            try {
                n2 = Integer.parseInt(string.split(bwC, 2)[1]);
                if (n2 <= 0) {
                    n2 = 0;
                }
                if (string.startsWith(bwA)) {
                    this.bwu.s(n2, this.bwu.yrange);
                } else {
                    this.bwu.s(this.bwu.xrange, n2);
                }
                this.bwu.sq();
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            NexusCoreAPI.in().i(() -> Messaging.b(this.bwt, bwP, this.bwu.xrange, this.bwu.yrange));
        } else if (string.startsWith(bwD)) {
            asyncPlayerChatEvent.setCancelled(true);
            this.bws = !this.bws;
            NexusCoreAPI.in().i(() -> {
                if (this.bws) {
                    for (Location location : this.bwu.regionCentres) {
                        NexusCoreAPI.in().b(location, () -> {
                            Entity entity = this.buY.a(location, location);
                            entity.setMetadata(bwH, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)location));
                        });
                    }
                    Messaging.b(this.bwt, bwN, new Object[0]);
                } else {
                    this.buY.rM();
                    Messaging.b(this.bwt, bwO, new Object[0]);
                }
            });
        } else if (string.startsWith(bwE)) {
            asyncPlayerChatEvent.setCancelled(true);
            this.bwu.setDelay(SpigotUtil.d1(string.split(bwC)[1]));
            NexusCoreAPI.in().i(() -> Messaging.b(this.bwt, bwM, this.bwu.delay));
        } else if (string.startsWith(bwF)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
                ProtectedRegion protectedRegion = null;
                String string2 = string.replace(bwF, "").trim();
                if (string2.isEmpty()) {
                    this.bwu.bG(null);
                    Messaging.b(this.bwt, bwK, "");
                    return;
                }
                try {
                    RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt((World)this.bwu.npc.nr().getWorld()));
                    protectedRegion = regionManager.getRegion(string2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (protectedRegion == null) {
                    Messaging.a(this.bwt, bwL, new Object[0]);
                    return;
                }
                this.bwu.bG(string2);
                Messaging.b(this.bwt, bwK, string2);
            });
        } else if (string.startsWith(bwG)) {
            asyncPlayerChatEvent.setCancelled(true);
            NexusCoreAPI.in().i(() -> {
                boolean bl2 = this.bwu.pathfind = !this.bwu.pathfind;
                if (this.bwu.bwp != null) {
                    this.bwu.bwp.v(this.bwu.pathfind);
                }
                this.pw();
            });
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (!playerInteractEvent.getPlayer().equals((Object)this.bwt) || playerInteractEvent.getAction() == Action.PHYSICAL || !this.bwu.npc.nv() || !this.bws || playerInteractEvent.getPlayer().getWorld() != this.bwu.npc.jw().getWorld() || lp.c(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK || playerInteractEvent.getAction() == Action.LEFT_CLICK_AIR) {
            if (playerInteractEvent.getClickedBlock() == null) {
                return;
            }
            playerInteractEvent.setCancelled(true);
            Location location = playerInteractEvent.getClickedBlock().getLocation().add(0.0, 1.0, 0.0);
            if (!this.bwu.regionCentres.contains(location)) {
                this.bwu.regionCentres.add(location);
                Entity entity = this.buY.a(location, location);
                entity.setMetadata(bwH, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)location));
                Messaging.b(this.bwt, bwI, this.r(location), this.bwu.regionCentres.size());
                this.bwu.sq();
            }
        }
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        if (!this.bwt.equals((Object)playerInteractEntityEvent.getPlayer()) || !this.bws || lp.a(playerInteractEntityEvent) || !playerInteractEntityEvent.getRightClicked().hasMetadata(bwH)) {
            return;
        }
        this.bwu.regionCentres.remove(((MetadataValue)playerInteractEntityEvent.getRightClicked().getMetadata(bwH).get(0)).value());
        this.buY.an((Location)((MetadataValue)playerInteractEntityEvent.getRightClicked().getMetadata(bwH).get(0)).value());
        Messaging.b(this.bwt, bwJ, this.r((Location)((MetadataValue)playerInteractEntityEvent.getRightClicked().getMetadata(bwH).get(0)).value()), this.bwu.regionCentres.size());
        this.bwu.sq();
    }

    static {
        bwv = nL.h("OQnVhMUlc6NIrTEEVkWpNU1yKJabx0BG5QoBbVqRh9WTPg/hSVa/", -37112378);
        bww = nL.h("Exx4NY6pRA==", -2041700859);
        bwx = nL.h("V0p3ci4=", -1720699958);
        bwy = nL.h("rzu4UpbFqcjV8Pk+v7oP9Z2q6ShrQFnOKlhcbD2kCkc0rpK42g==", 433778008);
        bwz = nL.h("G83cRyNC5XVBH+PDg4GeVAFD9tiykA==", -577852261);
        bwA = nL.h("ikTKOm3Y", -1575541104);
        bwB = nL.h("iKd469f9", -169266604);
        bwC = nL.h("fw==", 503563970);
        bwD = nL.h("RYX5Ask32Q==", -66427121);
        bwE = nL.h("AVinwKE=", 1285031360);
        bwF = nL.h("UxUhKyKw9/EE8b/DvNiE7g==", -214174879);
        bwG = nL.h("Aq5SEE3A1v0=", -688723714);
        bwH = nL.h("ar+s6bMuPRdv6zqf", -1427925830);
        bwI = nL.h("ANFYtAn5rsbm+PWQl13phKgTi9aBJW8hxVaq+a/tZHupJ88Wb5fEIG5clixp1w==", 1236061590);
        bwJ = nL.h("U/tSmGOBlPCySg/lqsJWXCwUjqBdimDitRL6/5J4ZakSkr15TS3buuI3wlroscxd", -1464520352);
        bwK = nL.h("Jx39B3bEAOES8OUZz4g0RkY0iqoCuC/Sjy2eaiBmUo1z0xk/ob6Lsgy/Z10tEI5RBRn0MMiSxA==", -115712254);
        bwL = nL.h("3MC6RlKOWYo/jjU2No06r1H0ok5Bsfikxn2XaMZ5cdsOGoSzLcPs4ezu01kgnr/tyQpqE2mBACwJlPYleg==", 1666297155);
        bwM = nL.h("q08IN4CYfelBeytuCQeREshib4t4Y5/z55fLZhoQJF/LSBKjVHByK5SrNg==", -678057018);
        bwN = nL.h("Lq7s4S23STRflo5HUEC0OFjoLjiuYPGmG7itBOZmHj81IocZB61yJKt416qQ4r6NUg==", -1813369737);
        bwO = nL.h("GGb7AexEMkmEQwwodASY2w0UP8tFOotC+pkgLhfjqLDNilEr5tb8/sw/VMu0S9Kzs8WGSbzq", 1933436390);
        bwP = nL.h("rRA2kG8lBJgsV5Zw1GNqcHNbGD6beb+8XsP6IT0CBTADGeiQOsuFA0MGVA==", -667010448);
    }
}

