package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.util.Optional;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

class gq implements PacketListener {
   gq(gn var1, gh var2) {
      this.aTS = var2;
      this.aTT = var1;
   }

   public void a(PacketSendEvent var1) {
      if (var1.getPacketType() == Server.ENTITY_METADATA) {
         WrapperPlayServerEntityMetadata var2 = new WrapperPlayServerEntityMetadata(var1);
         Entity var3 = SpigotConversionUtil.getEntityById(((Player)var1.getPlayer()).getWorld(), var2.getEntityId());
         NPC var4 = this.aTS.il().e(var3);
         if (var4 != null && var4.mU().b(NPC$Metadata.HOLOGRAM_RENDERER)) {
            int var5 = var1.getUser().getPacketVersion().getProtocolVersion();
            iI var6 = var4.mU().a(NPC$Metadata.HOLOGRAM_RENDERER);
            Object var7 = null;
            String var8 = var6.c(var4, (Player)var1.getPlayer());
            var7 = var5 <= ServerVersion.V_1_12_2.getProtocolVersion() ? var8 : Optional.of(this.aTT.aE(var8));
            boolean var9 = var6.d(var4, (Player)var1.getPlayer());
            boolean var10 = false;

            for (EntityData var12 : var2.getEntityMetadata()) {
               if (var9 && var12.getIndex() == 0) {
                  byte var13 = (byte)(((Number)var12.getValue()).byteValue() | 2);
                  var12.setValue(var13);
                  var10 = true;
               } else if (var7 != null && var12.getIndex() == 2) {
                  var12.setValue(var7);
                  var10 = true;
               } else if ((
                     var12.getIndex() == 22 && var5 <= ServerVersion.V_1_19_4.getProtocolVersion()
                        || var12.getIndex() == 23 && var5 > ServerVersion.V_1_19_4.getProtocolVersion()
                  )
                  && var7 != null
                  && var4.jw().getType() == EntityType.TEXT_DISPLAY) {
                  var12.setValue(((Optional)var7).get());
                  var10 = true;
               }
            }

            if (var10) {
               var2.write();
            }
         }
      }
   }
}
