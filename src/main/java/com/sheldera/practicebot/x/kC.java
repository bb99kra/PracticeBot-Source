package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kC extends StringPrompt implements kO {
   private final List<String> bxt = new ArrayList<>();
   private double radius = -1.0;

   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      if (var2.equalsIgnoreCase(bxu)) {
         return (Prompt)var1.getSessionData(bxv);
      } else if (var2.startsWith(bxw)) {
         try {
            this.radius = Double.parseDouble(var2.split(bxx)[1]);
            Messaging.b((CommandSender)var1.getForWhom(), bxy, this.radius);
         } catch (NumberFormatException var4) {
            Messaging.a((CommandSender)var1.getForWhom(), bxz);
         } catch (IndexOutOfBoundsException var5) {
            Messaging.a((CommandSender)var1.getForWhom(), bxA);
         }

         return this;
      } else if (var2.equalsIgnoreCase(bxB)) {
         var1.setSessionData(bxC, new kB(this.radius, this.bxt));
         return (Prompt)var1.getSessionData(bxD);
      } else {
         this.bxt.add(var2);
         Messaging.b((CommandSender)var1.getForWhom(), bxE, var2);
         return this;
      }
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      return new kB(this.radius, Lists.newArrayList(new String[]{var2}));
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      if (var1.getSessionData(bxF) == Boolean.TRUE) {
         Messaging.a((CommandSender)var1.getForWhom(), bxG + Joiner.on(bxH).join(this.bxt));
      } else {
         Messaging.b((CommandSender)var1.getForWhom(), bxI);
         var1.setSessionData(bxF, true);
      }

      return "";
   }
}
