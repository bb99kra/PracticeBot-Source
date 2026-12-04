package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.Locale;
import org.bukkit.event.Listener;

public abstract class Trait implements Runnable, Listener {
   private final String name;
   public NPC npc = null;
   private boolean runImplemented = true;
   private final int traitId;

   public Trait(String var1) {
      this.name = var1.toLowerCase(Locale.ROOT);
      this.traitId = NexusCoreAPI.iq().w((Class<? extends Trait>)this.getClass());
   }

   public final String getName() {
      return this.name;
   }

   public final NPC getNPC() {
      return this.npc;
   }

   public int getTraitId() {
      return this.traitId;
   }

   public boolean isRunImplemented() {
      this.run();
      return this.runImplemented;
   }

   public void linkToNPC(NPC var1) {
      if (this.npc != null) {
         throw new IllegalArgumentException($e$0);
      } else {
         this.npc = var1;
         this.onAttach();
      }
   }

   public void load(DataKey var1) {
   }

   public void onAttach() {
   }

   public void onCopy() {
   }

   public void onDespawn() {
   }

   public void onDespawn(DespawnReason var1) {
      this.onDespawn();
   }

   public void onPreSpawn() {
   }

   public void onRemove() {
   }

   public void onRemove(RemoveReason var1) {
      this.onRemove();
   }

   public void onSpawn() {
   }

   @Override
   public void run() {
      this.runImplemented = false;
   }

   public void save(DataKey var1) {
   }
}
