package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.function.Consumer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunkMap.EntityTracker;
import org.bukkit.entity.Player;

public class lX implements kV {
   public lX(NMSImpl var1, EntityTracker var2) {
      this.bRg = var2;
   }

   @Override
   public void link(Player var1) {
      this.bRg.b((EntityPlayer)NMSImpl.a(var1));
   }

   @Override
   public void run() {
   }

   @Override
   public void unlink(Player var1) {
      this.bRg.a((EntityPlayer)NMSImpl.a(var1));
   }

   @Override
   public void unlinkAll(Consumer<Player> var1) {
      this.bRg.a();
   }
}
