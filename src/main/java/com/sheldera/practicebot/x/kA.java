package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class kA extends StringPrompt implements kO {
   private final List<lh> bxc = new ArrayList<>();
   private Location at;

   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      if (var2.equalsIgnoreCase(bxd)) {
         return (Prompt)var1.getSessionData(bxe);
      } else if (var2.startsWith(bxf)) {
         try {
            this.at = CommandContext.a(
               var1.getForWhom() instanceof Player ? ((Player)var1.getForWhom()).getLocation().getWorld() : null, var2.replaceFirst(bxf, "")
            );
            Messaging.a((CommandSender)var1.getForWhom(), bxg, lp.x(this.at));
         } catch (CommandException var4) {
            Messaging.a((CommandSender)var1.getForWhom(), var4.getMessage());
         }

         return this;
      } else if (var2.equalsIgnoreCase(bxh)) {
         var1.setSessionData(bxi, new kz(this.bxc, this.at));
         return (Prompt)var1.getSessionData(bxj);
      } else {
         lh var3 = lp.a(lh.values(), var2);
         if (var3 == null) {
            Messaging.a((CommandSender)var1.getForWhom(), bxk, var2, this.sv());
            return this;
         } else {
            this.bxc.add(var3);
            Messaging.b((CommandSender)var1.getForWhom(), bxl, var2);
            return this;
         }
      }
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      lh var3 = lp.a(lh.values(), var2);
      return var3 == null ? null : new kz(Lists.newArrayList(new lh[]{var3}), this.at);
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      if (var1.getSessionData(bxm) == Boolean.TRUE) {
         Messaging.a((CommandSender)var1.getForWhom(), bxn + Joiner.on(bxo).join(this.bxc));
      } else {
         Messaging.b((CommandSender)var1.getForWhom(), bxp, this.sv());
         var1.setSessionData(bxm, true);
      }

      return "";
   }

   private String sv() {
      return Joiner.on(bxq).join(lh.values());
   }
}
