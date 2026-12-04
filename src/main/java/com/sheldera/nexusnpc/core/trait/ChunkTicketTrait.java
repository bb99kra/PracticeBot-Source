package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.kS;
import org.bukkit.Chunk;
import org.bukkit.plugin.Plugin;

@TraitName("chunktickettrait")
public class ChunkTicketTrait extends Trait {
   private kS active;
   private Chunk activeChunk;
   private int ticks;
   private long timeout;
   private static boolean SUPPORT_CHUNK_TICKETS = true;

   public ChunkTicketTrait() {
      super($e$0);
   }

   @Override
   public void onDespawn() {
      if (SUPPORT_CHUNK_TICKETS) {
         if (this.activeChunk != null) {
            this.removeTicket(this.activeChunk, this.ticks < 0);
            this.active = null;
            this.activeChunk = null;
            this.ticks = 0;
            this.timeout = System.currentTimeMillis() + 1000L;
         }
      }
   }

   @Override
   public void onRemove() {
      this.onDespawn();
   }

   @Override
   public void onSpawn() {
      if (SUPPORT_CHUNK_TICKETS) {
         if (this.npc.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean())) {
            this.ticks = -1;
         }

         if (this.ticks >= 0
            && SpigotUtil.oE()[1] <= 21
            && (SpigotUtil.oE().length < 3 || SpigotUtil.oE()[2] <= 8)
            && this.timeout < System.currentTimeMillis()) {
            this.ticks = 2;
         }

         if (this.ticks != 0) {
            Chunk var1 = this.npc.jw().getLocation().getChunk();
            this.active = new kS(var1);
            this.activeChunk = var1;
            this.addTicket(var1, this.ticks == -1);
         }
      }
   }

   @Override
   public void run() {
      if (this.npc.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean())) {
         this.ticks = -1;
      } else if (this.ticks < 0) {
         this.ticks = 0;
         this.onDespawn();
         return;
      }

      if (SUPPORT_CHUNK_TICKETS && this.ticks != 0) {
         if (--this.ticks == 0) {
            this.onDespawn();
         } else if (this.active != null) {
            Chunk var1 = this.npc.jw().getLocation().getChunk();
            kS var2 = new kS(var1);
            if (!var2.equals(this.active)) {
               if (this.activeChunk != null) {
                  this.removeTicket(this.activeChunk, this.ticks < 0);
               }

               this.addTicket(var1, this.ticks < 0);
               this.active = var2;
               this.activeChunk = var1;
            }
         }
      }
   }

   private void addTicket(Chunk var1, boolean var2) {
      this.mutateChunkState(() -> {
         var1.addPluginChunkTicket(NexusCoreAPI.im());
         if (var2) {
            var1.setForceLoaded(true);
         }
      });
   }

   private void mutateChunkState(Runnable var1) {
      if (SpigotUtil.oF()) {
         NexusCoreAPI.in().i(var1);
      } else {
         var1.run();
      }
   }

   private void removeTicket(Chunk var1, boolean var2) {
      this.mutateChunkState(() -> {
         if (var2) {
            var1.setForceLoaded(false);
         }

         var1.removePluginChunkTicket(NexusCoreAPI.im());
      });
   }

   static {
      try {
         Chunk.class.getMethod($e$1, Plugin.class);
      } catch (SecurityException | NoSuchMethodException var1) {
         SUPPORT_CHUNK_TICKETS = false;
      }
   }
}
