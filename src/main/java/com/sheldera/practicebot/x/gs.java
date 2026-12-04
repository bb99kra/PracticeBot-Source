package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityHeadLook;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRelativeMoveAndRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityRotation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityTeleport;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import java.util.Set;
import org.bukkit.entity.Player;

class gs implements PacketListener {
   gs(gn var1, Set var2) {
      this.aTV = var2;
      this.aTW = var1;
   }

   private iV a(int var1, Player var2) {
      RotationTrait var3 = this.aTW.aTE.get(var1);
      if (var3 == null) {
         return null;
      } else {
         iV var4 = var3.getPacketSession(var2);
         return var4 != null && var4.isActive() ? var4 : null;
      }
   }

   public void a(PacketSendEvent var1) {
      if (this.aTV.contains(var1.getPacketType())) {
         PacketTypeCommon var2 = var1.getPacketType();
         iV var3 = null;
         if (var2 == Server.ENTITY_HEAD_LOOK) {
            WrapperPlayServerEntityHeadLook var4 = new WrapperPlayServerEntityHeadLook(var1);
            var3 = this.a(var4.getEntityId(), (Player)var1.getPlayer());
            if (var3 == null) {
               return;
            }

            var4.setHeadYaw(var3.qz());
            var4.write();
         } else if (var2 == Server.ENTITY_RELATIVE_MOVE_AND_ROTATION) {
            WrapperPlayServerEntityRelativeMoveAndRotation var5 = new WrapperPlayServerEntityRelativeMoveAndRotation(var1);
            var3 = this.a(var5.getEntityId(), (Player)var1.getPlayer());
            if (var3 == null) {
               return;
            }

            var5.setYaw(var3.getBodyYaw());
            var5.setPitch(var3.qA());
            var5.write();
         } else if (var2 == Server.ENTITY_ROTATION) {
            WrapperPlayServerEntityRotation var6 = new WrapperPlayServerEntityRotation(var1);
            var3 = this.a(var6.getEntityId(), (Player)var1.getPlayer());
            if (var3 == null) {
               return;
            }

            var6.setYaw(var3.getBodyYaw());
            var6.setPitch(var3.qA());
            var6.write();
         } else if (var2 == Server.ENTITY_TELEPORT) {
            WrapperPlayServerEntityTeleport var7 = new WrapperPlayServerEntityTeleport(var1);
            var3 = this.a(var7.getEntityId(), (Player)var1.getPlayer());
            if (var3 == null) {
               return;
            }

            var7.setYaw(var3.getBodyYaw());
            var7.setPitch(var3.qA());
            var7.write();
         }

         var3.qC();
      }
   }
}
