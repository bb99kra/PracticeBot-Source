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
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

public class qK
implements CommandExecutor,
TabCompleter {
    private static final String cKP = "practicebot.spawn.normal";
    private static final String cKQ = "practicebot.spawn.cpvp";
    private static final String cKR = "practicebot.spawn.mace";
    private static final String cKS = "practicebot.spawn.cart";
    private static final String cKT = "practicebot.spawn.uhc";
    private final PracticeBotPlugin cKU;

    public qK(PracticeBotPlugin practiceBotPlugin) {
        this.cKU = practiceBotPlugin;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        String string2;
        if (!this.cKU.Bf()) {
            commandSender.sendMessage(this.cKU.Bo());
            return true;
        }
        if (stringArray.length == 0) {
            return this.ad(commandSender);
        }
        return switch (string2 = stringArray[0].toLowerCase(Locale.ROOT)) {
            case "spawn" -> this.a(commandSender, this::l1);
            case "info" -> this.ah(commandSender);
            case "help" -> this.ad(commandSender);
            default -> {
                commandSender.sendMessage(nY.cK("invalid-usage.practicebot"));
                yield true;
            }
        };
    }

    private boolean l1(Player player) {
        if (!this.cKU.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return true;
        }
        if (!this.an((CommandSender)player)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        this.cKU.BH().aK(player);
        return true;
    }

    private boolean ah(CommandSender commandSender) {
        String string = this.cKU.Br() ? nY.cL("info.npc-engine-ready") : nY.cL("info.npc-engine-not-ready");
        List<String> list = nY.f("info.lines", "{version}", this.cKU.getDescription().getVersion(), "{author}", String.join((CharSequence)", ", this.cKU.getDescription().getAuthors()), "{npc_engine_status}", string, "{citizens_status}", string);
        commandSender.sendMessage(nY.cL("info.header"));
        for (String string2 : list) {
            commandSender.sendMessage(string2);
        }
        commandSender.sendMessage(nY.cL("info.footer"));
        return true;
    }

    private boolean ad(CommandSender commandSender) {
        commandSender.sendMessage(nY.cL("help.header"));
        for (String string : nY.cM("help.spawn-commands")) {
            commandSender.sendMessage(string);
        }
        commandSender.sendMessage(nY.cL("help.footer"));
        return true;
    }

    public List<String> onTabComplete(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (!this.cKU.Bf()) {
            return Collections.emptyList();
        }
        if (stringArray.length != 1) {
            return Collections.emptyList();
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.an(commandSender)) {
            this.a(arrayList, "spawn", stringArray[0]);
        }
        this.a(arrayList, "info", stringArray[0]);
        this.a(arrayList, "help", stringArray[0]);
        return arrayList;
    }

    private boolean a(CommandSender commandSender, qL qL2) {
        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage(nY.cL("player-only"));
            return true;
        }
        Player player = (Player)commandSender;
        return qL2.handle(player);
    }

    private boolean ai(CommandSender commandSender) {
        return commandSender.hasPermission(cKP) || commandSender.hasPermission(this.cKU.Bs().yK());
    }

    private boolean aj(CommandSender commandSender) {
        return commandSender.hasPermission(cKQ) || commandSender.hasPermission(this.cKU.Bs().yK());
    }

    private boolean ak(CommandSender commandSender) {
        return commandSender.hasPermission(cKR) || commandSender.hasPermission(this.cKU.Bs().yK());
    }

    private boolean al(CommandSender commandSender) {
        return commandSender.hasPermission(cKS) || commandSender.hasPermission(this.cKU.Bs().yK());
    }

    private boolean am(CommandSender commandSender) {
        return commandSender.hasPermission(cKT) || commandSender.hasPermission(this.cKU.Bs().yK());
    }

    private boolean an(CommandSender commandSender) {
        return this.ai(commandSender) || this.aj(commandSender) || this.ak(commandSender) || this.al(commandSender) || this.am(commandSender);
    }

    private void a(List<String> list, String string, String string2) {
        if (string.toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) {
            list.add(string);
        }
    }
}

