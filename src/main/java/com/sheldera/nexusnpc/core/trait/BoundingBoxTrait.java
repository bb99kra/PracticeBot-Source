package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.EntityDim;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.lc;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.Vector;

@TraitName("boundingbox")
public class BoundingBoxTrait extends Trait implements Supplier<BoundingBox> {
   private EntityDim base;
   @Persist
   private volatile boolean enabled = true;
   private Function<EntityDim, BoundingBox> function;
   @Persist
   private float height = -1.0F;
   @Persist
   private Vector offset;
   @Persist
   private float scale;
   @Persist
   private float width;
   private volatile NPC interaction;
   private final AtomicBoolean interactionUpdateQueued;
   private volatile long lifecycleRevision;
   private static final Vector ZERO = new Vector(0, 0, 0);

   public BoundingBoxTrait() {
      super($e$0);
      this.offset = ZERO;
      this.scale = -1.0F;
      this.width = -1.0F;
      this.interactionUpdateQueued = new AtomicBoolean();
   }

   public BoundingBox get() {
      this.ensureBase();
      Location var1 = this.npc.jw().getLocation();
      if (this.function != null) {
         BoundingBox var3 = this.function.apply(this.getAdjustedDimensions());
         return var3.j(var1);
      } else {
         EntityDim var2 = this.getAdjustedDimensions();
         return new BoundingBox(
            var1.getX() - var2.width / 2.0F + this.offset.getX(),
            var1.getY() + this.offset.getY(),
            var1.getZ() - var2.width / 2.0F + this.offset.getZ(),
            var1.getX() + var2.width / 2.0F + this.offset.getX(),
            var1.getY() + var2.height + this.offset.getY(),
            var1.getZ() + var2.width / 2.0F + this.offset.getZ()
         );
      }
   }

   public EntityDim getAdjustedDimensions() {
      this.ensureBase();
      EntityDim var1 = this.base;
      if (this.scale != -1.0F) {
         var1 = var1.j(this.scale);
      }

      return new EntityDim(this.width == -1.0F ? var1.width : this.width, this.height == -1.0F ? var1.height : this.height);
   }

   public float getConfiguredHeight() {
      return this.height;
   }

   public Vector getConfiguredOffset() {
      return this.offset.clone();
   }

   public float getConfiguredScale() {
      return this.scale;
   }

   public float getConfiguredWidth() {
      return this.width;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   @Override
   public void onDespawn() {
      this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
      this.destroyInteraction();
   }

   @Override
   public void onRemove() {
      this.deactivate();
   }

   @Override
   public void onSpawn() {
      this.captureBase();
      this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
      if (this.enabled) {
         this.activate();
      }
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
         if (this.enabled) {
            this.ensureInteraction();
         } else if (this.interaction != null) {
            this.destroyInteraction();
         }
      }
   }

   public void refresh() {
      if (this.npc.nv()) {
         if (!this.enabled) {
            this.deactivate();
         } else {
            this.activate();
         }
      }
   }

   public void reset() {
      this.height = -1.0F;
      this.offset = ZERO;
      this.scale = -1.0F;
      this.width = -1.0F;
   }

   public void setBoundingBoxFunction(Function<EntityDim, BoundingBox> var1) {
      this.function = var1;
   }

