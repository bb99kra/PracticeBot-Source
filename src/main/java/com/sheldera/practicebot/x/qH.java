/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerCommandSendEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.oj;
import com.sheldera.practicebot.x.om;
import com.sheldera.practicebot.x.op;
import com.sheldera.practicebot.x.qB;
import com.sheldera.practicebot.x.qF;
import com.sheldera.practicebot.x.qI;
import com.sheldera.practicebot.x.qJ;
import com.sheldera.practicebot.x.qN;
import com.sheldera.practicebot.x.qO;
import com.sheldera.practicebot.x.qs;
import com.sheldera.practicebot.x.qy;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uT;
import com.sheldera.practicebot.x.uU;
import com.sheldera.practicebot.x.ud;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandSendEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;

public class qH
implements CommandExecutor,
TabCompleter,
Listener {
    private static final String cKh = "practicebot.admin";
    private static final String cKi = "practicebot.admin.license";
    private static final String cKj = "practicebot.admin.status";
    private static final String cKk = "practicebot.admin.trim";
    private static final String cKl = "practicebot.admin.egui";
    private static final String cKm = "practicebot.admin.config";
    private static final String cKn = "practicebot.admin.bot";
    private static final String cKo = "practicebot.admin.reload";
    private static final String cKp = "practicebot.admin.cleanup";
    private static final String cKq = "practicebot.admin.stats";
    private static final String cKr = "practicebot.admin.template.spawn";
    private static final String cKs = "practicebot.admin.despawn";
    private static final String cKt = "practicebot.admin.template.create";
    private static final String cKu = "practicebot.admin.template.edit";
    private static final String cKv = "practicebot.admin.template.cancel";
    private static final String cKw = "practicebot.admin.template.delete";
    private static final String cKx = "practicebot.admin.template.list";
    private static final String cKy = "practicebot.admin.template.info";
    private static final String cKz = "practicebot.admin.template.clone";
    private static final String cKA = "practicebot.admin.template.validate";
    private static final String cKB = "practicebot.admin.template.despawn";
    private static final int cKC = 8;
    private static final int cKD = 48;
    private static final int cKE = 8;
    private static final long cKF = 30000L;
    private static final int[] cKG = new int[]{0, 1, -1, 2, -2, 3, -3, 4, -4};
    private final PracticeBotPlugin cKH;
    private final qB cKI;
    private final qs cKJ;
    private final qF cKK;
    private final qy cKL;
    private final Map<UUID, UUID> cKM = new ConcurrentHashMap<UUID, UUID>();

    public qH(PracticeBotPlugin practiceBotPlugin) {
        this.cKH = practiceBotPlugin;
        this.cKI = new qB(practiceBotPlugin.Bs());
        this.cKJ = new qs(practiceBotPlugin);
        this.cKK = new qF(practiceBotPlugin);
        this.cKL = new qy(practiceBotPlugin);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (!this.ag(commandSender)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length == 0) {
            if (!this.cKH.Bf()) {
                return this.af(commandSender, new String[]{"license"});
            }
            return this.ad(commandSender);
        }
        String string2 = stringArray[0].toLowerCase(Locale.ROOT);
        if (string2.equals("license")) {
            return this.af(commandSender, stringArray);
        }
        if (string2.equals("status")) {
            return this.ag(commandSender, stringArray);
        }
        if (!this.cKH.Bf()) {
            commandSender.sendMessage(this.cKH.Bo());
            return true;
        }
        return switch (string2) {
            case "help" -> this.ad(commandSender);
            case "trim", "inventory" -> this.a(commandSender, this::k1);
            case "egui" -> this.a(commandSender, this::l0);
            case "config" -> this.ah(commandSender, stringArray);
            case "bot" -> this.ai(commandSender, stringArray);
            case "stats" -> this.aj(commandSender, stringArray);
            case "cleanup" -> this.ak(commandSender, stringArray);
            case "reload" -> this.al(commandSender, stringArray);
            case "template" -> this.am(commandSender, stringArray);
            case "despawn" -> this.au(commandSender, stringArray);
            default -> {
                commandSender.sendMessage(nY.cK("invalid-usage.practicebot-admin"));
                yield true;
            }
        };
    }

    private boolean af(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKi)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length == 1) {
            String string = this.cKH.Bf() ? "&aVALID" : "&cLOCKED";
            String string2 = this.cKH.Bm() != null ? this.cKH.Bm().zU() : "not_initialized";
            commandSender.sendMessage(nY.d("license-status", "{status}", string, "{last}", string2));
            commandSender.sendMessage(nY.cK("license-usage"));
            return true;
        }
        String string = stringArray[1].toLowerCase(Locale.ROOT);
        if (string.equals("status")) {
            return this.af(commandSender, new String[]{"license"});
        }
        if (string.equals("refresh")) {
            this.cKH.Bm().r(commandSender);
            return true;
        }
        if (string.equals("set")) {
            if (stringArray.length != 3) {
                commandSender.sendMessage(nY.cK("invalid-usage.license-set"));
                return true;
            }
            this.cKH.Bm().j(commandSender, stringArray[2]);
            return true;
        }
        if (string.equals("request")) {
            if (stringArray.length != 2) {
                commandSender.sendMessage(nY.cK("invalid-usage.license"));
                return true;
            }
            this.cKH.Bm().s(commandSender);
            return true;
        }
        if (string.equals("import")) {
            if (stringArray.length != 3) {
                commandSender.sendMessage(nY.cK("invalid-usage.license-import"));
                return true;
            }
            this.cKH.Bm().k(commandSender, stringArray[2]);
            return true;
        }
        commandSender.sendMessage(nY.cK("invalid-usage.license"));
        return true;
    }

    private boolean ag(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKj)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 1) {
            commandSender.sendMessage(nY.cK("invalid-usage.status-admin"));
            return true;
        }
        oj oj2 = this.cKH.BE() == null ? new oj(0, 0, 0, 0, Map.of(), Map.of()) : this.cKH.BE().Cq();
        String string2 = this.cKH.Bm() == null ? "not initialized" : this.cKH.Bm().zU();
        boolean bl2 = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
        boolean bl3 = Arrays.stream(Bukkit.getPluginManager().getPlugins()).map(Plugin::getName).map(string -> string.replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT)).anyMatch(string -> string.contains("angleguard"));
        String string3 = this.cKH.BD() != null && this.cKH.BD().Og() ? "Folia / " + Bukkit.getName() : Bukkit.getName();
        commandSender.sendMessage(nY.cK("status-admin.header"));
        commandSender.sendMessage(nY.e("status-admin.plugin", "{version}", this.cKH.getDescription().getVersion(), "{platform}", string3, "{server}", Bukkit.getMinecraftVersion()));
        commandSender.sendMessage(nY.e("status-admin.license", "{status}", this.cKH.Bf() ? "VALID" : "LOCKED", "{last}", string2));
        commandSender.sendMessage(nY.e("status-admin.engine", "{status}", this.cKH.Br() ? "READY" : "NOT READY", "{debug}", this.cKH.Bq() ? "ON" : "OFF"));
        commandSender.sendMessage(nY.e("status-admin.hooks", "{papi}", bl2 ? "ON" : "OFF", "{anticheat}", bl3 ? "ON" : "OFF"));
        commandSender.sendMessage(nY.e("status-admin.runtime", "{active}", String.valueOf(oj2.CC()), "{controllers}", String.valueOf(oj2.CD()), "{pending}", String.valueOf(oj2.CE()), "{previews}", String.valueOf(oj2.CF())));
        commandSender.sendMessage(nY.e("status-admin.types", "{types}", this.a(oj2)));
        commandSender.sendMessage(nY.e("status-admin.data", "{templates}", String.valueOf(this.cKH.BJ() == null ? 0 : this.cKH.BJ().Qy().size()), "{players}", String.valueOf(this.cKH.BK() == null ? 0 : this.cKH.BK().Ot()), "{counters}", String.valueOf(this.cKH.BK() == null ? 0 : this.cKH.BK().Ou())));
        return true;
    }

    private String a(oj oj2) {
        if (oj2.CG().isEmpty()) {
            return "none";
        }
        return oj2.CG().entrySet().stream().sorted(Map.Entry.comparingByKey()).map(entry -> ((nN)((Object)((Object)entry.getKey()))).name() + "=" + String.valueOf(entry.getValue())).collect(Collectors.joining(", "));
    }

    private boolean ad(CommandSender commandSender) {
        commandSender.sendMessage(nY.cL("help.admin-header"));
        for (String string : nY.cM("help.admin-commands")) {
            commandSender.sendMessage(string);
        }
        commandSender.sendMessage(nY.cL("help.footer"));
        return true;
    }

    private boolean k1(Player player) {
        if (!this.r((CommandSender)player, cKk)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        this.cKH.BH().aM(player);
        return true;
    }

    private boolean l0(Player player) {
        if (!this.r((CommandSender)player, cKl)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        this.cKH.Bu().aC(player);
        return true;
    }

    private boolean ah(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKm)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        return this.cKI.f(commandSender, stringArray);
    }

    private boolean ai(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKn)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        return this.cKJ.f(commandSender, stringArray);
    }

    private boolean aj(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKq)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        return this.cKK.f(commandSender, stringArray);
    }

    private boolean ak(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKp)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        return this.cKL.f(commandSender, stringArray);
    }

    private boolean al(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKo)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length > 2) {
            commandSender.sendMessage(nY.cK("invalid-usage.reload-admin"));
            return true;
        }
        String string = stringArray.length == 2 ? stringArray[1].toLowerCase(Locale.ROOT) : "all";
        try {
            switch (string) {
                case "config": {
                    this.cKH.Bs().rJ();
                    break;
                }
                case "guis": {
                    this.cKH.Bt().LN();
                    break;
                }
                case "templates": {
                    this.cKH.BJ().rJ();
                    break;
                }
                case "messages": {
                    nY.hs();
                    break;
                }
                case "all": {
                    this.cKH.Bs().rJ();
                    nY.hs();
                    this.cKH.Bt().LN();
                    this.cKH.Bc();
                    this.cKH.BJ().rJ();
                    break;
                }
                default: {
                    commandSender.sendMessage(nY.cK("invalid-usage.reload-admin"));
                    return true;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            this.cKH.getLogger().warning("Admin reload failed for '" + string + "': " + runtimeException.getMessage());
            commandSender.sendMessage(nY.d("reload-admin.failed", "{target}", string, "{error}", runtimeException.getClass().getSimpleName()));
            return true;
        }
        commandSender.sendMessage(nY.d("reload-admin.success", "{target}", string));
        return true;
    }

    private boolean am(CommandSender commandSender, String[] stringArray) {
        String string;
        if (stringArray.length < 2) {
            commandSender.sendMessage(nY.cK("invalid-usage.template"));
            return true;
        }
        return switch (string = stringArray[1].toLowerCase(Locale.ROOT)) {
            case "list" -> this.an(commandSender, stringArray);
            case "info" -> this.ao(commandSender, stringArray);
            case "create" -> this.a(commandSender, (Player player) -> this.a(player, stringArray));
            case "edit" -> this.a(commandSender, (Player player) -> this.b(player, stringArray));
            case "cancel" -> this.a(commandSender, (Player player) -> this.c(player, stringArray));
            case "delete" -> this.as(commandSender, stringArray);
            case "clone" -> this.ap(commandSender, stringArray);
            case "validate" -> this.aq(commandSender, stringArray);
            case "despawn" -> this.ar(commandSender, stringArray);
            case "spawn" -> this.at(commandSender, stringArray);
            default -> {
                commandSender.sendMessage(nY.cK("invalid-usage.template"));
                yield true;
            }
        };
    }

    private boolean an(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKx)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length < 2 || stringArray.length > 3) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-list"));
            return true;
        }
        Integer n2 = stringArray.length == 3 ? this.dF(stringArray[2]) : 1;
        if (n2 == null) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-list"));
            return true;
        }
        List list = this.cKH.BJ().Qy().stream().sorted().toList();
        int n3 = 8;
        int n4 = Math.max(1, (list.size() + n3 - 1) / n3);
        int n5 = Math.min(n2, n4);
        int n6 = Math.min((n5 - 1) * n3, list.size());
        int n7 = Math.min(n6 + n3, list.size());
        commandSender.sendMessage(nY.d("template-admin.list-header", "{page}", String.valueOf(n5), "{pages}", String.valueOf(n4), "{total}", String.valueOf(list.size())));
        if (list.isEmpty()) {
            commandSender.sendMessage(nY.cL("template-admin.none"));
        } else {
            for (String string : list.subList(n6, n7)) {
                uH uH2 = this.cKH.BJ().eS(string);
                commandSender.sendMessage(nY.e("template-admin.list-entry", "{key}", string, "{type}", uH2 == null ? "INVALID" : uH2.tp().name(), "{display}", uH2 == null ? "-" : uH2.iA()));
            }
        }
        return true;
    }

    private boolean ao(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKy)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-info"));
            return true;
        }
        uH uH2 = this.cKH.BJ().eS(stringArray[2]);
        if (uH2 == null) {
            commandSender.sendMessage(nY.d("errors.template-not-found", "{template}", stringArray[2]));
            return true;
        }
        commandSender.sendMessage(nY.d("template-admin.info-header", "{key}", uH2.getKey()));
        commandSender.sendMessage(nY.e("template-admin.info-identity", "{name}", uH2.jx(), "{display}", uH2.iA(), "{type}", uH2.tp().name()));
        commandSender.sendMessage(nY.e("template-admin.info-lifecycle", "{target}", uH2.OI().name(), "{death}", uH2.OJ().name(), "{kill}", uH2.OK().name(), "{respawn}", this.bm(uH2.OL()), "{warmup}", this.bm(uH2.OM())));
        uJ uJ2 = uH2.ON();
        commandSender.sendMessage(nY.e("template-admin.info-behavior", "{pvp}", this.F(uJ2.tO()), "{follow}", this.F(uJ2.OY()), "{random}", this.F(uJ2.tY()), "{frozen}", this.F(uJ2.uc()), "{gui}", this.F(uH2.OG())));
        return true;
    }

    private boolean ap(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKz)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 4) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-clone"));
            return true;
        }
        uT uT2 = this.cKH.BJ();
        String string = uT2.normalizeTemplateKey(stringArray[2]);
        String string2 = uT2.normalizeTemplateKey(stringArray[3]);
        if (!uT2.eT(string)) {
            commandSender.sendMessage(nY.d("errors.template-not-found", "{template}", stringArray[2]));
            return true;
        }
        if (!uT2.eV(string2)) {
            commandSender.sendMessage(nY.d("template-editor.invalid-key", "{key}", stringArray[3]));
            return true;
        }
        if (uT2.eT(string2)) {
            commandSender.sendMessage(nY.d("template-admin.clone-exists", "{template}", string2));
            return true;
        }
        if (!uT2.al(string, string2)) {
            commandSender.sendMessage(nY.cK("template-admin.clone-failed"));
            return true;
        }
        commandSender.sendMessage(nY.d("template-admin.cloned", "{source}", string, "{destination}", string2));
        return true;
    }

    private boolean aq(CommandSender commandSender, String[] stringArray) {
        List<Object> list;
        if (!this.r(commandSender, cKA)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-validate"));
            return true;
        }
        uT uT2 = this.cKH.BJ();
        List<Object> list2 = list = stringArray[2].equals("*") ? uT2.Qz().stream().sorted().toList() : List.of(uT2.normalizeTemplateKey(stringArray[2]));
        if (list.isEmpty()) {
            commandSender.sendMessage(nY.cK("template-admin.none"));
            return true;
        }
        int n2 = 0;
        int n3 = 0;
        for (String string2 : list) {
            uU uU2 = uT2.eY(string2);
            if (uU2.Ao()) {
                ++n2;
            } else {
                ++n3;
            }
            commandSender.sendMessage(nY.e(uU2.Ao() ? "template-admin.validation-valid" : "template-admin.validation-invalid", "{template}", string2, "{errors}", String.valueOf(uU2.gq().size()), "{warnings}", String.valueOf(uU2.gr().size())));
            uU2.gq().forEach(string -> commandSender.sendMessage(nY.e("template-admin.validation-error", "{message}", string)));
            uU2.gr().forEach(string -> commandSender.sendMessage(nY.e("template-admin.validation-warning", "{message}", string)));
        }
        commandSender.sendMessage(nY.d("template-admin.validation-summary", "{valid}", String.valueOf(n2), "{invalid}", String.valueOf(n3)));
        return true;
    }

    private boolean ar(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKB)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-despawn"));
            return true;
        }
        String string = this.cKH.BJ().normalizeTemplateKey(stringArray[2]);
        if (!this.cKH.BJ().eT(string)) {
            commandSender.sendMessage(nY.d("errors.template-not-found", "{template}", stringArray[2]));
            return true;
        }
        om om2 = this.cKH.BE().a(string, oi.TEMPLATE_DESPAWN);
        commandSender.sendMessage(nY.d("template-admin.despawned", "{template}", string, "{count}", String.valueOf(om2.CS()), "{respawns}", String.valueOf(om2.CT())));
        return true;
    }

    private boolean a(Player player, String[] stringArray) {
        if (!this.r((CommandSender)player, cKt)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            player.sendMessage(nY.cK("invalid-usage.template-create"));
            return true;
        }
        return this.cKH.BL().r(player, stringArray[2]);
    }

    private boolean b(Player player, String[] stringArray) {
        if (!this.r((CommandSender)player, cKu)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            player.sendMessage(nY.cK("invalid-usage.template-edit"));
            return true;
        }
        return this.cKH.BL().s(player, stringArray[2]);
    }

    private boolean c(Player player, String[] stringArray) {
        if (!this.r((CommandSender)player, cKv)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 2) {
            player.sendMessage(nY.cK("invalid-usage.template-cancel"));
            return true;
        }
        return this.cKH.BL().g(player, true);
    }

    private boolean as(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKw)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (stringArray.length != 3) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-delete"));
            return true;
        }
        return this.cKH.BL().v(commandSender, stringArray[2]);
    }

    private boolean at(CommandSender commandSender, String[] stringArray) {
        Player player;
        boolean bl2;
        if (!this.r(commandSender, cKr)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (!this.cKH.Br()) {
            commandSender.sendMessage(nY.cK("npc-engine-not-ready"));
            return true;
        }
        if (stringArray.length != 3 && stringArray.length != 4 && stringArray.length != 9 && stringArray.length != 10) {
            commandSender.sendMessage(nY.cK("invalid-usage.template-spawn"));
            return true;
        }
        uH uH2 = this.cKH.BJ().eS(stringArray[2]);
        if (uH2 == null) {
            commandSender.sendMessage(nY.d("errors.template-not-found", "{template}", stringArray[2]));
            return true;
        }
        uR uR2 = uH2.OI();
        if (stringArray.length == 4 && stringArray[3].matches("[+-]?\\d+")) {
            if (!(commandSender instanceof Player)) {
                commandSender.sendMessage(nY.cL("player-only"));
                return true;
            }
            Player player2 = (Player)commandSender;
            Integer n2 = qN.dI(stringArray[3]);
            if (n2 == null || !qN.cF(n2)) {
                commandSender.sendMessage(nY.d("errors.template-bulk-amount", "{max}", String.valueOf(500)));
                return true;
            }
            return this.a(player2, uH2, n2);
        }
        if (stringArray.length == 3 || stringArray.length == 4) {
            boolean bl3;
            if (!(commandSender instanceof Player)) {
                commandSender.sendMessage(nY.cK("invalid-usage.template-spawn"));
                return true;
            }
            Player player3 = (Player)commandSender;
            Player player4 = null;
            boolean bl4 = bl3 = stringArray.length == 4;
            if (bl3) {
                if (uR2 == uR.NONE || uR2 == uR.BOT) {
                    commandSender.sendMessage(nY.d("errors.template-target-not-allowed", "{template}", uH2.getKey()));
                    return true;
                }
                player4 = this.dm(stringArray[3]);
                if (player4 == null) {
                    commandSender.sendMessage(nY.d("errors.player-not-found", "{player}", stringArray[3]));
                    return true;
                }
            } else if (uR2 == uR.REQUIRED) {
                player4 = player3;
            }
            if (uR2 == uR.REQUIRED && player4 == null) {
                commandSender.sendMessage(nY.d("errors.template-target-required", "{template}", uH2.getKey()));
                return true;
            }
            Location location = player3.getLocation();
            if (this.cKH.BE().a(uH2, location, player4) == null) {
                commandSender.sendMessage(nY.d("errors.template-spawn-failed", "{template}", uH2.getKey()));
                return true;
            }
            commandSender.sendMessage(nY.d(player4 != null ? "template-spawned-bound" : "template-spawned", "{template}", uH2.getKey(), "{world}", location.getWorld().getName(), "{target}", player4 != null ? player4.getName() : ""));
            return true;
        }
        boolean bl5 = bl2 = stringArray.length == 10;
        if ((uR2 == uR.NONE || uR2 == uR.BOT) && bl2) {
            commandSender.sendMessage(nY.d("errors.template-target-not-allowed", "{template}", uH2.getKey()));
            return true;
        }
        Player player5 = null;
        int n3 = 3;
        if (bl2) {
            player5 = this.dm(stringArray[3]);
            if (player5 == null) {
                commandSender.sendMessage(nY.d("errors.player-not-found", "{player}", stringArray[3]));
                return true;
            }
            n3 = 4;
        } else if (uR2 == uR.REQUIRED) {
            if (commandSender instanceof Player) {
                player5 = player = (Player)commandSender;
            } else {
                commandSender.sendMessage(nY.d("errors.template-target-required", "{template}", uH2.getKey()));
                return true;
            }
        }
        player = this.dl(stringArray[n3]);
        if (player == null) {
            commandSender.sendMessage(nY.d("errors.world-not-found", "{world}", stringArray[n3]));
            return true;
        }
        Double d2 = this.dD(stringArray[n3 + 1]);
        Double d3 = this.dD(stringArray[n3 + 2]);
        Double d4 = this.dD(stringArray[n3 + 3]);
        Float f2 = this.dE(stringArray[n3 + 4]);
        Float f3 = this.dE(stringArray[n3 + 5]);
        if (d2 == null || d3 == null || d4 == null || f2 == null || f3 == null) {
            commandSender.sendMessage(nY.cK("errors.invalid-coordinates"));
            return true;
        }
        Location location = new Location((World)player, d2.doubleValue(), d3.doubleValue(), d4.doubleValue(), f2.floatValue(), f3.floatValue());
        if (!(Double.isFinite(location.getX()) && Double.isFinite(location.getY()) && Double.isFinite(location.getZ()) && Float.isFinite(location.getPitch()) && Float.isFinite(location.getYaw()))) {
            commandSender.sendMessage(nY.cK("errors.invalid-coordinates"));
            return true;
        }
        Player player6 = player5;
        String string = player5 != null ? player5.getName() : "";
        this.cKH.BD().c(location, () -> this.a(uH2, location, player6, commandSender, (World)player, string));
        return true;
    }

    private void q(CommandSender commandSender, String string) {
        if (commandSender instanceof Player) {
            Player player = (Player)commandSender;
            this.cKH.BD().c((Entity)player, () -> player.sendMessage(string));
        } else {
            this.cKH.BD().n(() -> commandSender.sendMessage(string));
        }
    }

    private boolean a(Player player, uH uH2, int n2) {
        ScheduledTask[] scheduledTaskArray;
        Object object;
        Object object2;
        UUID uUID = player.getUniqueId();
        if (this.cKM.containsKey(uUID)) {
            player.sendMessage(nY.cK("errors.template-bulk-active"));
            return true;
        }
        Location location = player.getLocation().clone();
        Player player2 = uH2.OI() == uR.REQUIRED ? player : null;
        HashSet<String> hashSet = new HashSet<String>();
        ArrayList<Location> arrayList = new ArrayList<Location>(n2);
        for (qO qO2 : qN.cG(n2)) {
            object2 = location.clone().add(qO2.x(), 0.0, qO2.z());
            object = this.a((Location)object2, (Set<String>)hashSet);
            if (object == null) continue;
            arrayList.add((Location)object);
        }
        if (arrayList.isEmpty()) {
            player.sendMessage(nY.cK("errors.template-bulk-no-space"));
            return true;
        }
        UUID uUID2 = UUID.randomUUID();
        this.cKM.put(uUID, uUID2);
        player.sendMessage(nY.d("template-bulk-spawn-started", "{amount}", String.valueOf(n2), "{template}", uH2.getKey()));
        int n3 = n2 - arrayList.size();
        object2 = new int[]{0};
        object = new int[]{0};
        int[] nArray = new int[]{n3};
        long[] lArray = new long[]{0L};
        HashMap hashMap = new HashMap();
        scheduledTaskArray = new ScheduledTask[]{this.cKH.BD().b(location, () -> this.a(uUID2, uUID, scheduledTaskArray, hashMap, (int[])object, nArray, player2, arrayList, (int[])object2, hashSet, uH2, lArray, n2), 1L, 1L)};
        return true;
    }

    private boolean ah(Location location) {
        World world = location.getWorld();
        if (world == null) {
            return false;
        }
        int n2 = location.getBlockX();
        int n3 = location.getBlockY();
        int n4 = location.getBlockZ();
        if (n3 <= world.getMinHeight() || n3 + 1 >= world.getMaxHeight()) {
            return false;
        }
        Block block = world.getBlockAt(n2, n3, n4);
        Block block2 = block.getRelative(0, 1, 0);
        Block block3 = block.getRelative(0, -1, 0);
        return world.getWorldBorder().isInside(location) && this.q(block) && this.q(block2) && this.r(block3) && !this.a(world, n2, n3, n4);
    }

    private Location a(Location location, Set<String> set) {
        World world = location.getWorld();
        if (world == null) {
            return null;
        }
        int n2 = location.getBlockX();
        int n3 = location.getBlockY();
        int n4 = location.getBlockZ();
        for (int i2 = 0; i2 <= 8; ++i2) {
            for (int i3 = -i2; i3 <= i2; ++i3) {
                for (int i4 = -i2; i4 <= i2; ++i4) {
                    if (i2 > 0 && Math.max(Math.abs(i3), Math.abs(i4)) != i2) continue;
                    int n5 = n2 + i3;
                    int n6 = n4 + i4;
                    for (int n7 : cKG) {
                        String string;
                        int n8 = n3 + n7;
                        if (n8 <= world.getMinHeight() || n8 + 1 >= world.getMaxHeight() || set.contains(string = this.b(world, n5, n8, n6))) continue;
                        Block block = world.getBlockAt(n5, n8, n6);
                        Block block2 = block.getRelative(0, 1, 0);
                        Block block3 = block.getRelative(0, -1, 0);
                        Location location2 = new Location(world, (double)n5 + 0.5, (double)n8, (double)n6 + 0.5, location.getYaw(), location.getPitch());
                        if (!world.getWorldBorder().isInside(location2) || !this.q(block) || !this.q(block2) || !this.r(block3) || this.a(world, n5, n8, n6)) continue;
                        set.add(string);
                        return location2;
                    }
                }
            }
        }
        return null;
    }

    private boolean a(World world, int n2, int n3, int n4) {
        if (!Bukkit.isOwnedByCurrentRegion((World)world, (int)(n2 >> 4), (int)(n4 >> 4), (int)1)) {
            return true;
        }
        BoundingBox boundingBox = new BoundingBox((double)n2 + 0.2, (double)n3, (double)n4 + 0.2, (double)n2 + 0.8, (double)n3 + 1.8, (double)n4 + 0.8);
        return !world.getNearbyEntities(boundingBox, entity -> entity instanceof Player).isEmpty();
    }

    private String b(World world, int n2, int n3, int n4) {
        return String.valueOf(world.getUID()) + ":" + n2 + ":" + n3 + ":" + n4;
    }

    private boolean q(Block block) {
        Material material = block.getType();
        return block.isPassable() && !block.isLiquid() && material != Material.COBWEB && material != Material.FIRE && material != Material.SOUL_FIRE && material != Material.POWDER_SNOW && material != Material.SWEET_BERRY_BUSH && material != Material.WITHER_ROSE;
    }

    private boolean r(Block block) {
        Material material = block.getType();
        return material.isSolid() && !block.isLiquid() && material != Material.MAGMA_BLOCK && material != Material.CACTUS && material != Material.CAMPFIRE && material != Material.SOUL_CAMPFIRE && material != Material.POINTED_DRIPSTONE;
    }

    private boolean au(CommandSender commandSender, String[] stringArray) {
        if (!this.r(commandSender, cKs)) {
            commandSender.sendMessage(nY.cK("no-permission"));
            return true;
        }
        if (!this.cKH.Br()) {
            commandSender.sendMessage(nY.cK("npc-engine-not-ready"));
            return true;
        }
        if (stringArray.length < 2) {
            commandSender.sendMessage(nY.cK("invalid-usage.despawn"));
            return true;
        }
        World world = this.dl(stringArray[1]);
        if (world == null) {
            commandSender.sendMessage(nY.d("errors.world-not-found", "{world}", stringArray[1]));
            return true;
        }
        if (stringArray.length >= 3) {
            String string = String.join((CharSequence)" ", Arrays.copyOfRange(stringArray, 2, stringArray.length)).trim();
            if (string.isEmpty()) {
                commandSender.sendMessage(nY.cK("invalid-usage.despawn"));
                return true;
            }
            if (!this.cKH.BE().a(world, string, oi.MANUAL)) {
                commandSender.sendMessage(nY.d("errors.bot-not-found-in-world", "{bot}", string, "{world}", world.getName()));
                return true;
            }
            commandSender.sendMessage(nY.d("world-despawned-one", "{world}", world.getName(), "{bot}", string));
            return true;
        }
        op op2 = this.cKH.BE().a(world, oi.MANUAL);
        commandSender.sendMessage(nY.d("world-despawned", "{world}", world.getName(), "{count}", String.valueOf(op2.CS()), "{respawns}", String.valueOf(op2.CT())));
        return true;
    }

    public List<String> onTabComplete(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (!this.ag(commandSender)) {
            return Collections.emptyList();
        }
        if (stringArray.length == 0) {
            return Collections.emptyList();
        }
        String string2 = stringArray[0].toLowerCase(Locale.ROOT);
        if (stringArray.length == 1) {
            ArrayList<String> arrayList = new ArrayList<String>();
            if (this.r(commandSender, cKi)) {
                this.a(arrayList, "license", stringArray[0]);
            }
            if (this.r(commandSender, cKj)) {
                this.a(arrayList, "status", stringArray[0]);
            }
            if (!this.cKH.Bf()) {
                return arrayList;
            }
            if (this.r(commandSender, cKk)) {
                this.a(arrayList, "trim", stringArray[0]);
            }
            if (this.r(commandSender, cKl)) {
                this.a(arrayList, "egui", stringArray[0]);
            }
            if (this.r(commandSender, cKm)) {
                this.a(arrayList, "config", stringArray[0]);
            }
            if (this.r(commandSender, cKn)) {
                this.a(arrayList, "bot", stringArray[0]);
            }
            if (this.r(commandSender, cKq)) {
                this.a(arrayList, "stats", stringArray[0]);
            }
            if (this.r(commandSender, cKp)) {
                this.a(arrayList, "cleanup", stringArray[0]);
            }
            if (this.r(commandSender, cKo)) {
                this.a(arrayList, "reload", stringArray[0]);
            }
            if (this.ae(commandSender)) {
                this.a(arrayList, "template", stringArray[0]);
            }
            if (this.r(commandSender, cKs)) {
                this.a(arrayList, "despawn", stringArray[0]);
            }
            this.a(arrayList, "help", stringArray[0]);
            return arrayList;
        }
        if (string2.equals("license") && this.r(commandSender, cKi)) {
            if (stringArray.length == 2) {
                ArrayList<String> arrayList = new ArrayList<String>();
                this.a(arrayList, "status", stringArray[1]);
                this.a(arrayList, "refresh", stringArray[1]);
                this.a(arrayList, "set", stringArray[1]);
                this.a(arrayList, "request", stringArray[1]);
                this.a(arrayList, "import", stringArray[1]);
                return arrayList;
            }
            return Collections.emptyList();
        }
        if (!this.cKH.Bf()) {
            return Collections.emptyList();
        }
        if (string2.equals("config") && this.r(commandSender, cKm)) {
            return this.cKI.h(stringArray);
        }
        if (string2.equals("bot") && this.r(commandSender, cKn)) {
            return this.cKJ.h(stringArray);
        }
        if (string2.equals("stats") && this.r(commandSender, cKq)) {
            return this.cKK.h(stringArray);
        }
        if (string2.equals("cleanup") && this.r(commandSender, cKp)) {
            return this.cKL.h(stringArray);
        }
        if (string2.equals("reload") && this.r(commandSender, cKo) && stringArray.length == 2) {
            return this.b(List.of("all", "config", "guis", "templates", "messages"), stringArray[1]);
        }
        if (string2.equals("template")) {
            return this.av(commandSender, stringArray);
        }
        if (string2.equals("despawn") && this.r(commandSender, cKs)) {
            if (stringArray.length == 2) {
                return this.dB(stringArray[1]);
            }
            if (stringArray.length >= 3) {
                World world = this.dl(stringArray[1]);
                if (world == null) {
                    return Collections.emptyList();
                }
                String string3 = stringArray[stringArray.length - 1];
                return this.b(world, string3);
            }
        }
        return Collections.emptyList();
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onPlayerCommandSend(PlayerCommandSendEvent playerCommandSendEvent) {
        if (this.ag((CommandSender)playerCommandSendEvent.getPlayer())) {
            return;
        }
        playerCommandSendEvent.getCommands().removeIf(qH::dz);
    }

    static boolean dz(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        return string2.equals("practicebot-admin") || string2.equals("pbadmin") || string2.equals("practicebot:practicebot-admin") || string2.equals("practicebot:pbadmin");
    }

    private List<String> av(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length == 2) {
            ArrayList<String> arrayList = new ArrayList<String>();
            if (this.r(commandSender, cKx)) {
                this.a(arrayList, "list", stringArray[1]);
            }
            if (this.r(commandSender, cKy)) {
                this.a(arrayList, "info", stringArray[1]);
            }
            if (this.r(commandSender, cKt)) {
                this.a(arrayList, "create", stringArray[1]);
            }
            if (this.r(commandSender, cKu)) {
                this.a(arrayList, "edit", stringArray[1]);
            }
            if (this.r(commandSender, cKv)) {
                this.a(arrayList, "cancel", stringArray[1]);
            }
            if (this.r(commandSender, cKw)) {
                this.a(arrayList, "delete", stringArray[1]);
            }
            if (this.r(commandSender, cKz)) {
                this.a(arrayList, "clone", stringArray[1]);
            }
            if (this.r(commandSender, cKA)) {
                this.a(arrayList, "validate", stringArray[1]);
            }
            if (this.r(commandSender, cKB)) {
                this.a(arrayList, "despawn", stringArray[1]);
            }
            if (this.r(commandSender, cKr)) {
                this.a(arrayList, "spawn", stringArray[1]);
            }
            return arrayList;
        }
        String string = stringArray[1].toLowerCase(Locale.ROOT);
        if (string.equals("list") && stringArray.length == 3) {
            return this.b(List.of("1", "2", "3"), stringArray[2]);
        }
        if ((string.equals("edit") || string.equals("delete") || string.equals("spawn") || string.equals("info") || string.equals("clone") || string.equals("despawn")) && stringArray.length == 3) {
            return this.dA(stringArray[2]);
        }
        if (string.equals("validate") && stringArray.length == 3) {
            ArrayList<String> arrayList = new ArrayList<String>(List.of("*"));
            arrayList.addAll(this.cKH.BJ().Qz());
            return this.b(arrayList, stringArray[2]);
        }
        if (string.equals("spawn") && this.r(commandSender, cKr)) {
            return this.k(stringArray);
        }
        return Collections.emptyList();
    }

    private List<String> k(String[] stringArray) {
        int n2;
        if (stringArray.length < 3) {
            return Collections.emptyList();
        }
        uH uH2 = this.cKH.BJ().eS(stringArray[2]);
        if (uH2 == null) {
            return Collections.emptyList();
        }
        boolean bl2 = this.a(uH2, stringArray);
        if (stringArray.length == 4) {
            ArrayList<String> arrayList = new ArrayList<String>();
            this.a(arrayList, "10", stringArray[3]);
            this.a(arrayList, "50", stringArray[3]);
            this.a(arrayList, "100", stringArray[3]);
            this.a(arrayList, "200", stringArray[3]);
            this.a(arrayList, "400", stringArray[3]);
            this.a(arrayList, "500", stringArray[3]);
            if (uH2.OI() == uR.REQUIRED) {
                arrayList.addAll(this.dC(stringArray[3]));
                return arrayList;
            }
            if (uH2.OI() == uR.NONE || uH2.OI() == uR.BOT) {
                arrayList.addAll(this.dB(stringArray[3]));
                return arrayList;
            }
            arrayList.addAll(this.dC(stringArray[3]));
            arrayList.addAll(this.dB(stringArray[3]));
            return arrayList;
        }
        int n3 = n2 = bl2 ? 4 : 3;
        if (stringArray.length == n2 + 1) {
            return this.dB(stringArray[n2]);
        }
        return Collections.emptyList();
    }

    private boolean a(uH uH2, String[] stringArray) {
        if (uH2.OI() == uR.REQUIRED) {
            return true;
        }
        if (uH2.OI() == uR.NONE || uH2.OI() == uR.BOT) {
            return false;
        }
        if (stringArray.length <= 4) {
            return false;
        }
        World world = Bukkit.getWorld((String)stringArray[3]);
        return world == null;
    }

    private boolean ae(CommandSender commandSender) {
        return this.r(commandSender, cKx) || this.r(commandSender, cKy) || this.r(commandSender, cKt) || this.r(commandSender, cKu) || this.r(commandSender, cKv) || this.r(commandSender, cKw) || this.r(commandSender, cKz) || this.r(commandSender, cKA) || this.r(commandSender, cKB) || this.r(commandSender, cKr);
    }

    private List<String> b(List<String> list, String string) {
        return list.stream().filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string.toLowerCase(Locale.ROOT))).toList();
    }

    private List<String> dA(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string2 : this.cKH.BJ().Qy()) {
            this.a(arrayList, string2, string);
        }
        return arrayList;
    }

    private List<String> dB(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (World world : Bukkit.getWorlds()) {
            this.a(arrayList, world.getName(), string);
        }
        return arrayList;
    }

    private List<String> dC(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            this.a(arrayList, player.getName(), string);
        }
        return arrayList;
    }

    private List<String> b(World world, String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string2 : this.cKH.BE().c(world)) {
            this.a(arrayList, string2, string);
        }
        return arrayList;
    }

    private World dl(String string) {
        World world = Bukkit.getWorld((String)string);
        if (world != null) {
            return world;
        }
        for (World world2 : Bukkit.getWorlds()) {
            if (!world2.getName().equalsIgnoreCase(string)) continue;
            return world2;
        }
        return null;
    }

    private Player dm(String string) {
        Player player = Bukkit.getPlayerExact((String)string);
        if (player != null) {
            return player;
        }
        for (Player player2 : Bukkit.getOnlinePlayers()) {
            if (!player2.getName().equalsIgnoreCase(string)) continue;
            return player2;
        }
        return null;
    }

    private Double dD(String string) {
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private Float dE(String string) {
        try {
            return Float.valueOf(Float.parseFloat(string));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private Integer dF(String string) {
        try {
            int n2 = Integer.parseInt(string);
            return n2 > 0 ? Integer.valueOf(n2) : null;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private String bm(long l2) {
        return String.format(Locale.ROOT, "%.2fs", (double)Math.max(0L, l2) / 20.0);
    }

    private String F(boolean bl2) {
        return bl2 ? "yes" : "no";
    }

    private boolean a(CommandSender commandSender, qJ qJ2) {
        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage(nY.cL("player-only"));
            return true;
        }
        Player player = (Player)commandSender;
        return qJ2.handle(player);
    }

    private boolean af(CommandSender commandSender) {
        return !(commandSender instanceof Player) || commandSender.hasPermission(cKh) || commandSender.hasPermission(this.cKH.Bs().yJ());
    }

    private boolean ag(CommandSender commandSender) {
        if (this.af(commandSender)) {
            return true;
        }
        return commandSender.hasPermission(cKi) || commandSender.hasPermission(cKj) || commandSender.hasPermission(cKk) || commandSender.hasPermission(cKl) || commandSender.hasPermission(cKm) || commandSender.hasPermission(cKn) || commandSender.hasPermission(cKo) || commandSender.hasPermission(cKp) || commandSender.hasPermission(cKq) || commandSender.hasPermission(cKs) || this.ae(commandSender);
    }

    private boolean r(CommandSender commandSender, String string) {
        return !(commandSender instanceof Player) || commandSender.hasPermission(string) || this.af(commandSender);
    }

    private void a(List<String> list, String string, String string2) {
        if (string.toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) {
            list.add(string);
        }
    }

    private /* synthetic */ void a(UUID uUID, UUID uUID2, ScheduledTask[] scheduledTaskArray, Map map, int[] nArray, int[] nArray2, Player player, List list, int[] nArray3, Set set, uH uH2, long[] lArray, int n2) {
        ud ud2;
        if (!(uUID.equals(this.cKM.get(uUID2)) && this.cKH.isEnabled() && this.cKH.Br())) {
            this.cKM.remove(uUID2, uUID);
            this.cKH.BE().w(uUID);
            if (scheduledTaskArray[0] != null) {
                scheduledTaskArray[0].cancel();
            }
            return;
        }
        long l2 = System.currentTimeMillis();
        Iterator iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            qI qI2 = (qI)iterator.next().getValue();
            ud2 = qI2.Hn();
            if (ud2.nv()) {
                nArray[0] = nArray[0] + 1;
                iterator.remove();
                continue;
            }
            if (l2 < qI2.Ho()) continue;
            nArray2[0] = nArray2[0] + 1;
            iterator.remove();
            this.cKH.BE().a(ud2, oi.TEMPLATE_DESPAWN);
        }
        if (player != null && !Bukkit.isOwnedByCurrentRegion((Entity)player)) {
            nArray2[0] = nArray2[0] + (list.size() - nArray3[0]);
            nArray3[0] = list.size();
        }
        for (int i2 = 0; nArray3[0] < list.size() && i2 < 8 && map.size() < 48; ++i2) {
            ud ud3;
            int n3 = nArray3[0];
            nArray3[0] = n3 + 1;
            ud2 = (Location)list.get(n3);
            World world = ud2.getWorld();
            ud ud4 = null;
            if (world != null && this.ah((Location)ud2)) {
                ud4 = ud2;
            } else if (world != null) {
                set.remove(this.b(world, ud2.getBlockX(), ud2.getBlockY(), ud2.getBlockZ()));
                ud4 = this.a((Location)ud2, set);
            }
            ud ud5 = ud3 = ud4 == null ? null : this.cKH.BE().a(uH2, (Location)ud4, player, uUID);
            if (ud3 == null) {
                if (ud4 != null && ud4.getWorld() != null) {
                    set.remove(this.b(ud4.getWorld(), ud4.getBlockX(), ud4.getBlockY(), ud4.getBlockZ()));
                }
                if (lArray[0] == 0L) {
                    lArray[0] = l2 + 30000L;
                }
                if (l2 < lArray[0]) {
                    nArray3[0] = nArray3[0] - 1;
                    break;
                }
                nArray2[0] = nArray2[0] + 1;
                lArray[0] = 0L;
                continue;
            }
            if (ud3.nv()) {
                lArray[0] = 0L;
                nArray[0] = nArray[0] + 1;
                continue;
            }
            lArray[0] = 0L;
            map.put(ud3.mY(), new qI(ud3, l2 + 30000L));
        }
        if (nArray3[0] < list.size() || !map.isEmpty()) {
            return;
        }
        this.cKM.remove(uUID2, uUID);
        this.cKH.BE().w(uUID);
        ud2 = Bukkit.getPlayer((UUID)uUID2);
        if (ud2 != null) {
            this.cKH.BD().c((Entity)ud2, () -> qH.a((Player)ud2, uH2, nArray, n2, nArray2));
        }
        if (scheduledTaskArray[0] != null) {
            scheduledTaskArray[0].cancel();
        }
    }

    private static /* synthetic */ void a(Player player, uH uH2, int[] nArray, int n2, int[] nArray2) {
        player.sendMessage(nY.d("template-bulk-spawn-complete", "{template}", uH2.getKey(), "{spawned}", String.valueOf(nArray[0]), "{requested}", String.valueOf(n2), "{failed}", String.valueOf(nArray2[0])));
    }

    private /* synthetic */ void a(uH uH2, Location location, Player player, CommandSender commandSender, World world, String string) {
        if (this.cKH.BE().a(uH2, location, player) == null) {
            this.q(commandSender, nY.d("errors.template-spawn-failed", "{template}", uH2.getKey()));
            return;
        }
        this.q(commandSender, nY.d(player != null ? "template-spawned-bound" : "template-spawned", "{template}", uH2.getKey(), "{world}", world.getName(), "{target}", string));
    }
}

