package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.command.exception.ServerCommandException;
import com.sheldera.nexusnpc.api.command.exception.UnhandledCommandException;
import com.sheldera.nexusnpc.api.command.exception.WrappedCommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.Conversation;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.ConversationFactory;
import org.bukkit.conversations.NumericPrompt;
import org.bukkit.conversations.Prompt;

public class gB extends NumericPrompt {
   private final gC aUz;
   private final List<NPC> aUA;

   public gB(gC var1, List<NPC> var2) {
      this.aUz = var1;
      this.aUA = var2;
   }

   @Override
   protected Prompt acceptValidatedInput(ConversationContext var1, Number var2) {
      boolean var3 = false;

      for (NPC var5 : this.aUA) {
         if (var2.intValue() == var5.mY()) {
            var3 = true;
            break;
         }
      }

      CommandSender var13 = (CommandSender)var1.getForWhom();
      if (!var3) {
         Messaging.a(var13, aUB, var2);
         return this;
      } else {
         NPC var14 = NexusCoreAPI.il().N(var2.intValue());

         try {
            this.aUz.run(var14);
         } catch (ServerCommandException var7) {
            Messaging.b(var13, aUC);
         } catch (CommandUsageException var8) {
            Messaging.c(var13, var8.getMessage());
            Messaging.c(var13, var8.kT());
         } catch (UnhandledCommandException var9) {
            var9.printStackTrace();
         } catch (WrappedCommandException var10) {
            var10.getCause().printStackTrace();
         } catch (CommandException var11) {
            Messaging.c(var13, Messaging.ab(var11.getMessage()));
         } catch (NumberFormatException var12) {
            Messaging.a(var13, aUD);
         }

         return null;
      }
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      String var2 = Messaging.c(aUE);

      for (NPC var4 : this.aUA) {
         var2 = var2 + aUF + var4.mY();
      }

      Messaging.a((CommandSender)var1.getForWhom(), var2);
      return "";
   }

   public static void a(gC var0, Conversable var1, List<NPC> var2) {
      Conversation var3 = new ConversationFactory(NexusCoreAPI.im())
         .withLocalEcho(false)
         .withEscapeSequence(aUG)
         .withModality(false)
         .withFirstPrompt(new gB(var0, var2))
         .buildConversation(var1);
      var3.begin();
   }

   public static void a(gC var0, NPCRegistry var1, CommandSender var2, CommandContext var3, String var4) {
      try {
         UUID var13 = UUID.fromString(var4);
         var0.run(var1.o(var13));
      } catch (IllegalArgumentException var12) {
         Integer var5 = Ints.tryParse(var4);
         if (var5 != null) {
            var0.run(var1.N(var5));
         } else {
            String var6 = var3.getString(1);
            ArrayList var7 = new ArrayList();
            double var8 = -1.0;
            if (var3.bz(aUH)) {
               var8 = Math.abs(var3.bw(aUH));
            }

            for (NPC var11 : var1) {
               if (var11.jx().equalsIgnoreCase(var6) && (!(var8 > 0.0) || !var11.nv() || !(var3.kC().distance(var11.jw().getLocation()) > var8))) {
                  var7.add(var11);
               }
            }

            if (var7.size() == 1) {
               var0.run((NPC)var7.get(0));
            } else if (var7.size() > 1) {
               a(var0, (Conversable)var2, var7);
            }
         }
      }
   }
}
