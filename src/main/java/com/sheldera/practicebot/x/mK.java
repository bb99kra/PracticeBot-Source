package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.function.Consumer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ChunkMap.TrackedEntity;
import org.bukkit.entity.Player;

public class mK implements kV {
   public mK(NMSImpl var1, TrackedEntity var2) {
      this.bVs = var2;
   }

   @Override
   public void link(Player var1) {
      this.bVs.updatePlayer((ServerPlayer)NMSImpl.b(var1));
   }

   @Override
   public void run() {
   }

   @Override
   public void unlink(Player var1) {
      this.bVs.removePlayer((ServerPlayer)NMSImpl.b(var1));
   }

   @Override
   public void unlinkAll(Consumer<Player> var1) {
      this.bVs.broadcastRemoved();
   }
}
