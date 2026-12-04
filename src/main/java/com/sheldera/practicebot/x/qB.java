package com.sheldera.practicebot.x;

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
   private static final Map<String, qD> cJT = Hf();
   private static final List<String> cJU = List.of("general", "armor", "behaviour", "ai", "combat", "shield", "interface", "debug");
   private final nO cJV;

   qB(nO var1) {
      this.cJV = var1;
   }

   boolean f(CommandSender var1, String[] var2) {
      if (var2.length == 1) {
         this.ac(var1);
         return true;
      } else {
         String var3 = var2[1].toLowerCase(Locale.ROOT);

         return switch (var3) {
            case "list" -> this.o(var1, var2.length >= 3 ? var2[2] : "general");
            case "get" -> this.z(var1, var2);
            case "set" -> this.aa(var1, var2);
            case "reset" -> this.ab(var1, var2);
            default -> {
               this.g(var1, "§eUsage: §6/pbadmin config <list|get|set|reset> ...");
               yield true;
            }
         };
      }
   }

   List<String> h(String[] var1) {
      if (var1.length == 2) {
         return a(List.of("list", "get", "set", "reset"), var1[1]);
      } else {
         String var2 = var1[1].toLowerCase(Locale.ROOT);
         if (var1.length == 3) {
            if (var2.equals("list")) {
               return a(cJU, var1[2]);
            }

            if (var2.equals("get") || var2.equals("set") || var2.equals("reset")) {
               return a(new ArrayList<>(cJT.keySet()), var1[2]);
            }
         }

         if (var2.equals("set") && var1.length == 4) {
            qD var3 = cJT.get(var1[2].toLowerCase(Locale.ROOT));
            if (var3 != null && var3.cJZ == qE.BOOLEAN) {
               return a(List.of("true", "false"), var1[3]);
            }

            if (var3 != null && var3.cJZ == qE.STRING) {
               return a(List.of("[BOT]{space}", "none"), var1[3]);
            }
         }

         return List.of();
      }
   }

   private void ac(CommandSender var1) {
      var1.sendMessage("§r §b§lPracticeBot Live Config");
      var1.sendMessage("§7Changes are validated, saved to config.yml and applied without /reload.");
      var1.sendMessage("§7Categories: §fgeneral§8, §fbehaviour§8, §fai§8, §fcombat§8, §fshield§8, §finterface§8, §fdebug");
      var1.sendMessage("§e/pbadmin config list <category> §8- §7Show settings");
      var1.sendMessage("§e/pbadmin config set <path> <value> §8- §7Change a setting");
      var1.sendMessage("§e/pbadmin config reset <path> §8- §7Restore its default");
      var1.sendMessage("§8Impact labels: §aLIVE §7= existing runtime, §eNEXT BOT §7= spawn default.");
   }

   private boolean o(CommandSender var1, String var2) {
      String var3 = var2.toLowerCase(Locale.ROOT);
      if (!cJU.contains(var3)) {
         this.g(var1, "§cUnknown category. Use: §f" + String.join("§7, §f", cJU));
         return true;
      } else {
         var1.sendMessage("§r §b§lPracticeBot Config §8/ §f" + var3.toUpperCase(Locale.ROOT));

         for (qD var5 : cJT.values()) {
            if (var5.cJW.equals(var3)) {
               var1.sendMessage("§e" + var5.cJX + " §8= §f" + ay(this.a(var5)) + " §8[" + var5.cKd.label + "§8]");
               var1.sendMessage("  §7" + var5.cJY + " §8| §7" + var5.Hg());
            }
         }

         return true;
      }
   }

   private boolean z(CommandSender var1, String[] var2) {
      if (var2.length != 3) {
         this.g(var1, "§eUsage: §6/pbadmin config get <path>");
         return true;
      } else {
         qD var3 = this.p(var1, var2[2]);
         if (var3 == null) {
            return true;
         } else {
            this.g(var1, "§e" + var3.cJX + " §8= §f" + ay(this.a(var3)) + " §8[" + var3.cKd.label + "§8]");
            return true;
         }
      }
   }

   private boolean aa(CommandSender var1, String[] var2) {
      if (var2.length < 4) {
         this.g(var1, "§eUsage: §6/pbadmin config set <path> <value>");
         return true;
      } else {
         qD var3 = this.p(var1, var2[2]);
         if (var3 == null) {
            return true;
         } else {
            String var4 = String.join(" ", Arrays.copyOfRange(var2, 3, var2.length));

            try {
               Object var5 = var3.parse(var4);
               this.cJV.h(var3.cJX, var5);
               this.g(var1, "§aUpdated §e" + var3.cJX + " §ato §f" + ay(var5) + "§a. No reload is required. §8[" + var3.cKd.label + "§8]");
            } catch (IllegalArgumentException var6) {
               this.g(var1, "§cInvalid value: §f" + var6.getMessage());
            }

            return true;
         }
      }
   }

   private boolean ab(CommandSender var1, String[] var2) {
      if (var2.length != 3) {
         this.g(var1, "§eUsage: §6/pbadmin config reset <path>");
         return true;
      } else {
         qD var3 = this.p(var1, var2[2]);
         if (var3 == null) {
            return true;
         } else {
            this.cJV.h(var3.cJX, var3.cKa);
            this.g(var1, "§aReset §e" + var3.cJX + " §ato §f" + ay(var3.cKa) + "§a. No reload is required. §8[" + var3.cKd.label + "§8]");
            return true;
         }
      }
   }

   private qD p(CommandSender var1, String var2) {
      qD var3 = cJT.get(var2.toLowerCase(Locale.ROOT));
      if (var3 == null) {
         this.g(var1, "§cThat path is not editable in-game. Use §f/pbadmin config list <category>§c.");
      }

      return var3;
   }

   private Object a(qD var1) {
      return this.cJV.xl().get(var1.cJX, var1.cKa);
   }

   private void g(CommandSender var1, String var2) {
      var1.sendMessage(nY.Ax() + var2);
   }

   static String ay(Object var0) {
      if (var0 instanceof Double || var0 instanceof Float) {
         return BigDecimal.valueOf(((Number)var0).doubleValue()).stripTrailingZeros().toPlainString();
      } else if (var0 instanceof String var1) {
         return var1.isEmpty() ? "<empty>" : var1.replace(" ", "{space}");
      } else {
         return String.valueOf(var0);
      }
   }

   private static List<String> a(List<String> var0, String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      return var0.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var2)).toList();
   }

   private static Map<String, qD> Hf() {
      LinkedHashMap var0 = new LinkedHashMap();
      a(var0, a("general", "default.bot-health", "Bot maximum health", 20.0, 1.0, 2048.0, qC.NEXT_BOT));
      a(var0, a("general", "default.collidable", "Allow entity collision", true, qC.NEXT_BOT));
      a(var0, a("general", "default.bot-invulnerable", "Prevent all bot damage", false, qC.NEXT_BOT));
      a(var0, a("general", "default.allow-multiple-bots", "Allow more than one personal bot", false, qC.LIVE));
      a(var0, a("general", "default.bot-prefix", "Vanilla nameplate prefix; use {space} for spaces", "", 32, qC.NEXT_BOT));
      a(var0, a("general", "nameplates.text-display.enabled", "Use enhanced bot nameplates", true, qC.NEXT_BOT));
      a(var0, a("general", "nameplates.text-display.health.enabled", "Show health on enhanced nameplates", true, qC.LIVE));
      a(var0, a("general", "default.despawn-on-owner-death", "Despawn after killing the owner", true, qC.LIVE));
      a(var0, a("general", "default.despawn-on-owner-world-change", "Despawn when the owner changes worlds", true, qC.LIVE));
      a(var0, a("general", "kill-taunts.enabled", "Allow bots to taunt after a player kill", true, qC.LIVE));
      a(var0, a("general", "kill-taunts.chance-percent", "Chance to taunt after a kill", 5.0, 0.0, 100.0, qC.LIVE));
      a(var0, a("general", "kill-taunts.delay.min-ticks", "Minimum taunt delay in ticks", 10, 0, 1200, qC.LIVE));
      a(var0, a("general", "kill-taunts.delay.max-ticks", "Maximum taunt delay in ticks", 30, 0, 1200, qC.LIVE));
      a(var0, a("general", "kill-taunts.cooldown-seconds", "Per-bot taunt cooldown", 15, 0, 3600, qC.LIVE));
      a(var0, a("general", "default.prevent-ender-pearl-through-blocks", "Correct unsafe pearl destinations", true, qC.LIVE));
      a(var0, a("general", "compatibility.anticheat.enabled", "Apply configured anti-cheat exemptions", true, qC.NEXT_BOT));
      a(var0, a("general", "performance.bot-explosions.disable-block-drops", "Suppress block item drops from bot explosions", false, qC.LIVE));

      for (String var2 : List.of("normal", "cpvp", "mace", "cart", "uhc", "dummy")) {
         String var3 = var2.toUpperCase(Locale.ROOT);
         a(var0, a("armor", "armor.durability." + var2 + ".breakable", var3 + " armor uses normal durability", true, qC.NEXT_BOT));
         a(var0, a("armor", "armor.durability." + var2 + ".unbreaking-3", var3 + " armor receives Unbreaking III", !"mace".equals(var2), qC.NEXT_BOT));
      }

      a(var0, a("behaviour", "default-behaviour.look-at-owner", "New bot looks at its owner", true, qC.NEXT_BOT));
      a(var0, a("behaviour", "default-behaviour.follow-owner", "New bot follows its owner", false, qC.NEXT_BOT));
      a(var0, a("behaviour", "default-behaviour.random-walk", "New bot walks randomly", false, qC.NEXT_BOT));
      a(var0, a("behaviour", "default-behaviour.hold-shield", "New bot holds a shield", false, qC.NEXT_BOT));
      a(var0, a("behaviour", "default-behaviour.use-shield", "New bot actively blocks", false, qC.NEXT_BOT));
      a(var0, a("behaviour", "default-behaviour.pvp-enabled", "New normal bot starts PvP", false, qC.NEXT_BOT));
      a(var0, a("ai", "ai.tick-interval", "Normal-bot AI period in ticks", 1, 1, 20, qC.NEXT_BOT));
      a(var0, a("ai", "ai.random-walk-radius", "Random-walk radius in blocks", 6.0, 1.0, 64.0, qC.LIVE));
      a(var0, a("ai", "ai.combat-start-countdown.enabled", "Enable combat countdowns", true, qC.LIVE));
      a(var0, a("ai", "ai.combat-start-countdown.initial-seconds", "Initial countdown seconds", 5, 0, 30, qC.LIVE));
      a(var0, a("ai", "ai.combat-start-countdown.resume-seconds", "Resume countdown seconds", 3, 0, 30, qC.LIVE));
      a(var0, a("ai", "ai.combat-start-countdown.sound.enabled", "Play countdown sounds", true, qC.LIVE));
      a(var0, a("combat", "pvp.reach-distances.normal", "Normal melee reach", 3.0, 0.5, 6.0, qC.LIVE));
      a(var0, a("combat", "pvp.chase-speeds.medium", "Medium chase speed", 1.2, 0.1, 3.0, qC.LIVE));
      a(var0, a("shield", "shield.stun-duration-ms", "Axe shield stun duration", 5000, 0, 30000, qC.NEXT_BOT));
      a(var0, a("shield", "shield.durability-break-reset.enabled", "Restore broken normal-bot shields", true, qC.NEXT_BOT));
      a(var0, a("shield", "shield.durability-break-reset.delay-seconds", "Broken-shield restore delay", 5.0, 0.0, 60.0, qC.NEXT_BOT));
      a(var0, a("shield", "shield.durability.unbreaking-3", "Give normal shields Unbreaking III", false, qC.NEXT_BOT));
      a(var0, a("shield", "shield.durability.unbreakable", "Make normal shields unbreakable", false, qC.NEXT_BOT));
      a(var0, a("shield", "shield.block-angle", "Shield blocking arc in degrees", 180.0, 0.0, 180.0, qC.LIVE));
      a(var0, a("shield", "shield.block-delay-ms", "Shield activation delay", 250, 0, 2000, qC.LIVE));
      a(var0, a("interface", "gui.animation.enabled", "Enable GUI opening animation", true, qC.LIVE));
      a(var0, a("interface", "gui.page-transition.enabled", "Enable GUI page transitions", true, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.appearance.text-shadow", "Draw a shadow behind nameplate text", true, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.appearance.see-through-walls", "Render nameplates through blocks", false, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.appearance.scale", "Enhanced nameplate scale", 1.0, 0.25, 4.0, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.appearance.vertical-offset", "Nameplate height above the hitbox", 0.2, -2.0, 8.0, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.visibility.max-distance", "Maximum nameplate visibility distance", 60.0, 1.0, 1024.0, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.visibility.normal-opacity", "Normal nameplate text opacity", 255, 0, 255, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.visibility.sneaking-opacity", "Nameplate opacity while the bot sneaks", 70, 0, 255, qC.LIVE));
      a(var0, a("interface", "nameplates.text-display.refresh-interval-ticks", "Nameplate refresh interval", 10, 1, 20, qC.LIVE));
      a(var0, a("debug", "debug.verbose-ai", "Log verbose AI diagnostics", false, qC.LIVE));
      a(var0, a("debug", "debug.verbose-pvp", "Log verbose PvP diagnostics", false, qC.LIVE));
      return Collections.unmodifiableMap(var0);
   }

   private static void a(Map<String, qD> var0, qD var1) {
      var0.put(var1.cJX, var1);
   }

   private static qD a(String var0, String var1, String var2, boolean var3, qC var4) {
      return new qD(var0, var1, var2, qE.BOOLEAN, var3, 0.0, 0.0, var4);
   }

   private static qD a(String var0, String var1, String var2, int var3, int var4, int var5, qC var6) {
      return new qD(var0, var1, var2, qE.INTEGER, var3, var4, var5, var6);
   }

   private static qD a(String var0, String var1, String var2, double var3, double var5, double var7, qC var9) {
      return new qD(var0, var1, var2, qE.DOUBLE, var3, var5, var7, var9);
   }

   private static qD a(String var0, String var1, String var2, String var3, int var4, qC var5) {
      return new qD(var0, var1, var2, qE.STRING, var3, 0.0, var4, var5);
   }
}
