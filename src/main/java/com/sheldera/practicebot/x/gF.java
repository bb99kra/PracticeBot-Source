package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.Collection;
import java.util.stream.Collectors;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;

@Requirements(
   kQ = true,
   kP = true
)
public class gF {
   private final TemplateRegistry bee;

   public gF(gh var1) {
      this.bee = var1.io();
   }

   @Command(
      km = {"template", "tpl"},
      kv = "apply (template namespace:)[template name]",
      kn = "",
      ks = {"apply"},
      kr = 2,
      fO = "nexusnpc.templates.apply"
   )
   public void k(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,kj = gG.class) String var4) {
      Template var5 = null;
      if (var4.contains(bef)) {
         var5 = this.bee.a(SpigotUtil.U(var4));
      } else {
         Collection var6 = this.bee.t1(var4);
         if (var6.isEmpty()) {
            throw new CommandException(beg);
         }

         if (var6.size() > 1) {
            throw new CommandException(beh, var4, Joiner.on(bei).join(var6.stream().map(var0 -> var0.nC()).collect(Collectors.toList())));
         }

         var5 = (Template)var6.iterator().next();
      }

      if (var5 == null) {
         throw new CommandException(beg);
      } else {
         var5.al(var3);
         Messaging.b(var2, bej, var5.nC().getKey(), var3.jx());
      }
   }

   @Command(
      km = {"template", "tpl"},
      kv = "generate (template namespace:)[name]",
      kn = "",
      ks = {"generate"},
      kr = 2,
      kq = 2,
      fO = "nexusnpc.templates.generate"
   )
   public void l(CommandContext var1, CommandSender var2, NPC var3, @Arg(value = 1,kj = gG.class) String var4) {
      NamespacedKey var5 = SpigotUtil.q(var4, bek);
      if (this.bee.a(var5) != null) {
         throw new CommandException(bel);
      } else {
         this.bee.a(var5, var3);
         Messaging.b(var2, bem, var3.jx());
      }
   }

   @Command(
      km = {"template", "tpl"},
      kv = "list",
      kn = "",
      ks = {"list"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.templates.list"
   )
   @Requirements
   public void ah(CommandContext var1, CommandSender var2, NPC var3) {
      Messaging.b(var2, ben);

      for (Template var5 : this.bee.nD()) {
         Messaging.a(var2, beo + var5.nC());
      }
   }
}
