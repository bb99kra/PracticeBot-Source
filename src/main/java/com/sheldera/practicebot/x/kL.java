package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;

public class kL extends StringPrompt {
   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      var2 = var2.toLowerCase().trim();
      if (var2.equalsIgnoreCase(byl)) {
         var1.setSessionData(bym, false);
         return (Prompt)var1.getSessionData(byn);
      } else {
         String[] var3 = var2.split(byo);
         var2 = var3[0];
         var3[0] = null;
         Prompt var4 = kP.bH(var2);
         String var5 = Joiner.on(' ').skipNulls().join(var3);
         var1.setSessionData(bym, false);
         if (var4 == null) {
            Messaging.a((CommandSender)var1.getForWhom(), byp, var2);
            return this;
         } else {
            if (var5.length() > 0) {
               kN var6 = ((kO)var4).a(var1, var5);
               if (var6 != null) {
                  var1.setSessionData(byq, var6);
                  var1.setSessionData(bym, false);
                  return (Prompt)var1.getSessionData(byn);
               }
            }

            return var4;
         }
      }
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      if (var1.getSessionData(bym) == Boolean.TRUE) {
         return "";
      } else {
         var1.setSessionData(bym, true);
         var1.setSessionData(byr, var1.getSessionData(byn));
         Messaging.b((CommandSender)var1.getForWhom(), bys, kP.sx());
         return "";
      }
   }
}
