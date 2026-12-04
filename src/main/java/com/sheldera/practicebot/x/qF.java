/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qG;
import com.sheldera.practicebot.x.uD;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

final class qF {
    private final PracticeBotPlugin cKe;

    qF(PracticeBotPlugin practiceBotPlugin) {
        this.cKe = practiceBotPlugin;
    }

    boolean f(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 2 || stringArray[1].equalsIgnoreCase("help")) {
            this.y(commandSender);
            return true;
        }
        return switch (stringArray[1].toLowerCase(Locale.ROOT)) {
            case "get" -> this.ac(commandSender, stringArray);
            case "set" -> this.ad(commandSender, stringArray);
            case "reset" -> this.ae(commandSender, stringArray);
            default -> this.ab(commandSender);
        };
    }

    List<String> h(String[] stringArray) {
        if (stringArray.length == 2) {
            return this.a(List.of("get", "set", "reset"), stringArray[1]);
        }
        if (stringArray.length == 3) {
            ArrayList<String> arrayList = new ArrayList<String>();
            if (stringArray[1].equalsIgnoreCase("reset")) {
                arrayList.add("*");
            }
            Bukkit.getOnlinePlayers().stream().map(Player::getName).forEach(arrayList::add);
            return this.a(arrayList, stringArray[2]);
        }
        if (stringArray.length == 4) {
            ArrayList<String> arrayList = new ArrayList<String>();
            if (stringArray[1].equalsIgnoreCase("reset")) {
                arrayList.add("*");
            }
            arrayList.addAll(this.cKe.BJ().Qy());
            return this.a(arrayList, stringArray[3]);
        }
        if (stringArray.length == 5 && stringArray[1].equalsIgnoreCase("reset") && stringArray[2].equals("*")) {
            return this.a(List.of("confirm"), stringArray[4]);
        }
        return List.of();
    }

    private boolean ac(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 3 || stringArray.length > 4) {
            return this.ab(commandSender);
        }
        qG qG2 = this.dx(stringArray[2]);
        if (qG2 == null) {
            commandSender.sendMessage(nY.d("stats-admin.player-not-found", "{player}", stringArray[2]));
            return true;
        }
        uD uD2 = this.cKe.BK();
        if (stringArray.length == 4) {
            String string2 = this.dw(stringArray[3]);
            if (string2 == null) {
                commandSender.sendMessage(nY.d("stats-admin.template-not-found", "{template}", stringArray[3]));
                return true;
            }
            commandSender.sendMessage(nY.d("stats-admin.value", "{player}", qG2.name(), "{template}", string2, "{amount}", String.valueOf(uD2.f(qG2.uuid(), string2))));
            return true;
        }
        Map<String, Long> map = uD2.bg(qG2.uuid());
        commandSender.sendMessage(nY.d("stats-admin.header", "{player}", qG2.name(), "{count}", String.valueOf(map.size())));
        if (map.isEmpty()) {
            commandSender.sendMessage(nY.cL("stats-admin.none"));
        } else {
            map.forEach((string, l2) -> commandSender.sendMessage(nY.e("stats-admin.entry", "{template}", string, "{amount}", String.valueOf(l2))));
        }
        return true;
    }

    private boolean ad(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length != 5) {
            return this.ab(commandSender);
        }
        qG qG2 = this.dx(stringArray[2]);
        if (qG2 == null) {
            commandSender.sendMessage(nY.d("stats-admin.player-not-found", "{player}", stringArray[2]));
            return true;
        }
        String string = this.dw(stringArray[3]);
        if (string == null) {
            commandSender.sendMessage(nY.d("stats-admin.template-not-found", "{template}", stringArray[3]));
            return true;
        }
        Long l2 = qF.dy(stringArray[4]);
        if (l2 == null) {
            commandSender.sendMessage(nY.cK("stats-admin.invalid-amount"));
            return true;
        }
        this.cKe.BK().a(qG2.uuid(), string, l2);
        commandSender.sendMessage(nY.d("stats-admin.set", "{player}", qG2.name(), "{template}", string, "{amount}", String.valueOf(l2)));
        return true;
    }

    private boolean ae(CommandSender commandSender, String[] stringArray) {
        String string;
        int n2;
        String string2;
        if (stringArray.length < 3 || stringArray.length > 5) {
            return this.ab(commandSender);
        }
        boolean bl2 = stringArray[2].equals("*");
        String string3 = stringArray.length >= 4 ? stringArray[3] : "*";
        boolean bl3 = string3.equals("*");
        if (bl2 && (stringArray.length != 5 || !stringArray[4].equalsIgnoreCase("confirm"))) {
            commandSender.sendMessage(nY.cK("stats-admin.confirm-all"));
            return true;
        }
        String string4 = string2 = bl3 ? null : this.dw(string3);
        if (!bl3 && string2 == null) {
            commandSender.sendMessage(nY.d("stats-admin.template-not-found", "{template}", string3));
            return true;
        }
        uD uD2 = this.cKe.BK();
        if (bl2) {
            n2 = bl3 ? uD2.Os() : uD2.eO(string2);
            string = "*";
        } else {
            qG qG2 = this.dx(stringArray[2]);
            if (qG2 == null) {
                commandSender.sendMessage(nY.d("stats-admin.player-not-found", "{player}", stringArray[2]));
                return true;
            }
            n2 = bl3 ? uD2.bh(qG2.uuid()) : (uD2.g(qG2.uuid(), string2) ? 1 : 0);
            string = qG2.name();
        }
        commandSender.sendMessage(nY.d("stats-admin.reset", "{player}", string, "{template}", bl3 ? "*" : string2, "{count}", String.valueOf(n2)));
        return true;
    }

    private String dw(String string) {
        String string2 = this.cKe.BJ().normalizeTemplateKey(string);
        return this.cKe.BJ().eT(string2) ? string2 : null;
    }

    private qG dx(String string) {
        Player player = Bukkit.getPlayerExact((String)string);
        if (player != null) {
            return new qG(player.getUniqueId(), player.getName());
        }
        try {
            UUID uUID = UUID.fromString(string);
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer((UUID)uUID);
            return new qG(uUID, offlinePlayer.getName() == null ? uUID.toString() : offlinePlayer.getName());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayerIfCached((String)string);
            if (offlinePlayer != null) {
                return new qG(offlinePlayer.getUniqueId(), offlinePlayer.getName() == null ? string : offlinePlayer.getName());
            }
            return null;
        }
    }

    private void y(CommandSender commandSender) {
        commandSender.sendMessage(nY.cK("stats-admin.help-header"));
        nY.cM("stats-admin.help-lines").forEach(arg_0 -> ((CommandSender)commandSender).sendMessage(arg_0));
    }

    private boolean ab(CommandSender commandSender) {
        commandSender.sendMessage(nY.cK("invalid-usage.stats-admin"));
        return true;
    }

    private List<String> a(Collection<String> collection, String string) {
        String string3 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        return collection.stream().filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string3)).toList();
    }

    static Long dy(String string) {
        try {
            long l2 = Long.parseLong(string);
            return l2 >= 0L ? Long.valueOf(l2) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }
}

