package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class kM extends StringPrompt {
   private final kw byt;

   public kM(kw var1) {
      this.byt = var1;
   }

   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      var2 = var2.toLowerCase().trim();
      if (var2.startsWith(byu)) {
         kv var3 = this.byt.rQ();
         List var4 = var3.su();
         int var5 = Ints.tryParse(var2.replaceFirst(byv, ""));
         if (var5 < var4.size()) {
            var4.remove(var5);
         }

         return this;
      } else if (var2.contains(byw)) {
         var1.setSessionData(byx, false);
         return new kL();
      } else {
         return this;
      }
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      kN var2 = (kN)var1.getSessionData(byy);
      if (var2 != null) {
         if (this.byt.rQ() != null) {
            this.byt.rQ().a(var2);
            Messaging.b((CommandSender)var1.getForWhom(), byz, var2.fM());
         } else {
            Messaging.a((CommandSender)var1.getForWhom(), byA);
         }

         var1.setSessionData(byy, null);
      }

      var1.setSessionData(byx, false);
      var1.setSessionData(byB, this);
      Messaging.b((CommandSender)var1.getForWhom(), byC);
      if (this.byt.rQ() != null) {
         this.byt.rQ().q((CommandSender)var1.getForWhom());
      }

      return "";
   }

   public static Conversation a(Player var0, kw var1) {
      Conversation var2 = new ConversationFactory(NexusCoreAPI.im())
         .withLocalEcho(false)
         .addConversationAbandonedListener(var0x -> Messaging.b((CommandSender)var0x.getContext().getForWhom(), byG))
         .withEscapeSequence(byD)
         .withEscapeSequence(byE)
         .withEscapeSequence(byF)
         .withModality(false)
         .withFirstPrompt(new kM(var1))
         .buildConversation(var0);
      var2.begin();
      return var2;
   }
}
