/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

public class qM
implements CommandExecutor,
TabCompleter {
    private final PracticeBotPlugin cKV;
    private static final String cKW = "practicebot.spawn.normal";
    private static final String cKX = "practicebot.spawn.cpvp";
    private static final String cKY = "practicebot.spawn.mace";
    private static final String cKZ = "practicebot.spawn.cart";
    private static final String cLa = "practicebot.spawn.uhc";

    public qM(PracticeBotPlugin practiceBotPlugin) {
        this.cKV = practiceBotPlugin;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage(nY.cL("player-only"));
            return true;
        }
        Player player = (Player)commandSender;
        if (!this.cKV.Bf()) {
            player.sendMessage(this.cKV.Bo());
            return true;
        }
        if (!this.cKV.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return true;
        }
        boolean bl2 = this.ai((CommandSender)player);
        boolean bl3 = this.aj((CommandSender)player);
        boolean bl4 = this.ak((CommandSender)player);
        boolean bl5 = this.al((CommandSender)player);
        boolean bl6 = this.am((CommandSender)player);
        if (!(bl2 || bl3 || bl4 || bl5 || bl6)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length == 0) {
            this.cKV.BH().aK(player);
            return true;
        }
        String string2 = stringArray[0].toLowerCase();
        if (string2.equals("cart") || string2.equals("cartpvp") || string2.equals("cart_pvp")) {
            if (!bl5) {
                player.sendMessage(nY.cK("no-permission"));
                return true;
            }
            return this.cKV.BE().a(player, nN.CART);
        }
        if (string2.equals("uhc") || string2.equals("uhcpvp") || string2.equals("uhc_pvp")) {
            if (!bl6) {
                player.sendMessage(nY.cK("no-permission"));
                return true;
            }
            return this.cKV.BE().a(player, nN.UHC);
        }
        if (string2.equals("normal")) {
            if (!bl2) {
                player.sendMessage(nY.cK("no-permission"));
                return true;
            }
            return this.cKV.BE().a(player, nN.NORMAL);
        }
        if (string2.equals("crystal")) {
            if (!bl3) {
                player.sendMessage(nY.cK("no-permission"));
                return true;
            }
            return this.cKV.BE().a(player, nN.CPVP);
        }
        if (string2.equals("mace")) {
            if (!bl4) {
                player.sendMessage(nY.cK("no-permission"));
                return true;
            }
            return this.cKV.BE().a(player, nN.MACE);
        }
        player.sendMessage(nY.cK("invalid-usage.spawnbot"));
        return true;
    }

    public List<String> onTabComplete(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (stringArray.length != 1) {
            return Collections.emptyList();
        }
        if (!this.cKV.Bf()) {
            return Collections.emptyList();
        }
        String string2 = stringArray[0].toLowerCase();
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.ai(commandSender)) {
            this.a(arrayList, "normal", string2);
        }
        if (this.aj(commandSender)) {
            this.a(arrayList, "crystal", string2);
        }
        if (this.ak(commandSender)) {
            this.a(arrayList, "mace", string2);
        }
        if (this.al(commandSender)) {
            this.a(arrayList, "cart", string2);
        }
        if (this.am(commandSender)) {
            this.a(arrayList, "uhc", string2);
        }
        return arrayList;
    }

    private boolean ai(CommandSender commandSender) {
        return commandSender.hasPermission(cKW) || commandSender.hasPermission(this.cKV.Bs().yK());
    }

    private boolean aj(CommandSender commandSender) {
        return commandSender.hasPermission(cKX) || commandSender.hasPermission(this.cKV.Bs().yK());
    }

    private boolean ak(CommandSender commandSender) {
        return commandSender.hasPermission(cKY) || commandSender.hasPermission(this.cKV.Bs().yK());
    }

    private boolean al(CommandSender commandSender) {
        return commandSender.hasPermission(cKZ) || commandSender.hasPermission(this.cKV.Bs().yK());
    }

    private boolean am(CommandSender commandSender) {
        return commandSender.hasPermission(cLa) || commandSender.hasPermission(this.cKV.Bs().yK());
    }

    private void a(List<String> list, String string, String string2) {
        if (string.startsWith(string2)) {
            list.add(string);
        }
    }
}

