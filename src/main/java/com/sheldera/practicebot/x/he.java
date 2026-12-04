package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import com.sheldera.nexusnpc.api.ai.speech.TalkableEntity;
import com.sheldera.nexusnpc.api.ai.speech.event.NPCSpeechEvent;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCDespawnEvent;
import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.AbstractNPC;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.SneakTrait;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Registry;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.Vector;

public class he extends AbstractNPC {
   hb bgb;
   private int bgc = 1;
   private long bgd = Long.MIN_VALUE;
   private int bge;
   final hA bgf = new hA(this);
   private int bgg = 0;
   static boolean SUPPORT_ATTRIBUTES = false;
   private static boolean bgh = false;
   private static boolean bgi = false;
   private static boolean bgj = false;
   private static boolean bgk = true;

   public he(UUID var1, int var2, String var3, hb var4, NPCRegistry var5, NexusPlugin var6) {
      super(var1, var2, var3, var5, var6);
      this.a(var4);
   }

   @Override
   public boolean a(DespawnReason var1) {
      if (var1 == DespawnReason.RELOAD) {
         this.aEy.forEach(HandlerList::unregisterAll);
      }

      if (this.jw() == null && var1 != DespawnReason.DEATH) {
         Messaging.d(bgl, this, bgm + var1);
         return true;
      } else {
         NPCDespawnEvent var2 = new NPCDespawnEvent(this, var1);
         if (var1 == DespawnReason.CHUNK_UNLOAD) {
            var2.setCancelled(this.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean()));
         }

         Bukkit.getPluginManager().callEvent(var2);
         if (var2.isCancelled() && var1 != DespawnReason.DEATH) {
            Messaging.d(bgn, this, bgo, this.jw().isValid(), bgp + var1);
            return false;
         } else {
            boolean var3 = this.o(Spawned.class) ? this.n(Spawned.class).shouldSpawn() : false;
            if (!var3) {
               this.mU().n0(bgq);
            }

            if (this.jw() instanceof Player) {
               lk.w(this.jw());
               if (!this.nx()) {
                  for (Player var5 : Bukkit.getOnlinePlayers()) {
                     lc.a(var5, (Player)this.jw());
                  }
               }
            }

            this.bgf.onDespawn();
            this.aEy.forEach(var1x -> var1x.onDespawn(var1));
            Messaging.d(bgr, this, bgs + var1);
            if (var1 == DespawnReason.DEATH) {
               this.bgb.die();
            } else {
               this.bgb.remove();
            }

            return true;
         }
      }
   }

   @Override
   public void g(Location var1) {
      if (this.nv()) {
         lp.d(this.jw(), var1);
      }
   }

   @Override
   public BlockBreaker a(Block var1, BlockBreaker$BlockBreakerConfiguration var2) {
      return lc.getBlockBreaker(this.jw(), var1, var2);
   }

   @Override
   public Entity getCosmeticEntity() {
      DisguiseTrait var1 = this.n(DisguiseTrait.class);
      return var1 != null && var1.getCosmeticEntity() != null ? var1.getCosmeticEntity() : this.jw();
   }

   @Override
   public EntityType nq() {
      DisguiseTrait var1 = this.n(DisguiseTrait.class);
      return var1 != null && var1.getDisguiseType() != null ? var1.getDisguiseType() : this.l(MobType.class).getType();
   }

   @Override
   public Entity jw() {
      return this.bgb == null ? null : this.bgb.getBukkitEntity();
   }

   public hb pA() {
      return this.bgb;
   }

   @Override
   public Navigator jn() {
      return this.bgf;
   }

   @Override
   public Location nr() {
      return this.nv() ? this.jw().getLocation() : this.l(CurrentLocation.class).getLocation();
   }

   @Override
   public boolean ns() {
      this.pE();
      return super.ns();
   }

   @Override
   public boolean nv() {
      return this.jw() != null && (this.o(PacketNPC.class) || lc.isValid(this.jw()));
   }

   @Override
   public boolean a(NPC$NPCUpdate var1) {
      return var1 == NPC$NPCUpdate.PACKET ? this.bgg > ls.d(this, this.mU().a(NPC$Metadata.PACKET_UPDATE_DELAY, gw.PACKET_UPDATE_DELAY.asTicks())) : false;
   }

   @Override
   public void load(DataKey var1) {
      super.load(var1);
      if (this.l(Spawned.class).shouldSpawn()) {
         CurrentLocation var2 = this.l(CurrentLocation.class);
         Location var3 = var2.getLocation();
         if (var3 != null) {
            NexusCoreAPI.in().a(var3, () -> this.a(var3, SpawnReason.RESPAWN));
         } else if (var2.getChunkCoord() != null) {
            Bukkit.getPluginManager().callEvent(new gg(this, var2.getChunkCoord()));
         }
      }

      this.bgf.load(var1.z1(bgt));
   }

   @Override
   public boolean ne() {
      return !this.mU().b(NPC$Metadata.HOLOGRAM_RENDERER) && (super.ne() || gw.ALWAYS_USE_NAME_HOLOGRAM.asBoolean());
   }

   @Override
   public void save(DataKey var1) {
      super.save(var1);
      if (this.mU().a(NPC$Metadata.SHOULD_SAVE, true)) {
         this.bgf.save(var1.z1(bgt));
      }
   }

   @Override
   public void b(NPC$NPCUpdate var1) {
      if (var1 == NPC$NPCUpdate.PACKET) {
         this.bgg = this.mU().a(NPC$Metadata.PACKET_UPDATE_DELAY, gw.PACKET_UPDATE_DELAY.asTicks()) + 1;
      }
   }

   @Override
   public void c(EntityType var1) {
      hb var2 = hc.f(var1);
      if (var2 == null) {
         throw new IllegalArgumentException(bgu + var1);
      } else {
         this.a(var2);
      }
   }

   public void a(hb var1) {
      Objects.requireNonNull(var1);
      boolean var2 = this.bgb == null ? false : this.nv();
      Location var3 = null;
      if (var2) {
         var3 = this.jw().getLocation();
         this.a(DespawnReason.PENDING_RESPAWN);
      }

      PacketNPC var4 = this.n(PacketNPC.class);
      if (var4 != null) {
         var1 = var4.wrap(var1);
      }

      this.bgb = var1;
      if (var2) {
         this.a(var3, SpawnReason.RESPAWN);
      }
   }

   @Override
   public void ab(boolean var1) {
      super.ab(var1);
      this.pE();
   }

   @Override
   public void h(Location var1) {
      if (this.nv()) {
         if (var1 == null) {
            lc.cancelMoveDestination(this.jw());
         } else {
            lc.setDestination(this.jw(), var1.getX(), var1.getY(), var1.getZ(), this.jn().iI().jh());
         }
      }
   }

   @Override
   public void s1(String var1) {
      super.s1(var1);
      if (this.ne()) {
         iI var2 = this.l(HologramTrait.class).getNameRenderer();
         if (var2 != null) {
            var2.k(this, this.nc());
         }
      }

      this.pC();
   }

   @Override
   public void setSneaking(boolean var1) {
      this.l(SneakTrait.class).setSneaking(var1);
   }

   @Override
   public boolean nw() {
      return this.mU().a(NPC$Metadata.REMOVE_FROM_PLAYERLIST, gw.REMOVE_PLAYERS_FROM_PLAYER_LIST.asBoolean());
   }

   @Override
   public boolean nx() {
      return this.mU().a(NPC$Metadata.REMOVE_FROM_TABLIST, gw.DISABLE_TABLIST.asBoolean());
   }

   @Override
   public boolean a(Location var1, SpawnReason var2, Consumer<Entity> var3) {
      Objects.requireNonNull(var1, bgv);
      Objects.requireNonNull(var2, bgw);
      if (this.jw() != null) {
         Messaging.d(bgx, this, bgy + var2);
         return false;
      } else if (var1.getWorld() == null) {
         Messaging.d(bgx, this, bgz + var2);
         return false;
      } else {
         var1 = var1.clone();
         if (var2 == SpawnReason.CHUNK_LOAD || var2 == SpawnReason.COMMAND) {
            var1.getChunk().load();
         }

         this.l(CurrentLocation.class).setLocation(var1);
         this.bgb.create(var1.clone(), this);
         if (this.jw() instanceof hZ && !this.o(SkinLayers.class)) {
            ((hZ)this.jw()).d(EnumSet.allOf(jo.class));
         }

         this.aEy.forEach(var1x -> {
            try {
               var1x.onPreSpawn();
            } catch (Throwable var3x) {
               Messaging.b(bgU, var1x.getName(), this.mY());
               var3x.printStackTrace();
            }
         });
         this.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS, true);
         boolean var4 = Messaging.ow() ? lp.w(var1) : false;
         this.bgb.spawn(var1, var5 -> {
            if (!var5) {
               if (Messaging.ow()) {
                  Messaging.d(bgQ, this, bgR + var2 + bgS, var4, bgT, lp.w(var1));
               }

               this.bgb.remove();
               Bukkit.getPluginManager().callEvent(new gg(this, var1));
               this.mU().c(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS);
            } else {
               lc.setLocationDirectly(this.jw(), var1);
               lc.setHeadAndBodyYaw(this.jw(), var1.getYaw());
               hf var7 = new hf(this, var1, var2, var3);
               if (this.jw() != null && this.jw().isValid()) {
                  var7.accept(() -> {});
               } else {
                  new hg(this, var7).a(this.aEv, this.jw(), null, 0L, 1L);
               }
            }
         });
         return true;
      }
   }

   @Override
   public void a(SpeechContext var1) {
      NPCSpeechEvent var2 = new NPCSpeechEvent(this, var1);
      Bukkit.getPluginManager().callEvent(var2);
      if (!var2.isCancelled()) {
         if (!var1.jv()) {
            String var10 = gw.CHAT_FORMAT.asString().replace(bgA, var1.getMessage());
            a(this, var10, var1);
         } else if (var1.size() <= 1) {
            String var9 = gw.CHAT_FORMAT_TO_TARGET.asString().replace(bgA, var1.getMessage());
            String var11 = "";

            for (Talkable var17 : var1) {
               var17.b(var1, var9);
               var11 = var17.jx();
            }

            if (gw.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
               String var15 = gw.CHAT_FORMAT_TO_BYSTANDERS.asString().replace(bgB, var11).replace(bgA, var1.getMessage());
               a(this, var15, var1);
            }
         } else {
            String var3 = gw.CHAT_FORMAT_TO_TARGET.asString().replace(bgA, var1.getMessage());
            ArrayList var4 = new ArrayList();

            for (Talkable var6 : var1) {
               var6.b(var1, var3);
               var4.add(var6.jx());
            }

            if (gw.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
               String var12 = "";
               int var16 = gw.CHAT_MAX_NUMBER_OF_TARGETS.asInt();
               String[] var7 = gw.CHAT_MULTIPLE_TARGETS_FORMAT.asString().split(bgC);
               if (var7.length != 4) {
                  Messaging.f(bgD);
               }

               if (var16 == 1) {
                  var12 = var7[0].replace(bgB, (CharSequence)var4.get(0)) + var7[3];
               } else if (var16 != 2 && var4.size() != 2) {
                  if (var16 >= 3) {
                     var12 = var7[0].replace(bgB, (CharSequence)var4.get(0));
                     int var8 = 1;

                     for (var8 = 1; var8 < var16 - 1 && var4.size() - 1 != var8; var8++) {
                        var12 = var12 + var7[1].replace(bgE, (CharSequence)var4.get(var8));
                     }

                     if (var4.size() == var16) {
                        var12 = var12 + var7[2].replace(bgE, (CharSequence)var4.get(var8));
                     } else {
                        var12 = var12 + var7[3];
                     }
                  }
               } else if (var4.size() == 2) {
                  var12 = var7[0].replace(bgB, (CharSequence)var4.get(0)) + var7[2].replace(bgB, (CharSequence)var4.get(1));
               } else {
                  var12 = var7[0].replace(bgB, (CharSequence)var4.get(0)) + var7[1].replace(bgB, (CharSequence)var4.get(1)) + var7[3];
               }

               String var19 = gw.CHAT_FORMAT_WITH_TARGETS_TO_BYSTANDERS.asString().replace(bgF, var12).replace(bgA, var1.getMessage());
               a(this, var19, var1);
            }
         }
      }
   }

   @Override
   public void a(Location var1, TeleportCause var2) {
      if (this.nv()) {
         if (this.o(SitTrait.class) && this.l(SitTrait.class).isSitting()) {
            this.l(SitTrait.class).setSitting(var1);
         }

         Location var3 = this.jw().getLocation();
         if (this.nv() && var3.getWorld() == var1.getWorld()) {
            if (var3.distance(var1) < 1.0) {
               lc.setHeadAndBodyYaw(this.jw(), var1.getYaw());
            }

            if (this.jw().getType() == EntityType.PLAYER && !this.jw().isInsideVehicle() && lc.getPassengers(this.jw()).size() == 0) {
               NPCTeleportEvent var4 = new NPCTeleportEvent(this, var1);
               Bukkit.getPluginManager().callEvent(var4);
               if (var4.isCancelled()) {
                  return;
               }

               lc.setLocationDirectly(this.jw(), var1);
               return;
            }
         }

         super.a(var1, var2);
      }
   }

   @Override
   public String toString() {
      EntityType var1 = this.o(MobType.class) ? this.n(MobType.class).getType() : null;
      return this.mY() + bgG + this.nc() + bgH + var1 + bgI;
   }

   @Override
   public void update() {
      try {
         super.update();
         if (!this.nv()) {
            return;
         }

         Location var1 = this.jw().getLocation();
         boolean var8 = this.pB();
         EntityPoseTrait var3 = this.n(EntityPoseTrait.class);
         boolean var4 = var3 != null && var3.isMovementLocked();
         if (var4) {
            this.jw().setVelocity(new Vector());
            lc.setNoGravity(this.jw(), true);
         }

         if (this.mU().b(NPC$Metadata.ACTIVATION_RANGE)) {
            int var5 = this.mU().<Integer>a(NPC$Metadata.ACTIVATION_RANGE);
            if (var5 == -1 || this.aEv.ii().b(var1, var5).iterator().hasNext()) {
               lc.activate(this.jw());
            }
         }

         boolean var9 = !var4
            && this.mU().a(NPC$Metadata.SWIM, !this.ny() && MinecraftBlockExaminer.d(this.jw()))
            && MinecraftBlockExaminer.b(var1.getBlock().getType());
         if (this.bgf.isNavigating()) {
            if (var9) {
               this.jw().setVelocity(this.jw().getVelocity().multiply(this.mU().a(NPC$Metadata.WATER_SPEED_MODIFIER, gw.NPC_WATER_SPEED_MODIFIER.asFloat())));
               Location var10 = this.bgf.iL().getCurrentDestination();
               if (var10 == null || var10.getY() > var1.getY()) {
                  lc.trySwim(this.jw());
               }
            }
         } else if (var9) {
            Gravity var6 = this.n(Gravity.class);
            if (var6 == null || var6.hasGravity()) {
               lc.trySwim(this.jw());
            }
         }

         if (var8 && bgh && this.mU().b(NPC$Metadata.GLOWING)) {
            this.jw().setGlowing(this.mU().a(NPC$Metadata.GLOWING, false));
         }

         if (var8 && bgj && this.mU().b(NPC$Metadata.SILENT)) {
            this.jw().setSilent(this.mU().a(NPC$Metadata.SILENT, false));
         }

         if (var8 && this.mU().b(NPC$Metadata.AGGRESSIVE)) {
            lc.setAggressive(this.jw(), this.mU().a(NPC$Metadata.AGGRESSIVE, false));
         }

         boolean var11 = this.jw() instanceof LivingEntity;
         if (this.a(NPC$NPCUpdate.PACKET)) {
            if (var11) {
               this.pF();
            }

            this.bgg = 0;
         }

         if (var8) {
            this.pD();
         }

         if (var11) {
            if (var8
               && (
                  !SUPPORT_ATTRIBUTES
                     || !this.o(AttributeTrait.class)
                     || !this.n(AttributeTrait.class).hasAttribute(SpigotUtil.a(Registry.ATTRIBUTE, bgJ, bgK))
               )) {
               lc.a((LivingEntity)this.jw(), this.nt() ? 1.0 : 0.0);
            }

            if (var8 && bgi) {
               ((LivingEntity)this.jw()).setCanPickupItems(this.mU().a(NPC$Metadata.PICKUP_ITEMS, false));
            }

            if (this.jw() instanceof Player) {
               this.t((Player)this.jw());
            }
         }

         this.bgf.run();
         this.bgg++;
      } catch (Exception var7) {
         Throwable var2 = Throwables.getRootCause(var7);
         Messaging.a(bgL, this.mY(), var2.getMessage());
         var2.printStackTrace();
      }
   }

   private boolean pB() {
      long var1 = this.mU().hl();
      if (var1 != this.bgd) {
         this.bgd = var1;
         this.bge = 0;
         return true;
      } else if (++this.bge < this.bgc) {
         return false;
      } else {
         this.bge = 0;
         this.bgc = ls.d0(this);
         return true;
      }
   }

   void pC() {
      if (this.jw() != null) {
         if (this.aEp != null) {
            lc.setCustomName(this.jw(), this.aEp, this.aEq);
         } else {
            this.jw().setCustomName(this.mX());
         }
      }
   }

   void pD() {
      if (this.nv()) {
         String var1 = this.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true).toString();
         if (this.ne()) {
            var1 = bgM;
         }

         if (var1.equals(bgN) || var1.equals(bgO)) {
            this.pC();
         }

         this.jw().setCustomNameVisible(Boolean.parseBoolean(var1));
      }
   }

   void pE() {
      EntityType var1 = this.nv() ? this.jw().getType() : this.l(MobType.class).getType();
      if (var1 != null && lp.g(var1)) {
         if (!this.mU().b(NPC$Metadata.FLYABLE)) {
            this.mU().c(NPC$Metadata.FLYABLE, true);
         }

         if (!this.o(Gravity.class)) {
            this.l(Gravity.class).setHasGravity(false);
         }
      }
   }

   void pF() {
      if (this.nv() && this.mU().b(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME)) {
         this.l(ScoreboardTrait.class).update();
      }
   }

   private void t(Player var1) {
      boolean var2 = this.mU().a(NPC$Metadata.USING_HELD_ITEM, false);
      boolean var3 = this.mU().a(NPC$Metadata.USING_OFFHAND_ITEM, false);
      if (bgk) {
         if (!var2 && !var3 && this.mU().has(bgP)) {
            lh.STOP_USE_ITEM.play(var1, 64);
            this.mU().n0(bgP);
         }

         try {
            if (var2) {
               lh.START_USE_MAINHAND_ITEM.play(var1, 64);
               this.mU().a(bgP, true);
            } else if (var3) {
               lh.START_USE_OFFHAND_ITEM.play(var1, 64);
               this.mU().a(bgP, true);
            }
         } catch (UnsupportedOperationException var5) {
            bgk = false;
         }
      }
   }

   private static void a(NPC var0, String var1, SpeechContext var2) {
      for (Entity var5 : var0.jw().getNearbyEntities(gw.CHAT_RANGE.asDouble(), gw.CHAT_RANGE.asDouble(), gw.CHAT_RANGE.asDouble())) {
         boolean var6 = true;
         if (!gw.TALK_CLOSE_TO_NPCS.asBoolean() && NexusCoreAPI.il().f(var5)) {
            var6 = false;
         }

         if (var2.jv()) {
            for (Talkable var8 : var2) {
               if (var8.jw().equals(var5)) {
                  var6 = false;
                  break;
               }
            }
         }

         if (var6) {
            new TalkableEntity(var5).a(var2, var1);
         }
      }
   }

   static {
      try {
         Entity.class.getMethod(bgV, boolean.class);
         bgh = true;
      } catch (SecurityException | NoSuchMethodException var4) {
      }

      try {
         Entity.class.getMethod(bgW, boolean.class);
         bgj = true;
      } catch (SecurityException | NoSuchMethodException var3) {
      }

      try {
         LivingEntity.class.getMethod(bgX, boolean.class);
         bgi = true;
      } catch (SecurityException | NoSuchMethodException var2) {
      }

      try {
         Class.forName(bgY);
         SUPPORT_ATTRIBUTES = true;
      } catch (ClassNotFoundException var1) {
      }
   }
}
