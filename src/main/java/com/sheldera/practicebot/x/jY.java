package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.text.Text;
import java.time.DateTimeException;
import java.time.Duration;
import java.util.Arrays;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.StringPrompt;
import org.bukkit.entity.Player;

public class jY extends StringPrompt {
   private final Text btY;

   public jY(Text var1) {
      this.btY = var1;
   }

   @Override
   public Prompt acceptInput(ConversationContext var1, String var2) {
      String[] var3 = ChatColor.stripColor(var2.trim()).split(btZ);
      String var4 = var3[0];
      CommandSender var5 = (CommandSender)var1.getForWhom();
      Messaging.a(var5, this.getPromptText(var1));
      if (var4.equalsIgnoreCase(bua)) {
         this.btY.add(Joiner.on(' ').join(Arrays.copyOfRange(var3, 1, var3.length)));
         return this;
      } else {
         if (var4.equalsIgnoreCase(bub)) {
            if (var3.length < 2) {
               Messaging.a(var5, buc, bud);
            } else {
               int var6 = Integer.parseInt(var3[1]);
               if (!this.btY.hasIndex(var6)) {
                  Messaging.a(var5, buc, var6);
               } else {
                  this.btY.edit(var6, Joiner.on(' ').join(Arrays.copyOfRange(var3, 2, var3.length)));
               }
            }
         } else if (var4.equalsIgnoreCase(bue)) {
            int var13 = Integer.parseInt(var3[1]);
            if (!this.btY.hasIndex(var13)) {
               Messaging.a(var5, buc);
            } else {
               this.btY.remove(var13);
            }
         } else if (var4.equalsIgnoreCase(buf)) {
            try {
               int var14 = Integer.parseInt(var3[1]);
               if (!this.btY.hasPage(var14)) {
                  Messaging.a(var5, bug);
               }

               var1.setSessionData(buf, var14);
            } catch (NumberFormatException var12) {
               Messaging.a(var5, bug);
            }
         } else if (var4.equalsIgnoreCase(buh)) {
            try {
               int var15 = Integer.parseInt(var3[1]);
               this.btY.setDelay(var15);
               Messaging.b(var5, bui, var15);
            } catch (NumberFormatException var10) {
               Messaging.a(var5, buj);
            } catch (ArrayIndexOutOfBoundsException var11) {
               Messaging.a(var5, buj);
            }
         } else if (var4.equalsIgnoreCase(buk)) {
            this.btY.toggleRandomTalker();
         } else if (var2.trim().equalsIgnoreCase(bul)) {
            this.btY.toggleSendTextToChat();
         } else if (var2.trim().equalsIgnoreCase(bum)) {
            this.btY.toggleRealisticLooking();
         } else if (var2.trim().equalsIgnoreCase(bun)) {
            this.btY.toggleSpeechBubbles();
         } else if (var2.trim().startsWith(buo)) {
            try {
               Duration var16 = SpigotUtil.a(var2.replace(buo, "").trim(), null);
               this.btY.setSpeechBubbleDuration(var16);
               Messaging.a(var5, bup, var16);
            } catch (DateTimeException var9) {
               Messaging.a(var5, buq);
            }
         } else if (var4.equalsIgnoreCase(bur) || var2.trim().equalsIgnoreCase(bus)) {
            this.btY.toggleTalkClose();
         } else if (var4.equalsIgnoreCase(but)) {
            try {
               double var17 = Math.max(0.0, Double.parseDouble(var3[1]));
               this.btY.setRange(var17);
               Messaging.b(var5, buu, var17);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException var8) {
               Messaging.a(var5, buv);
            }
         } else if (var4.equalsIgnoreCase(buw)) {
            if (var3.length > 1) {
               this.btY.setItemInHandPattern(var3[1]);
               Messaging.b(var5, bux, var3[1]);
            } else {
               Messaging.a(var5, buy);
            }
         } else {
            Messaging.a(var5, buz);
         }

         return this;
      }
   }

   private String ar(boolean var1) {
      return (var1 ? buA : buB).toString();
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      Messaging.a(
         (Player)var1.getForWhom(),
         Messaging.c(
            buC,
            this.ar(this.btY.shouldTalkClose()),
            this.ar(this.btY.isRandomTalker()),
            this.ar(this.btY.useSpeechBubbles()),
            this.ar(this.btY.useRealisticLooking()),
            this.ar(this.btY.sendTextToChat())
         )
      );
      int var2 = var1.getSessionData(buf) == null ? 1 : (Integer)var1.getSessionData(buf);
      this.btY.sendPage((Player)var1.getForWhom(), var2);
      return "";
   }
}
