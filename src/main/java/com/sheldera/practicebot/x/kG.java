package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kG extends StringPrompt implements kO {
   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      int var3 = Math.max(0, SpigotUtil.d1(var2));
      var1.setSessionData(bxU, new kF(var3));
      return (Prompt)var1.getSessionData(bxV);
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      return new kF(Math.max(0, SpigotUtil.d1(var2)));
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      Messaging.b((CommandSender)var1.getForWhom(), bxW);
      return "";
   }
}
