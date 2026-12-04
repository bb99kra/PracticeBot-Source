package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.ug;
import org.bukkit.Location;
import org.bukkit.entity.Player;

final class NexusNavigator implements uf {
   private final NPC npc;
   private final Navigator delegate;

   NexusNavigator(NPC var1) {
      this.npc = var1;
      this.delegate = var1.jn();
   }

   @Override
   public void cancelNavigation() {
      if (this.delegate.iH()) {
         this.delegate.q(false);
      }

      this.delegate.cancelNavigation();
   }

   @Override
   public ug getDefaultParameters() {
      return new NexusNavigatorParameters(this.delegate.iI());
   }

   @Override
   public ug getLocalParameters() {
      return new NexusNavigatorParameters(this.delegate.iK());
   }

   @Override
   public boolean isNavigating() {
      return this.delegate.isNavigating();
   }

   @Override
   public void setTarget(Location var1) {
      this.delegate.setTarget(var1);
   }

   @Override
   public void setMaceGroundTarget(Player var1) {
      this.delegate.a(var2 -> new NexusNavigator$MaceGroundTargetStrategy(this.npc.jw(), var1, var2));
   }

   @Override
   public boolean isMaceGroundTarget(Player var1) {
      return this.delegate.iL() instanceof NexusNavigator$MaceGroundTargetStrategy var2 && var2.targets(var1);
   }
}