   public void setEnabled(boolean var1) {
      if (this.enabled == var1) {
         if (var1) {
            this.refresh();
         }
      } else {
         this.enabled = var1;
         if (this.npc.nv()) {
            if (var1) {
               this.activate();
            } else {
               this.deactivate();
            }
         }
      }
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public void setOffset(Vector var1) {
      this.offset = var1 == null ? ZERO : var1.clone();
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public void setWidth(float var1) {
      this.width = var1;
   }

   private void activate() {
      if (this.npc.nv()) {
         this.ensureBase();
         this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
         this.ensureInteraction();
      }
   }

   private void captureBase() {
      if (this.npc.jw().getType().toString().equals($e$1)) {
         BoundingBox var1 = lc.b(((BlockDisplay)this.npc.jw()).getBlock());
         this.base = EntityDim.a(var1);
      } else if (this.npc.jw().getType() == EntityType.FALLING_BLOCK) {
         BoundingBox var2 = lc.b(((FallingBlock)this.npc.jw()).getBlockData());
         this.base = EntityDim.a(var2);
      } else if (this.npc.jw().getType().toString().equals($e$2)) {
         this.base = EntityDim.a(new BoundingBox(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
      } else {
         this.base = EntityDim.g(this.npc.jw());
      }
   }

   private void deactivate() {
      this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
      this.destroyInteraction();
   }

   private void applyInteraction(Interaction var1, BoundingBox var2) {
      float var3 = (float)Math.max(0.01, var2.aIo - var2.aIr);
      float var4 = (float)Math.max(0.01, var2.aIp - var2.aIs);
      if (Math.abs(var1.getInteractionWidth() - var3) > 1.0E-4F) {
         var1.setInteractionWidth(var3);
      }

      if (Math.abs(var1.getInteractionHeight() - var4) > 1.0E-4F) {
         var1.setInteractionHeight(var4);
      }

      var1.setResponsive(true);
      var1.setGravity(false);
      var1.setInvulnerable(true);
      var1.setPersistent(false);
      var1.setCustomName(null);
      var1.setCustomNameVisible(false);
      var1.addScoreboardTag($e$3);
   }

   private void destroyInteraction() {
      this.lifecycleRevision++;
      this.interactionUpdateQueued.set(false);
      NPC var1 = this.interaction;
      this.interaction = null;
      if (var1 != null) {
         Runnable var2 = var1::mV;
         Entity var3 = var1.jw();
         if (SpigotUtil.oF() && var3 != null && !NexusCoreAPI.in().i(var3)) {
            NexusCoreAPI.in().b(var3, var2);
         } else {
            var2.run();
         }
      }
   }

   private void ensureInteraction() {
      NPC var1 = this.interaction;
      if (var1 != null && var1.nv() && var1.jw() instanceof Interaction && var1.jw().isValid()) {
         this.updateInteraction(var1);
      } else {
         if (var1 != null) {
            this.interaction = null;
            var1.mV();
         }

         long var2 = this.lifecycleRevision;
         BoundingBox var4 = this.get();
         Location var5 = this.interactionLocation(var4);
         Runnable var6 = () -> {
            NPC var5x = null;
            if (this.enabled && this.npc.nv() && this.lifecycleRevision == var2) {
               NPC var6x = this.interaction;
               if (var6x != null && var6x.nv() && var6x.jw() instanceof Interaction && var6x.jw().isValid()) {
                  this.updateInteraction(var6x);
               } else {
                  try {
                     var5x = NexusCoreAPI.ip().a(EntityType.INTERACTION, "");
                     var5x.ac(true);
                     var5x.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, false);
                     var5x.a(new ClickRedirectTrait(this.npc));
                     if (!var5x.i(var5)) {
                        var5x.mV();
                     } else if (this.enabled && this.npc.nv() && this.lifecycleRevision == var2) {
                        Interaction var7x = (Interaction)var5x.jw();
                        this.applyInteraction(var7x, var4);
                        this.interaction = var5x;
                     } else {
                        var5x.mV();
                     }
                  } catch (RuntimeException var8) {
                     if (var5x != null) {
                        var5x.mV();
                     }

                     throw var8;
                  }
               }
            }
         };
         Entity var7 = this.npc.jw();
         if (NexusCoreAPI.in().i(var7)) {
            var6.run();
         } else {
            NexusCoreAPI.in().b(var7, var6);
         }
      }
   }

   private Location interactionLocation(BoundingBox var1) {
      Location var2 = this.npc.jw().getLocation();
      return new Location(var2.getWorld(), (var1.aIr + var1.aIo) * 0.5, var1.aIs, (var1.aIt + var1.aIq) * 0.5, var2.getYaw(), var2.getPitch());
   }

   private void updateInteraction(NPC var1) {
      if (this.interactionUpdateQueued.compareAndSet(false, true)) {
         BoundingBox var2 = this.get();
         Location var3 = this.interactionLocation(var2);
         Entity var4 = var1.jw();
         if (!(var4 instanceof Interaction)) {
            this.interactionUpdateQueued.set(false);
            this.destroyInteraction();
         } else {
            Runnable var5 = () -> {
               try {
                  if (this.enabled && this.interaction == var1 && var4.isValid()) {
                     this.applyInteraction((Interaction)var4, var2);
                     Location var5x = var4.getLocation();
                     if (var5x.getWorld() != var3.getWorld() || var5x.distanceSquared(var3) > 1.0E-8) {
                        SpigotUtil.b(var4, var3, TeleportCause.PLUGIN);
                     }

                     return;
                  }
               } finally {
                  this.interactionUpdateQueued.set(false);
               }
            };
            if (NexusCoreAPI.in().i(var4)) {
               var5.run();
            } else if (NexusCoreAPI.in().b(var4, var5) == null) {
               this.interactionUpdateQueued.set(false);
               this.destroyInteraction();
            }
         }
      }
   }

   private void ensureBase() {
      if (this.base == null) {
         Entity var1 = this.npc == null ? null : this.npc.jw();
         if (var1 == null) {
            this.base = new EntityDim(0.6F, 1.8F);
         } else {
            this.captureBase();
         }
      }
   }
}
