package com.sheldera.practicebot.x;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class wd {
   private wd() {
   }

   public static YamlConfiguration a(JavaPlugin var0, File var1, String var2) {
      k(var1);
      if (!var1.exists()) {
         a(var0, var2, var1);
      }

      YamlConfiguration var3 = YamlConfiguration.loadConfiguration(var1);
      YamlConfiguration var4 = b(var0, var2);
      boolean var5 = false;
      if (d(var3, var2)) {
         var5 = true;
      }

      if (var4 != null && a((ConfigurationSection)var3, (ConfigurationSection)var4)) {
         var5 = true;
      }

      if (d(var3, var2)) {
         var5 = true;
      }

      if (var4 != null && !c(var3, var4)) {
         var3 = a(var3, var4);
         var5 = true;
      }

      if (var5) {
         a(var0, var1, var3, var2);
      }

      return var3;
   }

   public static boolean c(JavaPlugin var0) {
      File var1 = new File(var0.getDataFolder(), "config.yml");
      k(var1);
      if (!var1.exists()) {
         var0.saveDefaultConfig();
      }

      YamlConfiguration var2 = YamlConfiguration.loadConfiguration(var1);
      YamlConfiguration var3 = b(var0, "config.yml");
      if (var3 == null) {
         return false;
      } else {
         boolean var4 = d(var2, "config.yml");
         if (a((ConfigurationSection)var2, (ConfigurationSection)var3)) {
            var4 = true;
         }

         if (d(var2, "config.yml")) {
            var4 = true;
         }

         if (!c(var2, var3)) {
            var2 = a(var2, var3);
            var4 = true;
         }

         if (var4) {
            a(var0, var1, var2, "config.yml");
         }

         return var4;
      }
   }

   private static void k(File var0) {
      File var1 = var0.getParentFile();
      if (var1 != null && !var1.exists()) {
         var1.mkdirs();
      }
   }

   private static void a(JavaPlugin var0, String var1, File var2) {
      try {
         try (InputStream var3 = var0.getResource(var1)) {
            if (var3 != null) {
               Files.copy(var3, var2.toPath(), StandardCopyOption.REPLACE_EXISTING);
               return;
            }

            var0.getLogger().warning("Missing bundled resource: " + var1);
         }
      } catch (IOException var8) {
         var0.getLogger().warning("Failed to copy default resource " + var1 + ": " + var8.getMessage());
      }
   }

   private static YamlConfiguration b(JavaPlugin var0, String var1) {
      try {
         YamlConfiguration var3;
         try (InputStream var2 = var0.getResource(var1)) {
            if (var2 == null) {
               var0.getLogger().warning("Missing bundled defaults for " + var1);
               return null;
            }

            var3 = YamlConfiguration.loadConfiguration(new InputStreamReader(var2, StandardCharsets.UTF_8));
         }

         return var3;
      } catch (IOException var7) {
         var0.getLogger().warning("Failed to read bundled defaults for " + var1 + ": " + var7.getMessage());
         return null;
      }
   }

   private static boolean a(ConfigurationSection var0, ConfigurationSection var1) {
      boolean var2 = false;

      for (String var4 : var1.getKeys(false)) {
         Object var5 = var1.get(var4);
         if (var5 instanceof ConfigurationSection var6) {
            ConfigurationSection var7 = var0.getConfigurationSection(var4);
            if (var7 == null) {
               var7 = var0.createSection(var4);
               var2 = true;
            }

            if (a(var7, var6)) {
               var2 = true;
            }
         } else if (!var0.contains(var4)) {
            var0.set(var4, var5);
            var2 = true;
         }
      }

      return var2;
   }

   private static YamlConfiguration a(YamlConfiguration var0, YamlConfiguration var1) {
      YamlConfiguration var2 = new YamlConfiguration();
      var2.options().parseComments(true);
      var2.options().header(var0.options().header());
      a(var0, var1, var2, "");
      return var2;
   }

   private static void a(ConfigurationSection var0, ConfigurationSection var1, ConfigurationSection var2, String var3) {
      for (String var5 : d(var0, var1)) {
         ConfigurationSection var6 = var0.getConfigurationSection(var5);
         if (var6 != null) {
            ConfigurationSection var7 = var2.createSection(var5);
            ConfigurationSection var8 = var1 == null ? null : var1.getConfigurationSection(var5);
            if (var8 == null && "templates".equals(var3)) {
               var8 = b(var1, var6);
            }

            a(var6, var8, var7, var3.isEmpty() ? var5 : var3 + "." + var5);
         } else {
            var2.set(var5, var0.get(var5));
         }

         List var9 = var0.getComments(var5);
         if ((var9 == null || var9.isEmpty()) && var1 != null) {
            var9 = var1.getComments(var5);
         }

         if (var9 != null && !var9.isEmpty()) {
            var2.setComments(var5, var9);
         }

         List var10 = var0.getInlineComments(var5);
         if ((var10 == null || var10.isEmpty()) && var1 != null) {
            var10 = var1.getInlineComments(var5);
         }

         if (var10 != null && !var10.isEmpty()) {
            var2.setInlineComments(var5, var10);
         }
      }
   }

   private static ConfigurationSection b(ConfigurationSection var0, ConfigurationSection var1) {
      if (var0 != null && var1 != null) {
         String var2 = var1.getString("bot-type", "NORMAL").trim();

         for (String var4 : var0.getKeys(false)) {
            ConfigurationSection var5 = var0.getConfigurationSection(var4);
            if (var5 != null && var2.equalsIgnoreCase(var5.getString("bot-type", "NORMAL").trim())) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean c(ConfigurationSection var0, ConfigurationSection var1) {
      return a(var0, var1, "");
   }

   private static boolean a(ConfigurationSection var0, ConfigurationSection var1, String var2) {
      if (!new ArrayList<>(var0.getKeys(false)).equals(d(var0, var1))) {
         return false;
      } else {
         for (String var4 : var0.getKeys(false)) {
            ConfigurationSection var5 = var0.getConfigurationSection(var4);
            ConfigurationSection var6 = var1 == null ? null : var1.getConfigurationSection(var4);
            if (var5 != null && var6 == null && "templates".equals(var2)) {
               var6 = b(var1, var5);
            }

            if (var5 != null && var6 != null && !a(var5, var6, var2.isEmpty() ? var4 : var2 + "." + var4)) {
               return false;
            }
         }

         return true;
      }
   }

   private static List<String> d(ConfigurationSection var0, ConfigurationSection var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      Set var3 = var0.getKeys(false);
      if (var1 != null) {
         for (String var5 : var1.getKeys(false)) {
            if (var3.contains(var5)) {
               var2.add(var5);
            }
         }
      }

      var2.addAll(var3);
      return new ArrayList<>(var2);
   }

   private static boolean d(YamlConfiguration var0, String var1) {
      String var2 = var1 == null ? "" : var1.replace('\\', '/');
      boolean var3 = false;
      if (var2.startsWith("gui/") && var2.endsWith(".yml")) {
         var3 |= c(var0, var2);
      }

      switch (var2) {
         case "config.yml":
            var3 |= q(var0);
            var3 |= a(var0, "pvp.base-cooldown-ms");
            var3 |= a(var0, "pvp.crit-cooldowns");
            var3 |= a(var0, "pvp.aggression-cooldown-multipliers");
            var3 |= a(var0, "pvp.aggression-damage-modifiers");
            var3 |= a(var0, "pvp.crit-multiplier");
            var3 |= a(var0, "pvp.knockback");
            var3 |= a(var0, "gui.pvp-settings-title");
            if (var0.getInt("mace.defaults-revision", 0) < 1) {
               var0.set("mace.defaults.use-wind-burst-chain", false);
               var0.set("mace.defaults-revision", 1);
               var3 = true;
            }

            var3 |= a(var0, "cpvp.defaults.risk-weight");
            var3 |= a(var0, "cpvp.defaults.break-blocks");
            var3 |= b(var0, "cpvp.difficulty-levels", "risk-weight");
            if (var0.contains("gui.default-inventory-title") && !var0.contains("gui.default-trim-title")) {
               String var242 = var0.getString("gui.default-inventory-title", "Default Bot Inventory");
               var0.set("gui.default-trim-title", "Default Bot Inventory".equalsIgnoreCase(var242) ? "Default Armor Trims" : var242);
               var3 = true;
            }

            var3 |= d(var0, "gui.default-trim-title", "Default Armor Trims", "{bot_type} Armor Trims");
            var3 |= a(var0, "gui.default-inventory-title");
            var3 |= d(var0, "gui.sounds.open", "BLOCK_CHEST_OPEN", "BLOCK_VAULT_OPEN_SHUTTER");
            var3 |= d(var0, "gui.sounds.close", "BLOCK_CHEST_CLOSE", "BLOCK_VAULT_BREAK");
            var3 |= d(var0, "gui.sounds.close", "BLOCK_VAULT_CLOSE_SHUTTER", "BLOCK_VAULT_BREAK");
            var3 |= a(var0, "gui.animation.items-per-step");
            var3 |= a(var0, "gui.animation.sound");
            var3 |= a(var0, "gui.animation.volume");
            var3 |= a(var0, "gui.animation.start-pitch");
            var3 |= a(var0, "gui.animation.pitch-step");
            var3 |= a(var0, "gui.animation.phases");
            var3 |= a(var0, "gui.animation.accent-material");
            var3 |= a(var0, "gui.page-transition.accent-material");
            if (var0.getInt("gui.animation.revision", 0) < 2) {
               var3 |= d(var0, "gui.animation.highlight-material", "CYAN_STAINED_GLASS_PANE", "LIGHT_GRAY_STAINED_GLASS_PANE");
               var0.set("gui.animation.revision", 2);
               var3 = true;
            }

            int var243 = var0.getInt("gui.page-transition.revision", 0);
            if (var243 < 2) {
               var3 |= d(var0, "gui.page-transition.direction", "RIGHT_TO_LEFT", "CENTER_OUT");
               var3 |= d(var0, "gui.page-transition.highlight-material", "ORANGE_STAINED_GLASS_PANE", "LIGHT_BLUE_STAINED_GLASS_PANE");
            }

            if (var243 < 3) {
               var3 |= d(var0, "gui.page-transition.highlight-material", "LIGHT_BLUE_STAINED_GLASS_PANE", "LIGHT_GRAY_STAINED_GLASS_PANE");
               var0.set("gui.page-transition.revision", 3);
               var3 = true;
            }

            var3 |= d(var0, "gui.animation.complete-sound", "BLOCK_NOTE_BLOCK_CHIME", "BLOCK_AMETHYST_BLOCK_CHIME");
            var3 |= a(var0, "gui.animation.complete-volume", 0.45, 0.2);
            var3 |= a(var0, "gui.animation.complete-pitch", 1.35, 1.55);
            break;
         case "bot_templates.yml":
            var3 |= b(var0, "risk-weight");
            var3 |= h(var0);
            var3 |= k(var0);
            var3 |= j(var0);
            var3 |= m(var0);
            var3 |= l(var0);
            var3 |= p(var0);
            var3 |= o(var0);
            var3 |= n(var0);
            break;
         case "messages.yml":
            var3 |= a(var0, "bot-type-coming-soon");
            var3 |= a(var0, "cart-bot-spawned", "&c&lCart PvP Bot &aspawned!");
            var3 |= a(var0, "uhc-bot-spawned", "&b&lUHC Bot &aspawned!");
            var3 |= a(var0, "cart-bot-despawned", "&c&lCart PvP Bot despawned!");
            var3 |= a(var0, "uhc-bot-despawned", "&c&lUHC Bot despawned!");
            var3 |= a(var0, "placeholder-labels.uhc.rage", "Rage");
            var3 |= a(var0, "placeholder-labels.combat.careful", var0.getString("placeholder-labels.mace.careful", "Careful"));
            var3 |= a(var0, "placeholder-labels.combat.normal", var0.getString("placeholder-labels.mace.normal", "Normal"));
            var3 |= a(var0, "placeholder-labels.combat.aggressive", var0.getString("placeholder-labels.mace.aggressive", "Aggressive"));
            var3 |= a(var0, "placeholder-labels.combat.relentless", var0.getString("placeholder-labels.mace.relentless", "Relentless"));
            var3 |= a(var0, "placeholder-labels.combat.pro", var0.getString("placeholder-labels.mace.pro", "Pro"));
            var3 |= d(var0, "invalid-usage.spawnbot", "&eUsage: &6/spawnbot [normal|crystal|mace]", "&eUsage: &6/spawnbot [normal|crystal|mace|cart|uhc]");
            var3 |= b(var0, "help.spawn-commands", "&e/spawnbot cart &8- &7Cart PvP Bot &8(&eSOON&8)", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot");
            var3 |= b(var0, "help.spawn-commands", "&e/spawnbot uhc &8- &7UHC PvP Bot &8(&eSOON&8)", "&e/spawnbot uhc &8- &7Spawn a UHC PvP bot");
            var3 |= c(var0, "help.spawn-commands", "&e/spawnbot mace &8- &7Spawn a Mace PvP bot", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot");
            var3 |= c(var0, "help.spawn-commands", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot", "&e/spawnbot uhc &8- &7Spawn a UHC PvP bot");
            var3 |= b(
               var0,
               "info.lines",
               "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP",
               "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP&7, &eUHC PvP"
            );
            var3 |= b(
               var0,
               "info.lines",
               "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP",
               "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP&7, &eUHC PvP"
            );
            var3 |= b(
               var0, "help.admin-commands", "&e/pbadmin inventory &8- &7Edit default bot inventory", "&e/pbadmin trim &8- &7Configure default armor trims"
            );
            var3 |= b(
               var0,
               "help.admin-commands",
               "&e/pbadmin trim &8- &7Configure default armor trims",
               "&e/pbadmin trim &8- &7Configure armor trims for each bot mode"
            );
            var3 |= d(var0, "save-default-inventory", "&aDefault bot inventory saved.", "&aDefault armor trims saved.");
            var3 |= d(var0, "save-default-inventory", "&aDefault armor trims saved.", "&aSelected bot armor trims saved.");
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot move <id> <x> <y> <z> [world] &8- &7Teleport a bot to coordinates",
               "&e/pbadmin bot move <id|*> <x> <y> <z> [world] &8- &7Teleport one or all bots to coordinates"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot move_here <id> &8- &7Teleport a bot to you",
               "&e/pbadmin bot move_here <id|*> &8- &7Teleport one or all bots to you"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot stop <id> &8- &7Stop current navigation and velocity",
               "&e/pbadmin bot stop|continue <id|*> &8- &7Pause or resume bot behavior"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot freeze|unfreeze <id> &8- &7Lock or release a bot in place",
               "&e/pbadmin bot freeze|unfreeze <id|*> &8- &7Lock or release bots in place"
            );
            var3 |= b(
               var0, "bot-admin.help-lines", "&e/pbadmin bot heal <id> &8- &7Restore the bot's health", "&e/pbadmin bot heal <id|*> &8- &7Restore bot health"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot target <id> <player> &8- &7Set a combat target",
               "&e/pbadmin bot target <id|*> <player> &8- &7Set a combat target"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot target_clear <id> &8- &7Clear the combat target",
               "&e/pbadmin bot target_clear <id|*> &8- &7Clear combat targets"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot give_effect <id> <effect> [seconds] [level] &8- &7Apply an effect",
               "&e/pbadmin bot give_effect <id|*> <effect> [seconds] [level] &8- &7Apply an effect"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot remove_effect <id> <effect|all> &8- &7Remove effects",
               "&e/pbadmin bot remove_effect <id|*> <effect|all> &8- &7Remove effects"
            );
            var3 |= b(
               var0,
               "bot-admin.help-lines",
               "&e/pbadmin bot despawn <id> &8- &7Permanently remove the runtime bot",
               "&e/pbadmin bot despawn <id|*> &8- &7Permanently remove runtime bots"
            );
            break;
         case "gui/cpvp_settings.yml":
            var3 |= b(var0, "items.pearl_cooldown.lore", "&7Range: 0.5s - 3.0s", "&7Range: 1.0s - 3.0s");
            var3 |= a(var0, "items.risk");
            var3 |= a(var0, "items.aggression");
            var3 |= a(var0, true);
            var3 |= a(var0, "items.anchoring.slot", 34, 16);
            var3 |= a(var0, "items.reset.slot", 36, 34);
            var3 |= d(var0, "items.heal_threshold.material", "ENCHANTED_GOLDEN_APPLE", "GOLDEN_APPLE");
            break;
         case "gui/pvp_settings.yml":
            if (var0.getInt("layout-revision", 0) < 2) {
               boolean var6 = var0.getInt("size", 27) == 27;
               if (var0.getInt("size", 27) < 36) {
                  var0.set("size", 36);
                  var3 = true;
               }

               if (var6) {
                  var3 |= a(var0, "items.pvp_enabled.slot", 9, 10);
                  var3 |= a(var0, "items.strafe.slot", 10, 11);
                  var3 |= a(var0, "items.wtap.slot", 11, 12);
                  var3 |= a(var0, "items.stap.slot", 12, 13);
                  var3 |= a(var0, "items.crits.slot", 13, 14);
                  var3 |= a(var0, "items.shield_breaker.slot", 14, 15);
                  var3 |= a(var0, "items.retreat.slot", 15, 16);
                  var3 |= a(var0, "items.reach.slot", 18, 19);
                  var3 |= a(var0, "items.crit_chance.slot", 19, 20);
                  var3 |= a(var0, "items.crit_speed.slot", 20, 21);
                  var3 |= a(var0, "items.aggro.slot", 21, 22);
                  var3 |= a(var0, "items.back.slot", 26, 31);
               }

               var0.set("layout-revision", 2);
               var3 = true;
            }

            if (var0.getInt("layout-revision", 0) < 3) {
               var3 |= a(var0, "items.gapple_health.slot", 23, 24);
               var3 |= d(var0, "items.gapple_health.material", "GOLDEN_APPLE", "REDSTONE");
               var3 |= d(var0, "items.gapple_health.name", "&6Golden Apple: &f{gapple_hearts} hearts", "&cGapple Health: &f{gapple_hearts} hearts");
               var3 |= a(
                  var0,
                  "items.gapple_health.lore",
                  List.of(
                     "&7Eat at or below this health.",
                     " ",
                     "&7Range: &f1.0 - 10.0 hearts",
                     "&eLeft-Click: &7+0.5 heart",
                     "&eRight-Click: &7-0.5 heart",
                     "&eShift-Click: &7Reset to 4.5"
                  ),
                  List.of(
                     "&7Eat at or below this health when enabled.",
                     " ",
                     "&7Range: &f1.0 - 10.0 hearts",
                     "&eLeft-Click: &7+0.5 heart",
                     "&eRight-Click: &7-0.5 heart",
                     "&eShift-Click: &7Reset to 4.5"
                  )
               );
               var3 |= a(
                  var0,
                  "items.info.lore",
                  List.of(
                     "&7Natural melee combat configuration",
                     " ",
                     "&7PvP: {pvp_status}",
                     "&7Movement: &fStrafe / W-Tap / S-Tap",
                     "&7Healing: &e{gapple_hearts} hearts",
                     "&7Strength II: {strength_potion_status}",
                     "&7Speed II: {speed_potion_status}",
                     "&7Fire Resistance: {fire_potion_status}"
                  ),
                  List.of(
                     "&7Natural melee combat configuration",
                     " ",
                     "&7PvP: {pvp_status}",
                     "&7Movement: &fStrafe / W-Tap / S-Tap",
                     "&7Golden Apple: {gapple_status} &8(&e{gapple_hearts} hearts&8)",
                     "&7Potions: {potion_mode}"
                  )
               );
               var3 |= a(var0, "items.potion_strength");
               var3 |= a(var0, "items.potion_speed");
               var3 |= a(var0, "items.potion_fire_resistance");
               var0.set("layout-revision", 3);
               var3 = true;
            }

            if (var0.getInt("layout-revision", 0) < 4) {
               var3 |= d(var0, "items.gapple_health.material", "REDSTONE", "APPLE");
               var3 |= d(var0, "items.potion_effects.name", "&dPotion Effects: {value}", "&dPotion Set: {value}");
               var3 |= a(
                  var0,
                  "items.potion_effects.lore",
                  List.of(
                     "&7Choose the automatic potion set.",
                     " ",
                     "&cOff",
                     "&cStrength II",
                     "&cStrength II &7/ &bSpeed II",
                     "&cStrength II &7/ &bSpeed II &7/ &6Fire Resistance",
                     " ",
                     "&eClick to cycle"
                  ),
                  List.of("&7Auto-splash missing effects.", " ", "&7Modes: &cOff &8> &cSTR &8> &cSTR&7+&bSPD &8> &6All", " ", "&eClick to cycle")
               );
               var0.set("layout-revision", 4);
               var3 = true;
            }
            break;
         case "gui/template_editor_combat.yml":
            if (var0.getInt("layout-revision", 0) < 2) {
               var3 |= a(var0, "items.wtap.slot", 12, 11);
               var3 |= a(var0, "items.stap.slot", 14, 12);
               var3 |= a(var0, "items.crits.slot", 16, 13);
               var3 |= a(var0, "items.shield_breaker.slot", 20, 14);
               var3 |= a(var0, "items.retreat.slot", 24, 15);
               var3 |= a(var0, "items.reach.slot", 31, 19);
               var3 |= a(var0, "items.crit_chance.slot", 28, 20);
               var3 |= a(var0, "items.crit_speed.slot", 34, 21);
               var0.set("layout-revision", 2);
               var3 = true;
            }

            if (var0.getInt("layout-revision", 0) < 3) {
               var3 |= d(var0, "items.gapple_health.material", "REDSTONE", "APPLE");
               var3 |= a(
                  var0,
                  "items.potion_effects.lore",
                  List.of(
                     "&7Current: {potion_mode}",
                     "&7Choose the automatic potion set.",
                     "",
                     "&cOff",
                     "&cStrength II",
                     "&cStrength II &7/ &bSpeed II",
                     "&cStrength II &7/ &bSpeed II &7/ &6Fire Resistance",
                     "",
                     "&eClick to cycle"
                  ),
                  List.of(
                     "&7Current: {potion_mode}",
                     "&7Auto-splash missing effects.",
                     "&7Modes: &cOff &8> &cSTR &8> &cSTR&7+&bSPD &8> &6All",
                     "",
                     "&eClick to cycle"
                  )
               );
               var0.set("layout-revision", 3);
               var3 = true;
            }
            break;
         case "gui/settings_menu.yml":
            var3 |= g(var0);
            break;
         case "gui/mace_settings.yml":
            var3 |= a(var0, "items.landing_chance.slot", 34, 16);
            var3 |= w(var0);
            break;
         case "gui/cart_settings.yml":
            if (var0.getInt("size", 45) < 54) {
               var0.set("size", 54);
               var3 = true;
            }

            var3 |= a(var0, "items.stacking");
            var3 |= a(var0, "items.avoid_carts");
            var3 |= a(var0, "items.adaptive_mind_games");
            var3 |= a(var0, "items.pearls.slot", 20, 28);
            var3 |= a(var0, "items.gapples.slot", 21, 29);
            var3 |= a(var0, "items.melee.slot", 22, 30);
            var3 |= a(var0, "items.obsidian.slot", 23, 31);
            var3 |= a(var0, "items.reset.slot", 34, 40);
            var3 |= a(var0, "items.pre_cart.slot", 19, 30);
            var3 |= a(var0, "items.pre_rail.slot", 20, 19);
            var3 |= a(var0, "items.crossbow.slot", 22, 28);
            var3 |= a(var0, "items.pearl_cart.slot", 23, 32);
            var3 |= a(var0, "items.block_cart.slot", 24, 20);
            var3 |= a(var0, "items.chain_cart.slot", 26, 22);
            var3 |= a(var0, "items.pearls.slot", 28, 23);
            var3 |= a(var0, "items.gapples.slot", 29, 24);
            var3 |= a(var0, "items.melee.slot", 30, 31);
            var3 |= a(var0, "items.obsidian.slot", 31, 29);
            var3 |= a(var0, "items.defensive_awareness.slot", 32, 26);
            var3 |= a(var0, "items.defensive_awareness.slot", 26, 34);
            break;
         case "gui/uhc_settings.yml":
            var3 |= a(var0, "items.fullbox_frequency");
            var3 |= a(var0, "items.ranged_frequency");
            var3 |= b(var0, "items.infinite_inventory.lore", "&8Default: OFF", "&8Default: ON");
            var3 |= a(var0, "items.adaptive_mind_games.slot", 32, 16);
            var3 |= a(var0, "items.lava.slot", 21, 22);
            var3 |= a(var0, "items.water.slot", 22, 24);
            var3 |= a(var0, "items.gapples.slot", 24, 25);
            var3 |= a(var0, "items.axe_disable.slot", 25, 31);
            var3 |= a(var0, "items.shield_stun.slot", 26, 32);
            var3 |= a(var0, "items.shield_defense.slot", 33, 26);
            var3 |= a(var0, "items.reset.slot", 34, 35);
            var3 |= a(var0, "items.crossbow.slot", 20, 28);
            var3 |= a(var0, "items.lava.slot", 22, 32);
            var3 |= a(var0, "items.webs.slot", 23, 29);
            var3 |= a(var0, "items.gapples.slot", 25, 33);
            var3 |= a(var0, "items.axe_disable.slot", 31, 22);
            var3 |= a(var0, "items.shield_stun.slot", 32, 31);
            var3 |= a(var0, "items.infinite_inventory.slot", 33, 25);
            var3 |= a(var0, "items.web_trap_frequency.slot", 28, 20);
            var3 |= a(var0, "items.web_lava_frequency.slot", 29, 23);
            var3 |= a(var0, "items.shield_defense.slot", 26, 21);
            var3 |= a(var0, "items.reset.slot", 35, 40);
            break;
         case "gui/bot_inventory.yml":
            var3 |= t(var0);
            var3 |= s(var0);
            var3 |= d(var0, "placeholders.normal.offhand-action", "&eClick to cycle count", "&eClick &7to cycle, &eShift + Left-click &7for shield");
            break;
         case "gui/admin_inventory.yml":
            var3 |= u(var0);
            var3 |= d(var0, "title", "&6&lDefault Bot Armor Trims", "&6&l{bot_type} Armor Trims");
            var3 |= d(var0, "items.info.name", "&6&lDefault Bot Armor Trims", "&6&l{bot_type} Armor Trims");
            break;
         case "gui/template_editor_inventory.yml":
            var3 |= v(var0);
            break;
         case "gui/template_editor_mace.yml":
            var3 |= a(var0, "items.enabled");
            var3 |= a(var0, "items.reset");
            var3 |= a(var0, "items.landing_chance.slot", 34, 16);
            var3 |= w(var0);
            break;
         case "gui/template_editor_cpvp.yml":
            var3 |= b(var0, "items.pearl_cooldown.lore", "&7Range: 0.5s - 3.0s", "&7Range: 1.0s - 3.0s");
            var3 |= a(var0, "items.risk");
            var3 |= a(var0, "items.aggression");
            var3 |= a(var0, false);
            var3 |= a(var0, "items.anchoring.slot", 34, 16);
            var3 |= d(var0, "items.heal_threshold.material", "ENCHANTED_GOLDEN_APPLE", "GOLDEN_APPLE");
            break;
         case "gui/template_editor_cart.yml":
            if (var0.getInt("size", 45) < 54) {
               var0.set("size", 54);
               var3 = true;
            }

            var3 |= a(var0, "items.stacking");
            var3 |= a(var0, "items.avoid_carts");
            var3 |= a(var0, "items.adaptive_mind_games");
            var3 |= a(var0, "items.skill.slot", 11, 10);
            var3 |= a(var0, "items.aggression.slot", 13, 12);
            var3 |= a(var0, "items.pearls.slot", 20, 28);
            var3 |= a(var0, "items.gapples.slot", 21, 29);
            var3 |= a(var0, "items.melee_pressure.slot", 22, 30);
            var3 |= a(var0, "items.obsidian_platform.slot", 23, 31);
            var3 |= a(var0, "items.back.slot", 38, 47);
            var3 |= a(var0, "items.finish.slot", 40, 49);
            var3 |= a(var0, "items.cancel.slot", 42, 51);
            var3 |= a(var0, "items.skill.slot", 10, 12);
            var3 |= a(var0, "items.aggression.slot", 12, 14);
            var3 |= a(var0, "items.humanization.slot", 14, 16);
            var3 |= a(var0, "items.pre_cart.slot", 19, 30);
            var3 |= a(var0, "items.pre_rail.slot", 20, 19);
            var3 |= a(var0, "items.crossbow.slot", 22, 28);
            var3 |= a(var0, "items.pearl_cart.slot", 23, 32);
            var3 |= a(var0, "items.block_cart.slot", 24, 20);
            var3 |= a(var0, "items.chain_cart.slot", 26, 22);
            var3 |= a(var0, "items.pearls.slot", 28, 23);
            var3 |= a(var0, "items.gapples.slot", 29, 24);
            var3 |= a(var0, "items.melee_pressure.slot", 30, 31);
            var3 |= a(var0, "items.obsidian_platform.slot", 31, 29);
            var3 |= a(var0, "items.defensive_awareness.slot", 32, 26);
            var3 |= a(var0, "items.defensive_awareness.slot", 26, 34);
            break;
         case "gui/template_editor_uhc.yml":
            if (var0.getInt("size", 45) < 54) {
               var0.set("size", 54);
               var3 = true;
            }

            var3 |= a(var0, "items.fullbox_frequency");
            var3 |= a(var0, "items.enabled");
            var3 |= a(var0, "items.ranged_frequency");
            var3 |= b(var0, "items.infinite_inventory.lore", "&8Default: OFF", "&8Default: ON");
            var3 |= a(var0, "items.aggression.slot", 13, 12);
            var3 |= a(var0, "items.bow.slot", 15, 19);
            var3 |= a(var0, "items.crossbow.slot", 19, 20);
            var3 |= a(var0, "items.lava.slot", 20, 22);
            var3 |= a(var0, "items.water.slot", 21, 24);
            var3 |= a(var0, "items.gapples.slot", 24, 25);
            var3 |= a(var0, "items.axe_disable.slot", 25, 31);
            var3 |= a(var0, "items.shield_stun.slot", 26, 32);
            var3 |= a(var0, "items.adaptive_mind_games.slot", 32, 14);
            var3 |= a(var0, "items.shield_defense.slot", 33, 26);
            var3 |= a(var0, "items.skill.slot", 11, 12);
            var3 |= a(var0, "items.aggression.slot", 12, 14);
            var3 |= a(var0, "items.crossbow.slot", 20, 28);
            var3 |= a(var0, "items.lava.slot", 22, 32);
            var3 |= a(var0, "items.webs.slot", 23, 29);
            var3 |= a(var0, "items.gapples.slot", 25, 33);
            var3 |= a(var0, "items.axe_disable.slot", 31, 22);
            var3 |= a(var0, "items.shield_stun.slot", 32, 31);
            var3 |= a(var0, "items.infinite_inventory.slot", 33, 25);
            var3 |= a(var0, "items.web_trap_frequency.slot", 28, 20);
            var3 |= a(var0, "items.web_lava_frequency.slot", 29, 23);
            var3 |= a(var0, "items.adaptive_mind_games.slot", 14, 16);
            var3 |= a(var0, "items.shield_defense.slot", 26, 21);
            var3 |= a(var0, "items.back.slot", 38, 47);
            var3 |= a(var0, "items.finish.slot", 40, 49);
            var3 |= a(var0, "items.cancel.slot", 42, 51);
            break;
         case "gui/editor_menu.yml":
            if (var0.getInt("size", 45) < 54) {
               var0.set("size", 54);
               var3 = true;
            }

            var3 |= a(var0, "items.reload.slot", 39, 48);
            var3 |= a(var0, "items.help.slot", 40, 49);
            var3 |= a(var0, "items.close.slot", 41, 50);
            var3 |= r(var0);
            var3 |= d(var0, "items.gui_admininventory.name", "&5&lAdmin Default Inventory", "&5&lDefault Armor Trims");
            var3 |= d(var0, "items.gui_admininventory.name", "&5&lDefault Armor Trims", "&5&lBot Armor Trims");
            var3 |= b(var0, "items.gui_admininventory.lore", "&7Default inventory for new bots", "&7Default armor trims for new bots");
            var3 |= b(var0, "items.gui_admininventory.lore", "&7Default armor trims for new bots", "&7Per-mode armor trims for new bots");
            var3 |= a(var0, "items.gui_cpvpsettings.slot", 21, 28);
            var3 |= a(var0, "items.gui_macesettings.slot", 11, 29);
            var3 |= a(var0, "items.gui_cartsettings.slot", 12, 30);
            var3 |= a(var0, "items.gui_uhcsettings.slot", 13, 21);
            var3 |= a(var0, "items.gui_spawnselection.slot", 23, 11);
            var3 |= a(var0, "items.gui_botinventory.slot", 24, 10);
            var3 |= a(var0, "items.gui_admininventory.slot", 25, 12);
            var3 |= a(var0, "items.gui_template_main.slot", 28, 23);
            var3 |= a(var0, "items.gui_template_behavior.slot", 29, 16);
            var3 |= a(var0, "items.gui_template_combat.slot", 30, 24);
            var3 |= a(var0, "items.gui_template_inventory.slot", 31, 14);
            var3 |= a(var0, "items.gui_template_uhc.slot", 35, 25);
            var3 |= a(var0, "items.gui_editor_menu.slot", 36, 40);
      }

      return var3;
   }

   private static boolean g(ConfigurationSection var0) {
      String var1 = "items.use_shield.lore";
      if (var0 != null && var0.isList(var1)) {
         ArrayList var2 = new ArrayList<>(var0.getStringList(var1));
         String var3 = "&8Click to toggle.";
         String var4 = "&8Left-Click: Toggle on/off";
         String var5 = "&8Right-Click: Toggle unbreakable";
         String var6 = "&7Unbreakable: {shield_unbreakable_status}";
         List var7 = List.of("&7Bot blocks hits.", " ", var3);
         List var8 = List.of("&7Bot blocks hits.", " ", var4, var5, " ", var6);
         if (var2.equals(var7)) {
            var0.set(var1, var8);
            return true;
         } else if (var2.equals(var8)) {
            return false;
         } else {
            List var9 = List.of(" ", var5, " ", var6);
            if (var2.size() >= var9.size() && var2.subList(var2.size() - var9.size(), var2.size()).equals(var9)) {
               var2.subList(var2.size() - var9.size(), var2.size()).clear();
               var0.set(var1, var2);
               return true;
            } else {
               int var10 = var2.lastIndexOf(var5);
               int var11 = var2.lastIndexOf(var6);
               boolean var12 = var10 >= 0 && a(var2, var5, var10);
               boolean var13 = var11 >= 0 && a(var2, var6, var11);
               if (!var12 && !var13) {
                  return false;
               } else {
                  if (var13) {
                     var2.remove(var11);
                     if (var10 > var11) {
                        var10--;
                     }
                  }

                  if (var12) {
                     var2.remove(var10);
                  }

                  r(var2);
                  var0.set(var1, var2);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private static boolean a(List<String> var0, String var1, int var2) {
      String var3 = fC(var1);

      for (int var4 = 0; var4 < var0.size(); var4++) {
         if (var4 != var2 && fC((String)var0.get(var4)).equals(var3)) {
            return true;
         }
      }

      return false;
   }

   private static String fC(String var0) {
      return var0 == null
         ? ""
         : var0.replaceAll("(?i)&#[0-9a-f]{6}", "").replaceAll("(?i)[&§][0-9a-fk-orx]", "").replaceAll("[^A-Za-z0-9{}]", "").toLowerCase(Locale.ROOT);
   }

   private static void r(List<String> var0) {
      for (int var1 = var0.size() - 1; var1 > 0; var1--) {
         if (((String)var0.get(var1)).isBlank() && ((String)var0.get(var1 - 1)).isBlank()) {
            var0.remove(var1);
         }
      }

      while (!var0.isEmpty() && ((String)var0.get(var0.size() - 1)).isBlank()) {
         var0.remove(var0.size() - 1);
      }
   }

   private static boolean a(ConfigurationSection var0, String var1) {
      if (var0 != null && var1 != null && var0.contains(var1)) {
         var0.set(var1, null);
         return true;
      } else {
         return false;
      }
   }

   private static boolean a(ConfigurationSection var0, boolean var1) {
      if (var0 == null) {
         return false;
      } else {
         ConfigurationSection var2 = var0.getConfigurationSection("items.block_breaking");
         boolean var3 = var2 != null || var0.contains("items.block_breaking");
         boolean var4 = var0.contains("items.shield_breaker");
         if (!var3 && var4) {
            return false;
         } else {
            int var5 = var2 != null ? var2.getInt("slot", 14) : 14;
            var0.set("items.block_breaking", null);
            var0.set("items.shield_breaker.slot", var5);
            var0.set("items.shield_breaker.material", "NETHERITE_AXE");
            var0.set("items.shield_breaker.name", "&eShield Breaker: {state}");
            var0.set(
               "items.shield_breaker.lore",
               List.of(
                  "&7Switch to an axe and disable",
                  "&7the target shield before crystals",
                  " ",
                  "&7Status: {state}",
                  " ",
                  "&7When ON, shielded targets",
                  "&7are handled before spam pressure.",
                  " ",
                  "&eClick to toggle"
               )
            );
            if (var1) {
               var0.set("items.shield_breaker.action", "toggle_shield_breaker");
            } else {
               var0.set("items.shield_breaker.action", null);
            }

            return true;
         }
      }
   }

   private static boolean b(ConfigurationSection var0, String var1, String var2) {
      if (var0 != null && var1 != null && var2 != null) {
         ConfigurationSection var3 = var0.getConfigurationSection(var1);
         if (var3 == null) {
            return false;
         } else {
            boolean var4 = false;

            for (String var6 : var3.getKeys(false)) {
               ConfigurationSection var7 = var3.getConfigurationSection(var6);
               if (var7 != null && var7.contains(var2)) {
                  var7.set(var2, null);
                  var4 = true;
               }
            }

            return var4;
         }
      } else {
         return false;
      }
   }

   private static boolean b(ConfigurationSection var0, String var1) {
      ConfigurationSection var2 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var2 == null) {
         return false;
      } else {
         boolean var3 = false;

         for (String var5 : var2.getKeys(false)) {
            ConfigurationSection var6 = var2.getConfigurationSection(var5);
            ConfigurationSection var7 = var6 == null ? null : var6.getConfigurationSection("cpvp");
            if (var7 != null && var7.contains(var1)) {
               var7.set(var1, null);
               var3 = true;
            }
         }

         return var3;
      }
   }

   private static boolean h(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null) {
               String var6 = var5.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT);
               switch (var6) {
                  case "CPVP":
                     var2 |= a(var5, "settings");
                     var2 |= a(var5, "mace");
                     var2 |= a(var5, "cart");
                     var2 |= a(var5, "uhc");
                     var2 |= i(var5);
                     break;
                  case "MACE":
                     var2 |= a(var5, "settings");
                     var2 |= a(var5, "combat");
                     var2 |= a(var5, "cpvp");
                     var2 |= a(var5, "cart");
                     var2 |= a(var5, "uhc");
                     break;
                  case "CART":
                     var2 |= a(var5, "settings");
                     var2 |= a(var5, "combat");
                     var2 |= a(var5, "cpvp");
                     var2 |= a(var5, "mace");
                     var2 |= a(var5, "uhc");
                     break;
                  case "UHC":
                     var2 |= a(var5, "settings");
                     var2 |= a(var5, "combat");
                     var2 |= a(var5, "cpvp");
                     var2 |= a(var5, "mace");
                     var2 |= a(var5, "cart");
                     break;
                  case "DUMMY":
                     var2 |= a(var5, "combat");
                     var2 |= a(var5, "cpvp");
                     var2 |= a(var5, "mace");
                     var2 |= a(var5, "cart");
                     var2 |= a(var5, "uhc");
                     var2 |= a(var5, "settings.pvp-enabled");
                     break;
                  default:
                     var2 |= a(var5, "cpvp");
                     var2 |= a(var5, "mace");
                     var2 |= a(var5, "cart");
                     var2 |= a(var5, "uhc");
               }
            }
         }

         return var2;
      }
   }

   private static boolean i(ConfigurationSection var0) {
      if (var0 == null) {
         return false;
      } else {
         boolean var1 = false;
         ConfigurationSection var2 = var0.getConfigurationSection("combat");
         if (var2 == null) {
            var2 = var0.createSection("combat");
            var1 = true;
         }

         boolean var3 = var2.getBoolean("shield-breaker", true);

         for (String var5 : new ArrayList<>(var2.getKeys(false))) {
            if (!"shield-breaker".equals(var5)) {
               var2.set(var5, null);
               var1 = true;
            }
         }

         if (!var2.contains("shield-breaker")) {
            var2.set("shield-breaker", var3);
            var1 = true;
         }

         return var1;
      }
   }

   private static boolean j(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null) {
               String var6 = var5.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT);
               if (!"CPVP".equals(var6) && !"MACE".equals(var6) && !"CART".equals(var6) && !"UHC".equals(var6)) {
                  ConfigurationSection var7 = var5.getConfigurationSection("settings");
                  if (var7 == null) {
                     var7 = var5.createSection("settings");
                     var2 = true;
                  }

                  var2 |= a(var7, "shield-reset.enabled", true);
                  var2 |= a(var7, "shield-reset.delay-seconds", 5.0);
                  var2 |= a(var7, "shield-reset.axe-stun-seconds", 5.0);
                  var2 |= a(var7, "shield-durability.unbreaking-3", false);
                  var2 |= a(var7, "shield-durability.unbreakable", false);
               }
            }
         }

         return var2;
      }
   }

   private static boolean k(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            var2 |= a(var5, "despawn-on-owner-world-change", true);
         }

         return var2;
      }
   }

   private static boolean l(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null && "NORMAL".equalsIgnoreCase(var5.getString("bot-type", "NORMAL").trim())) {
               ConfigurationSection var6 = var5.getConfigurationSection("combat");
               if (var6 == null) {
                  var6 = var5.createSection("combat");
                  var2 = true;
               }

               var2 |= a(var6, "gapple-enabled", true);
               var2 |= a(var6, "gapple-health-hearts", 4.5);
               var2 |= a(var6, "potion-mode", Integer.valueOf(2));
            }
         }

         return var2;
      }
   }

   private static boolean m(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null) {
               String var6 = var5.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT);
               ConfigurationSection var7 = var5.getConfigurationSection("inventory");
               if (var7 == null) {
                  var7 = var5.createSection("inventory");
                  var2 = true;
               }

               var2 |= a(var7, "armor-durability.breakable", true);
               var2 |= a(var7, "armor-durability.unbreaking-3", !"MACE".equals(var6));
            }
         }

         return var2;
      }
   }

   private static boolean n(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null && "UHC".equalsIgnoreCase(var5.getString("bot-type", "NORMAL").trim())) {
               ConfigurationSection var6 = var5.getConfigurationSection("uhc");
               if (var6 == null) {
                  var6 = var5.createSection("uhc");
                  var2 = true;
               }

               int var7 = Math.max(0, Math.min(3, var6.getInt("skill-level", 3)));
               var2 |= a(var6, "skill-level", Integer.valueOf(3));
               var2 |= a(var6, "aggression", Integer.valueOf(2));
               var2 |= a(var6, "bow-accuracy-percent", Integer.valueOf(nM.bT(var7)));
               var2 |= a(var6, "use-bow", true);
               var2 |= a(var6, "use-crossbow", true);
               var2 |= a(var6, "use-lava", true);
               var2 |= a(var6, "use-water", true);
               var2 |= a(var6, "use-webs", true);
               var2 |= a(var6, "use-gapples", true);
               var2 |= a(var6, "use-axe-disable", true);
               boolean var8 = var6.getBoolean("use-axe-disable", true);
               if (!var8 && var6.getBoolean("use-shield-stun", false)) {
                  var6.set("use-shield-stun", false);
                  var2 = true;
               } else {
                  var2 |= a(var6, "use-shield-stun", var8);
               }

               if (!var6.getBoolean("enabled", true)) {
                  var6.set("enabled", true);
                  var2 = true;
               } else {
                  var2 |= a(var6, "enabled", true);
               }

               var2 |= a(var6, "web-trap-frequency-percent", Integer.valueOf(85));
               var2 |= a(var6, "web-lava-combo-frequency-percent", Integer.valueOf(90));
               if (!var6.contains("full-box-frequency-percent") || var6.getInt("full-box-frequency-percent", 0) != 0) {
                  var6.set("full-box-frequency-percent", 0);
                  var2 = true;
               }

               var2 |= a(var6, "melee-accuracy-percent", Integer.valueOf(nM.bU(var7)));
               var2 |= a(var6, "ranged-frequency-percent", Integer.valueOf(60));
               var2 |= a(var6, "adaptive-mind-games", true);
               var2 |= a(var6, "use-shield-defense", true);
               var2 |= a(var6, "infinite-inventory", true);
               var2 |= a(var6, "rage-enabled", true);
               ConfigurationSection var9 = var5.getConfigurationSection("inventory");
               if (var9 == null) {
                  var9 = var5.createSection("inventory");
                  var2 = true;
               }

               String var10 = vm.fv(var9.getString("armor-type", "diamond"));
               var2 |= a(var9, "helmet-material", var10);
               var2 |= a(var9, "chestplate-material", var10);
               var2 |= a(var9, "leggings-material", var10);
               var2 |= a(var9, "boots-material", var10);
               var2 |= a(var9, "helmet-enchant", "protection:3");
               var2 |= a(var9, "chestplate-enchant", "protection:3");
               var2 |= a(var9, "leggings-enchant", "protection:3");
               var2 |= a(var9, "boots-enchant", "protection:3");
               if (!"shield".equalsIgnoreCase(var9.getString("offhand-type", ""))) {
                  var9.set("offhand-type", "shield");
                  var2 = true;
               } else {
                  var2 |= a(var9, "offhand-type", "shield");
               }

               if (!var9.contains("totem-count") || var9.getInt("totem-count", 0) != 0) {
                  var9.set("totem-count", 0);
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   private static boolean o(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null && "CART".equalsIgnoreCase(var5.getString("bot-type", "NORMAL").trim())) {
               ConfigurationSection var6 = var5.getConfigurationSection("cart");
               if (var6 == null) {
                  var6 = var5.createSection("cart");
                  var2 = true;
               }

               int var7 = Math.max(0, Math.min(3, var6.getInt("skill-level", 3)));
               boolean var8 = var6.getBoolean("use-pearls", true);
               boolean var9 = var6.contains("use-chain-cart") ? var6.getBoolean("use-chain-cart", true) : var6.getBoolean("use-stacking", true);
               boolean var10 = var6.contains("defensive-awareness") ? var6.getBoolean("defensive-awareness", true) : var6.getBoolean("avoid-enemy-carts", true);
               if (!var6.getBoolean("enabled", true)) {
                  var6.set("enabled", true);
                  var2 = true;
               } else {
                  var2 |= a(var6, "enabled", true);
               }

               var2 |= a(var6, "skill-level", Integer.valueOf(3));
               var2 |= a(var6, "aggression", Integer.valueOf(2));
               var2 |= a(var6, "place-success-chance-percent", Integer.valueOf(nM.bJ(var7)));
               var2 |= a(var6, "ignite-timing-success-chance-percent", Integer.valueOf(nM.bK(var7)));
               var2 |= a(var6, "use-chain-cart", var9);
               var2 |= a(var6, "use-stacking");
               var2 |= a(var6, "use-pearls", true);
               var2 |= a(var6, "use-gapples", true);
               var2 |= a(var6, "use-melee-pressure", true);
               var2 |= a(var6, "use-obsidian-platform", true);
               var2 |= a(var6, "defensive-awareness", var10);
               var2 |= a(var6, "avoid-enemy-carts");
               var2 |= a(var6, "use-pre-cart", true);
               var2 |= a(var6, "use-pre-rail", true);
               var2 |= a(var6, "use-insta-cart", true);
               var2 |= a(var6, "use-crossbow", true);
               var2 |= a(var6, "use-pearl-cart", var8);
               if (!var6.getBoolean("use-pearls", true) && var6.getBoolean("use-pearl-cart", false)) {
                  var6.set("use-pearl-cart", false);
                  var2 = true;
               }

               var2 |= a(var6, "use-block-cart", true);
               var2 |= a(var6, "use-ledge-cart", true);
               var2 |= a(var6, "pre-cart-frequency-percent", Integer.valueOf(55));
               var2 |= a(var6, "pre-rail-frequency-percent", Integer.valueOf(62));
               var2 |= a(var6, "insta-cart-frequency-percent", Integer.valueOf(82));
               var2 |= a(var6, "crossbow-frequency-percent", Integer.valueOf(45));
               var2 |= a(var6, "pearl-cart-frequency-percent", Integer.valueOf(30));
               var2 |= a(var6, "block-cart-frequency-percent", Integer.valueOf(45));
               var2 |= a(var6, "ledge-cart-frequency-percent", Integer.valueOf(35));
               var2 |= a(var6, "chain-cart-frequency-percent", Integer.valueOf(40));
               var2 |= a(var6, "defensive-awareness-percent", Integer.valueOf(94));
               var2 |= a(var6, "infinite-inventory", true);
               var2 |= a(var6, "adaptive-mind-games", true);
               var2 |= a(var6, "humanization-percent", Integer.valueOf(80));
               ConfigurationSection var11 = var5.getConfigurationSection("inventory");
               if (var11 == null) {
                  var11 = var5.createSection("inventory");
                  var2 = true;
               }

               int var12 = Math.max(0, var11.getInt("totem-count", 2));
               if (!var11.contains("totem-count")) {
                  var11.set("totem-count", var12);
                  var2 = true;
               }

               String var13 = var12 > 0 ? "totem" : "none";
               if (!var13.equalsIgnoreCase(var11.getString("offhand-type", ""))) {
                  var11.set("offhand-type", var13);
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   private static boolean p(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("templates");
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = false;

         for (String var4 : var1.getKeys(false)) {
            ConfigurationSection var5 = var1.getConfigurationSection(var4);
            if (var5 != null) {
               String var6 = var5.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT);
               if ("MACE".equals(var6)) {
                  ConfigurationSection var7 = var5.getConfigurationSection("mace");
                  if (var7 == null) {
                     var7 = var5.createSection("mace");
                     var2 = true;
                  }

                  if (!var7.getBoolean("enabled", true)) {
                     var7.set("enabled", true);
                     var2 = true;
                  } else {
                     var2 |= a(var7, "enabled", true);
                  }

                  int var8 = Math.max(0, Math.min(3, var7.getInt("skill-level", 2)));
                  var2 |= a(var7, "aim-success-chance-percent", Integer.valueOf(nM.bY(var8)));
                  var2 |= a(var7, "stun-slam-success-chance-percent", Integer.valueOf(nM.bZ(var8)));
                  var2 |= a(var7, "breach-swap-success-chance-percent", Integer.valueOf(nM.ca(var8)));
                  var2 |= a(var7, "pearl-wind-success-chance-percent", Integer.valueOf(nM.cb(var8)));
               }
            }
         }

         return var2;
      }
   }

   private static boolean a(ConfigurationSection var0, String var1, Object var2) {
      if (var0 != null && var1 != null && !var0.contains(var1)) {
         var0.set(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   private static boolean q(ConfigurationSection var0) {
      ConfigurationSection var1 = var0 == null ? null : var0.getConfigurationSection("nameplates.text-display");
      if (var1 == null) {
         return false;
      } else {
         int var2 = var1.getInt("settings-revision", 0);
         if (var2 >= 4) {
            return false;
         } else {
            boolean var3 = false;
            if (var2 < 2) {
               if (!var1.getBoolean("enabled", false)) {
                  var1.set("enabled", true);
                  var3 = true;
               }

               if (var1.contains("shadowed") && !var1.contains("appearance.text-shadow")) {
                  var1.set("appearance.text-shadow", var1.getBoolean("shadowed", true));
                  var3 = true;
               }

               if (var1.contains("see-through") && !var1.contains("appearance.see-through-walls")) {
                  var1.set("appearance.see-through-walls", var1.getBoolean("see-through", false));
                  var3 = true;
               }

               if (var1.contains("default-background") && !var1.contains("appearance.background.mode")) {
                  var1.set("appearance.background.mode", var1.getBoolean("default-background", false) ? "VANILLA" : "NONE");
                  var3 = true;
               }

               if (var1.contains("scale") && !var1.contains("appearance.scale")) {
                  double var4 = var1.getDouble("scale", 1.0);
                  var1.set("appearance.scale", Math.abs(var4 - 1.0) <= 1.0E-6 ? 0.8 : var4);
                  var3 = true;
               }

               if (var1.contains("vertical-offset") && !var1.contains("appearance.vertical-offset")) {
                  double var19 = var1.getDouble("vertical-offset", 0.35);
                  var1.set("appearance.vertical-offset", Math.abs(var19 - 0.35) <= 1.0E-6 ? 0.2 : var19);
                  var3 = true;
               }

               if (var1.contains("line-width") && !var1.contains("appearance.line-width")) {
                  var1.set("appearance.line-width", var1.getInt("line-width", 200));
                  var3 = true;
               }

               if (var1.contains("view-range") && !var1.contains("visibility.max-distance")) {
                  double var20 = var1.getDouble("view-range", 1.0);
                  var1.set("visibility.max-distance", Math.abs(var20 - 1.0) <= 1.0E-6 ? 60.0 : var20 * 64.0);
                  var3 = true;
               }

               if (var1.contains("update-interval-ticks") && !var1.contains("refresh-interval-ticks")) {
                  long var21 = var1.getLong("update-interval-ticks", 2L);
                  var1.set("refresh-interval-ticks", var21 == 2L ? 10L : var21);
                  var3 = true;
               }

               var3 |= a(var1, "shadowed");
               var3 |= a(var1, "see-through");
               var3 |= a(var1, "default-background");
               var3 |= a(var1, "scale");
               var3 |= a(var1, "vertical-offset");
               var3 |= a(var1, "view-range");
               var3 |= a(var1, "line-width");
               var3 |= a(var1, "update-interval-ticks");
               var3 |= a(var1, "health.decimal-places", 1, 0);
               var3 |= d(var1, "health.format", "&c{health} HP", "&c{health} ❤");
               var1.set("settings-revision", 2);
               var3 = true;
            }

            if (var2 < 3) {
               var3 |= a(var1, "appearance.vertical-offset", 0.2, 0.25);
               var3 |= d(var1, "health.format", "&c{health} ❤", "&c{health}❤");
               var1.set("settings-revision", 3);
               var3 = true;
            }

            if (var2 < 4) {
               var3 |= a(var1, "appearance.scale", 0.8, 1.0);
               var1.set("settings-revision", 4);
               var3 = true;
            }

            return var3;
         }
      }
   }

   private static boolean r(ConfigurationSection var0) {
      boolean var1 = false;
      var1 |= b(var0, "items.info.lore", "&7Customize all plugin GUIs!", "&7Customize GUI item positions only!");
      var1 |= c(var0, "items.info.lore", "&7• Change item materials");
      var1 |= c(var0, "items.info.lore", "&7• Edit item names & lores");
      var1 |= c(var0, "items.info.lore", "&7• Add glow effects");
      var1 |= b(var0, "items.info.lore", "&7• Reset to defaults", "&7• Reset layouts to defaults");
      var1 |= c(var0, "items.info.lore", "&7• Move items to different slots", "&7• Swap items by clicking two slots");
      var1 |= c(var0, "items.info.lore", "&7• Reset layouts to defaults", "&8Item material/name/lore are config-only");
      var1 |= b(var0, "items.help.lore", "&71. Select a GUI to edit", "&71. Select a GUI layout to edit");
      var1 |= b(var0, "items.help.lore", "&72. &eLeft-click &7an item to move it", "&72. &eLeft-click &7an item to select it");
      var1 |= b(var0, "items.help.lore", "&73. Click an empty slot to place", "&73. Click another slot to move/swap");
      var1 |= c(var0, "items.help.lore", "&74. &eShift+Right-click &7to edit item details");
      var1 |= b(var0, "items.help.lore", "&75. Click &aSave &7to apply changes", "&74. Click &aSave &7to apply layout changes");
      ConfigurationSection var2 = var0.getConfigurationSection("items");
      if (var2 != null) {
         for (String var4 : var2.getKeys(false)) {
            var1 |= b(var2, var4 + ".lore", "&eClick to edit this GUI", "&eClick to edit this GUI layout");
         }
      }

      return var1;
   }

   private static boolean s(ConfigurationSection var0) {
      boolean var1 = false;
      var1 |= b(var0, "items.info.lore", "&7Totems: &e{totem_count}", "&7Off Hand: {offhand_summary}");
      var1 |= b(var0, "items.info.lore", "&7UHC: Left = enchant, Right = material", "{equipment_mode_hint}");
      var1 |= c(var0, "items.info.lore", "{equipment_mode_hint}", "{resource_summary}");
      var1 |= c(var0, "items.info.lore", "{resource_summary}", "{utility_summary}");

      for (String var3 : List.of("helmet", "chestplate", "leggings", "boots")) {
         String var4 = "items." + var3 + ".lore";
         var1 |= b(var0, var4, "&eLeft-click &7to cycle enchant", "&e{armor_primary_action}");
         var1 |= b(var0, var4, "&7None → Protection I → II → III → IV", "&7{armor_primary_cycle}");
         var1 |= b(var0, var4, "&eRight-click &7to toggle material", "&e{armor_secondary_action}");
         var1 |= b(var0, var4, "&7Iron ↔ Diamond", "&7{armor_secondary_cycle}");
         var1 |= b(var0, var4, "&e{armor_primary_action}", "{armor_primary_action}");
         var1 |= b(var0, var4, "&7{armor_primary_cycle}", "{armor_primary_cycle}");
         var1 |= b(var0, var4, "&e{armor_secondary_action}", "{armor_secondary_action}");
         var1 |= b(var0, var4, "&7{armor_secondary_cycle}", "{armor_secondary_cycle}");
      }

      var1 |= b(var0, "items.mainhand.lore", "&7Pick up a sword from your inventory,", "&7Cursor, hotbar and held swords");
      var1 |= b(var0, "items.mainhand.lore", "&7then click here to set it.", "&7are supported.");
      var1 |= b(var0, "items.armor_toggle.lore", "&7Netherite ↔ Diamond", "&7{armor_material_cycle}");
      var1 |= b(var0, "items.leggings_material.lore", "&7Netherite ↔ Diamond", "&7{leggings_material_cycle}");
      var1 |= d(var0, "items.offhand.name", "&6&lOff Hand - Totems", "{offhand_title}");
      var1 |= b(var0, "items.offhand.lore", "&7Totem Count: &e{totem_count}", "{offhand_current}");
      var1 |= b(var0, "items.offhand.lore", "&eClick to cycle count", "{offhand_action}");
      return var1 | b(var0, "items.offhand.lore", "&72 → 4 → 8 → 16 → 32 → 64 → 99", "{offhand_cycle}");
   }

   private static boolean t(ConfigurationSection var0) {
      boolean var1 = false;
      ConfigurationSection var2 = var0.getConfigurationSection("items.restore_kit");
      ConfigurationSection var3 = var0.getConfigurationSection("items.uhc_restore_kit");
      ConfigurationSection var4 = var0.getConfigurationSection("items.cart_restore_kit");
      if (var2 == null && (var3 != null || var4 != null)) {
         ConfigurationSection var5 = var3 != null ? var3 : var4;
         var2 = var0.createSection("items.restore_kit");

         for (Entry var7 : var5.getValues(false).entrySet()) {
            var2.set((String)var7.getKey(), var7.getValue());
         }

         var1 = true;
      }

      if (var2 != null) {
         var1 |= a(var0, "items.restore_kit.slot", 43, 44);
         var1 |= d(var0, "items.restore_kit.name", "&a&lRestore UHC Kit", "&a&lRestore {restore_kit_name}");
         var1 |= d(var0, "items.restore_kit.name", "&a&lRestore Cart Inventory", "&a&lRestore {restore_kit_name}");
         var1 |= b(var0, "items.restore_kit.lore", "&7Restore the complete default UHC loadout", "&7Restore the complete default {restore_kit_name}");
         var1 |= b(var0, "items.restore_kit.lore", "&7Restore the complete default Cart loadout", "&7Restore the complete default {restore_kit_name}");
         var1 |= b(var0, "items.restore_kit.lore", "&7Restore the default UHC equipment", "&7Restore the complete default {restore_kit_name}");
         var1 |= b(var0, "items.restore_kit.lore", "&7Restore the default Cart equipment", "&7Restore the complete default {restore_kit_name}");
         if (!"restore_mode_kit".equalsIgnoreCase(var0.getString("items.restore_kit.action", ""))) {
            var0.set("items.restore_kit.action", "restore_mode_kit");
            var1 = true;
         }
      }

      if (var0.contains("items.uhc_restore_kit")) {
         var0.set("items.uhc_restore_kit", null);
         var1 = true;
      }

      if (var0.contains("items.cart_restore_kit")) {
         var0.set("items.cart_restore_kit", null);
         var1 = true;
      }

      return var1;
   }

   private static boolean u(ConfigurationSection var0) {
      boolean var1 = false;
      var1 |= a(var0, "items.close.slot", 49, 50);
      var1 |= d(var0, "title", "&6&lDefault Armor Trims", "&6&l{bot_type} Armor Trims");
      var1 |= d(var0, "items.info.name", "&6&lDefault Armor Trims", "&6&l{bot_type} Armor Trims");
      var1 |= b(var0, "items.info.lore", "&7Configure armor trims for new bots", "&7Configure trims for new {bot_type} bots");
      var1 |= b(var0, "items.close.lore", "&f/plugins/PracticeBot/default_inv.yml", "&f/plugins/PracticeBot/bot_trim.yml");

      for (String var3 : List.of("helmet", "chest", "legs", "boots")) {
         String var4 = switch (var3) {
            case "chest" -> "chestplate";
            case "legs" -> "leggings";
            default -> var3;
         };
         var1 |= b(var0, "items." + var4 + ".lore", "&7Trim: &8None", "&7Trim: {" + var3 + "_trim}");
         var1 |= b(var0, "items." + var4 + ".lore", "&7Protection IV", "&7Applied to newly spawned bots");
         var1 |= b(var0, "items." + var4 + ".lore", "&7Applied to newly spawned bots", "&7Applied to new {bot_type} bots");
         var1 |= c(var0, "items." + var3 + "_trim_pattern.lore", "&7to add armor trim pattern", "&7Current: {" + var3 + "_trim_pattern}");
         var1 |= c(var0, "items." + var3 + "_trim_material.lore", "&7to set trim color", "&7Current: {" + var3 + "_trim_material}");
      }

      return var1;
   }

   private static boolean v(ConfigurationSection var0) {
      boolean var1 = false;

      for (String var3 : List.of("helmet", "chest", "legs", "boots")) {
         String var4 = switch (var3) {
            case "chest" -> "chest";
            case "legs" -> "leggings";
            default -> var3;
         };
         var1 |= a(
            var0,
            "items." + var3 + "_pattern.lore",
            List.of("&7Set the " + var4 + " trim pattern"),
            List.of("&7Current: &f{value}", "&eClick with a smithing template to set", "&cRight-click to clear")
         );
         var1 |= a(
            var0,
            "items." + var3 + "_material.lore",
            List.of("&7Set the " + var4 + " trim material"),
            List.of("&7Current: &f{value}", "&eClick with a trim material to set", "&cRight-click to clear")
         );
         var1 |= a(
            var0,
            "items." + var3 + "_display.lore",
            List.of("&7Cycle the " + var4 + " enchant"),
            List.of("&7Material: &f{material}", "&7Enchant: &f{enchant}", "&7Trim: &f{trim}", "{armor_edit_hint}")
         );
      }

      var1 |= a(
         var0,
         "items.main_hand.lore",
         List.of("&7Place any tool or weapon on your cursor and click", "&7Right-click to clear the custom item"),
         List.of("&7Current: &f{value}", "{main_hand_rule}", "&7Right-click to restore the mode default")
      );
      var1 |= d(var0, "items.totem_count.name", "&e&lTotem Count", "{offhand_title}");
      return var1
         | a(
            var0, "items.totem_count.lore", List.of("&7Adjust the totem stack amount"), List.of("&7Current: &f{value}", "{offhand_status}", "{offhand_action}")
         );
   }

   private static boolean w(ConfigurationSection var0) {
      boolean var1 = false;
      if (d(var0, "items.skill.lore", "&7Controls hit confirmation,", "&7Controls aim, shield disables,")) {
         var1 |= b(var0, "items.skill.lore", "&7Controls hit confirmation,", "&7Controls aim, shield disables,");
         var1 |= b(var0, "items.skill.lore", "&7chain confidence and aim timing.", "&7Breach hits and air teleports.");
         var1 |= b(var0, "items.skill.lore", "&eClick to cycle", "&eLeft-click to increase skill");
         var1 |= c(var0, "items.skill.lore", "&7Breach hits and air teleports.", "&7Aim success: &f{aim_chance}%");
         var1 |= c(var0, "items.skill.lore", "&eLeft-click to increase skill", "&eRight-click to decrease skill");
         var1 |= c(var0, "items.skill.lore", "&eRight-click to decrease skill", "&eShift+Left/Right: +/- 5% aim");
      }

      if (d(var0, "items.aggression.lore", "&7Controls pressure, chase speed", "&7Controls how frequently the bot")) {
         var1 |= b(var0, "items.aggression.lore", "&7Controls pressure, chase speed", "&7Controls how frequently the bot");
         var1 |= b(var0, "items.aggression.lore", "&7and engage frequency.", "&7commits to attacks.");
         var1 |= b(var0, "items.aggression.lore", "&eClick to cycle", "&eLeft-click to increase");
         var1 |= c(var0, "items.aggression.lore", "&eLeft-click to increase", "&eRight-click to decrease");
      }

      if (d(var0, "items.landing_chance.lore", "&7Chance to land and enter", "&7Chance to land for ground combat.")) {
         var1 |= b(var0, "items.landing_chance.lore", "&eClick to cycle", "&eLeft-click to increase");
         var1 |= c(var0, "items.landing_chance.lore", "&eLeft-click to increase", "&eRight-click to decrease");
      }

      if (d(var0, "items.pearls.lore", "&7Use only Ender Pearl first,", "&7then Wind Charge on the same line.")) {
         var1 |= c(var0, "items.pearls.lore", " ", "&7Teleport success: &f{pearl_chance}%");
         var1 |= c(var0, "items.pearls.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
      }

      if (d(var0, "items.breach_swap.lore", "&7Use sword-to-Breach Mace swap", "&7instead of sword-only pressure.")) {
         var1 |= c(var0, "items.breach_swap.lore", " ", "&7Swap success: &f{breach_chance}%");
         var1 |= c(var0, "items.breach_swap.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
      }

      if (d(var0, "items.axe_disable.lore", "&7Use axe pressure when the", "&7target shields the hit angle.")) {
         var1 |= c(var0, "items.axe_disable.lore", " ", "&7Stun Slam success: &f{stun_chance}%");
         var1 |= c(var0, "items.axe_disable.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
      }

      var1 |= d(var0, "items.counter_slam.name", "&aCounter/Stun Slam: {state}", "&aCounter Slam: {state}");
      if (d(var0, "items.counter_slam.lore", "&7Use shield disable into", "&7Dodge incoming mace pressure")) {
         var1 |= b(var0, "items.counter_slam.lore", "&7Use shield disable into", "&7Dodge incoming mace pressure");
         var1 |= b(var0, "items.counter_slam.lore", "&7confirmed mace punish.", "&7and punish the landing.");
      }

      return var1;
   }

   private static boolean c(ConfigurationSection var0, String var1) {
      boolean var2 = false;
      switch (var1) {
         case "gui/spawn_selection.yml":
            for (String var34 : List.of("normal_bot", "cpvp_bot", "mace_bot", "cart_bot", "uhc_bot")) {
               var2 |= b(var0, var34, "available", e(var0, var34), "locked", "BARRIER");
            }
            break;
         case "gui/settings_menu.yml":
            var2 |= a(var0, List.of("look", "resistance", "pvp_settings", "follow", "random", "use_shield"));
            var2 |= b(var0, "hold_shield", "disabled", "RED_DYE", "off_hand", e(var0, "hold_shield"), "main_hand", e(var0, "hold_shield"));
            break;
         case "gui/pvp_settings.yml":
            var2 |= a(
               var0,
               List.of(
                  "pvp_enabled",
                  "strafe",
                  "wtap",
                  "stap",
                  "crits",
                  "shield_breaker",
                  "retreat",
                  "gapple_enabled",
                  "potion_strength",
                  "potion_speed",
                  "potion_fire_resistance"
               )
            );
            var2 |= b(
               var0,
               "potion_effects",
               "disabled",
               "RED_DYE",
               "strength",
               e(var0, "potion_effects"),
               "strength_speed",
               e(var0, "potion_effects"),
               "all",
               e(var0, "potion_effects")
            );
            var2 |= a(var0, "reach", "level_0", "level_1", "level_2", "level_3");
            var2 |= a(var0, "crit_chance", "level_0", "level_1", "level_2", "level_3");
            var2 |= a(var0, "crit_speed", "slow", "normal", "fast");
            var2 |= a(var0, "aggro", "low", "medium", "high");
            break;
         case "gui/cpvp_settings.yml":
            var2 |= d(var0, "skill_level");
            break;
         case "gui/mace_settings.yml":
            var2 |= x(var0);
            break;
         case "gui/cart_settings.yml":
            var2 |= y(var0);
            break;
         case "gui/uhc_settings.yml":
            var2 |= z(var0);
            break;
         case "gui/template_editor_main.yml":
            var2 |= b(
               var0,
               "bot_type",
               "normal",
               "IRON_SWORD",
               "cpvp",
               "END_CRYSTAL",
               "mace",
               "MACE",
               "cart",
               "TNT_MINECART",
               "uhc",
               "GOLDEN_APPLE",
               "dummy",
               "TARGET"
            );
            var2 |= b(var0, "target_binding", "none", "BARRIER", "bot", "ARMOR_STAND", "required", "PLAYER_HEAD");
            var2 |= b(var0, "death_mode", "respawn", "TOTEM_OF_UNDYING", "remove", "BONE");
            var2 |= b(var0, "kill_mode", "despawn", "BONE", "respawn", "TOTEM_OF_UNDYING", "none", "BARRIER");
            var2 |= b(
               var0,
               "combat_menu",
               "normal",
               "DIAMOND_SWORD",
               "cpvp",
               "END_CRYSTAL",
               "mace",
               "MACE",
               "cart",
               "TNT_MINECART",
               "uhc",
               "GOLDEN_APPLE",
               "dummy",
               "REDSTONE_TORCH"
            );
            var2 |= a(var0, List.of("warmup"));
            break;
         case "gui/template_editor_behavior.yml":
            var2 |= a(var0, List.of("look", "follow", "random", "hold_shield", "use_shield", "resistance", "frozen", "pvp_enabled"));
            var2 |= b(var0, "shield_hand", "off_hand", "SHIELD", "main_hand", "NETHERITE_SWORD");
            break;
         case "gui/template_editor_combat.yml":
            var2 |= a(var0, List.of("strafe", "wtap", "stap", "crits", "shield_breaker", "retreat", "gapple_enabled"));
            var2 |= b(
               var0,
               "potion_effects",
               "disabled",
               "RED_DYE",
               "strength",
               e(var0, "potion_effects"),
               "strength_speed",
               e(var0, "potion_effects"),
               "all",
               e(var0, "potion_effects")
            );
            var2 |= a(var0, "reach", "level_0", "level_1", "level_2", "level_3");
            var2 |= a(var0, "crit_chance", "level_0", "level_1", "level_2", "level_3");
            var2 |= a(var0, "crit_speed", "level_0", "level_1", "level_2");
            var2 |= a(var0, "aggression", "level_0", "level_1", "level_2");
            break;
         case "gui/template_editor_cpvp.yml":
            var2 |= d(var0, "skill");
            break;
         case "gui/template_editor_mace.yml":
            var2 |= x(var0);
            break;
         case "gui/template_editor_cart.yml":
            var2 |= y(var0);
            break;
         case "gui/template_editor_uhc.yml":
            var2 |= z(var0);
            break;
         case "gui/bot_inventory.yml":
            var2 |= c(var0, "helmet", "runtime");
            var2 |= c(var0, "chestplate", "runtime");
            var2 |= c(var0, "leggings", "runtime");
            var2 |= c(var0, "boots", "runtime");
            var2 |= c(var0, "armor_toggle", "runtime");
            var2 |= c(var0, "leggings_material", "runtime");
            var2 |= c(var0, "mainhand", "runtime");
            var2 |= c(var0, "offhand", "totem", "shield", "empty");
            break;
         case "gui/template_editor_inventory.yml":
            for (String var33 : List.of(
               "helmet_pattern",
               "helmet_display",
               "helmet_material",
               "helmet_piece_material",
               "chest_pattern",
               "chest_display",
               "chest_material",
               "chest_piece_material",
               "legs_pattern",
               "legs_display",
               "legs_material",
               "legs_piece_material",
               "boots_pattern",
               "boots_display",
               "boots_material",
               "boots_piece_material",
               "main_hand",
               "totem_count"
            )) {
               var2 |= c(var0, var33, "runtime");
            }
            break;
         case "gui/admin_inventory.yml":
            for (String var6 : List.of(
               "helmet_trim_pattern",
               "helmet",
               "helmet_trim_material",
               "chest_trim_pattern",
               "chestplate",
               "chest_trim_material",
               "legs_trim_pattern",
               "leggings",
               "legs_trim_material",
               "boots_trim_pattern",
               "boots",
               "boots_trim_material"
            )) {
               var2 |= c(var0, var6, "runtime");
            }
      }

      return var2;
   }

   private static boolean d(ConfigurationSection var0, String var1) {
      boolean var2 = a(var0, List.of("enabled", "shield_breaker", "pearls", "mace", "gapples", "strafe", "obsidian", "anchoring"));
      return var2 | a(var0, var1, "level_easy", "level_medium", "level_hard", "level_pro");
   }

   private static boolean x(ConfigurationSection var0) {
      boolean var1 = a(
         var0,
         List.of(
            "enabled",
            "ground_pop",
            "pearls",
            "elytra",
            "shield_defense",
            "wind_burst_chain",
            "breach_swap",
            "axe_disable",
            "gapples",
            "potions",
            "counter_slam"
         )
      );
      var1 |= a(var0, "skill", "level_0", "level_1", "level_2", "level_3");
      return var1 | a(var0, "aggression", "level_0", "level_1", "level_2");
   }

   private static boolean y(ConfigurationSection var0) {
      boolean var1 = a(
         var0,
         List.of(
            "enabled",
            "stacking",
            "pre_cart",
            "pre_rail",
            "insta_cart",
            "crossbow",
            "pearl_cart",
            "block_cart",
            "ledge_cart",
            "chain_cart",
            "pearls",
            "gapples",
            "melee",
            "melee_pressure",
            "obsidian",
            "obsidian_platform",
            "avoid_carts",
            "defensive_awareness",
            "infinite_inventory",
            "adaptive_mind_games"
         )
      );
      var1 |= a(var0, "skill", "level_0", "level_1", "level_2", "level_3");
      return var1 | a(var0, "aggression", "level_0", "level_1", "level_2");
   }

   private static boolean z(ConfigurationSection var0) {
      boolean var1 = a(
         var0,
         List.of(
            "enabled",
            "bow",
            "crossbow",
            "lava",
            "water",
            "webs",
            "gapples",
            "axe_disable",
            "shield_stun",
            "adaptive_mind_games",
            "shield_defense",
            "infinite_inventory",
            "rage"
         )
      );
      var1 |= a(var0, "skill", "level_0", "level_1", "level_2", "level_3");
      return var1 | a(var0, "aggression", "level_0", "level_1", "level_2");
   }

   private static boolean a(ConfigurationSection var0, List<String> var1) {
      boolean var2 = false;

      for (String var4 : var1) {
         var2 |= b(var0, var4, "enabled", e(var0, var4), "disabled", "RED_DYE");
      }

      return var2;
   }

   private static boolean a(ConfigurationSection var0, String var1, String... var2) {
      boolean var3 = false;
      String var4 = e(var0, var1);

      for (String var8 : var2) {
         var3 |= a(var0, var1, var8, var4);
      }

      return var3;
   }

   private static boolean b(ConfigurationSection var0, String var1, String... var2) {
      boolean var3 = false;

      for (byte var4 = 0; var4 + 1 < var2.length; var4 += 2) {
         var3 |= a(var0, var1, var2[var4], var2[var4 + 1]);
      }

      return var3;
   }

   private static boolean a(ConfigurationSection var0, String var1, String var2, String var3) {
      if (var0.isConfigurationSection("items." + var1) && var3 != null && !var3.isBlank()) {
         String var4 = "items." + var1 + ".states." + var2 + ".material";
         if (var0.contains(var4)) {
            return false;
         } else {
            var0.set(var4, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean c(ConfigurationSection var0, String var1, String... var2) {
      if (!var0.isConfigurationSection("items." + var1)) {
         return false;
      } else {
         boolean var3 = false;

         for (String var7 : var2) {
            String var8 = "items." + var1 + ".states." + var7;
            if (var0.getConfigurationSection(var8) == null) {
               var0.createSection(var8);
               var3 = true;
            }
         }

         return var3;
      }
   }

   private static String e(ConfigurationSection var0, String var1) {
      return var0.contains("items." + var1 + ".material") ? var0.getString("items." + var1 + ".material") : null;
   }

   private static boolean d(ConfigurationSection var0, String var1, String... var2) {
      if (var0 != null && var1 != null && var2 != null && var0.contains(var1)) {
         List var3 = var0.getStringList(var1);

         for (String var7 : var2) {
            if (var3.contains(var7)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean b(ConfigurationSection var0, String var1, String var2, String var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var0.contains(var1)) {
         ArrayList var4 = new ArrayList<>(var0.getStringList(var1));
         boolean var5 = false;

         for (int var6 = 0; var6 < var4.size(); var6++) {
            if (var2.equals(var4.get(var6))) {
               var4.set(var6, var3);
               var5 = true;
            }
         }

         if (var5) {
            var0.set(var1, var4);
         }

         return var5;
      } else {
         return false;
      }
   }

   private static boolean a(ConfigurationSection var0, String var1, List<String> var2, List<String> var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var0.contains(var1)) {
         if (!var0.getStringList(var1).equals(var2)) {
            return false;
         } else {
            var0.set(var1, new ArrayList(var3));
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean c(ConfigurationSection var0, String var1, String var2) {
      if (var0 != null && var1 != null && var2 != null && var0.contains(var1)) {
         ArrayList var3 = new ArrayList<>(var0.getStringList(var1));
         boolean var4 = var3.removeIf(var2::equals);
         if (var4) {
            var0.set(var1, var3);
         }

         return var4;
      } else {
         return false;
      }
   }

   private static boolean c(ConfigurationSection var0, String var1, String var2, String var3) {
      if (var0 != null && var1 != null && var3 != null && var0.contains(var1)) {
         ArrayList var4 = new ArrayList<>(var0.getStringList(var1));
         if (var4.contains(var3)) {
            return false;
         } else {
            int var5 = var2 == null ? -1 : var4.indexOf(var2);
            if (var5 >= 0 && var5 + 1 <= var4.size()) {
               var4.add(var5 + 1, var3);
            } else {
               var4.add(var3);
            }

            var0.set(var1, var4);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean a(ConfigurationSection var0, String var1, int var2, int var3) {
      if (var0 != null && var1 != null && var0.contains(var1)) {
         if (var0.getInt(var1) != var2) {
            return false;
         } else {
            var0.set(var1, var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean a(ConfigurationSection var0, String var1, double var2, double var4) {
      if (var0 != null && var1 != null && var0.contains(var1)) {
         if (Math.abs(var0.getDouble(var1) - var2) > 1.0E-6) {
            return false;
         } else {
            var0.set(var1, var4);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean d(ConfigurationSection var0, String var1, String var2, String var3) {
      if (var0 != null && var1 != null && var0.contains(var1)) {
         String var4 = var0.getString(var1);
         if (var4 != null && var4.equalsIgnoreCase(var2)) {
            var0.set(var1, var3);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void a(JavaPlugin var0, File var1, YamlConfiguration var2, String var3) {
      try {
         var2.save(var1);
      } catch (IOException var5) {
         var0.getLogger().warning("Failed to save merged YAML " + var3 + ": " + var5.getMessage());
      }
   }
}
