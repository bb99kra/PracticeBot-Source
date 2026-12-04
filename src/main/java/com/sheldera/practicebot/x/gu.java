/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  net.milkbowl.vault.economy.EconomyResponse
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class gu
implements Listener {
    private final Economy aTY;
    private static final /* synthetic */ String aTZ;
    private static final /* synthetic */ String aUa;
    private static final /* synthetic */ String aUb;

    public gu(Economy economy) {
        Objects.requireNonNull(economy, aTZ);
        this.aTY = economy;
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerCreateNPC(PlayerCreateNPCEvent playerCreateNPCEvent) {
        if (!this.aTY.hasAccount((OfflinePlayer)playerCreateNPCEvent.lN()) || playerCreateNPCEvent.lN().hasPermission(aUa)) {
            return;
        }
        double d2 = gw.NPC_COST.asDouble();
        EconomyResponse economyResponse = this.aTY.withdrawPlayer((OfflinePlayer)playerCreateNPCEvent.lN(), d2);
        if (!economyResponse.transactionSuccess()) {
            playerCreateNPCEvent.setCancelled(true);
            playerCreateNPCEvent.h1(economyResponse.errorMessage);
            return;
        }
        String string = this.aTY.format(d2);
        Messaging.b((CommandSender)playerCreateNPCEvent.lN(), aUb, string);
    }

    static {
        aTZ = nL.h("uXO+01MHUBDZ47zWVO+EW0fPnEFZpV0=", 277417497);
        aUa = nL.h("Ca8aNDz1uR55UttE3D+ki6YQpb1Kbp3E", 568623657);
        aUb = nL.h("OAemW/D4ERACPyp9NTLC/PVrkp2XKjk0H4d3PgTwHSY=", -2082013115);
    }
}

