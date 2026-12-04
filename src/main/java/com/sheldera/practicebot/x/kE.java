package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kE extends StringPrompt implements kO {
   private final List<String> bxL = new ArrayList<>();

   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      if (var2.equalsIgnoreCase(bxM)) {
         return (Prompt)var1.getSessionData(bxN);
      } else if (var2.equalsIgnoreCase(bxO)) {
         var1.setSessionData(bxP, new kD(this.bxL));
         return (Prompt)var1.getSessionData(bxQ);
      } else {
         this.bxL.add(var2);
         Messaging.b((CommandSender)var1.getForWhom(), bxR, var2);
         return this;
      }
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      return new kD(Lists.newArrayList(new String[]{var2}));
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      Messaging.b((CommandSender)var1.getForWhom(), bxS);
      return "";
   }
}
