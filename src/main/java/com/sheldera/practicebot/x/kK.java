package com.sheldera.practicebot.x;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.conversations.RegexPrompt;
import org.bukkit.entity.Player;

public class kK extends RegexPrompt implements kO {
   private static Pattern byc = Pattern.compile(kK.byk, 66);

   public kK() {
      super(byc);
   }

   @Override
   protected Prompt acceptValidatedInput(ConversationContext var1, String var2) {
      var2 = var2.trim();
      if (var2.equalsIgnoreCase(byd)) {
         return (Prompt)var1.getSessionData(bye);
      } else if (var2.equalsIgnoreCase(byf)) {
         Player var10 = (Player)var1.getForWhom();
         var1.setSessionData(byg, new kJ(var10.getLocation()));
         return (Prompt)var1.getSessionData(byh);
      } else {
         String[] var3 = (String[])Iterables.toArray(Splitter.on(':').omitEmptyStrings().split(var2), String.class);
         String var4 = var3[0];
         World var5 = Bukkit.getWorld(var4);
         if (var5 == null) {
            Messaging.a((CommandSender)var1.getForWhom(), byi);
            return this;
         } else {
            int var6 = Integer.parseInt(var3[1]);
            int var7 = Integer.parseInt(var3[2]);
            int var8 = Integer.parseInt(var3[3]);
            var1.setSessionData(byg, new Location(var5, var6, var7, var8));
            return (Prompt)var1.getSessionData(byh);
         }
      }
   }

   @Override
   public kN a(ConversationContext var1, String var2) {
      return null;
   }

   @Override
   public String getPromptText(ConversationContext var1) {
      Messaging.b((CommandSender)var1.getForWhom(), byj);
      return "";
   }
}
