/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.uC;
import org.bukkit.entity.Player;

public class uA {
    private final PracticeBotPlugin dqe;

    public uA(PracticeBotPlugin practiceBotPlugin) {
        this.dqe = practiceBotPlugin;
    }

    public boolean bP(Player player) {
        if (!this.dqe.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return false;
        }
        return true;
    }

    public boolean f(Player player, nN nN2) {
        String string = this.dqe.Bs().yK();
        if (player.hasPermission(string)) {
            return true;
        }
        return switch (nN2) {
            default -> throw new MatchException(null, null);
            case nN.NORMAL -> player.hasPermission("practicebot.spawn.normal");
            case nN.CPVP -> player.hasPermission("practicebot.spawn.cpvp");
            case nN.MACE -> player.hasPermission("practicebot.spawn.mace");
            case nN.CART -> player.hasPermission("practicebot.spawn.cart");
            case nN.UHC -> player.hasPermission("practicebot.spawn.uhc");
            case nN.DUMMY -> false;
        };
    }

    public boolean bQ(Player player) {
        String string = this.dqe.Bs().yK();
        return player.hasPermission(string) || player.hasPermission("practicebot.spawn.normal") || player.hasPermission("practicebot.spawn.cpvp") || player.hasPermission("practicebot.spawn.mace") || player.hasPermission("practicebot.spawn.cart") || player.hasPermission("practicebot.spawn.uhc");
    }

    public uC g(Player player, nN nN2) {
        if (!this.dqe.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return uC.NO_CITIZENS;
        }
        if (!this.f(player, nN2)) {
            player.sendMessage(nY.cK("no-permission"));
            return uC.NO_PERMISSION;
        }
        boolean bl2 = this.dqe.BE().a(player, nN2);
        return bl2 ? uC.SUCCESS : uC.COOLDOWN;
    }

    public boolean bR(Player player) {
        if (!this.dqe.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return false;
        }
        if (!this.bQ(player)) {
            player.sendMessage(nY.cK("no-permission"));
            return false;
        }
        this.dqe.BH().aK(player);
        return true;
    }

    public nN eN(String string) {
        if (string == null) {
            return null;
        }
        return switch (string.toLowerCase()) {
            case "normal" -> nN.NORMAL;
            case "crystal" -> nN.CPVP;
            case "mace" -> nN.MACE;
            case "cart", "cartpvp", "cart_pvp" -> nN.CART;
            case "uhc", "uhcpvp", "uhc_pvp" -> nN.UHC;
            default -> null;
        };
    }
}

