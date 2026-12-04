package com.sheldera.nexusnpc.api.ai.speech;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.speech.event.SpeechBystanderEvent;
import com.sheldera.nexusnpc.api.ai.speech.event.SpeechTargetedEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class TalkableEntity implements Talkable {
   private final Entity entity;

   public TalkableEntity(Entity var1) {
      this.entity = var1;
   }

   public TalkableEntity(NPC var1) {
      this.entity = var1.jw();
   }

   @Override
   public int compareTo(Object var1) {
      if (!(var1 instanceof Entity)) {
         return -1;
      } else {
         return (
                  !NexusCoreAPI.il().f((Entity)var1)
                     || !NexusCoreAPI.il().f(this.entity)
                     || !NexusCoreAPI.il().e((Entity)var1).iE().equals(NexusCoreAPI.il().e(this.entity).iE())
               )
               && !this.entity.equals(var1)
            ? 1
            : 0;
      }
   }

   @Override
   public Entity jw() {
      return this.entity;
   }

   @Override
   public String jx() {
      if (NexusCoreAPI.il().f(this.entity)) {
         return NexusCoreAPI.il().e(this.entity).mX();
      } else {
         return this.entity instanceof Player ? ((Player)this.entity).getName() : this.entity.getType().name().replace(aqk, aql);
      }
   }

   private void i(NPC var1, String var2) {
      if (!NexusCoreAPI.il().f(this.entity)) {
         Messaging.b(this.entity, var2, var1);
      }
   }

   @Override
   public void a(SpeechContext var1, String var2) {
      SpeechBystanderEvent var3 = new SpeechBystanderEvent(this, var1, var2);
      Bukkit.getServer().getPluginManager().callEvent(var3);
      if (!var3.isCancelled()) {
         NPC var4 = NexusCoreAPI.il().e(var3.jy().ju().jw());
         this.i(var4, var3.getMessage());
      }
   }

   @Override
   public void b(SpeechContext var1, String var2) {
      SpeechTargetedEvent var3 = new SpeechTargetedEvent(this, var1, var2);
      Bukkit.getServer().getPluginManager().callEvent(var3);
      if (!var3.isCancelled()) {
         NPC var4 = NexusCoreAPI.il().e(var3.jy().ju().jw());
         this.i(var4, var3.getMessage());
      }
   }
}
