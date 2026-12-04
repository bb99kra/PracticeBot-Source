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
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public final class PracticeBotPlaceholderExpansion extends PlaceholderExpansion {
   private static final Pattern TEMPLATE_KEY = Pattern.compile("[a-z0-9_-]+");
   private final PracticeBotPlugin plugin;

   public PracticeBotPlaceholderExpansion(PracticeBotPlugin var1) {
      this.plugin = var1;
   }

   @Override
   public String getIdentifier() {
      return "practicebot";
   }

   @Override
   public String getAuthor() {
      return String.join(", ", this.plugin.getDescription().getAuthors());
   }

   @Override
   public String getVersion() {
      return this.plugin.getDescription().getVersion();
   }

   @Override
   public boolean persist() {
      return true;
   }

   @Override
   public String onPlaceholderRequest(Player var1, String var2) {
      if (var2 == null) {
         return "";
      } else {
         String var3 = var2.toLowerCase(Locale.ROOT);
         String var4 = extractTemplateKillKey(var3);
         if (var4 == null) {
            return switch (var3) {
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
               case "player_has_bot" -> this.bool(this.findPlayerBot(var1) != null);
               case "player_bot_name" -> this.playerBotName(var1);
               case "player_bot_type" -> this.playerBotType(var1);
               case "player_bot_target" -> this.playerBotTarget(var1);
               case "player_bot_template" -> this.playerBotTemplate(var1);
               case "player_bot_spawned" -> this.bool(this.isPlayerBotSpawned(var1));
               case "player_bot_health" -> this.playerBotHealth(var1);
               case "player_bot_world" -> this.playerBotWorld(var1);
               default -> null;
            };
         } else {
            return String.valueOf(var1 != null && this.plugin.BK() != null ? this.plugin.BK().f(var1.getUniqueId(), var4) : 0L);
         }
      }
   }

   static String extractTemplateKillKey(String var0) {
      String var1;
      if (var0.startsWith("player_kills_")) {
         var1 = var0.substring("player_kills_".length());
      } else {
         if (!var0.startsWith("player_kill_")) {
            return null;
         }

         var1 = var0.substring("player_kill_".length());
      }

      return TEMPLATE_KEY.matcher(var1).matches() ? var1 : null;
   }

   private int countBots(nN var1, boolean var2) {
      if (this.plugin.Br() && this.plugin.BE() != null) {
         int var3 = 0;

         for (ud var5 : uk.Oa()) {
            if (this.plugin.BE().g(var5) && (!var2 || var5.nv())) {
               nM var6 = var5.ah(nM.class);
               if (var6 != null && (var1 == null || var6.tp() == var1)) {
                  var3++;
               }
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   private ud findPlayerBot(Player var1) {
      if (var1 != null && this.plugin.Br() && this.plugin.BE() != null) {
         for (ud var3 : uk.Oa()) {
            if (this.plugin.BE().g(var3)) {
               nM var4 = var3.ah(nM.class);
               if (var4 != null && var4.ai(var1)) {
                  return var3;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private String playerBotName(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      return var2 == null ? "None" : var2.jx();
   }

   private String playerBotType(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      if (var2 == null) {
         return "NONE";
      } else {
         nM var3 = var2.ah(nM.class);
         return var3 == null ? "UNKNOWN" : var3.tp().name();
      }
   }

   private String playerBotTarget(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      if (var2 == null) {
         return "None";
      } else {
         nM var3 = var2.ah(nM.class);
         Player var4 = var3 == null ? null : var3.tJ();
         return var4 == null ? "None" : var4.getName();
      }
   }

   private String playerBotTemplate(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      if (var2 != null && this.plugin.BE() != null) {
         String var3 = this.plugin.BE().y(var2);
         return var3 != null && !var3.isBlank() ? var3 : "None";
      } else {
         return "None";
      }
   }

   private boolean isPlayerBotSpawned(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      return var2 != null && var2.nv();
   }

   private String playerBotHealth(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      return var2 != null && var2.nv() && var2.jw() instanceof LivingEntity var3 ? String.format(Locale.ROOT, "%.1f", Math.max(0.0, var3.getHealth())) : "0";
   }

   private String playerBotWorld(Player var1) {
      ud var2 = this.findPlayerBot(var1);
      if (var2 != null && var2.nv() && var2.jw() != null) {
         World var3 = var2.jw().getWorld();
         return var3 == null ? "None" : var3.getName();
      } else {
         return "None";
      }
   }

   private String bool(boolean var1) {
      return var1 ? "true" : "false";
   }
}
