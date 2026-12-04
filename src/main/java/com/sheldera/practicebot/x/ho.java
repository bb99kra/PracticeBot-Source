package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;

class ho implements hp {
   private final CompletableFuture<Path> bid;
   private Path bie;

   public ho(CompletableFuture<Path> var1) {
      this.bid = var1;
   }

   @Override
   public void cancel() {
      this.bid.cancel(true);
   }

   @Override
   public Path pJ() {
      return this.bie;
   }

   @Override
   public CancelReason pK() {
      if (this.bid.isDone()) {
         try {
            this.bie = this.bid.join();
         } catch (CancellationException var2) {
            Messaging.d(bif);
            return null;
         } catch (Exception var3) {
            if (Messaging.ow()) {
               var3.printStackTrace();
            }

            return CancelReason.STUCK;
         }
      }

      return null;
   }
}
