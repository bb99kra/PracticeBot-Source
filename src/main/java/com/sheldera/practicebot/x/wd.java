/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.vm;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class wd {
    private wd() {
    }

    public static YamlConfiguration a(JavaPlugin javaPlugin, File file, String string) {
        wd.k(file);
        if (!file.exists()) {
            wd.a(javaPlugin, string, file);
        }
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
        YamlConfiguration yamlConfiguration2 = wd.b(javaPlugin, string);
        boolean bl2 = false;
        if (wd.d(yamlConfiguration, string)) {
            bl2 = true;
        }
        if (yamlConfiguration2 != null && wd.a((ConfigurationSection)yamlConfiguration, (ConfigurationSection)yamlConfiguration2)) {
            bl2 = true;
        }
        if (wd.d(yamlConfiguration, string)) {
            bl2 = true;
        }
        if (yamlConfiguration2 != null && !wd.c((ConfigurationSection)yamlConfiguration, (ConfigurationSection)yamlConfiguration2)) {
            yamlConfiguration = wd.a(yamlConfiguration, yamlConfiguration2);
            bl2 = true;
        }
        if (bl2) {
            wd.a(javaPlugin, file, yamlConfiguration, string);
        }
        return yamlConfiguration;
    }

    public static boolean c(JavaPlugin javaPlugin) {
        File file = new File(javaPlugin.getDataFolder(), "config.yml");
        wd.k(file);
        if (!file.exists()) {
            javaPlugin.saveDefaultConfig();
        }
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
        YamlConfiguration yamlConfiguration2 = wd.b(javaPlugin, "config.yml");
        if (yamlConfiguration2 == null) {
            return false;
        }
        boolean bl2 = wd.d(yamlConfiguration, "config.yml");
        if (wd.a((ConfigurationSection)yamlConfiguration, (ConfigurationSection)yamlConfiguration2)) {
            bl2 = true;
        }
        if (wd.d(yamlConfiguration, "config.yml")) {
            bl2 = true;
        }
        if (!wd.c((ConfigurationSection)yamlConfiguration, (ConfigurationSection)yamlConfiguration2)) {
            yamlConfiguration = wd.a(yamlConfiguration, yamlConfiguration2);
            bl2 = true;
        }
        if (bl2) {
            wd.a(javaPlugin, file, yamlConfiguration, "config.yml");
        }
        return bl2;
    }

    private static void k(File file) {
        File file2 = file.getParentFile();
        if (file2 != null && !file2.exists()) {
            file2.mkdirs();
        }
    }

    private static void a(JavaPlugin javaPlugin, String string, File file) {
        try (InputStream inputStream = javaPlugin.getResource(string);){
            if (inputStream == null) {
                javaPlugin.getLogger().warning("Missing bundled resource: " + string);
                return;
            }
            Files.copy(inputStream, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
        catch (IOException iOException) {
            javaPlugin.getLogger().warning("Failed to copy default resource " + string + ": " + iOException.getMessage());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static YamlConfiguration b(JavaPlugin javaPlugin, String string) {
        try (InputStream inputStream = javaPlugin.getResource(string);){
            if (inputStream == null) {
                javaPlugin.getLogger().warning("Missing bundled defaults for " + string);
                YamlConfiguration yamlConfiguration2 = null;
                return yamlConfiguration2;
            }
            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            return yamlConfiguration;
        }
        catch (IOException iOException) {
            javaPlugin.getLogger().warning("Failed to read bundled defaults for " + string + ": " + iOException.getMessage());
            return null;
        }
    }

    private static boolean a(ConfigurationSection configurationSection, ConfigurationSection configurationSection2) {
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            Object object = configurationSection2.get(string);
            if (object instanceof ConfigurationSection) {
                ConfigurationSection configurationSection3 = (ConfigurationSection)object;
                ConfigurationSection configurationSection4 = configurationSection.getConfigurationSection(string);
                if (configurationSection4 == null) {
                    configurationSection4 = configurationSection.createSection(string);
                    bl2 = true;
                }
                if (!wd.a(configurationSection4, configurationSection3)) continue;
                bl2 = true;
                continue;
            }
            if (configurationSection.contains(string)) continue;
            configurationSection.set(string, object);
            bl2 = true;
        }
        return bl2;
    }

    private static YamlConfiguration a(YamlConfiguration yamlConfiguration, YamlConfiguration yamlConfiguration2) {
        YamlConfiguration yamlConfiguration3 = new YamlConfiguration();
        yamlConfiguration3.options().parseComments(true);
        yamlConfiguration3.options().header(yamlConfiguration.options().header());
        wd.a((ConfigurationSection)yamlConfiguration, (ConfigurationSection)yamlConfiguration2, (ConfigurationSection)yamlConfiguration3, "");
        return yamlConfiguration3;
    }

    private static void a(ConfigurationSection configurationSection, ConfigurationSection configurationSection2, ConfigurationSection configurationSection3, String string) {
        for (String string2 : wd.d(configurationSection, configurationSection2)) {
            Object object;
            Object object2;
            ConfigurationSection configurationSection4 = configurationSection.getConfigurationSection(string2);
            if (configurationSection4 != null) {
                object2 = configurationSection3.createSection(string2);
                Object object3 = object = configurationSection2 == null ? null : configurationSection2.getConfigurationSection(string2);
                if (object == null && "templates".equals(string)) {
                    object = wd.b(configurationSection2, configurationSection4);
                }
                wd.a(configurationSection4, (ConfigurationSection)object, (ConfigurationSection)object2, (String)(string.isEmpty() ? string2 : string + "." + string2));
            } else {
                configurationSection3.set(string2, configurationSection.get(string2));
            }
            object2 = configurationSection.getComments(string2);
            if ((object2 == null || object2.isEmpty()) && configurationSection2 != null) {
                object2 = configurationSection2.getComments(string2);
            }
            if (object2 != null && !object2.isEmpty()) {
                configurationSection3.setComments(string2, (List)object2);
            }
            if (((object = configurationSection.getInlineComments(string2)) == null || object.isEmpty()) && configurationSection2 != null) {
                object = configurationSection2.getInlineComments(string2);
            }
            if (object == null || object.isEmpty()) continue;
            configurationSection3.setInlineComments(string2, (List)object);
        }
    }

    private static ConfigurationSection b(ConfigurationSection configurationSection, ConfigurationSection configurationSection2) {
        if (configurationSection == null || configurationSection2 == null) {
            return null;
        }
        String string = configurationSection2.getString("bot-type", "NORMAL").trim();
        for (String string2 : configurationSection.getKeys(false)) {
            ConfigurationSection configurationSection3 = configurationSection.getConfigurationSection(string2);
            if (configurationSection3 == null || !string.equalsIgnoreCase(configurationSection3.getString("bot-type", "NORMAL").trim())) continue;
            return configurationSection3;
        }
        return null;
    }

    private static boolean c(ConfigurationSection configurationSection, ConfigurationSection configurationSection2) {
        return wd.a(configurationSection, configurationSection2, "");
    }

    private static boolean a(ConfigurationSection configurationSection, ConfigurationSection configurationSection2, String string) {
        if (!new ArrayList(configurationSection.getKeys(false)).equals(wd.d(configurationSection, configurationSection2))) {
            return false;
        }
        for (String string2 : configurationSection.getKeys(false)) {
            ConfigurationSection configurationSection3;
            ConfigurationSection configurationSection4 = configurationSection.getConfigurationSection(string2);
            ConfigurationSection configurationSection5 = configurationSection3 = configurationSection2 == null ? null : configurationSection2.getConfigurationSection(string2);
            if (configurationSection4 != null && configurationSection3 == null && "templates".equals(string)) {
                configurationSection3 = wd.b(configurationSection2, configurationSection4);
            }
            if (configurationSection4 == null || configurationSection3 == null || wd.a(configurationSection4, configurationSection3, (String)(string.isEmpty() ? string2 : string + "." + string2))) continue;
            return false;
        }
        return true;
    }

    private static List<String> d(ConfigurationSection configurationSection, ConfigurationSection configurationSection2) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        Set set = configurationSection.getKeys(false);
        if (configurationSection2 != null) {
            for (String string : configurationSection2.getKeys(false)) {
                if (!set.contains(string)) continue;
                linkedHashSet.add(string);
            }
        }
        linkedHashSet.addAll(set);
        return new ArrayList<String>(linkedHashSet);
    }

    private static boolean d(YamlConfiguration yamlConfiguration, String string) {
        String string2 = string == null ? "" : string.replace('\\', '/');
        boolean bl2 = false;
        if (string2.startsWith("gui/") && string2.endsWith(".yml")) {
            bl2 |= wd.c((ConfigurationSection)yamlConfiguration, string2);
        }
        switch (string2) {
            case "config.yml": {
                int n2;
                bl2 |= wd.q((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.base-cooldown-ms");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.crit-cooldowns");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.aggression-cooldown-multipliers");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.aggression-damage-modifiers");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.crit-multiplier");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "pvp.knockback");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.pvp-settings-title");
                if (yamlConfiguration.getInt("mace.defaults-revision", 0) < 1) {
                    yamlConfiguration.set("mace.defaults.use-wind-burst-chain", (Object)false);
                    yamlConfiguration.set("mace.defaults-revision", (Object)1);
                    bl2 = true;
                }
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "cpvp.defaults.risk-weight");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "cpvp.defaults.break-blocks");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "cpvp.difficulty-levels", "risk-weight");
                if (yamlConfiguration.contains("gui.default-inventory-title") && !yamlConfiguration.contains("gui.default-trim-title")) {
                    String string3 = yamlConfiguration.getString("gui.default-inventory-title", "Default Bot Inventory");
                    yamlConfiguration.set("gui.default-trim-title", (Object)("Default Bot Inventory".equalsIgnoreCase(string3) ? "Default Armor Trims" : string3));
                    bl2 = true;
                }
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.default-trim-title", "Default Armor Trims", "{bot_type} Armor Trims");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.default-inventory-title");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.sounds.open", "BLOCK_CHEST_OPEN", "BLOCK_VAULT_OPEN_SHUTTER");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.sounds.close", "BLOCK_CHEST_CLOSE", "BLOCK_VAULT_BREAK");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.sounds.close", "BLOCK_VAULT_CLOSE_SHUTTER", "BLOCK_VAULT_BREAK");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.items-per-step");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.sound");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.volume");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.start-pitch");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.pitch-step");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.phases");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.accent-material");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.page-transition.accent-material");
                if (yamlConfiguration.getInt("gui.animation.revision", 0) < 2) {
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.animation.highlight-material", "CYAN_STAINED_GLASS_PANE", "LIGHT_GRAY_STAINED_GLASS_PANE");
                    yamlConfiguration.set("gui.animation.revision", (Object)2);
                    bl2 = true;
                }
                if ((n2 = yamlConfiguration.getInt("gui.page-transition.revision", 0)) < 2) {
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.page-transition.direction", "RIGHT_TO_LEFT", "CENTER_OUT");
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.page-transition.highlight-material", "ORANGE_STAINED_GLASS_PANE", "LIGHT_BLUE_STAINED_GLASS_PANE");
                }
                if (n2 < 3) {
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.page-transition.highlight-material", "LIGHT_BLUE_STAINED_GLASS_PANE", "LIGHT_GRAY_STAINED_GLASS_PANE");
                    yamlConfiguration.set("gui.page-transition.revision", (Object)3);
                    bl2 = true;
                }
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "gui.animation.complete-sound", "BLOCK_NOTE_BLOCK_CHIME", "BLOCK_AMETHYST_BLOCK_CHIME");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.complete-volume", 0.45, 0.2);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "gui.animation.complete-pitch", 1.35, 1.55);
                break;
            }
            case "bot_templates.yml": {
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "risk-weight");
                bl2 |= wd.h((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.k((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.j((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.m((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.l((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.p((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.o((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.n((ConfigurationSection)yamlConfiguration);
                break;
            }
            case "messages.yml": {
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "bot-type-coming-soon");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "cart-bot-spawned", (Object)"&c&lCart PvP Bot &aspawned!");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "uhc-bot-spawned", (Object)"&b&lUHC Bot &aspawned!");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "cart-bot-despawned", (Object)"&c&lCart PvP Bot despawned!");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "uhc-bot-despawned", (Object)"&c&lUHC Bot despawned!");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.uhc.rage", (Object)"Rage");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.combat.careful", (Object)yamlConfiguration.getString("placeholder-labels.mace.careful", "Careful"));
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.combat.normal", (Object)yamlConfiguration.getString("placeholder-labels.mace.normal", "Normal"));
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.combat.aggressive", (Object)yamlConfiguration.getString("placeholder-labels.mace.aggressive", "Aggressive"));
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.combat.relentless", (Object)yamlConfiguration.getString("placeholder-labels.mace.relentless", "Relentless"));
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "placeholder-labels.combat.pro", (Object)yamlConfiguration.getString("placeholder-labels.mace.pro", "Pro"));
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "invalid-usage.spawnbot", "&eUsage: &6/spawnbot [normal|crystal|mace]", "&eUsage: &6/spawnbot [normal|crystal|mace|cart|uhc]");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "help.spawn-commands", "&e/spawnbot cart &8- &7Cart PvP Bot &8(&eSOON&8)", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "help.spawn-commands", "&e/spawnbot uhc &8- &7UHC PvP Bot &8(&eSOON&8)", "&e/spawnbot uhc &8- &7Spawn a UHC PvP bot");
                bl2 |= wd.c((ConfigurationSection)yamlConfiguration, "help.spawn-commands", "&e/spawnbot mace &8- &7Spawn a Mace PvP bot", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot");
                bl2 |= wd.c((ConfigurationSection)yamlConfiguration, "help.spawn-commands", "&e/spawnbot cart &8- &7Spawn a Cart PvP bot", "&e/spawnbot uhc &8- &7Spawn a UHC PvP bot");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "info.lines", "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP", "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP&7, &eUHC PvP");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "info.lines", "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP", "&7Bot Types: &eNormal PvP&7, &eCrystal PvP&7, &eMace PvP&7, &eCart PvP&7, &eUHC PvP");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "help.admin-commands", "&e/pbadmin inventory &8- &7Edit default bot inventory", "&e/pbadmin trim &8- &7Configure default armor trims");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "help.admin-commands", "&e/pbadmin trim &8- &7Configure default armor trims", "&e/pbadmin trim &8- &7Configure armor trims for each bot mode");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "save-default-inventory", "&aDefault bot inventory saved.", "&aDefault armor trims saved.");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "save-default-inventory", "&aDefault armor trims saved.", "&aSelected bot armor trims saved.");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot move <id> <x> <y> <z> [world] &8- &7Teleport a bot to coordinates", "&e/pbadmin bot move <id|*> <x> <y> <z> [world] &8- &7Teleport one or all bots to coordinates");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot move_here <id> &8- &7Teleport a bot to you", "&e/pbadmin bot move_here <id|*> &8- &7Teleport one or all bots to you");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot stop <id> &8- &7Stop current navigation and velocity", "&e/pbadmin bot stop|continue <id|*> &8- &7Pause or resume bot behavior");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot freeze|unfreeze <id> &8- &7Lock or release a bot in place", "&e/pbadmin bot freeze|unfreeze <id|*> &8- &7Lock or release bots in place");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot heal <id> &8- &7Restore the bot's health", "&e/pbadmin bot heal <id|*> &8- &7Restore bot health");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot target <id> <player> &8- &7Set a combat target", "&e/pbadmin bot target <id|*> <player> &8- &7Set a combat target");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot target_clear <id> &8- &7Clear the combat target", "&e/pbadmin bot target_clear <id|*> &8- &7Clear combat targets");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot give_effect <id> <effect> [seconds] [level] &8- &7Apply an effect", "&e/pbadmin bot give_effect <id|*> <effect> [seconds] [level] &8- &7Apply an effect");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot remove_effect <id> <effect|all> &8- &7Remove effects", "&e/pbadmin bot remove_effect <id|*> <effect|all> &8- &7Remove effects");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "bot-admin.help-lines", "&e/pbadmin bot despawn <id> &8- &7Permanently remove the runtime bot", "&e/pbadmin bot despawn <id|*> &8- &7Permanently remove runtime bots");
                break;
            }
            case "gui/cpvp_settings.yml": {
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.pearl_cooldown.lore", "&7Range: 0.5s - 3.0s", "&7Range: 1.0s - 3.0s");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.risk");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, true);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.anchoring.slot", 34, 16);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reset.slot", 36, 34);
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.heal_threshold.material", "ENCHANTED_GOLDEN_APPLE", "GOLDEN_APPLE");
                break;
            }
            case "gui/pvp_settings.yml": {
                if (yamlConfiguration.getInt("layout-revision", 0) < 2) {
                    boolean bl3;
                    boolean bl4 = bl3 = yamlConfiguration.getInt("size", 27) == 27;
                    if (yamlConfiguration.getInt("size", 27) < 36) {
                        yamlConfiguration.set("size", (Object)36);
                        bl2 = true;
                    }
                    if (bl3) {
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pvp_enabled.slot", 9, 10);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.strafe.slot", 10, 11);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.wtap.slot", 11, 12);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.stap.slot", 12, 13);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crits.slot", 13, 14);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_breaker.slot", 14, 15);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.retreat.slot", 15, 16);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reach.slot", 18, 19);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crit_chance.slot", 19, 20);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crit_speed.slot", 20, 21);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggro.slot", 21, 22);
                        bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.back.slot", 26, 31);
                    }
                    yamlConfiguration.set("layout-revision", (Object)2);
                    bl2 = true;
                }
                if (yamlConfiguration.getInt("layout-revision", 0) < 3) {
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapple_health.slot", 23, 24);
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gapple_health.material", "GOLDEN_APPLE", "REDSTONE");
                    bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gapple_health.name", "&6Golden Apple: &f{gapple_hearts} hearts", "&cGapple Health: &f{gapple_hearts} hearts");
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapple_health.lore", List.of("&7Eat at or below this health.", " ", "&7Range: &f1.0 - 10.0 hearts", "&eLeft-Click: &7+0.5 heart", "&eRight-Click: &7-0.5 heart", "&eShift-Click: &7Reset to 4.5"), List.of("&7Eat at or below this health when enabled.", " ", "&7Range: &f1.0 - 10.0 hearts", "&eLeft-Click: &7+0.5 heart", "&eRight-Click: &7-0.5 heart", "&eShift-Click: &7Reset to 4.5"));
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.info.lore", List.of("&7Natural melee combat configuration", " ", "&7PvP: {pvp_status}", "&7Movement: &fStrafe / W-Tap / S-Tap", "&7Healing: &e{gapple_hearts} hearts", "&7Strength II: {strength_potion_status}", "&7Speed II: {speed_potion_status}", "&7Fire Resistance: {fire_potion_status}"), List.of("&7Natural melee combat configuration", " ", "&7PvP: {pvp_status}", "&7Movement: &fStrafe / W-Tap / S-Tap", "&7Golden Apple: {gapple_status} &8(&e{gapple_hearts} hearts&8)", "&7Potions: {potion_mode}"));
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.potion_strength");
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.potion_speed");
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.potion_fire_resistance");
                    yamlConfiguration.set("layout-revision", (Object)3);
                    bl2 = true;
                }
                if (yamlConfiguration.getInt("layout-revision", 0) >= 4) break;
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gapple_health.material", "REDSTONE", "APPLE");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.potion_effects.name", "&dPotion Effects: {value}", "&dPotion Set: {value}");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.potion_effects.lore", List.of("&7Choose the automatic potion set.", " ", "&cOff", "&cStrength II", "&cStrength II &7/ &bSpeed II", "&cStrength II &7/ &bSpeed II &7/ &6Fire Resistance", " ", "&eClick to cycle"), List.of("&7Auto-splash missing effects.", " ", "&7Modes: &cOff &8> &cSTR &8> &cSTR&7+&bSPD &8> &6All", " ", "&eClick to cycle"));
                yamlConfiguration.set("layout-revision", (Object)4);
                bl2 = true;
                break;
            }
            case "gui/template_editor_combat.yml": {
                if (yamlConfiguration.getInt("layout-revision", 0) < 2) {
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.wtap.slot", 12, 11);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.stap.slot", 14, 12);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crits.slot", 16, 13);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_breaker.slot", 20, 14);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.retreat.slot", 24, 15);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reach.slot", 31, 19);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crit_chance.slot", 28, 20);
                    bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crit_speed.slot", 34, 21);
                    yamlConfiguration.set("layout-revision", (Object)2);
                    bl2 = true;
                }
                if (yamlConfiguration.getInt("layout-revision", 0) >= 3) break;
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gapple_health.material", "REDSTONE", "APPLE");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.potion_effects.lore", List.of("&7Current: {potion_mode}", "&7Choose the automatic potion set.", "", "&cOff", "&cStrength II", "&cStrength II &7/ &bSpeed II", "&cStrength II &7/ &bSpeed II &7/ &6Fire Resistance", "", "&eClick to cycle"), List.of("&7Current: {potion_mode}", "&7Auto-splash missing effects.", "&7Modes: &cOff &8> &cSTR &8> &cSTR&7+&bSPD &8> &6All", "", "&eClick to cycle"));
                yamlConfiguration.set("layout-revision", (Object)3);
                bl2 = true;
                break;
            }
            case "gui/settings_menu.yml": {
                bl2 |= wd.g((ConfigurationSection)yamlConfiguration);
                break;
            }
            case "gui/mace_settings.yml": {
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.landing_chance.slot", 34, 16);
                bl2 |= wd.w((ConfigurationSection)yamlConfiguration);
                break;
            }
            case "gui/cart_settings.yml": {
                if (yamlConfiguration.getInt("size", 45) < 54) {
                    yamlConfiguration.set("size", (Object)54);
                    bl2 = true;
                }
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.stacking");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.avoid_carts");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.adaptive_mind_games");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearls.slot", 20, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 21, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.melee.slot", 22, 30);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.obsidian.slot", 23, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reset.slot", 34, 40);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pre_cart.slot", 19, 30);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pre_rail.slot", 20, 19);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crossbow.slot", 22, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearl_cart.slot", 23, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.block_cart.slot", 24, 20);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.chain_cart.slot", 26, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearls.slot", 28, 23);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 29, 24);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.melee.slot", 30, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.obsidian.slot", 31, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.defensive_awareness.slot", 32, 26);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.defensive_awareness.slot", 26, 34);
                break;
            }
            case "gui/uhc_settings.yml": {
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.fullbox_frequency");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.ranged_frequency");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.infinite_inventory.lore", "&8Default: OFF", "&8Default: ON");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.adaptive_mind_games.slot", 32, 16);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.lava.slot", 21, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.water.slot", 22, 24);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 24, 25);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.axe_disable.slot", 25, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_stun.slot", 26, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_defense.slot", 33, 26);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reset.slot", 34, 35);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crossbow.slot", 20, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.lava.slot", 22, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.webs.slot", 23, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 25, 33);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.axe_disable.slot", 31, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_stun.slot", 32, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.infinite_inventory.slot", 33, 25);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.web_trap_frequency.slot", 28, 20);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.web_lava_frequency.slot", 29, 23);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_defense.slot", 26, 21);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reset.slot", 35, 40);
                break;
            }
            case "gui/bot_inventory.yml": {
                bl2 |= wd.t((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.s((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "placeholders.normal.offhand-action", "&eClick to cycle count", "&eClick &7to cycle, &eShift + Left-click &7for shield");
                break;
            }
            case "gui/admin_inventory.yml": {
                bl2 |= wd.u((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "title", "&6&lDefault Bot Armor Trims", "&6&l{bot_type} Armor Trims");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.info.name", "&6&lDefault Bot Armor Trims", "&6&l{bot_type} Armor Trims");
                break;
            }
            case "gui/template_editor_inventory.yml": {
                bl2 |= wd.v((ConfigurationSection)yamlConfiguration);
                break;
            }
            case "gui/template_editor_mace.yml": {
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.enabled");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reset");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.landing_chance.slot", 34, 16);
                bl2 |= wd.w((ConfigurationSection)yamlConfiguration);
                break;
            }
            case "gui/template_editor_cpvp.yml": {
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.pearl_cooldown.lore", "&7Range: 0.5s - 3.0s", "&7Range: 1.0s - 3.0s");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.risk");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, false);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.anchoring.slot", 34, 16);
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.heal_threshold.material", "ENCHANTED_GOLDEN_APPLE", "GOLDEN_APPLE");
                break;
            }
            case "gui/template_editor_cart.yml": {
                if (yamlConfiguration.getInt("size", 45) < 54) {
                    yamlConfiguration.set("size", (Object)54);
                    bl2 = true;
                }
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.stacking");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.avoid_carts");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.adaptive_mind_games");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.skill.slot", 11, 10);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression.slot", 13, 12);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearls.slot", 20, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 21, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.melee_pressure.slot", 22, 30);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.obsidian_platform.slot", 23, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.back.slot", 38, 47);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.finish.slot", 40, 49);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.cancel.slot", 42, 51);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.skill.slot", 10, 12);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression.slot", 12, 14);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.humanization.slot", 14, 16);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pre_cart.slot", 19, 30);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pre_rail.slot", 20, 19);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crossbow.slot", 22, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearl_cart.slot", 23, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.block_cart.slot", 24, 20);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.chain_cart.slot", 26, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.pearls.slot", 28, 23);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 29, 24);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.melee_pressure.slot", 30, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.obsidian_platform.slot", 31, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.defensive_awareness.slot", 32, 26);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.defensive_awareness.slot", 26, 34);
                break;
            }
            case "gui/template_editor_uhc.yml": {
                if (yamlConfiguration.getInt("size", 45) < 54) {
                    yamlConfiguration.set("size", (Object)54);
                    bl2 = true;
                }
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.fullbox_frequency");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.enabled");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.ranged_frequency");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.infinite_inventory.lore", "&8Default: OFF", "&8Default: ON");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression.slot", 13, 12);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.bow.slot", 15, 19);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crossbow.slot", 19, 20);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.lava.slot", 20, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.water.slot", 21, 24);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 24, 25);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.axe_disable.slot", 25, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_stun.slot", 26, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.adaptive_mind_games.slot", 32, 14);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_defense.slot", 33, 26);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.skill.slot", 11, 12);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.aggression.slot", 12, 14);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.crossbow.slot", 20, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.lava.slot", 22, 32);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.webs.slot", 23, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gapples.slot", 25, 33);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.axe_disable.slot", 31, 22);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_stun.slot", 32, 31);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.infinite_inventory.slot", 33, 25);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.web_trap_frequency.slot", 28, 20);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.web_lava_frequency.slot", 29, 23);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.adaptive_mind_games.slot", 14, 16);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.shield_defense.slot", 26, 21);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.back.slot", 38, 47);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.finish.slot", 40, 49);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.cancel.slot", 42, 51);
                break;
            }
            case "gui/editor_menu.yml": {
                if (yamlConfiguration.getInt("size", 45) < 54) {
                    yamlConfiguration.set("size", (Object)54);
                    bl2 = true;
                }
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.reload.slot", 39, 48);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.help.slot", 40, 49);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.close.slot", 41, 50);
                bl2 |= wd.r((ConfigurationSection)yamlConfiguration);
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gui_admininventory.name", "&5&lAdmin Default Inventory", "&5&lDefault Armor Trims");
                bl2 |= wd.d((ConfigurationSection)yamlConfiguration, "items.gui_admininventory.name", "&5&lDefault Armor Trims", "&5&lBot Armor Trims");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.gui_admininventory.lore", "&7Default inventory for new bots", "&7Default armor trims for new bots");
                bl2 |= wd.b((ConfigurationSection)yamlConfiguration, "items.gui_admininventory.lore", "&7Default armor trims for new bots", "&7Per-mode armor trims for new bots");
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_cpvpsettings.slot", 21, 28);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_macesettings.slot", 11, 29);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_cartsettings.slot", 12, 30);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_uhcsettings.slot", 13, 21);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_spawnselection.slot", 23, 11);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_botinventory.slot", 24, 10);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_admininventory.slot", 25, 12);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_template_main.slot", 28, 23);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_template_behavior.slot", 29, 16);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_template_combat.slot", 30, 24);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_template_inventory.slot", 31, 14);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_template_uhc.slot", 35, 25);
                bl2 |= wd.a((ConfigurationSection)yamlConfiguration, "items.gui_editor_menu.slot", 36, 40);
                break;
            }
        }
        return bl2;
    }

    private static boolean g(ConfigurationSection configurationSection) {
        boolean bl2;
        String string = "items.use_shield.lore";
        if (configurationSection == null || !configurationSection.isList(string)) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>(configurationSection.getStringList(string));
        String string2 = "&8Click to toggle.";
        String string3 = "&8Left-Click: Toggle on/off";
        String string4 = "&8Right-Click: Toggle unbreakable";
        String string5 = "&7Unbreakable: {shield_unbreakable_status}";
        List<String> list = List.of("&7Bot blocks hits.", " ", string2);
        List<String> list2 = List.of("&7Bot blocks hits.", " ", string3, string4, " ", string5);
        if (arrayList.equals(list)) {
            configurationSection.set(string, list2);
            return true;
        }
        if (arrayList.equals(list2)) {
            return false;
        }
        List<String> list3 = List.of(" ", string4, " ", string5);
        if (arrayList.size() >= list3.size() && arrayList.subList(arrayList.size() - list3.size(), arrayList.size()).equals(list3)) {
            arrayList.subList(arrayList.size() - list3.size(), arrayList.size()).clear();
            configurationSection.set(string, arrayList);
            return true;
        }
        int n2 = arrayList.lastIndexOf(string4);
        int n3 = arrayList.lastIndexOf(string5);
        boolean bl3 = n2 >= 0 && wd.a(arrayList, string4, n2);
        boolean bl4 = bl2 = n3 >= 0 && wd.a(arrayList, string5, n3);
        if (!bl3 && !bl2) {
            return false;
        }
        if (bl2) {
            arrayList.remove(n3);
            if (n2 > n3) {
                --n2;
            }
        }
        if (bl3) {
            arrayList.remove(n2);
        }
        wd.r(arrayList);
        configurationSection.set(string, arrayList);
        return true;
    }

    private static boolean a(List<String> list, String string, int n2) {
        String string2 = wd.fC(string);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            if (i2 == n2 || !wd.fC(list.get(i2)).equals(string2)) continue;
            return true;
        }
        return false;
    }

    private static String fC(String string) {
        if (string == null) {
            return "";
        }
        return string.replaceAll("(?i)&#[0-9a-f]{6}", "").replaceAll("(?i)[&\u00a7][0-9a-fk-orx]", "").replaceAll("[^A-Za-z0-9{}]", "").toLowerCase(Locale.ROOT);
    }

    private static void r(List<String> list) {
        for (int i2 = list.size() - 1; i2 > 0; --i2) {
            if (!list.get(i2).isBlank() || !list.get(i2 - 1).isBlank()) continue;
            list.remove(i2);
        }
        while (!list.isEmpty() && list.get(list.size() - 1).isBlank()) {
            list.remove(list.size() - 1);
        }
    }

    private static boolean a(ConfigurationSection configurationSection, String string) {
        if (configurationSection == null || string == null || !configurationSection.contains(string)) {
            return false;
        }
        configurationSection.set(string, null);
        return true;
    }

    private static boolean a(ConfigurationSection configurationSection, boolean bl2) {
        if (configurationSection == null) {
            return false;
        }
        ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection("items.block_breaking");
        boolean bl3 = configurationSection2 != null || configurationSection.contains("items.block_breaking");
        boolean bl4 = configurationSection.contains("items.shield_breaker");
        if (!bl3 && bl4) {
            return false;
        }
        int n2 = configurationSection2 != null ? configurationSection2.getInt("slot", 14) : 14;
        configurationSection.set("items.block_breaking", null);
        configurationSection.set("items.shield_breaker.slot", (Object)n2);
        configurationSection.set("items.shield_breaker.material", (Object)"NETHERITE_AXE");
        configurationSection.set("items.shield_breaker.name", (Object)"&eShield Breaker: {state}");
        configurationSection.set("items.shield_breaker.lore", List.of("&7Switch to an axe and disable", "&7the target shield before crystals", " ", "&7Status: {state}", " ", "&7When ON, shielded targets", "&7are handled before spam pressure.", " ", "&eClick to toggle"));
        if (bl2) {
            configurationSection.set("items.shield_breaker.action", (Object)"toggle_shield_breaker");
        } else {
            configurationSection.set("items.shield_breaker.action", null);
        }
        return true;
    }

    private static boolean b(ConfigurationSection configurationSection, String string, String string2) {
        if (configurationSection == null || string == null || string2 == null) {
            return false;
        }
        ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection(string);
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string3 : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection3 = configurationSection2.getConfigurationSection(string3);
            if (configurationSection3 == null || !configurationSection3.contains(string2)) continue;
            configurationSection3.set(string2, null);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean b(ConfigurationSection configurationSection, String string) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string2 : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string2);
            ConfigurationSection configurationSection5 = configurationSection4 == null ? null : configurationSection4.getConfigurationSection("cpvp");
            if (configurationSection5 == null || !configurationSection5.contains(string)) continue;
            configurationSection5.set(string, null);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean h(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        block14: for (String string : configurationSection2.getKeys(false)) {
            String string2;
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null) continue;
            switch (string2 = configurationSection4.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT)) {
                case "CPVP": {
                    bl2 |= wd.a(configurationSection4, "settings");
                    bl2 |= wd.a(configurationSection4, "mace");
                    bl2 |= wd.a(configurationSection4, "cart");
                    bl2 |= wd.a(configurationSection4, "uhc");
                    bl2 |= wd.i(configurationSection4);
                    continue block14;
                }
                case "MACE": {
                    bl2 |= wd.a(configurationSection4, "settings");
                    bl2 |= wd.a(configurationSection4, "combat");
                    bl2 |= wd.a(configurationSection4, "cpvp");
                    bl2 |= wd.a(configurationSection4, "cart");
                    bl2 |= wd.a(configurationSection4, "uhc");
                    continue block14;
                }
                case "CART": {
                    bl2 |= wd.a(configurationSection4, "settings");
                    bl2 |= wd.a(configurationSection4, "combat");
                    bl2 |= wd.a(configurationSection4, "cpvp");
                    bl2 |= wd.a(configurationSection4, "mace");
                    bl2 |= wd.a(configurationSection4, "uhc");
                    continue block14;
                }
                case "UHC": {
                    bl2 |= wd.a(configurationSection4, "settings");
                    bl2 |= wd.a(configurationSection4, "combat");
                    bl2 |= wd.a(configurationSection4, "cpvp");
                    bl2 |= wd.a(configurationSection4, "mace");
                    bl2 |= wd.a(configurationSection4, "cart");
                    continue block14;
                }
                case "DUMMY": {
                    bl2 |= wd.a(configurationSection4, "combat");
                    bl2 |= wd.a(configurationSection4, "cpvp");
                    bl2 |= wd.a(configurationSection4, "mace");
                    bl2 |= wd.a(configurationSection4, "cart");
                    bl2 |= wd.a(configurationSection4, "uhc");
                    bl2 |= wd.a(configurationSection4, "settings.pvp-enabled");
                    continue block14;
                }
            }
            bl2 |= wd.a(configurationSection4, "cpvp");
            bl2 |= wd.a(configurationSection4, "mace");
            bl2 |= wd.a(configurationSection4, "cart");
            bl2 |= wd.a(configurationSection4, "uhc");
        }
        return bl2;
    }

    private static boolean i(ConfigurationSection configurationSection) {
        if (configurationSection == null) {
            return false;
        }
        boolean bl2 = false;
        ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection("combat");
        if (configurationSection2 == null) {
            configurationSection2 = configurationSection.createSection("combat");
            bl2 = true;
        }
        boolean bl3 = configurationSection2.getBoolean("shield-breaker", true);
        for (String string : new ArrayList(configurationSection2.getKeys(false))) {
            if ("shield-breaker".equals(string)) continue;
            configurationSection2.set(string, null);
            bl2 = true;
        }
        if (!configurationSection2.contains("shield-breaker")) {
            configurationSection2.set("shield-breaker", (Object)bl3);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean j(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            String string2;
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null || "CPVP".equals(string2 = configurationSection4.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT)) || "MACE".equals(string2) || "CART".equals(string2) || "UHC".equals(string2)) continue;
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("settings");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("settings");
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection5, "shield-reset.enabled", true);
            bl2 |= wd.a(configurationSection5, "shield-reset.delay-seconds", 5.0);
            bl2 |= wd.a(configurationSection5, "shield-reset.axe-stun-seconds", 5.0);
            bl2 |= wd.a(configurationSection5, "shield-durability.unbreaking-3", false);
            bl2 |= wd.a(configurationSection5, "shield-durability.unbreakable", false);
        }
        return bl2;
    }

    private static boolean k(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            bl2 |= wd.a(configurationSection4, "despawn-on-owner-world-change", true);
        }
        return bl2;
    }

    private static boolean l(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null || !"NORMAL".equalsIgnoreCase(configurationSection4.getString("bot-type", "NORMAL").trim())) continue;
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("combat");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("combat");
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection5, "gapple-enabled", true);
            bl2 |= wd.a(configurationSection5, "gapple-health-hearts", 4.5);
            bl2 |= wd.a(configurationSection5, "potion-mode", (Object)2);
        }
        return bl2;
    }

    private static boolean m(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null) continue;
            String string2 = configurationSection4.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT);
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("inventory");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("inventory");
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection5, "armor-durability.breakable", true);
            bl2 |= wd.a(configurationSection5, "armor-durability.unbreaking-3", !"MACE".equals(string2));
        }
        return bl2;
    }

    private static boolean n(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null || !"UHC".equalsIgnoreCase(configurationSection4.getString("bot-type", "NORMAL").trim())) continue;
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("uhc");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("uhc");
                bl2 = true;
            }
            int n2 = Math.max(0, Math.min(3, configurationSection5.getInt("skill-level", 3)));
            bl2 |= wd.a(configurationSection5, "skill-level", (Object)3);
            bl2 |= wd.a(configurationSection5, "aggression", (Object)2);
            bl2 |= wd.a(configurationSection5, "bow-accuracy-percent", (Object)nM.bT(n2));
            bl2 |= wd.a(configurationSection5, "use-bow", true);
            bl2 |= wd.a(configurationSection5, "use-crossbow", true);
            bl2 |= wd.a(configurationSection5, "use-lava", true);
            bl2 |= wd.a(configurationSection5, "use-water", true);
            bl2 |= wd.a(configurationSection5, "use-webs", true);
            bl2 |= wd.a(configurationSection5, "use-gapples", true);
            bl2 |= wd.a(configurationSection5, "use-axe-disable", true);
            boolean bl3 = configurationSection5.getBoolean("use-axe-disable", true);
            if (!bl3 && configurationSection5.getBoolean("use-shield-stun", false)) {
                configurationSection5.set("use-shield-stun", (Object)false);
                bl2 = true;
            } else {
                bl2 |= wd.a(configurationSection5, "use-shield-stun", bl3);
            }
            if (!configurationSection5.getBoolean("enabled", true)) {
                configurationSection5.set("enabled", (Object)true);
                bl2 = true;
            } else {
                bl2 |= wd.a(configurationSection5, "enabled", true);
            }
            bl2 |= wd.a(configurationSection5, "web-trap-frequency-percent", (Object)85);
            bl2 |= wd.a(configurationSection5, "web-lava-combo-frequency-percent", (Object)90);
            if (!configurationSection5.contains("full-box-frequency-percent") || configurationSection5.getInt("full-box-frequency-percent", 0) != 0) {
                configurationSection5.set("full-box-frequency-percent", (Object)0);
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection5, "melee-accuracy-percent", (Object)nM.bU(n2));
            bl2 |= wd.a(configurationSection5, "ranged-frequency-percent", (Object)60);
            bl2 |= wd.a(configurationSection5, "adaptive-mind-games", true);
            bl2 |= wd.a(configurationSection5, "use-shield-defense", true);
            bl2 |= wd.a(configurationSection5, "infinite-inventory", true);
            bl2 |= wd.a(configurationSection5, "rage-enabled", true);
            ConfigurationSection configurationSection6 = configurationSection4.getConfigurationSection("inventory");
            if (configurationSection6 == null) {
                configurationSection6 = configurationSection4.createSection("inventory");
                bl2 = true;
            }
            String string2 = vm.fv(configurationSection6.getString("armor-type", "diamond"));
            bl2 |= wd.a(configurationSection6, "helmet-material", (Object)string2);
            bl2 |= wd.a(configurationSection6, "chestplate-material", (Object)string2);
            bl2 |= wd.a(configurationSection6, "leggings-material", (Object)string2);
            bl2 |= wd.a(configurationSection6, "boots-material", (Object)string2);
            bl2 |= wd.a(configurationSection6, "helmet-enchant", (Object)"protection:3");
            bl2 |= wd.a(configurationSection6, "chestplate-enchant", (Object)"protection:3");
            bl2 |= wd.a(configurationSection6, "leggings-enchant", (Object)"protection:3");
            bl2 |= wd.a(configurationSection6, "boots-enchant", (Object)"protection:3");
            if (!"shield".equalsIgnoreCase(configurationSection6.getString("offhand-type", ""))) {
                configurationSection6.set("offhand-type", (Object)"shield");
                bl2 = true;
            } else {
                bl2 |= wd.a(configurationSection6, "offhand-type", (Object)"shield");
            }
            if (configurationSection6.contains("totem-count") && configurationSection6.getInt("totem-count", 0) == 0) continue;
            configurationSection6.set("totem-count", (Object)0);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean o(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            String string2;
            boolean bl3;
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null || !"CART".equalsIgnoreCase(configurationSection4.getString("bot-type", "NORMAL").trim())) continue;
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("cart");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("cart");
                bl2 = true;
            }
            int n2 = Math.max(0, Math.min(3, configurationSection5.getInt("skill-level", 3)));
            boolean bl4 = configurationSection5.getBoolean("use-pearls", true);
            boolean bl5 = configurationSection5.contains("use-chain-cart") ? configurationSection5.getBoolean("use-chain-cart", true) : configurationSection5.getBoolean("use-stacking", true);
            boolean bl6 = bl3 = configurationSection5.contains("defensive-awareness") ? configurationSection5.getBoolean("defensive-awareness", true) : configurationSection5.getBoolean("avoid-enemy-carts", true);
            if (!configurationSection5.getBoolean("enabled", true)) {
                configurationSection5.set("enabled", (Object)true);
                bl2 = true;
            } else {
                bl2 |= wd.a(configurationSection5, "enabled", true);
            }
            bl2 |= wd.a(configurationSection5, "skill-level", (Object)3);
            bl2 |= wd.a(configurationSection5, "aggression", (Object)2);
            bl2 |= wd.a(configurationSection5, "place-success-chance-percent", (Object)nM.bJ(n2));
            bl2 |= wd.a(configurationSection5, "ignite-timing-success-chance-percent", (Object)nM.bK(n2));
            bl2 |= wd.a(configurationSection5, "use-chain-cart", bl5);
            bl2 |= wd.a(configurationSection5, "use-stacking");
            bl2 |= wd.a(configurationSection5, "use-pearls", true);
            bl2 |= wd.a(configurationSection5, "use-gapples", true);
            bl2 |= wd.a(configurationSection5, "use-melee-pressure", true);
            bl2 |= wd.a(configurationSection5, "use-obsidian-platform", true);
            bl2 |= wd.a(configurationSection5, "defensive-awareness", bl3);
            bl2 |= wd.a(configurationSection5, "avoid-enemy-carts");
            bl2 |= wd.a(configurationSection5, "use-pre-cart", true);
            bl2 |= wd.a(configurationSection5, "use-pre-rail", true);
            bl2 |= wd.a(configurationSection5, "use-insta-cart", true);
            bl2 |= wd.a(configurationSection5, "use-crossbow", true);
            bl2 |= wd.a(configurationSection5, "use-pearl-cart", bl4);
            if (!configurationSection5.getBoolean("use-pearls", true) && configurationSection5.getBoolean("use-pearl-cart", false)) {
                configurationSection5.set("use-pearl-cart", (Object)false);
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection5, "use-block-cart", true);
            bl2 |= wd.a(configurationSection5, "use-ledge-cart", true);
            bl2 |= wd.a(configurationSection5, "pre-cart-frequency-percent", (Object)55);
            bl2 |= wd.a(configurationSection5, "pre-rail-frequency-percent", (Object)62);
            bl2 |= wd.a(configurationSection5, "insta-cart-frequency-percent", (Object)82);
            bl2 |= wd.a(configurationSection5, "crossbow-frequency-percent", (Object)45);
            bl2 |= wd.a(configurationSection5, "pearl-cart-frequency-percent", (Object)30);
            bl2 |= wd.a(configurationSection5, "block-cart-frequency-percent", (Object)45);
            bl2 |= wd.a(configurationSection5, "ledge-cart-frequency-percent", (Object)35);
            bl2 |= wd.a(configurationSection5, "chain-cart-frequency-percent", (Object)40);
            bl2 |= wd.a(configurationSection5, "defensive-awareness-percent", (Object)94);
            bl2 |= wd.a(configurationSection5, "infinite-inventory", true);
            bl2 |= wd.a(configurationSection5, "adaptive-mind-games", true);
            bl2 |= wd.a(configurationSection5, "humanization-percent", (Object)80);
            ConfigurationSection configurationSection6 = configurationSection4.getConfigurationSection("inventory");
            if (configurationSection6 == null) {
                configurationSection6 = configurationSection4.createSection("inventory");
                bl2 = true;
            }
            int n3 = Math.max(0, configurationSection6.getInt("totem-count", 2));
            if (!configurationSection6.contains("totem-count")) {
                configurationSection6.set("totem-count", (Object)n3);
                bl2 = true;
            }
            if ((string2 = n3 > 0 ? "totem" : "none").equalsIgnoreCase(configurationSection6.getString("offhand-type", ""))) continue;
            configurationSection6.set("offhand-type", (Object)string2);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean p(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("templates");
        if (configurationSection2 == null) {
            return false;
        }
        boolean bl2 = false;
        for (String string : configurationSection2.getKeys(false)) {
            String string2;
            ConfigurationSection configurationSection4 = configurationSection2.getConfigurationSection(string);
            if (configurationSection4 == null || !"MACE".equals(string2 = configurationSection4.getString("bot-type", "NORMAL").trim().toUpperCase(Locale.ROOT))) continue;
            ConfigurationSection configurationSection5 = configurationSection4.getConfigurationSection("mace");
            if (configurationSection5 == null) {
                configurationSection5 = configurationSection4.createSection("mace");
                bl2 = true;
            }
            if (!configurationSection5.getBoolean("enabled", true)) {
                configurationSection5.set("enabled", (Object)true);
                bl2 = true;
            } else {
                bl2 |= wd.a(configurationSection5, "enabled", true);
            }
            int n2 = Math.max(0, Math.min(3, configurationSection5.getInt("skill-level", 2)));
            bl2 |= wd.a(configurationSection5, "aim-success-chance-percent", (Object)nM.bY(n2));
            bl2 |= wd.a(configurationSection5, "stun-slam-success-chance-percent", (Object)nM.bZ(n2));
            bl2 |= wd.a(configurationSection5, "breach-swap-success-chance-percent", (Object)nM.ca(n2));
            bl2 |= wd.a(configurationSection5, "pearl-wind-success-chance-percent", (Object)nM.cb(n2));
        }
        return bl2;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, Object object) {
        if (configurationSection == null || string == null || configurationSection.contains(string)) {
            return false;
        }
        configurationSection.set(string, object);
        return true;
    }

    private static boolean q(ConfigurationSection configurationSection) {
        ConfigurationSection configurationSection2;
        ConfigurationSection configurationSection3 = configurationSection2 = configurationSection == null ? null : configurationSection.getConfigurationSection("nameplates.text-display");
        if (configurationSection2 == null) {
            return false;
        }
        int n2 = configurationSection2.getInt("settings-revision", 0);
        if (n2 >= 4) {
            return false;
        }
        boolean bl2 = false;
        if (n2 < 2) {
            double d2;
            if (!configurationSection2.getBoolean("enabled", false)) {
                configurationSection2.set("enabled", (Object)true);
                bl2 = true;
            }
            if (configurationSection2.contains("shadowed") && !configurationSection2.contains("appearance.text-shadow")) {
                configurationSection2.set("appearance.text-shadow", (Object)configurationSection2.getBoolean("shadowed", true));
                bl2 = true;
            }
            if (configurationSection2.contains("see-through") && !configurationSection2.contains("appearance.see-through-walls")) {
                configurationSection2.set("appearance.see-through-walls", (Object)configurationSection2.getBoolean("see-through", false));
                bl2 = true;
            }
            if (configurationSection2.contains("default-background") && !configurationSection2.contains("appearance.background.mode")) {
                configurationSection2.set("appearance.background.mode", (Object)(configurationSection2.getBoolean("default-background", false) ? "VANILLA" : "NONE"));
                bl2 = true;
            }
            if (configurationSection2.contains("scale") && !configurationSection2.contains("appearance.scale")) {
                d2 = configurationSection2.getDouble("scale", 1.0);
                configurationSection2.set("appearance.scale", (Object)(Math.abs(d2 - 1.0) <= 1.0E-6 ? 0.8 : d2));
                bl2 = true;
            }
            if (configurationSection2.contains("vertical-offset") && !configurationSection2.contains("appearance.vertical-offset")) {
                d2 = configurationSection2.getDouble("vertical-offset", 0.35);
                configurationSection2.set("appearance.vertical-offset", (Object)(Math.abs(d2 - 0.35) <= 1.0E-6 ? 0.2 : d2));
                bl2 = true;
            }
            if (configurationSection2.contains("line-width") && !configurationSection2.contains("appearance.line-width")) {
                configurationSection2.set("appearance.line-width", (Object)configurationSection2.getInt("line-width", 200));
                bl2 = true;
            }
            if (configurationSection2.contains("view-range") && !configurationSection2.contains("visibility.max-distance")) {
                d2 = configurationSection2.getDouble("view-range", 1.0);
                configurationSection2.set("visibility.max-distance", (Object)(Math.abs(d2 - 1.0) <= 1.0E-6 ? 60.0 : d2 * 64.0));
                bl2 = true;
            }
            if (configurationSection2.contains("update-interval-ticks") && !configurationSection2.contains("refresh-interval-ticks")) {
                long l2 = configurationSection2.getLong("update-interval-ticks", 2L);
                configurationSection2.set("refresh-interval-ticks", (Object)(l2 == 2L ? 10L : l2));
                bl2 = true;
            }
            bl2 |= wd.a(configurationSection2, "shadowed");
            bl2 |= wd.a(configurationSection2, "see-through");
            bl2 |= wd.a(configurationSection2, "default-background");
            bl2 |= wd.a(configurationSection2, "scale");
            bl2 |= wd.a(configurationSection2, "vertical-offset");
            bl2 |= wd.a(configurationSection2, "view-range");
            bl2 |= wd.a(configurationSection2, "line-width");
            bl2 |= wd.a(configurationSection2, "update-interval-ticks");
            bl2 |= wd.a(configurationSection2, "health.decimal-places", 1, 0);
            bl2 |= wd.d(configurationSection2, "health.format", "&c{health} HP", "&c{health} \u2764");
            configurationSection2.set("settings-revision", (Object)2);
            bl2 = true;
        }
        if (n2 < 3) {
            bl2 |= wd.a(configurationSection2, "appearance.vertical-offset", 0.2, 0.25);
            bl2 |= wd.d(configurationSection2, "health.format", "&c{health} \u2764", "&c{health}\u2764");
            configurationSection2.set("settings-revision", (Object)3);
            bl2 = true;
        }
        if (n2 < 4) {
            bl2 |= wd.a(configurationSection2, "appearance.scale", 0.8, 1.0);
            configurationSection2.set("settings-revision", (Object)4);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean r(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        bl2 |= wd.b(configurationSection, "items.info.lore", "&7Customize all plugin GUIs!", "&7Customize GUI item positions only!");
        bl2 |= wd.c(configurationSection, "items.info.lore", "&7\u2022 Change item materials");
        bl2 |= wd.c(configurationSection, "items.info.lore", "&7\u2022 Edit item names & lores");
        bl2 |= wd.c(configurationSection, "items.info.lore", "&7\u2022 Add glow effects");
        bl2 |= wd.b(configurationSection, "items.info.lore", "&7\u2022 Reset to defaults", "&7\u2022 Reset layouts to defaults");
        bl2 |= wd.c(configurationSection, "items.info.lore", "&7\u2022 Move items to different slots", "&7\u2022 Swap items by clicking two slots");
        bl2 |= wd.c(configurationSection, "items.info.lore", "&7\u2022 Reset layouts to defaults", "&8Item material/name/lore are config-only");
        bl2 |= wd.b(configurationSection, "items.help.lore", "&71. Select a GUI to edit", "&71. Select a GUI layout to edit");
        bl2 |= wd.b(configurationSection, "items.help.lore", "&72. &eLeft-click &7an item to move it", "&72. &eLeft-click &7an item to select it");
        bl2 |= wd.b(configurationSection, "items.help.lore", "&73. Click an empty slot to place", "&73. Click another slot to move/swap");
        bl2 |= wd.c(configurationSection, "items.help.lore", "&74. &eShift+Right-click &7to edit item details");
        bl2 |= wd.b(configurationSection, "items.help.lore", "&75. Click &aSave &7to apply changes", "&74. Click &aSave &7to apply layout changes");
        ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection("items");
        if (configurationSection2 != null) {
            for (String string : configurationSection2.getKeys(false)) {
                bl2 |= wd.b(configurationSection2, string + ".lore", "&eClick to edit this GUI", "&eClick to edit this GUI layout");
            }
        }
        return bl2;
    }

    private static boolean s(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        bl2 |= wd.b(configurationSection, "items.info.lore", "&7Totems: &e{totem_count}", "&7Off Hand: {offhand_summary}");
        bl2 |= wd.b(configurationSection, "items.info.lore", "&7UHC: Left = enchant, Right = material", "{equipment_mode_hint}");
        bl2 |= wd.c(configurationSection, "items.info.lore", "{equipment_mode_hint}", "{resource_summary}");
        bl2 |= wd.c(configurationSection, "items.info.lore", "{resource_summary}", "{utility_summary}");
        for (String string : List.of("helmet", "chestplate", "leggings", "boots")) {
            String string2 = "items." + string + ".lore";
            bl2 |= wd.b(configurationSection, string2, "&eLeft-click &7to cycle enchant", "&e{armor_primary_action}");
            bl2 |= wd.b(configurationSection, string2, "&7None \u2192 Protection I \u2192 II \u2192 III \u2192 IV", "&7{armor_primary_cycle}");
            bl2 |= wd.b(configurationSection, string2, "&eRight-click &7to toggle material", "&e{armor_secondary_action}");
            bl2 |= wd.b(configurationSection, string2, "&7Iron \u2194 Diamond", "&7{armor_secondary_cycle}");
            bl2 |= wd.b(configurationSection, string2, "&e{armor_primary_action}", "{armor_primary_action}");
            bl2 |= wd.b(configurationSection, string2, "&7{armor_primary_cycle}", "{armor_primary_cycle}");
            bl2 |= wd.b(configurationSection, string2, "&e{armor_secondary_action}", "{armor_secondary_action}");
            bl2 |= wd.b(configurationSection, string2, "&7{armor_secondary_cycle}", "{armor_secondary_cycle}");
        }
        bl2 |= wd.b(configurationSection, "items.mainhand.lore", "&7Pick up a sword from your inventory,", "&7Cursor, hotbar and held swords");
        bl2 |= wd.b(configurationSection, "items.mainhand.lore", "&7then click here to set it.", "&7are supported.");
        bl2 |= wd.b(configurationSection, "items.armor_toggle.lore", "&7Netherite \u2194 Diamond", "&7{armor_material_cycle}");
        bl2 |= wd.b(configurationSection, "items.leggings_material.lore", "&7Netherite \u2194 Diamond", "&7{leggings_material_cycle}");
        bl2 |= wd.d(configurationSection, "items.offhand.name", "&6&lOff Hand - Totems", "{offhand_title}");
        bl2 |= wd.b(configurationSection, "items.offhand.lore", "&7Totem Count: &e{totem_count}", "{offhand_current}");
        bl2 |= wd.b(configurationSection, "items.offhand.lore", "&eClick to cycle count", "{offhand_action}");
        return bl2 |= wd.b(configurationSection, "items.offhand.lore", "&72 \u2192 4 \u2192 8 \u2192 16 \u2192 32 \u2192 64 \u2192 99", "{offhand_cycle}");
    }

    private static boolean t(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        ConfigurationSection configurationSection2 = configurationSection.getConfigurationSection("items.restore_kit");
        ConfigurationSection configurationSection3 = configurationSection.getConfigurationSection("items.uhc_restore_kit");
        ConfigurationSection configurationSection4 = configurationSection.getConfigurationSection("items.cart_restore_kit");
        if (configurationSection2 == null && (configurationSection3 != null || configurationSection4 != null)) {
            ConfigurationSection configurationSection5 = configurationSection3 != null ? configurationSection3 : configurationSection4;
            configurationSection2 = configurationSection.createSection("items.restore_kit");
            for (Map.Entry entry : configurationSection5.getValues(false).entrySet()) {
                configurationSection2.set((String)entry.getKey(), entry.getValue());
            }
            bl2 = true;
        }
        if (configurationSection2 != null) {
            bl2 |= wd.a(configurationSection, "items.restore_kit.slot", 43, 44);
            bl2 |= wd.d(configurationSection, "items.restore_kit.name", "&a&lRestore UHC Kit", "&a&lRestore {restore_kit_name}");
            bl2 |= wd.d(configurationSection, "items.restore_kit.name", "&a&lRestore Cart Inventory", "&a&lRestore {restore_kit_name}");
            bl2 |= wd.b(configurationSection, "items.restore_kit.lore", "&7Restore the complete default UHC loadout", "&7Restore the complete default {restore_kit_name}");
            bl2 |= wd.b(configurationSection, "items.restore_kit.lore", "&7Restore the complete default Cart loadout", "&7Restore the complete default {restore_kit_name}");
            bl2 |= wd.b(configurationSection, "items.restore_kit.lore", "&7Restore the default UHC equipment", "&7Restore the complete default {restore_kit_name}");
            bl2 |= wd.b(configurationSection, "items.restore_kit.lore", "&7Restore the default Cart equipment", "&7Restore the complete default {restore_kit_name}");
            if (!"restore_mode_kit".equalsIgnoreCase(configurationSection.getString("items.restore_kit.action", ""))) {
                configurationSection.set("items.restore_kit.action", (Object)"restore_mode_kit");
                bl2 = true;
            }
        }
        if (configurationSection.contains("items.uhc_restore_kit")) {
            configurationSection.set("items.uhc_restore_kit", null);
            bl2 = true;
        }
        if (configurationSection.contains("items.cart_restore_kit")) {
            configurationSection.set("items.cart_restore_kit", null);
            bl2 = true;
        }
        return bl2;
    }

    private static boolean u(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        bl2 |= wd.a(configurationSection, "items.close.slot", 49, 50);
        bl2 |= wd.d(configurationSection, "title", "&6&lDefault Armor Trims", "&6&l{bot_type} Armor Trims");
        bl2 |= wd.d(configurationSection, "items.info.name", "&6&lDefault Armor Trims", "&6&l{bot_type} Armor Trims");
        bl2 |= wd.b(configurationSection, "items.info.lore", "&7Configure armor trims for new bots", "&7Configure trims for new {bot_type} bots");
        bl2 |= wd.b(configurationSection, "items.close.lore", "&f/plugins/PracticeBot/default_inv.yml", "&f/plugins/PracticeBot/bot_trim.yml");
        Iterator<String> iterator = List.of("helmet", "chest", "legs", "boots").iterator();
        while (iterator.hasNext()) {
            String string;
            String string2 = switch (string = iterator.next()) {
                case "chest" -> "chestplate";
                case "legs" -> "leggings";
                default -> string;
            };
            bl2 |= wd.b(configurationSection, "items." + string2 + ".lore", "&7Trim: &8None", "&7Trim: {" + string + "_trim}");
            bl2 |= wd.b(configurationSection, "items." + string2 + ".lore", "&7Protection IV", "&7Applied to newly spawned bots");
            bl2 |= wd.b(configurationSection, "items." + string2 + ".lore", "&7Applied to newly spawned bots", "&7Applied to new {bot_type} bots");
            bl2 |= wd.c(configurationSection, "items." + string + "_trim_pattern.lore", "&7to add armor trim pattern", "&7Current: {" + string + "_trim_pattern}");
            bl2 |= wd.c(configurationSection, "items." + string + "_trim_material.lore", "&7to set trim color", "&7Current: {" + string + "_trim_material}");
        }
        return bl2;
    }

    private static boolean v(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        Iterator<String> iterator = List.of("helmet", "chest", "legs", "boots").iterator();
        while (iterator.hasNext()) {
            String string;
            String string2 = switch (string = iterator.next()) {
                case "chest" -> "chest";
                case "legs" -> "leggings";
                default -> string;
            };
            bl2 |= wd.a(configurationSection, "items." + string + "_pattern.lore", List.of("&7Set the " + string2 + " trim pattern"), List.of("&7Current: &f{value}", "&eClick with a smithing template to set", "&cRight-click to clear"));
            bl2 |= wd.a(configurationSection, "items." + string + "_material.lore", List.of("&7Set the " + string2 + " trim material"), List.of("&7Current: &f{value}", "&eClick with a trim material to set", "&cRight-click to clear"));
            bl2 |= wd.a(configurationSection, "items." + string + "_display.lore", List.of("&7Cycle the " + string2 + " enchant"), List.of("&7Material: &f{material}", "&7Enchant: &f{enchant}", "&7Trim: &f{trim}", "{armor_edit_hint}"));
        }
        bl2 |= wd.a(configurationSection, "items.main_hand.lore", List.of("&7Place any tool or weapon on your cursor and click", "&7Right-click to clear the custom item"), List.of("&7Current: &f{value}", "{main_hand_rule}", "&7Right-click to restore the mode default"));
        bl2 |= wd.d(configurationSection, "items.totem_count.name", "&e&lTotem Count", "{offhand_title}");
        return bl2 |= wd.a(configurationSection, "items.totem_count.lore", List.of("&7Adjust the totem stack amount"), List.of("&7Current: &f{value}", "{offhand_status}", "{offhand_action}"));
    }

    private static boolean w(ConfigurationSection configurationSection) {
        boolean bl2 = false;
        if (wd.d(configurationSection, "items.skill.lore", new String[]{"&7Controls hit confirmation,", "&7Controls aim, shield disables,"})) {
            bl2 |= wd.b(configurationSection, "items.skill.lore", "&7Controls hit confirmation,", "&7Controls aim, shield disables,");
            bl2 |= wd.b(configurationSection, "items.skill.lore", "&7chain confidence and aim timing.", "&7Breach hits and air teleports.");
            bl2 |= wd.b(configurationSection, "items.skill.lore", "&eClick to cycle", "&eLeft-click to increase skill");
            bl2 |= wd.c(configurationSection, "items.skill.lore", "&7Breach hits and air teleports.", "&7Aim success: &f{aim_chance}%");
            bl2 |= wd.c(configurationSection, "items.skill.lore", "&eLeft-click to increase skill", "&eRight-click to decrease skill");
            bl2 |= wd.c(configurationSection, "items.skill.lore", "&eRight-click to decrease skill", "&eShift+Left/Right: +/- 5% aim");
        }
        if (wd.d(configurationSection, "items.aggression.lore", new String[]{"&7Controls pressure, chase speed", "&7Controls how frequently the bot"})) {
            bl2 |= wd.b(configurationSection, "items.aggression.lore", "&7Controls pressure, chase speed", "&7Controls how frequently the bot");
            bl2 |= wd.b(configurationSection, "items.aggression.lore", "&7and engage frequency.", "&7commits to attacks.");
            bl2 |= wd.b(configurationSection, "items.aggression.lore", "&eClick to cycle", "&eLeft-click to increase");
            bl2 |= wd.c(configurationSection, "items.aggression.lore", "&eLeft-click to increase", "&eRight-click to decrease");
        }
        if (wd.d(configurationSection, "items.landing_chance.lore", new String[]{"&7Chance to land and enter", "&7Chance to land for ground combat."})) {
            bl2 |= wd.b(configurationSection, "items.landing_chance.lore", "&eClick to cycle", "&eLeft-click to increase");
            bl2 |= wd.c(configurationSection, "items.landing_chance.lore", "&eLeft-click to increase", "&eRight-click to decrease");
        }
        if (wd.d(configurationSection, "items.pearls.lore", new String[]{"&7Use only Ender Pearl first,", "&7then Wind Charge on the same line."})) {
            bl2 |= wd.c(configurationSection, "items.pearls.lore", " ", "&7Teleport success: &f{pearl_chance}%");
            bl2 |= wd.c(configurationSection, "items.pearls.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
        }
        if (wd.d(configurationSection, "items.breach_swap.lore", new String[]{"&7Use sword-to-Breach Mace swap", "&7instead of sword-only pressure."})) {
            bl2 |= wd.c(configurationSection, "items.breach_swap.lore", " ", "&7Swap success: &f{breach_chance}%");
            bl2 |= wd.c(configurationSection, "items.breach_swap.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
        }
        if (wd.d(configurationSection, "items.axe_disable.lore", new String[]{"&7Use axe pressure when the", "&7target shields the hit angle."})) {
            bl2 |= wd.c(configurationSection, "items.axe_disable.lore", " ", "&7Stun Slam success: &f{stun_chance}%");
            bl2 |= wd.c(configurationSection, "items.axe_disable.lore", "&eClick to toggle", "&eShift+Left/Right: +/- 5%");
        }
        bl2 |= wd.d(configurationSection, "items.counter_slam.name", "&aCounter/Stun Slam: {state}", "&aCounter Slam: {state}");
        if (wd.d(configurationSection, "items.counter_slam.lore", new String[]{"&7Use shield disable into", "&7Dodge incoming mace pressure"})) {
            bl2 |= wd.b(configurationSection, "items.counter_slam.lore", "&7Use shield disable into", "&7Dodge incoming mace pressure");
            bl2 |= wd.b(configurationSection, "items.counter_slam.lore", "&7confirmed mace punish.", "&7and punish the landing.");
        }
        return bl2;
    }

    private static boolean c(ConfigurationSection configurationSection, String string) {
        boolean bl2 = false;
        switch (string) {
            case "gui/spawn_selection.yml": {
                for (String string2 : List.of("normal_bot", "cpvp_bot", "mace_bot", "cart_bot", "uhc_bot")) {
                    bl2 |= wd.b(configurationSection, string2, "available", wd.e(configurationSection, string2), "locked", "BARRIER");
                }
                break;
            }
            case "gui/settings_menu.yml": {
                bl2 |= wd.a(configurationSection, List.of("look", "resistance", "pvp_settings", "follow", "random", "use_shield"));
                bl2 |= wd.b(configurationSection, "hold_shield", "disabled", "RED_DYE", "off_hand", wd.e(configurationSection, "hold_shield"), "main_hand", wd.e(configurationSection, "hold_shield"));
                break;
            }
            case "gui/pvp_settings.yml": {
                bl2 |= wd.a(configurationSection, List.of("pvp_enabled", "strafe", "wtap", "stap", "crits", "shield_breaker", "retreat", "gapple_enabled", "potion_strength", "potion_speed", "potion_fire_resistance"));
                bl2 |= wd.b(configurationSection, "potion_effects", "disabled", "RED_DYE", "strength", wd.e(configurationSection, "potion_effects"), "strength_speed", wd.e(configurationSection, "potion_effects"), "all", wd.e(configurationSection, "potion_effects"));
                bl2 |= wd.a(configurationSection, "reach", "level_0", "level_1", "level_2", "level_3");
                bl2 |= wd.a(configurationSection, "crit_chance", "level_0", "level_1", "level_2", "level_3");
                bl2 |= wd.a(configurationSection, "crit_speed", "slow", "normal", "fast");
                bl2 |= wd.a(configurationSection, "aggro", "low", "medium", "high");
                break;
            }
            case "gui/cpvp_settings.yml": {
                bl2 |= wd.d(configurationSection, "skill_level");
                break;
            }
            case "gui/mace_settings.yml": {
                bl2 |= wd.x(configurationSection);
                break;
            }
            case "gui/cart_settings.yml": {
                bl2 |= wd.y(configurationSection);
                break;
            }
            case "gui/uhc_settings.yml": {
                bl2 |= wd.z(configurationSection);
                break;
            }
            case "gui/template_editor_main.yml": {
                bl2 |= wd.b(configurationSection, "bot_type", "normal", "IRON_SWORD", "cpvp", "END_CRYSTAL", "mace", "MACE", "cart", "TNT_MINECART", "uhc", "GOLDEN_APPLE", "dummy", "TARGET");
                bl2 |= wd.b(configurationSection, "target_binding", "none", "BARRIER", "bot", "ARMOR_STAND", "required", "PLAYER_HEAD");
                bl2 |= wd.b(configurationSection, "death_mode", "respawn", "TOTEM_OF_UNDYING", "remove", "BONE");
                bl2 |= wd.b(configurationSection, "kill_mode", "despawn", "BONE", "respawn", "TOTEM_OF_UNDYING", "none", "BARRIER");
                bl2 |= wd.b(configurationSection, "combat_menu", "normal", "DIAMOND_SWORD", "cpvp", "END_CRYSTAL", "mace", "MACE", "cart", "TNT_MINECART", "uhc", "GOLDEN_APPLE", "dummy", "REDSTONE_TORCH");
                bl2 |= wd.a(configurationSection, List.of("warmup"));
                break;
            }
            case "gui/template_editor_behavior.yml": {
                bl2 |= wd.a(configurationSection, List.of("look", "follow", "random", "hold_shield", "use_shield", "resistance", "frozen", "pvp_enabled"));
                bl2 |= wd.b(configurationSection, "shield_hand", "off_hand", "SHIELD", "main_hand", "NETHERITE_SWORD");
                break;
            }
            case "gui/template_editor_combat.yml": {
                bl2 |= wd.a(configurationSection, List.of("strafe", "wtap", "stap", "crits", "shield_breaker", "retreat", "gapple_enabled"));
                bl2 |= wd.b(configurationSection, "potion_effects", "disabled", "RED_DYE", "strength", wd.e(configurationSection, "potion_effects"), "strength_speed", wd.e(configurationSection, "potion_effects"), "all", wd.e(configurationSection, "potion_effects"));
                bl2 |= wd.a(configurationSection, "reach", "level_0", "level_1", "level_2", "level_3");
                bl2 |= wd.a(configurationSection, "crit_chance", "level_0", "level_1", "level_2", "level_3");
                bl2 |= wd.a(configurationSection, "crit_speed", "level_0", "level_1", "level_2");
                bl2 |= wd.a(configurationSection, "aggression", "level_0", "level_1", "level_2");
                break;
            }
            case "gui/template_editor_cpvp.yml": {
                bl2 |= wd.d(configurationSection, "skill");
                break;
            }
            case "gui/template_editor_mace.yml": {
                bl2 |= wd.x(configurationSection);
                break;
            }
            case "gui/template_editor_cart.yml": {
                bl2 |= wd.y(configurationSection);
                break;
            }
            case "gui/template_editor_uhc.yml": {
                bl2 |= wd.z(configurationSection);
                break;
            }
            case "gui/bot_inventory.yml": {
                bl2 |= wd.c(configurationSection, "helmet", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "chestplate", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "leggings", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "boots", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "armor_toggle", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "leggings_material", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "mainhand", new String[]{"runtime"});
                bl2 |= wd.c(configurationSection, "offhand", "totem", "shield", "empty");
                break;
            }
            case "gui/template_editor_inventory.yml": {
                for (String string3 : List.of("helmet_pattern", "helmet_display", "helmet_material", "helmet_piece_material", "chest_pattern", "chest_display", "chest_material", "chest_piece_material", "legs_pattern", "legs_display", "legs_material", "legs_piece_material", "boots_pattern", "boots_display", "boots_material", "boots_piece_material", "main_hand", "totem_count")) {
                    bl2 |= wd.c(configurationSection, string3, new String[]{"runtime"});
                }
                break;
            }
            case "gui/admin_inventory.yml": {
                for (String string4 : List.of("helmet_trim_pattern", "helmet", "helmet_trim_material", "chest_trim_pattern", "chestplate", "chest_trim_material", "legs_trim_pattern", "leggings", "legs_trim_material", "boots_trim_pattern", "boots", "boots_trim_material")) {
                    bl2 |= wd.c(configurationSection, string4, new String[]{"runtime"});
                }
                break;
            }
        }
        return bl2;
    }

    private static boolean d(ConfigurationSection configurationSection, String string) {
        boolean bl2 = wd.a(configurationSection, List.of("enabled", "shield_breaker", "pearls", "mace", "gapples", "strafe", "obsidian", "anchoring"));
        return bl2 |= wd.a(configurationSection, string, "level_easy", "level_medium", "level_hard", "level_pro");
    }

    private static boolean x(ConfigurationSection configurationSection) {
        boolean bl2 = wd.a(configurationSection, List.of("enabled", "ground_pop", "pearls", "elytra", "shield_defense", "wind_burst_chain", "breach_swap", "axe_disable", "gapples", "potions", "counter_slam"));
        bl2 |= wd.a(configurationSection, "skill", "level_0", "level_1", "level_2", "level_3");
        return bl2 |= wd.a(configurationSection, "aggression", "level_0", "level_1", "level_2");
    }

    private static boolean y(ConfigurationSection configurationSection) {
        boolean bl2 = wd.a(configurationSection, List.of("enabled", "stacking", "pre_cart", "pre_rail", "insta_cart", "crossbow", "pearl_cart", "block_cart", "ledge_cart", "chain_cart", "pearls", "gapples", "melee", "melee_pressure", "obsidian", "obsidian_platform", "avoid_carts", "defensive_awareness", "infinite_inventory", "adaptive_mind_games"));
        bl2 |= wd.a(configurationSection, "skill", "level_0", "level_1", "level_2", "level_3");
        return bl2 |= wd.a(configurationSection, "aggression", "level_0", "level_1", "level_2");
    }

    private static boolean z(ConfigurationSection configurationSection) {
        boolean bl2 = wd.a(configurationSection, List.of("enabled", "bow", "crossbow", "lava", "water", "webs", "gapples", "axe_disable", "shield_stun", "adaptive_mind_games", "shield_defense", "infinite_inventory", "rage"));
        bl2 |= wd.a(configurationSection, "skill", "level_0", "level_1", "level_2", "level_3");
        return bl2 |= wd.a(configurationSection, "aggression", "level_0", "level_1", "level_2");
    }

    private static boolean a(ConfigurationSection configurationSection, List<String> list) {
        boolean bl2 = false;
        for (String string : list) {
            bl2 |= wd.b(configurationSection, string, "enabled", wd.e(configurationSection, string), "disabled", "RED_DYE");
        }
        return bl2;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, String ... stringArray) {
        boolean bl2 = false;
        String string2 = wd.e(configurationSection, string);
        for (String string3 : stringArray) {
            bl2 |= wd.a(configurationSection, string, string3, string2);
        }
        return bl2;
    }

    private static boolean b(ConfigurationSection configurationSection, String string, String ... stringArray) {
        boolean bl2 = false;
        int n2 = 0;
        while (n2 + 1 < stringArray.length) {
            bl2 |= wd.a(configurationSection, string, stringArray[n2], stringArray[n2 + 1]);
            n2 += 2;
        }
        return bl2;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, String string2, String string3) {
        if (!configurationSection.isConfigurationSection("items." + string) || string3 == null || string3.isBlank()) {
            return false;
        }
        String string4 = "items." + string + ".states." + string2 + ".material";
        if (configurationSection.contains(string4)) {
            return false;
        }
        configurationSection.set(string4, (Object)string3);
        return true;
    }

    private static boolean c(ConfigurationSection configurationSection, String string, String ... stringArray) {
        if (!configurationSection.isConfigurationSection("items." + string)) {
            return false;
        }
        boolean bl2 = false;
        for (String string2 : stringArray) {
            String string3 = "items." + string + ".states." + string2;
            if (configurationSection.getConfigurationSection(string3) != null) continue;
            configurationSection.createSection(string3);
            bl2 = true;
        }
        return bl2;
    }

    private static String e(ConfigurationSection configurationSection, String string) {
        return configurationSection.contains("items." + string + ".material") ? configurationSection.getString("items." + string + ".material") : null;
    }

    private static boolean d(ConfigurationSection configurationSection, String string, String ... stringArray) {
        if (configurationSection == null || string == null || stringArray == null || !configurationSection.contains(string)) {
            return false;
        }
        List list = configurationSection.getStringList(string);
        for (String string2 : stringArray) {
            if (!list.contains(string2)) continue;
            return true;
        }
        return false;
    }

    private static boolean b(ConfigurationSection configurationSection, String string, String string2, String string3) {
        if (configurationSection == null || string == null || string2 == null || string3 == null || !configurationSection.contains(string)) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>(configurationSection.getStringList(string));
        boolean bl2 = false;
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            if (!string2.equals(arrayList.get(i2))) continue;
            arrayList.set(i2, string3);
            bl2 = true;
        }
        if (bl2) {
            configurationSection.set(string, arrayList);
        }
        return bl2;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, List<String> list, List<String> list2) {
        if (configurationSection == null || string == null || list == null || list2 == null || !configurationSection.contains(string)) {
            return false;
        }
        if (!configurationSection.getStringList(string).equals(list)) {
            return false;
        }
        configurationSection.set(string, new ArrayList<String>(list2));
        return true;
    }

    private static boolean c(ConfigurationSection configurationSection, String string, String string2) {
        if (configurationSection == null || string == null || string2 == null || !configurationSection.contains(string)) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>(configurationSection.getStringList(string));
        boolean bl2 = arrayList.removeIf(string2::equals);
        if (bl2) {
            configurationSection.set(string, arrayList);
        }
        return bl2;
    }

    private static boolean c(ConfigurationSection configurationSection, String string, String string2, String string3) {
        int n2;
        if (configurationSection == null || string == null || string3 == null || !configurationSection.contains(string)) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>(configurationSection.getStringList(string));
        if (arrayList.contains(string3)) {
            return false;
        }
        int n3 = n2 = string2 == null ? -1 : arrayList.indexOf(string2);
        if (n2 >= 0 && n2 + 1 <= arrayList.size()) {
            arrayList.add(n2 + 1, string3);
        } else {
            arrayList.add(string3);
        }
        configurationSection.set(string, arrayList);
        return true;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, int n2, int n3) {
        if (configurationSection == null || string == null || !configurationSection.contains(string)) {
            return false;
        }
        if (configurationSection.getInt(string) != n2) {
            return false;
        }
        configurationSection.set(string, (Object)n3);
        return true;
    }

    private static boolean a(ConfigurationSection configurationSection, String string, double d2, double d3) {
        if (configurationSection == null || string == null || !configurationSection.contains(string)) {
            return false;
        }
        if (Math.abs(configurationSection.getDouble(string) - d2) > 1.0E-6) {
            return false;
        }
        configurationSection.set(string, (Object)d3);
        return true;
    }

    private static boolean d(ConfigurationSection configurationSection, String string, String string2, String string3) {
        if (configurationSection == null || string == null || !configurationSection.contains(string)) {
            return false;
        }
        String string4 = configurationSection.getString(string);
        if (string4 == null || !string4.equalsIgnoreCase(string2)) {
            return false;
        }
        configurationSection.set(string, (Object)string3);
        return true;
    }

    private static void a(JavaPlugin javaPlugin, File file, YamlConfiguration yamlConfiguration, String string) {
        try {
            yamlConfiguration.save(file);
        }
        catch (IOException iOException) {
            javaPlugin.getLogger().warning("Failed to save merged YAML " + string + ": " + iOException.getMessage());
        }
    }
}

