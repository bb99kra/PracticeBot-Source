package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.PlayerData;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.PlayerInfo;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import org.bukkit.entity.Player;

class gr implements PacketListener {
   gr(gn var1) {
      this.aTU = var1;
   }

   public void a(PacketSendEvent var1) {
      if (var1.getPacketType() == Server.PLAYER_INFO) {
         WrapperPlayServerPlayerInfo var2 = new WrapperPlayServerPlayerInfo(var1);
         if (var2.getAction() != Action.ADD_PLAYER) {
            return;
         }

         boolean var3 = false;
         UserProfile var4 = var1.getUser().getProfile();
         String var5 = lp.c(((Player)var1.getPlayer()).getDisplayName(), var4.getUUID());

         for (PlayerData var7 : var2.getPlayerDataList()) {
            MirrorTrait var8 = this.aTU.aTC.get(var7.getUserProfile().getUUID());
            if (var8 != null && var8.isMirroring((Player)var1.getPlayer())) {
               if (var8.mirrorName()) {
                  var7.getUserProfile().setName(var5);
                  var7.getUserProfile().setUUID(var4.getUUID());
               }

               var7.getUserProfile().setTextureProperties(var4.getTextureProperties());
               var3 = true;
            }
         }

         if (var3) {
            var2.write();
         }
      } else if (var1.getPacketType() == Server.PLAYER_INFO_UPDATE) {
         WrapperPlayServerPlayerInfoUpdate var9 = new WrapperPlayServerPlayerInfoUpdate(var1);
         if (!var9.getActions().contains(com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfoUpdate.Action.ADD_PLAYER)) {
            return;
         }

         boolean var10 = false;
         UserProfile var11 = var1.getUser().getProfile();
         String var12 = lp.c(((Player)var1.getPlayer()).getDisplayName(), var11.getUUID());

         for (PlayerInfo var14 : var9.getEntries()) {
            MirrorTrait var15 = this.aTU.aTC.get(var14.getGameProfile().getUUID());
            if (var15 != null && var15.isMirroring((Player)var1.getPlayer())) {
               if (var15.mirrorName()) {
                  var14.getGameProfile().setName(var12);
                  var14.getGameProfile().setUUID(var11.getUUID());
               }

               var14.setListed(var15.getNPC().nx());
               var14.getGameProfile().setTextureProperties(var11.getTextureProperties());
               var10 = true;
            }
         }

         if (var10) {
            var9.write();
         }
      }
   }
}
