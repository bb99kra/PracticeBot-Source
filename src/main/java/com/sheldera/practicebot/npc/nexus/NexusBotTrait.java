package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nM;

@TraitName("practicebot")
public final class NexusBotTrait extends Trait {
   private final nM state = new nM();

   public NexusBotTrait() {
      super("practicebot");
   }

   nM state() {
      return this.state;
   }

   @Override
   public void onAttach() {
      this.state.a(NexusNpcBackend.instance().wrap(this.npc));
      this.state.onAttach();
   }

   @Override
   public void onSpawn() {
      this.state.onSpawn();
   }

   @Override
   public void onDespawn() {
      this.state.onDespawn();
   }

   @Override
   public void onRemove() {
      this.state.onRemove();
   }

   @Override
   public void load(DataKey var1) {
      this.state.a(new NexusTraitData(var1));
   }

   @Override
   public void save(DataKey var1) {
      this.state.b(new NexusTraitData(var1));
   }
}
