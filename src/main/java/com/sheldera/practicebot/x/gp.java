package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.GameMode;
import com.github.retrooper.packetevents.protocol.player.TextureProperty;
import com.github.retrooper.packetevents.protocol.player.UserProfile;
import com.github.retrooper.packetevents.protocol.world.Location;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnPlayer;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.Action;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.PlayerData;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

class gp implements PacketListener {
   gp(gn var1) {
      this.aTO = var1;

      try {
         Class var2 = Class.forName(aTP.replace(aTQ, aTR));
         this.aTO.aTD = PlayerData.class.getConstructor(var2, UserProfile.class, GameMode.class, int.class);
      } catch (Throwable var3) {
         var3.printStackTrace();
      }
   }

   private List<EntityData<?>> a(ClientVersion var1, Entity var2) {
      List var3 = lc.getMetadata(var2);
      ArrayList var4 = Lists.newArrayListWithExpectedSize(var3.size());

      for (kU var6 : var3) {
         var4.add(new EntityData(var6.aEs, EntityDataTypes.getById(var1, var6.bzp), var6.value));
      }

      return var4;
   }

   private PlayerData j(Player var1, NPC var2) {
      String var3 = var2.mX();
      UserProfile var4 = new UserProfile(var1.getUniqueId(), var3);
      ln var5 = ln.aw(lc.getProfile(var1));
      if (var5 != null) {
         var4.setTextureProperties(Lists.newArrayList(new TextureProperty[]{new TextureProperty(var5.bMz, var5.bMB, var5.bMA)}));
      }

      PlayerData var6 = null;

      try {
         var6 = this.aTO.aTD.newInstance(this.aTO.aE(var2.mX()), var4, GameMode.valueOf(var1.getGameMode().name()), 10);
      } catch (Throwable var8) {
         var8.printStackTrace();
      }

      return var6;
   }

   private void b(PacketSendEvent var1) {
      WrapperPlayServerDestroyEntities var2 = new WrapperPlayServerDestroyEntities(var1);

      for (int var6 : var2.getEntityIds()) {
         DisguiseTrait var7 = this.aTO.aTz.get(var6);
         if (var7 != null && var7.getCosmeticEntity() != null && var7.getCosmeticEntity() instanceof Player) {
            WrapperPlayServerPlayerInfo var8 = new WrapperPlayServerPlayerInfo(
               Action.REMOVE_PLAYER, new PlayerData[]{this.j((Player)var7.getCosmeticEntity(), var7.getNPC())}
            );
            var1.getUser().sendPacket(var8);
         }
      }
   }

   private void c(PacketSendEvent var1) {
      WrapperPlayServerEntityMetadata var2 = new WrapperPlayServerEntityMetadata(var1);
      DisguiseTrait var3 = this.aTO.aTz.get(var2.getEntityId());
      if (var3 != null && var3.getCosmeticEntity() != null) {
         var2.setEntityMetadata(this.a(var1.getUser().getClientVersion(), var3.getCosmeticEntity()));
         var2.write();
      }
   }

   private void d(PacketSendEvent var1) {
      WrapperPlayServerSpawnEntity var2 = new WrapperPlayServerSpawnEntity(var1);
      DisguiseTrait var3 = this.aTO.aTz.get(var2.getEntityId());
      if (var3 != null && var3.getCosmeticEntity() != null) {
         if (var3.getCosmeticEntity() instanceof Player) {
            var1.setCancelled(true);
            Player var4 = (Player)var3.getCosmeticEntity();
            PlayerData var5 = this.j(var4, var3.getNPC());
            var1.getUser().sendPacket(new WrapperPlayServerPlayerInfo(Action.ADD_PLAYER, new PlayerData[]{var5}));
            var1.getUser()
               .sendPacket(
                  new WrapperPlayServerSpawnPlayer(
                     var2.getEntityId(), var4.getUniqueId(), new Location(var2.getPosition(), var2.getHeadYaw(), var2.getPitch()), var2x -> this.a(var2x, var4)
                  )
               );
            WrapperPlayServerPlayerInfo var6 = new WrapperPlayServerPlayerInfo(Action.REMOVE_PLAYER, new PlayerData[]{var5});
            NexusCoreAPI.in().a((Entity)var1.getPlayer(), () -> var1.getUser().sendPacket(var6), (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
         } else {
            var2.setEntityType(EntityTypes.getByName(var3.getCosmeticEntity().getType().getKey().toString()));
            var2.write();
         }
      }
   }

   private void e(PacketSendEvent var1) {
      WrapperPlayServerSpawnPlayer var2 = new WrapperPlayServerSpawnPlayer(var1);
      DisguiseTrait var3 = this.aTO.aTz.get(var2.getEntityId());
      if (var3 != null && !(var3.getCosmeticEntity() instanceof Player)) {
         var1.setCancelled(true);
         WrapperPlayServerSpawnEntity var4 = new WrapperPlayServerSpawnEntity(
            var2.getEntityId(),
            Optional.of(var2.getUUID()),
            EntityTypes.getByName(var3.getCosmeticEntity().getType().getKey().toString()),
            var2.getPosition(),
            var2.getPitch(),
            var2.getYaw(),
            var2.getYaw(),
            0,
            Optional.empty()
         );
         var1.getUser().sendPacket(var4);
      }
   }

   public void a(PacketSendEvent var1) {
      if (var1.getPacketType() == Server.SPAWN_ENTITY) {
         this.d(var1);
      } else if (var1.getPacketType() == Server.SPAWN_PLAYER) {
         this.e(var1);
      } else if (var1.getPacketType() == Server.DESTROY_ENTITIES) {
         this.b(var1);
      } else if (var1.getPacketType() == Server.PLAYER_INFO) {
         WrapperPlayServerPlayerInfo var2 = new WrapperPlayServerPlayerInfo(var1);
         Iterator var3 = var2.getPlayerDataList().iterator();

         while (var3.hasNext()) {
            PlayerData var4 = (PlayerData)var3.next();
            DisguiseTrait var5 = this.aTO.aTA.get(var4.getUserProfile().getUUID());
            if (var5 == null || var5.getCosmeticEntity() == null) {
               return;
            }

            if (!(var5.getCosmeticEntity() instanceof Player)) {
               var3.remove();
            }
         }

         var2.write();
      } else if (var1.getPacketType() == Server.ENTITY_METADATA) {
         this.c(var1);
      }
   }
}
