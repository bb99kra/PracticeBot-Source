package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerInfo.PlayerData;
import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.event.NPCAddTraitEvent;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.event.NPCSpawnEvent;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.util.EnumSet;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class gn implements Listener {
   private MethodHandle aTy;
   final Map<Integer, DisguiseTrait> aTz = Maps.newConcurrentMap();
   final Map<UUID, DisguiseTrait> aTA = Maps.newConcurrentMap();
   private Object aTB;
   final Map<UUID, MirrorTrait> aTC = Maps.newConcurrentMap();
   Constructor<PlayerData> aTD;
   final Map<Integer, RotationTrait> aTE = Maps.newConcurrentMap();

   public gn(gh var1) {
      Bukkit.getPluginManager().registerEvents(this, var1);
      PacketEvents.getAPI().init();
      PacketEvents.getAPI().getEventManager().registerListener(new go(this, var1), PacketListenerPriority.NORMAL);
      PacketEvents.getAPI().getEventManager().registerListener(new gp(this), PacketListenerPriority.NORMAL);
      PacketEvents.getAPI().getEventManager().registerListener(new gq(this, var1), PacketListenerPriority.HIGHEST);
      PacketEvents.getAPI().getEventManager().registerListener(new gr(this), PacketListenerPriority.HIGHEST);
      EnumSet var2 = EnumSet.of(Server.ENTITY_HEAD_LOOK, Server.ENTITY_TELEPORT, Server.ENTITY_RELATIVE_MOVE_AND_ROTATION, Server.ENTITY_ROTATION);
      PacketEvents.getAPI().getEventManager().registerListener(new gs(this, var2), PacketListenerPriority.HIGHEST);
   }

   Object aE(String var1) {
      if (this.aTB == null) {
         try {
            this.aTB = (Object)lc.a(Class.forName(aTF.replace(aTG, aTH)), aTI, true).invoke();
            this.aTy = lc.a(this.aTB.getClass(), aTJ, true, String.class);
         } catch (Throwable var4) {
            var4.printStackTrace();
         }
      }

      try {
         return (Object)this.aTy.invoke((Object)this.aTB, (String)Messaging.F(var1).replace(aTK, ""));
      } catch (Throwable var3) {
         var3.printStackTrace();
         return null;
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onEntityDeath(EntityDeathEvent var1) {
      this.aTE.remove(var1.getEntity().getEntityId());
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNPCDespawn(NPCDespawnEvent var1) {
      if (var1.getNPC().jw() != null) {
         this.aTE.remove(var1.getNPC().jw().getEntityId());
         this.aTC.remove(var1.getNPC().jw().getUniqueId());
         this.aTz.remove(var1.getNPC().jw().getEntityId());
         this.aTz.remove(var1.getNPC().jw().getUniqueId());
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNPCSpawn(NPCSpawnEvent var1) {
      this.a(var1);
   }

   private void a(NPCEvent var1) {
      if (var1.getNPC().o(RotationTrait.class)) {
         this.aTE.put(var1.getNPC().jw().getEntityId(), var1.getNPC().n(RotationTrait.class));
      }

      if (var1.getNPC().o(DisguiseTrait.class)) {
         this.aTz.put(var1.getNPC().jw().getEntityId(), var1.getNPC().n(DisguiseTrait.class));
         this.aTA.put(var1.getNPC().jw().getUniqueId(), var1.getNPC().n(DisguiseTrait.class));
      }

      if (var1.getNPC().o(MirrorTrait.class) && var1.getNPC().l(MobType.class).getType() == EntityType.PLAYER) {
         this.aTC.put(var1.getNPC().jw().getUniqueId(), var1.getNPC().n(MirrorTrait.class));
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onTraitAdd(NPCAddTraitEvent var1) {
      if (var1.getNPC().jw() != null) {
         this.a(var1);
      }
   }
}
