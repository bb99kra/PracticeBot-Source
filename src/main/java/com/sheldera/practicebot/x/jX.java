package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.text.Text;
import org.bukkit.conversations.Conversation;
import org.bukkit.entity.Player;

public class jX extends gR {
   public jX(Text var1, Player var2, Conversation var3) {
      this.btU = var2;
      this.btV = var3;
   }

   @Override
   public void pw() {
      Messaging.b(this.btU, btW);
      this.btV.begin();
   }

   @Override
   public void px() {
      Messaging.b(this.btU, btX);
      this.btV.abandon();
   }
}
