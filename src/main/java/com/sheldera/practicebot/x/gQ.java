/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class gQ
extends gR {
    private final String bfd;
    private final NPC bfe;
    private final Player bff;
    private static final /* synthetic */ String bfg;
    private static final /* synthetic */ String bfh;
    private static final /* synthetic */ String bfi;

    public gQ(Player player, NPC nPC) {
        this.bff = player;
        this.bfe = nPC;
        this.bfd = nPC.nc();
    }

    @Override
    public void pw() {
        Messaging.b((CommandSender)this.bff, bfg, new Object[0]);
    }

    @Override
    public void px() {
        Messaging.b((CommandSender)this.bff, bfh, new Object[0]);
    }

    @EventHandler
    public void onBlockClick(PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getClickedBlock() == null || !playerInteractEvent.getPlayer().equals((Object)this.bff)) {
            return;
        }
        NPC nPC = this.bfe.mS();
        if (!nPC.nc().equals(this.bfd)) {
            nPC.s0(this.bfd);
        }
        if (nPC.nv() && this.bff.isOnline()) {
            Location location = playerInteractEvent.getClickedBlock().getLocation();
            location.setYaw(this.bff.getLocation().getYaw());
            location.setPitch(this.bff.getLocation().getPitch());
            location.getChunk().load();
            nPC.a(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            nPC.l(CurrentLocation.class).setLocation(location);
        }
        Messaging.b((CommandSender)this.bff, bfi, this.bfe.jx());
        playerInteractEvent.setCancelled(true);
    }

    static {
        bfg = nL.h("mN1H9JCZiNp5lKshArJO8l38JAquJy5uidTuGrE=", -2126245960);
        bfh = nL.h("dsoevf901LWj7wr1TkRWMwsQfHpF7OO//UTK", -675005318);
        bfi = nL.h("JIEE1gvj0X5RC2I7z4ohOGTL6sSMlZCX/aMoGYiBHAR1", 1283811515);
    }
}

