package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCLookCloseChangeTargetEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iV;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.potion.PotionEffectType;

@TraitName("lookclose")
public class LookClose extends Trait {
   @Persist("disablewhilenavigating")
   private boolean disableWhileNavigating = gw.DISABLE_LOOKCLOSE_WHILE_NAVIGATING.asBoolean();
   @Persist("enabled")
   private boolean enabled = gw.DEFAULT_LOOK_CLOSE.asBoolean();
   @Persist
   private boolean enableRandomLook = gw.DEFAULT_RANDOM_LOOK_CLOSE.asBoolean();
   private Predicate<Entity> entityFilter;
   @Persist
   private String filter;
   @Persist("headonly")
   private boolean headOnly;
   @Persist("linkedbody")
   private boolean linkedBody;
   private Player lookingAt;
   @Persist("perplayer")
   private boolean perPlayer;
   @Persist
   private int randomLookDelay = gw.DEFAULT_RANDOM_LOOK_DELAY.asTicks();
   @Persist
   private float[] randomPitchRange = new float[]{0.0F, 0.0F};
   @Persist
   private boolean randomSwitchTargets;
   @Persist
   private float[] randomYawRange = new float[]{0.0F, 360.0F};
   @Persist
   private double range = gw.DEFAULT_LOOK_CLOSE_RANGE.asDouble();
   @Persist("realisticlooking")
   private boolean realisticLooking = gw.DEFAULT_REALISTIC_LOOKING.asBoolean();
   private final Map<UUID, iV> sessions = Maps.newHashMapWithExpectedSize(4);
   private int t;
   @Persist("targetnpcs")
   private boolean targetNPCs;

   public LookClose() {
      super($e$0);
   }

   private boolean canSee(Player var1) {
      if (var1 != null && var1.isValid()) {
         return this.realisticLooking && this.npc.jw() instanceof LivingEntity ? ((LivingEntity)this.npc.jw()).hasLineOfSight(var1) : true;
      } else {
         return false;
      }
   }

   public boolean canSeeTarget() {
      return this.canSee(this.lookingAt);
   }

   public boolean disableWhileNavigating() {
      return this.disableWhileNavigating;
   }

   public void findNewTarget() {
      if (this.perPlayer) {
         this.lookingAt = null;
         RotationTrait var11 = this.npc.l(RotationTrait.class);
         HashSet var15 = Sets.newHashSet();

         for (Player var18 : this.getNearbyPlayers()) {
            iV var20 = this.sessions.get(var18.getUniqueId());
            if (var20 == null) {
               this.sessions
                  .put(
                     var18.getUniqueId(),
                     var20 = var11.createPacketSession(var11.getGlobalParameters().qE().an(this.linkedBody).al(this.headOnly).a(var18.getUniqueId()).ap(true))
                  );
            }

            var20.qB().l(var18);
            var15.add(var18.getUniqueId());
         }

         Iterator var17 = this.sessions.keySet().iterator();

         while (var17.hasNext()) {
            UUID var19 = (UUID)var17.next();
            if (!var15.contains(var19)) {
               var11.resetPlayerToPhysicalSession(var19);
               var17.remove();
            }
         }
      } else {
         if (this.sessions.size() > 0) {
            RotationTrait var1 = this.npc.l(RotationTrait.class);

            for (UUID var3 : this.sessions.keySet()) {
               var1.resetPlayerToPhysicalSession(var3);
            }

            this.sessions.clear();
         }

         if (this.lookingAt != null && !this.isValid(this.lookingAt)) {
            NPCLookCloseChangeTargetEvent var9 = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
            Bukkit.getPluginManager().callEvent(var9);
            if (var9.lr() != null && this.isValid(var9.lr())) {
               this.lookingAt = var9.lr();
            } else {
               this.lookingAt = null;
            }
         }

         Player var10 = this.lookingAt;
         if (this.lookingAt != null) {
            if (this.randomSwitchTargets && this.t <= 0) {
               List var12 = this.getNearbyPlayers();
               if (var12.size() > 0) {
                  this.lookingAt = (Player)var12.get(lp.sW().nextInt(var12.size()));
                  this.t = this.randomLookDelay;
               }
            }
         } else {
            double var13 = Double.MAX_VALUE;
            Location var4 = this.npc.jw().getLocation();

            for (Player var6 : this.getNearbyPlayers()) {
               double var7 = var6.getLocation().distance(var4);
               if (!(var7 > var13)) {
                  var13 = var7;
                  this.lookingAt = var6;
               }
            }
         }

         if (var10 != this.lookingAt) {
            NPCLookCloseChangeTargetEvent var14 = new NPCLookCloseChangeTargetEvent(this.npc, var10, this.lookingAt);
            Bukkit.getPluginManager().callEvent(var14);
            if (this.lookingAt != var14.lr() && var14.lr() != null && !this.isValid(var14.lr())) {
               return;
            }

            this.lookingAt = var14.lr();
         }
      }
   }

