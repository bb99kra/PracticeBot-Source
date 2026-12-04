/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.clip.placeholderapi.expansion.PlaceholderExpansion
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.placeholder;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.Locale;
import java.util.regex.Pattern;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public final class PracticeBotPlaceholderExpansion
extends PlaceholderExpansion {
    private static final Pattern TEMPLATE_KEY = Pattern.compile("[a-z0-9_-]+");
    private final PracticeBotPlugin plugin;

    public PracticeBotPlaceholderExpansion(PracticeBotPlugin practiceBotPlugin) {
        this.plugin = practiceBotPlugin;
    }

    public String getIdentifier() {
        return "practicebot";
    }

    public String getAuthor() {
        return String.join((CharSequence)", ", this.plugin.getDescription().getAuthors());
    }

    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }

    public boolean persist() {
        return true;
    }

    public String onPlaceholderRequest(Player player, String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        String string3 = PracticeBotPlaceholderExpansion.extractTemplateKillKey(string2);
        if (string3 != null) {
            return String.valueOf(player == null || this.plugin.BK() == null ? 0L : this.plugin.BK().f(player.getUniqueId(), string3));
        }
        return switch (string2) {
            case "version" -> this.plugin.getDescription().getVersion();
            case "citizens_ready" -> this.bool(this.plugin.Br());
            case "template_count" -> String.valueOf(this.plugin.BJ() == null ? 0 : this.plugin.BJ().Qy().size());
            case "total_bots" -> String.valueOf(this.countBots(null, false));
            case "active_bots" -> String.valueOf(this.countBots(null, true));
            case "normal_bots" -> String.valueOf(this.countBots(nN.NORMAL, false));
            case "cpvp_bots", "crystal_bots" -> String.valueOf(this.countBots(nN.CPVP, false));
            case "mace_bots" -> String.valueOf(this.countBots(nN.MACE, false));
            case "cart_bots" -> String.valueOf(this.countBots(nN.CART, false));
            case "uhc_bots" -> String.valueOf(this.countBots(nN.UHC, false));
            case "dummy_bots" -> String.valueOf(this.countBots(nN.DUMMY, false));
            case "player_has_bot" -> this.bool(this.findPlayerBot(player) != null);
            case "player_bot_name" -> this.playerBotName(player);
            case "player_bot_type" -> this.playerBotType(player);
            case "player_bot_target" -> this.playerBotTarget(player);
            case "player_bot_template" -> this.playerBotTemplate(player);
            case "player_bot_spawned" -> this.bool(this.isPlayerBotSpawned(player));
            case "player_bot_health" -> this.playerBotHealth(player);
            case "player_bot_world" -> this.playerBotWorld(player);
            default -> null;
        };
    }

    static String extractTemplateKillKey(String string) {
        String string2;
        if (string.startsWith("player_kills_")) {
            string2 = string.substring("player_kills_".length());
        } else if (string.startsWith("player_kill_")) {
            string2 = string.substring("player_kill_".length());
        } else {
            return null;
        }
        return TEMPLATE_KEY.matcher(string2).matches() ? string2 : null;
    }

    private int countBots(nN nN2, boolean bl2) {
        if (!this.plugin.Br() || this.plugin.BE() == null) {
            return 0;
        }
        int n2 = 0;
        for (ud ud2 : uk.Oa()) {
            nM nM2;
            if (!this.plugin.BE().g(ud2) || bl2 && !ud2.nv() || (nM2 = ud2.ah(nM.class)) == null || nN2 != null && nM2.tp() != nN2) continue;
            ++n2;
        }
        return n2;
    }

    private ud findPlayerBot(Player player) {
        if (player == null || !this.plugin.Br() || this.plugin.BE() == null) {
            return null;
        }
        for (ud ud2 : uk.Oa()) {
            nM nM2;
            if (!this.plugin.BE().g(ud2) || (nM2 = ud2.ah(nM.class)) == null || !nM2.ai(player)) continue;
            return ud2;
        }
        return null;
    }

    private String playerBotName(Player player) {
        ud ud2 = this.findPlayerBot(player);
        return ud2 == null ? "None" : ud2.jx();
    }

    private String playerBotType(Player player) {
        ud ud2 = this.findPlayerBot(player);
        if (ud2 == null) {
            return "NONE";
        }
        nM nM2 = ud2.ah(nM.class);
        return nM2 == null ? "UNKNOWN" : nM2.tp().name();
    }

    private String playerBotTarget(Player player) {
        ud ud2 = this.findPlayerBot(player);
        if (ud2 == null) {
            return "None";
        }
        nM nM2 = ud2.ah(nM.class);
        Player player2 = nM2 == null ? null : nM2.tJ();
        return player2 == null ? "None" : player2.getName();
    }

    private String playerBotTemplate(Player player) {
        ud ud2 = this.findPlayerBot(player);
        if (ud2 == null || this.plugin.BE() == null) {
            return "None";
        }
        String string = this.plugin.BE().y(ud2);
        return string == null || string.isBlank() ? "None" : string;
    }

    private boolean isPlayerBotSpawned(Player player) {
        ud ud2 = this.findPlayerBot(player);
        return ud2 != null && ud2.nv();
    }

    private String playerBotHealth(Player player) {
        Entity entity;
        ud ud2 = this.findPlayerBot(player);
        if (ud2 == null || !ud2.nv() || !((entity = ud2.jw()) instanceof LivingEntity)) {
            return "0";
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        return String.format(Locale.ROOT, "%.1f", Math.max(0.0, livingEntity.getHealth()));
    }

    private String playerBotWorld(Player player) {
        ud ud2 = this.findPlayerBot(player);
        if (ud2 == null || !ud2.nv() || ud2.jw() == null) {
            return "None";
        }
        World world = ud2.jw().getWorld();
        return world == null ? "None" : world.getName();
    }

    private String bool(boolean bl2) {
        return bl2 ? "true" : "false";
    }
}

