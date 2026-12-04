package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.exception.NPCLoadException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Map;
import java.util.WeakHashMap;
import org.bukkit.command.CommandSender;

@Requirements
public class gz {
   private final gh aUm;
   private final Map<CommandSender, Long> aUn = new WeakHashMap<>();

   public gz(gh var1) {
      this.aUm = var1;
   }

   @Command(
      km = {"nexusnpc"},
      kn = "",
      kq = 0,
      fO = "nexusnpc.admin"
   )
   public void b(CommandContext var1, CommandSender var2, NPC var3) {
      Messaging.a(var2, lo.ak(aUo + this.aUm.getDescription().getVersion()));
      Messaging.a(var2, aUp);
      Messaging.a(var2, aUq);
      Messaging.a(var2, aUr);
   }

   @Command(
      km = {"nexusnpc"},
      kv = "reload",
      kn = "",
      ks = {"reload", "load"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.admin"
   )
   public void c(CommandContext var1, CommandSender var2, NPC var3) {
      if (gw.WARN_ON_RELOAD.asBoolean()) {
         Long var4 = this.aUn.get(var2);
         if (var4 == null || System.currentTimeMillis() > var4) {
            Messaging.a(var2, aUs);
            this.aUn.put(var2, System.currentTimeMillis() + 5000L);
            return;
         }
      }

      Messaging.b(var2, aUt);

      try {
         this.aUm.hs();
         Messaging.b(var2, aUu);
      } catch (NPCLoadException var5) {
         var5.printStackTrace();
         throw new CommandException(aUv);
      }
   }

   @Command(
      km = {"nexusnpc"},
      kv = "save",
      kn = "",
      ks = {"save"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.admin"
   )
   public void d(CommandContext var1, CommandSender var2, NPC var3) {
      Messaging.b(var2, aUw);
      this.aUm.pn();
      Messaging.b(var2, aUxx);
   }
}
