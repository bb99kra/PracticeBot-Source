/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qC;
import com.sheldera.practicebot.x.qD;
import com.sheldera.practicebot.x.qE;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.command.CommandSender;

final class qB {
    private static final Map<String, qD> cJT = qB.Hf();
    private static final List<String> cJU = List.of("general", "armor", "behaviour", "ai", "combat", "shield", "interface", "debug");
    private final nO cJV;

    qB(nO nO2) {
        this.cJV = nO2;
    }

    boolean f(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length == 1) {
            this.ac(commandSender);
            return true;
        }
        return switch (stringArray[1].toLowerCase(Locale.ROOT)) {
            case "list" -> this.o(commandSender, stringArray.length >= 3 ? stringArray[2] : "general");
            case "get" -> this.z(commandSender, stringArray);
            case "set" -> this.aa(commandSender, stringArray);
            case "reset" -> this.ab(commandSender, stringArray);
            default -> {
                this.g(commandSender, "\u00a7eUsage: \u00a76/pbadmin config <list|get|set|reset> ...");
                yield true;
            }
        };
    }

    List<String> h(String[] stringArray) {
        if (stringArray.length == 2) {
            return qB.a(List.of("list", "get", "set", "reset"), stringArray[1]);
        }
        String string = stringArray[1].toLowerCase(Locale.ROOT);
        if (stringArray.length == 3) {
            if (string.equals("list")) {
                return qB.a(cJU, stringArray[2]);
            }
            if (string.equals("get") || string.equals("set") || string.equals("reset")) {
                return qB.a(new ArrayList<String>(cJT.keySet()), stringArray[2]);
            }
        }
        if (string.equals("set") && stringArray.length == 4) {
            qD qD2 = cJT.get(stringArray[2].toLowerCase(Locale.ROOT));
            if (qD2 != null && qD2.cJZ == qE.BOOLEAN) {
                return qB.a(List.of("true", "false"), stringArray[3]);
            }
            if (qD2 != null && qD2.cJZ == qE.STRING) {
                return qB.a(List.of("[BOT]{space}", "none"), stringArray[3]);
            }
        }
        return List.of();
    }

    private void ac(CommandSender commandSender) {
        commandSender.sendMessage("\u00a7r \u00a7b\u00a7lPracticeBot Live Config");
        commandSender.sendMessage("\u00a77Changes are validated, saved to config.yml and applied without /reload.");
        commandSender.sendMessage("\u00a77Categories: \u00a7fgeneral\u00a78, \u00a7fbehaviour\u00a78, \u00a7fai\u00a78, \u00a7fcombat\u00a78, \u00a7fshield\u00a78, \u00a7finterface\u00a78, \u00a7fdebug");
        commandSender.sendMessage("\u00a7e/pbadmin config list <category> \u00a78- \u00a77Show settings");
        commandSender.sendMessage("\u00a7e/pbadmin config set <path> <value> \u00a78- \u00a77Change a setting");
        commandSender.sendMessage("\u00a7e/pbadmin config reset <path> \u00a78- \u00a77Restore its default");
        commandSender.sendMessage("\u00a78Impact labels: \u00a7aLIVE \u00a77= existing runtime, \u00a7eNEXT BOT \u00a77= spawn default.");
    }

    private boolean o(CommandSender commandSender, String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        if (!cJU.contains(string2)) {
            this.g(commandSender, "\u00a7cUnknown category. Use: \u00a7f" + String.join((CharSequence)"\u00a77, \u00a7f", cJU));
            return true;
        }
        commandSender.sendMessage("\u00a7r \u00a7b\u00a7lPracticeBot Config \u00a78/ \u00a7f" + string2.toUpperCase(Locale.ROOT));
        for (qD qD2 : cJT.values()) {
            if (!qD2.cJW.equals(string2)) continue;
            commandSender.sendMessage("\u00a7e" + qD2.cJX + " \u00a78= \u00a7f" + qB.ay(this.a(qD2)) + " \u00a78[" + qD2.cKd.label + "\u00a78]");
            commandSender.sendMessage("  \u00a77" + qD2.cJY + " \u00a78| \u00a77" + qD2.Hg());
        }
        return true;
    }

    private boolean z(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length != 3) {
            this.g(commandSender, "\u00a7eUsage: \u00a76/pbadmin config get <path>");
            return true;
        }
        qD qD2 = this.p(commandSender, stringArray[2]);
        if (qD2 == null) {
            return true;
        }
        this.g(commandSender, "\u00a7e" + qD2.cJX + " \u00a78= \u00a7f" + qB.ay(this.a(qD2)) + " \u00a78[" + qD2.cKd.label + "\u00a78]");
        return true;
    }

    private boolean aa(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 4) {
            this.g(commandSender, "\u00a7eUsage: \u00a76/pbadmin config set <path> <value>");
            return true;
        }
        qD qD2 = this.p(commandSender, stringArray[2]);
        if (qD2 == null) {
            return true;
        }
        String string = String.join((CharSequence)" ", Arrays.copyOfRange(stringArray, 3, stringArray.length));
        try {
            Object object = qD2.parse(string);
            this.cJV.h(qD2.cJX, object);
            this.g(commandSender, "\u00a7aUpdated \u00a7e" + qD2.cJX + " \u00a7ato \u00a7f" + qB.ay(object) + "\u00a7a. No reload is required. \u00a78[" + qD2.cKd.label + "\u00a78]");
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.g(commandSender, "\u00a7cInvalid value: \u00a7f" + illegalArgumentException.getMessage());
        }
        return true;
    }

    private boolean ab(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length != 3) {
            this.g(commandSender, "\u00a7eUsage: \u00a76/pbadmin config reset <path>");
            return true;
        }
        qD qD2 = this.p(commandSender, stringArray[2]);
        if (qD2 == null) {
            return true;
        }
        this.cJV.h(qD2.cJX, qD2.cKa);
        this.g(commandSender, "\u00a7aReset \u00a7e" + qD2.cJX + " \u00a7ato \u00a7f" + qB.ay(qD2.cKa) + "\u00a7a. No reload is required. \u00a78[" + qD2.cKd.label + "\u00a78]");
        return true;
    }

    private qD p(CommandSender commandSender, String string) {
        qD qD2 = cJT.get(string.toLowerCase(Locale.ROOT));
        if (qD2 == null) {
            this.g(commandSender, "\u00a7cThat path is not editable in-game. Use \u00a7f/pbadmin config list <category>\u00a7c.");
        }
        return qD2;
    }

    private Object a(qD qD2) {
        return this.cJV.xl().get(qD2.cJX, qD2.cKa);
    }

    private void g(CommandSender commandSender, String string) {
        commandSender.sendMessage(nY.Ax() + string);
    }

    static String ay(Object object) {
        if (object instanceof Double || object instanceof Float) {
            return BigDecimal.valueOf(((Number)object).doubleValue()).stripTrailingZeros().toPlainString();
        }
        if (object instanceof String) {
            String string = (String)object;
            return string.isEmpty() ? "<empty>" : string.replace(" ", "{space}");
        }
        return String.valueOf(object);
    }

    private static List<String> a(List<String> list, String string) {
        String string3 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        return list.stream().filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string3)).toList();
    }

    private static Map<String, qD> Hf() {
        LinkedHashMap<String, qD> linkedHashMap = new LinkedHashMap<String, qD>();
        qB.a(linkedHashMap, qB.a("general", "default.bot-health", "Bot maximum health", 20.0, 1.0, 2048.0, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "default.collidable", "Allow entity collision", true, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "default.bot-invulnerable", "Prevent all bot damage", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "default.allow-multiple-bots", "Allow more than one personal bot", false, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "default.bot-prefix", "Vanilla nameplate prefix; use {space} for spaces", "", 32, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "nameplates.text-display.enabled", "Use enhanced bot nameplates", true, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "nameplates.text-display.health.enabled", "Show health on enhanced nameplates", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "default.despawn-on-owner-death", "Despawn after killing the owner", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "default.despawn-on-owner-world-change", "Despawn when the owner changes worlds", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "kill-taunts.enabled", "Allow bots to taunt after a player kill", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "kill-taunts.chance-percent", "Chance to taunt after a kill", 5.0, 0.0, 100.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "kill-taunts.delay.min-ticks", "Minimum taunt delay in ticks", 10, 0, 1200, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "kill-taunts.delay.max-ticks", "Maximum taunt delay in ticks", 30, 0, 1200, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "kill-taunts.cooldown-seconds", "Per-bot taunt cooldown", 15, 0, 3600, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "default.prevent-ender-pearl-through-blocks", "Correct unsafe pearl destinations", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("general", "compatibility.anticheat.enabled", "Apply configured anti-cheat exemptions", true, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("general", "performance.bot-explosions.disable-block-drops", "Suppress block item drops from bot explosions", false, qC.LIVE));
        for (String string : List.of("normal", "cpvp", "mace", "cart", "uhc", "dummy")) {
            String string2 = string.toUpperCase(Locale.ROOT);
            qB.a(linkedHashMap, qB.a("armor", "armor.durability." + string + ".breakable", string2 + " armor uses normal durability", true, qC.NEXT_BOT));
            qB.a(linkedHashMap, qB.a("armor", "armor.durability." + string + ".unbreaking-3", string2 + " armor receives Unbreaking III", !"mace".equals(string), qC.NEXT_BOT));
        }
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.look-at-owner", "New bot looks at its owner", true, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.follow-owner", "New bot follows its owner", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.random-walk", "New bot walks randomly", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.hold-shield", "New bot holds a shield", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.use-shield", "New bot actively blocks", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("behaviour", "default-behaviour.pvp-enabled", "New normal bot starts PvP", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("ai", "ai.tick-interval", "Normal-bot AI period in ticks", 1, 1, 20, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("ai", "ai.random-walk-radius", "Random-walk radius in blocks", 6.0, 1.0, 64.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("ai", "ai.combat-start-countdown.enabled", "Enable combat countdowns", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("ai", "ai.combat-start-countdown.initial-seconds", "Initial countdown seconds", 5, 0, 30, qC.LIVE));
        qB.a(linkedHashMap, qB.a("ai", "ai.combat-start-countdown.resume-seconds", "Resume countdown seconds", 3, 0, 30, qC.LIVE));
        qB.a(linkedHashMap, qB.a("ai", "ai.combat-start-countdown.sound.enabled", "Play countdown sounds", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("combat", "pvp.reach-distances.normal", "Normal melee reach", 3.0, 0.5, 6.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("combat", "pvp.chase-speeds.medium", "Medium chase speed", 1.2, 0.1, 3.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("shield", "shield.stun-duration-ms", "Axe shield stun duration", 5000, 0, 30000, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("shield", "shield.durability-break-reset.enabled", "Restore broken normal-bot shields", true, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("shield", "shield.durability-break-reset.delay-seconds", "Broken-shield restore delay", 5.0, 0.0, 60.0, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("shield", "shield.durability.unbreaking-3", "Give normal shields Unbreaking III", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("shield", "shield.durability.unbreakable", "Make normal shields unbreakable", false, qC.NEXT_BOT));
        qB.a(linkedHashMap, qB.a("shield", "shield.block-angle", "Shield blocking arc in degrees", 180.0, 0.0, 180.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("shield", "shield.block-delay-ms", "Shield activation delay", 250, 0, 2000, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "gui.animation.enabled", "Enable GUI opening animation", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "gui.page-transition.enabled", "Enable GUI page transitions", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.appearance.text-shadow", "Draw a shadow behind nameplate text", true, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.appearance.see-through-walls", "Render nameplates through blocks", false, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.appearance.scale", "Enhanced nameplate scale", 1.0, 0.25, 4.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.appearance.vertical-offset", "Nameplate height above the hitbox", 0.2, -2.0, 8.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.visibility.max-distance", "Maximum nameplate visibility distance", 60.0, 1.0, 1024.0, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.visibility.normal-opacity", "Normal nameplate text opacity", 255, 0, 255, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.visibility.sneaking-opacity", "Nameplate opacity while the bot sneaks", 70, 0, 255, qC.LIVE));
        qB.a(linkedHashMap, qB.a("interface", "nameplates.text-display.refresh-interval-ticks", "Nameplate refresh interval", 10, 1, 20, qC.LIVE));
        qB.a(linkedHashMap, qB.a("debug", "debug.verbose-ai", "Log verbose AI diagnostics", false, qC.LIVE));
        qB.a(linkedHashMap, qB.a("debug", "debug.verbose-pvp", "Log verbose PvP diagnostics", false, qC.LIVE));
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static void a(Map<String, qD> map, qD qD2) {
        map.put(qD2.cJX, qD2);
    }

    private static qD a(String string, String string2, String string3, boolean bl2, qC qC2) {
        return new qD(string, string2, string3, qE.BOOLEAN, bl2, 0.0, 0.0, qC2);
    }

    private static qD a(String string, String string2, String string3, int n2, int n3, int n4, qC qC2) {
        return new qD(string, string2, string3, qE.INTEGER, n2, n3, n4, qC2);
    }

    private static qD a(String string, String string2, String string3, double d2, double d3, double d4, qC qC2) {
        return new qD(string, string2, string3, qE.DOUBLE, d2, d3, d4, qC2);
    }

    private static qD a(String string, String string2, String string3, String string4, int n2, qC qC2) {
        return new qD(string, string2, string3, qE.STRING, string4, 0.0, n2, qC2);
    }
}

