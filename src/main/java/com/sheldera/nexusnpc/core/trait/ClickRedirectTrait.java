package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCAddTraitEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.UUID;
import org.bukkit.event.EventHandler;

@TraitName("clickredirecttrait")
public class ClickRedirectTrait extends Trait {
   private NPC redirectTo;

   public ClickRedirectTrait() {
      super($e$0);
   }

   public ClickRedirectTrait(NPC var1) {
      this();
      this.redirectTo = var1;
   }

   public NPC getRedirectToNPC() {
      return this.redirectTo;
   }

   @Override
   public void linkToNPC(NPC var1) {
      super.linkToNPC(var1);
      if (this.redirectTo != null && this.redirectTo.o(PlayerFilter.class)) {
         this.redirectTo.l(PlayerFilter.class).addChildNPC(var1);
      }
   }

   @Override
   public void load(DataKey var1) {
      this.redirectTo = NexusCoreAPI.il().o(UUID.fromString(var1.getString($e$1)));
   }

   @EventHandler
   public void onTraitAdd(NPCAddTraitEvent var1) {
      if (var1.getNPC() == this.redirectTo && var1.lH() instanceof PlayerFilter) {
         ((PlayerFilter)var1.lH()).addChildNPC(this.npc);
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.B($e$1);
      if (this.redirectTo != null) {
         var1.setString($e$1, this.redirectTo.iE().toString());
      }
   }
}
