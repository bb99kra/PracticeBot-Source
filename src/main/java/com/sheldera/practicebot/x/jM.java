/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.economy.Economy
 *  net.milkbowl.vault.economy.EconomyResponse
 *  net.milkbowl.vault.economy.EconomyResponse$ResponseType
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jM
extends jO {
    @Persist
    public double money;
    private static final /* synthetic */ String btq;
    private static final /* synthetic */ String btr;
    private static final /* synthetic */ String bts;
    private static final /* synthetic */ String btt;
    private static final /* synthetic */ String btu;
    private static final /* synthetic */ String btv;

    public jM() {
    }

    public jM(double d2) {
        this.money = d2;
    }

    @Override
    public String qF() {
        Economy economy = jM.ru();
        return economy == null ? String.format(btq, this.money) : economy.format(this.money);
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        if (!(entity instanceof Player) || this.money <= 0.0) {
            return -1;
        }
        Economy economy = jM.ru();
        if (economy == null) {
            return 0;
        }
        return (int)Math.floor(economy.getBalance((OfflinePlayer)((Player)entity)) / this.money);
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (this.money <= 0.0) {
            return jQ.rA();
        }
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Economy economy = jM.ru();
        if (economy == null) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        double d2 = this.money * (double)n2;
        return jQ.a(() -> jj2.rf() || jj2.rc() - d2 >= 0.0, () -> {
            EconomyResponse economyResponse = economy.depositPlayer((OfflinePlayer)player, d2);
            if (economyResponse != null && (economyResponse.type == EconomyResponse.ResponseType.FAILURE || economyResponse.type == EconomyResponse.ResponseType.NOT_IMPLEMENTED)) {
                Messaging.f(btr, d2, bts, player, btt, economyResponse.errorMessage);
            } else {
                jj2.s(jj2.rc() - d2);
            }
        }, () -> {
            EconomyResponse economyResponse = economy.withdrawPlayer((OfflinePlayer)player, d2);
            if (economyResponse != null && (economyResponse.type == EconomyResponse.ResponseType.FAILURE || economyResponse.type == EconomyResponse.ResponseType.NOT_IMPLEMENTED)) {
                Messaging.f(btu, d2, btv, player, btt, economyResponse.errorMessage);
            } else {
                jj2.s(jj2.rc() + d2);
            }
        });
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (this.money <= 0.0) {
            return jQ.rA();
        }
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Economy economy = jM.ru();
        if (economy == null) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        double d2 = this.money * (double)n2;
        return jQ.a(() -> economy.has((OfflinePlayer)player, d2), () -> {
            EconomyResponse economyResponse = economy.withdrawPlayer((OfflinePlayer)player, d2);
            if (economyResponse != null && (economyResponse.type == EconomyResponse.ResponseType.FAILURE || economyResponse.type == EconomyResponse.ResponseType.NOT_IMPLEMENTED)) {
                Messaging.f(btu, d2, btv, player, btt, economyResponse.errorMessage);
            } else {
                jj2.s(jj2.rc() + d2);
            }
        }, () -> {
            EconomyResponse economyResponse = economy.depositPlayer((OfflinePlayer)player, d2);
            if (economyResponse != null && (economyResponse.type == EconomyResponse.ResponseType.FAILURE || economyResponse.type == EconomyResponse.ResponseType.NOT_IMPLEMENTED)) {
                Messaging.f(btr, d2, bts, player, btt, economyResponse.errorMessage);
            } else {
                jj2.s(jj2.rc() - d2);
            }
        });
    }

    private static Economy ru() {
        try {
            return Bukkit.getServicesManager().getRegistration(Economy.class) == null ? null : (Economy)Bukkit.getServicesManager().getRegistration(Economy.class).getProvider();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    static {
        btq = nL.h("su/odA==", -1371522462);
        btr = nL.h("zIhGpoqYKsVetzS134LlUGs=", -402341818);
        bts = nL.h("+/g=", 406168794);
        btt = nL.h("PK5NADYgeAF4Nk1u", 1974535321);
        btu = nL.h("fsUIyWFuMbtFdkHvQasUfI4/", -1159314772);
        btv = nL.h("HJkCnw==", -187279697);
    }
}

