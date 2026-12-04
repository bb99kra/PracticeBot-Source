package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.NumericPrompt;
import org.bukkit.conversations.Prompt;

public class kI extends NumericPrompt implements kO {
   @Override
   protected Prompt acceptValidatedInput(ConversationContext var1, Number var2) {
      float var3 = (float)Math.max(var2.doubleValue(), 0.0);
      var1.setSessionData(bxY, new kH(var3));
      return (Prompt)var1.getSessionData(bxZ);
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      try {
         float var3 = (float)Math.max(Double.parseDouble(var2), 0.0);
         return new kH(var3);
      } catch (NumberFormatException var4) {
         return null;
      }
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      Messaging.b((CommandSender)var1.getForWhom(), bya);
      return "";
   }
}