   private List<Player> getNearbyPlayers() {
      ArrayList var1 = new ArrayList();
      Location var2 = this.npc.nr();

      for (Player var5 : this.targetNPCs
         ? this.npc
            .jw()
            .getNearbyEntities(this.range, this.range, this.range)
            .stream()
            .filter(var1x -> var1x.getType() == EntityType.PLAYER && var1x.getWorld() == var2.getWorld())
            .map(var0 -> (Player)var0)
            .collect(Collectors.toList())
         : NexusCoreAPI.ii().b(var2, this.range)) {
         if (var5 != this.lookingAt
            && var5.getWorld() == this.npc.jw().getWorld()
            && (this.targetNPCs || NexusCoreAPI.il().e(var5) == null)
            && !this.isInvisible(var5)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public int getRandomLookDelay() {
      return this.randomLookDelay;
   }

   public float[] getRandomLookPitchRange() {
      return this.randomPitchRange;
   }

   public float[] getRandomLookYawRange() {
      return this.randomYawRange;
   }

   public double getRange() {
      return this.range;
   }

   public Player getTarget() {
      return this.lookingAt;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isHeadOnly() {
      return this.headOnly;
   }

   private boolean isInvisible(Player var1) {
      return var1.getGameMode() == GameMode.SPECTATOR
         || var1.hasPotionEffect(PotionEffectType.INVISIBILITY)
         || this.isPluginVanished(var1)
         || !this.canSee(var1);
   }

   private boolean isPluginVanished(Player var1) {
      for (MetadataValue var3 : var1.getMetadata($e$1)) {
         if (var3.asBoolean()) {
            return true;
         }
      }

      return false;
   }

   public boolean isRandomLook() {
      return this.enableRandomLook;
   }

   private boolean isValid(Player var1) {
      return this.entityFilter != null && !this.entityFilter.test(var1)
         ? false
         : var1.isOnline()
            && var1.isValid()
            && var1.getWorld() == this.npc.jw().getWorld()
            && var1.getLocation().distance(this.npc.nr()) <= this.range
            && !this.isInvisible(var1);
   }

   @Override
   public void load(DataKey var1) {
      this.entityFilter = null;
      if (this.filter != null) {
         this.entityFilter = SpigotUtil.W(this.filter);
      }
   }

   public void lookClose(boolean var1) {
      this.enabled = var1;
   }

   @Override
   public void onDespawn() {
      NPCLookCloseChangeTargetEvent var1 = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
      Bukkit.getPluginManager().callEvent(var1);
      if (var1.lr() != null && this.isValid(var1.lr())) {
         this.lookingAt = var1.lr();
      } else {
         this.lookingAt = null;
      }
   }

   private void randomLook() {
      float var1 = isEqual(this.randomPitchRange)
         ? this.randomPitchRange[0]
         : lp.sW().doubles(this.randomPitchRange[0], this.randomPitchRange[1]).iterator().next().floatValue();
      float var2 = isEqual(this.randomYawRange)
         ? this.randomYawRange[0]
         : lp.sW().doubles(this.randomYawRange[0], this.randomYawRange[1]).iterator().next().floatValue();
      this.npc.l(RotationTrait.class).getPhysicalSession().a(var2, var1);
   }

   @Override
   public void run() {
      if (!this.npc.nv()) {
         this.lookingAt = null;
      } else {
         if (this.enableRandomLook && !this.npc.jn().isNavigating() && this.lookingAt == null && this.t <= 0) {
            this.randomLook();
            this.t = this.randomLookDelay;
         }

         this.t--;
         if (this.enabled && (!this.npc.jn().isNavigating() || !this.disableWhileNavigating())) {
            this.findNewTarget();
            if (this.npc.jn().isNavigating() || this.npc.jn().iH()) {
               this.npc.jn().q(this.lookingAt != null);
            }

            if (this.lookingAt != null) {
               RotationTrait var1 = this.npc.l(RotationTrait.class);
               var1.getGlobalParameters().al(this.headOnly);
               var1.getGlobalParameters().an(this.linkedBody);
               var1.getPhysicalSession().l(this.lookingAt);
               if (this.npc.jw().getType().name().equals($e$2)) {
                  boolean var2 = this.npc.jw().isSilent();
                  this.npc.jw().setSilent(true);
                  lc.setPeekShulker(this.npc.jw(), 100 - 4 * (int)Math.floor(this.npc.nr().distanceSquared(this.lookingAt.getLocation())));
                  this.npc.jw().setSilent(var2);
               }
            }
         } else {
            this.lookingAt = null;
         }
      }
   }

   public void setDisableWhileNavigating(boolean var1) {
      this.disableWhileNavigating = var1;
   }

   public void setFilter(String var1) {
      this.filter = var1;
      this.entityFilter = SpigotUtil.W(var1);
   }

   public void setHeadOnly(boolean var1) {
      this.headOnly = var1;
   }

   public void setLinkedBody(boolean var1) {
      this.linkedBody = var1;
   }

   public void setPerPlayer(boolean var1) {
      this.perPlayer = var1;
   }

   public void setRandomLook(boolean var1) {
      this.enableRandomLook = var1;
   }

   public void setRandomLookDelay(int var1) {
      this.randomLookDelay = var1;
   }

   public void setRandomLookPitchRange(float var1, float var2) {
      this.randomPitchRange = new float[]{var1, var2};
   }

   public void setRandomLookYawRange(float var1, float var2) {
      this.randomYawRange = new float[]{var1, var2};
   }

   public void setRandomlySwitchTargets(boolean var1) {
      this.randomSwitchTargets = var1;
   }

   public void setRange(double var1) {
      this.range = var1;
   }

   public void setRealisticLooking(boolean var1) {
      this.realisticLooking = var1;
   }

   public void setTargetNPCs(boolean var1) {
      this.targetNPCs = var1;
   }

   public boolean targetNPCs() {
      return this.targetNPCs;
   }

   public boolean toggle() {
      this.enabled = !this.enabled;
      return this.enabled;
   }

   @Override
   public String toString() {
      return $e$3 + this.enabled + $e$4;
   }

   public boolean useRealisticLooking() {
      return this.realisticLooking;
   }

   private static boolean isEqual(float[] var0) {
      return Math.abs(var0[0] - var0[1]) < 0.001;
   }
}
