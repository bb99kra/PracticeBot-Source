package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

public class qK implements CommandExecutor, TabCompleter {
   private static final String cKP = "practicebot.spawn.normal";
   private static final String cKQ = "practicebot.spawn.cpvp";
   private static final String cKR = "practicebot.spawn.mace";
   private static final String cKS = "practicebot.spawn.cart";
   private static final String cKT = "practicebot.spawn.uhc";
   private final PracticeBotPlugin cKU;

   public qK(PracticeBotPlugin var1) {
      this.cKU = var1;
   }

   @Override
   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      if (!this.cKU.Bf()) {
         var1.sendMessage(this.cKU.Bo());
         return true;
      } else if (var4.length == 0) {
         return this.ad(var1);
      } else {
         String var5 = var4[0].toLowerCase(Locale.ROOT);

         return switch (var5) {
            case "spawn" -> this.a(var1, this::l1);
            case "info" -> this.ah(var1);
            case "help" -> this.ad(var1);
            default -> {
               var1.sendMessage(nY.cK("invalid-usage.practicebot"));
               yield true;
            }
         };
      }
   }

   private boolean l1(Player var1) {
      if (!this.cKU.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return true;
      } else if (!this.an(var1)) {
         var1.sendMessage(nY.cK("no-permission"));
         return true;
      } else {
         this.cKU.BH().aK(var1);
         return true;
      }
   }

   private boolean ah(CommandSender var1) {
      String var2 = this.cKU.Br() ? nY.cL("info.npc-engine-ready") : nY.cL("info.npc-engine-not-ready");
      List var3 = nY.f(
         "info.lines",
         "{version}",
         this.cKU.getDescription().getVersion(),
         "{author}",
         String.join(", ", this.cKU.getDescription().getAuthors()),
         "{npc_engine_status}",
         var2,
         "{citizens_status}",
         var2
      );
      var1.sendMessage(nY.cL("info.header"));

      for (String var5 : var3) {
         var1.sendMessage(var5);
      }

      var1.sendMessage(nY.cL("info.footer"));
      return true;
   }

   private boolean ad(CommandSender var1) {
      var1.sendMessage(nY.cL("help.header"));

      for (String var3 : nY.cM("help.spawn-commands")) {
         var1.sendMessage(var3);
      }

      var1.sendMessage(nY.cL("help.footer"));
      return true;
   }

   @Override
   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      if (!this.cKU.Bf()) {
         return Collections.emptyList();
      } else if (var4.length != 1) {
         return Collections.emptyList();
      } else {
         ArrayList var5 = new ArrayList();
         if (this.an(var1)) {
            this.a(var5, "spawn", var4[0]);
         }

         this.a(var5, "info", var4[0]);
         this.a(var5, "help", var4[0]);
         return var5;
      }
   }

   private boolean a(CommandSender var1, qL var2) {
      if (var1 instanceof Player var3) {
         return var2.handle(var3);
      } else {
         var1.sendMessage(nY.cL("player-only"));
         return true;
      }
   }

   private boolean ai(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.normal") || var1.hasPermission(this.cKU.Bs().yK());
   }

   private boolean aj(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.cpvp") || var1.hasPermission(this.cKU.Bs().yK());
   }

   private boolean ak(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.mace") || var1.hasPermission(this.cKU.Bs().yK());
   }

   private boolean al(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.cart") || var1.hasPermission(this.cKU.Bs().yK());
   }

   private boolean am(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.uhc") || var1.hasPermission(this.cKU.Bs().yK());
   }

   private boolean an(CommandSender var1) {
      return this.ai(var1) || this.aj(var1) || this.ak(var1) || this.al(var1) || this.am(var1);
   }

   private void a(List<String> var1, String var2, String var3) {
      if (var2.toLowerCase(Locale.ROOT).startsWith(var3.toLowerCase(Locale.ROOT))) {
         var1.add(var2);
      }
   }
}
