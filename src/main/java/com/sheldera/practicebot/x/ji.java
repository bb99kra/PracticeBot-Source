/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Doubles
 *  net.milkbowl.vault.economy.Economy
 *  net.milkbowl.vault.economy.EconomyResponse
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Doubles;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.practicebot.x.jh;
import com.sheldera.practicebot.x.nL;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class ji {
    final /* synthetic */ NexusInventoryClickEvent brG;
    final /* synthetic */ jh brH;
    private static final /* synthetic */ String brI;
    private static final /* synthetic */ String brJ;
    private static final /* synthetic */ String brK;

    ji(jh jh2, NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.brG = nexusInventoryClickEvent;
        this.brH = jh2;
        Economy economy = (Economy)Bukkit.getServicesManager().getRegistration(Economy.class).getProvider();
        double d2 = economy.getBalance((OfflinePlayer)((Player)this.brG.getWhoClicked()));
        if (this.brG.isShiftClick()) {
            this.brH.aBH.mq().a(InputMenus.a(brI + this.brH.brn.rc() + brJ, () -> "", string -> {
                Double d2 = Doubles.tryParse((String)string);
                if (d2 == null) {
                    return false;
                }
                if (d2 < 0.0 || d2 > this.brH.brn.rc()) {
                    return false;
                }
                EconomyResponse economyResponse = economy.depositPlayer((OfflinePlayer)((Player)this.brG.getWhoClicked()), d2.doubleValue());
                if (!economyResponse.transactionSuccess()) {
                    return false;
                }
                this.brH.brn.s(this.brH.brn.rc() - d2);
                return true;
            }));
        } else {
            this.brH.aBH.mq().a(InputMenus.a(brK + d2 + brJ, () -> "", string -> {
                Double d2 = Doubles.tryParse((String)string);
                if (d2 == null) {
                    return false;
                }
                if (d2 < 0.0) {
                    return false;
                }
                EconomyResponse economyResponse = economy.withdrawPlayer((OfflinePlayer)((Player)this.brG.getWhoClicked()), d2.doubleValue());
                if (!economyResponse.transactionSuccess()) {
                    return false;
                }
                this.brH.brn.s(this.brH.brn.rc() + d2);
                return true;
            }));
        }
    }

    static {
        brI = nL.h("N5FOKBIv6R56zeD8Oab7ZddAapRMiA==", -1421952527);
        brJ = nL.h("9A==", -152119489);
        brK = nL.h("/3LjSijkf7KaICC1P1VByMq/t6ea", -379942866);
    }
}

