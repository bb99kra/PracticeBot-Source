/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.BlockDisplay
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.FallingBlock
 *  org.bukkit.entity.Interaction
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.util.Vector
 */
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
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;

@TraitName(value="boundingbox")
public class BoundingBoxTrait
extends Trait
implements Supplier<BoundingBox> {
    private EntityDim base;
    @Persist
    private volatile boolean enabled = true;
    private Function<EntityDim, BoundingBox> function;
    @Persist
    private float height = -1.0f;
    @Persist
    private Vector offset = ZERO;
    @Persist
    private float scale = -1.0f;
    @Persist
    private float width = -1.0f;
    private volatile NPC interaction;
    private final AtomicBoolean interactionUpdateQueued = new AtomicBoolean();
    private volatile long lifecycleRevision;
    private static final Vector ZERO;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public BoundingBoxTrait() {
        super($e$0);
    }

    @Override
    public BoundingBox get() {
        this.ensureBase();
        Location location = this.npc.jw().getLocation();
        if (this.function != null) {
            BoundingBox boundingBox = this.function.apply(this.getAdjustedDimensions());
            return boundingBox.j(location);
        }
        EntityDim entityDim = this.getAdjustedDimensions();
        return new BoundingBox(location.getX() - (double)(entityDim.width / 2.0f) + this.offset.getX(), location.getY() + this.offset.getY(), location.getZ() - (double)(entityDim.width / 2.0f) + this.offset.getZ(), location.getX() + (double)(entityDim.width / 2.0f) + this.offset.getX(), location.getY() + (double)entityDim.height + this.offset.getY(), location.getZ() + (double)(entityDim.width / 2.0f) + this.offset.getZ());
    }

    public EntityDim getAdjustedDimensions() {
        this.ensureBase();
        EntityDim entityDim = this.base;
        if (this.scale != -1.0f) {
            entityDim = entityDim.j(this.scale);
        }
        return new EntityDim(this.width == -1.0f ? entityDim.width : this.width, this.height == -1.0f ? entityDim.height : this.height);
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
        if (!this.npc.nv()) {
            return;
        }
        this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
        if (this.enabled) {
            this.ensureInteraction();
        } else if (this.interaction != null) {
            this.destroyInteraction();
        }
    }

    public void refresh() {
        if (!this.npc.nv()) {
            return;
        }
        if (!this.enabled) {
            this.deactivate();
            return;
        }
        this.activate();
    }

    public void reset() {
        this.height = -1.0f;
        this.offset = ZERO;
        this.scale = -1.0f;
        this.width = -1.0f;
    }

    public void setBoundingBoxFunction(Function<EntityDim, BoundingBox> function) {
        this.function = function;
    }

    public void setEnabled(boolean bl2) {
        if (this.enabled == bl2) {
            if (bl2) {
                this.refresh();
            }
            return;
        }
        this.enabled = bl2;
        if (!this.npc.nv()) {
            return;
        }
        if (bl2) {
            this.activate();
        } else {
            this.deactivate();
        }
    }

    public void setHeight(float f2) {
        this.height = f2;
    }

    public void setOffset(Vector vector) {
        this.offset = vector == null ? ZERO : vector.clone();
    }

    public void setScale(float f2) {
        this.scale = f2;
    }

    public void setWidth(float f2) {
        this.width = f2;
    }

    private void activate() {
        if (!this.npc.nv()) {
            return;
        }
        this.ensureBase();
        this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
        this.ensureInteraction();
    }

    private void captureBase() {
        if (this.npc.jw().getType().toString().equals($e$1)) {
            BoundingBox boundingBox = lc.b(((BlockDisplay)this.npc.jw()).getBlock());
            this.base = EntityDim.a(boundingBox);
        } else if (this.npc.jw().getType() == EntityType.FALLING_BLOCK) {
            BoundingBox boundingBox = lc.b(((FallingBlock)this.npc.jw()).getBlockData());
            this.base = EntityDim.a(boundingBox);
        } else {
            this.base = this.npc.jw().getType().toString().equals($e$2) ? EntityDim.a(new BoundingBox(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)) : EntityDim.g(this.npc.jw());
        }
    }

    private void deactivate() {
        this.npc.mU().c(NPC$Metadata.BOUNDING_BOX_FUNCTION);
        this.destroyInteraction();
    }

    private void applyInteraction(Interaction interaction, BoundingBox boundingBox) {
        float f2 = (float)Math.max(0.01, boundingBox.aIo - boundingBox.aIr);
        float f3 = (float)Math.max(0.01, boundingBox.aIp - boundingBox.aIs);
        if (Math.abs(interaction.getInteractionWidth() - f2) > 1.0E-4f) {
            interaction.setInteractionWidth(f2);
        }
        if (Math.abs(interaction.getInteractionHeight() - f3) > 1.0E-4f) {
            interaction.setInteractionHeight(f3);
        }
        interaction.setResponsive(true);
        interaction.setGravity(false);
        interaction.setInvulnerable(true);
        interaction.setPersistent(false);
        interaction.setCustomName(null);
        interaction.setCustomNameVisible(false);
        interaction.addScoreboardTag($e$3);
    }

    private void destroyInteraction() {
        ++this.lifecycleRevision;
        this.interactionUpdateQueued.set(false);
        NPC nPC = this.interaction;
        this.interaction = null;
        if (nPC == null) {
            return;
        }
        Runnable runnable = nPC::mV;
        Entity entity = nPC.jw();
        if (SpigotUtil.oF() && entity != null && !NexusCoreAPI.in().i(entity)) {
            NexusCoreAPI.in().b(entity, runnable);
        } else {
            runnable.run();
        }
    }

    private void ensureInteraction() {
        NPC nPC = this.interaction;
        if (nPC != null && nPC.nv() && nPC.jw() instanceof Interaction && nPC.jw().isValid()) {
            this.updateInteraction(nPC);
            return;
        }
        if (nPC != null) {
            this.interaction = null;
            nPC.mV();
        }
        long l2 = this.lifecycleRevision;
        BoundingBox boundingBox = this.get();
        Location location = this.interactionLocation(boundingBox);
        Runnable runnable = () -> {
            NPC nPC = null;
            if (!this.enabled || !this.npc.nv() || this.lifecycleRevision != l2) {
                return;
            }
            NPC nPC2 = this.interaction;
            if (nPC2 != null && nPC2.nv() && nPC2.jw() instanceof Interaction && nPC2.jw().isValid()) {
                this.updateInteraction(nPC2);
                return;
            }
            try {
                nPC = NexusCoreAPI.ip().a(EntityType.INTERACTION, "");
                nPC.ac(true);
                nPC.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)false);
                nPC.a(new ClickRedirectTrait(this.npc));
                if (!nPC.i(location)) {
                    nPC.mV();
                    return;
                }
                if (!this.enabled || !this.npc.nv() || this.lifecycleRevision != l2) {
                    nPC.mV();
                    return;
                }
                Interaction interaction = (Interaction)nPC.jw();
                this.applyInteraction(interaction, boundingBox);
                this.interaction = nPC;
            }
            catch (RuntimeException runtimeException) {
                if (nPC != null) {
                    nPC.mV();
                }
                throw runtimeException;
            }
        };
        Entity entity = this.npc.jw();
        if (NexusCoreAPI.in().i(entity)) {
            runnable.run();
        } else {
            NexusCoreAPI.in().b(entity, runnable);
        }
    }

    private Location interactionLocation(BoundingBox boundingBox) {
        Location location = this.npc.jw().getLocation();
        return new Location(location.getWorld(), (boundingBox.aIr + boundingBox.aIo) * 0.5, boundingBox.aIs, (boundingBox.aIt + boundingBox.aIq) * 0.5, location.getYaw(), location.getPitch());
    }

    private void updateInteraction(NPC nPC) {
        if (!this.interactionUpdateQueued.compareAndSet(false, true)) {
            return;
        }
        BoundingBox boundingBox = this.get();
        Location location = this.interactionLocation(boundingBox);
        Entity entity = nPC.jw();
        if (!(entity instanceof Interaction)) {
            this.interactionUpdateQueued.set(false);
            this.destroyInteraction();
            return;
        }
        Runnable runnable = () -> {
            try {
                if (!this.enabled || this.interaction != nPC || !entity.isValid()) {
                    return;
                }
                this.applyInteraction((Interaction)entity, boundingBox);
                Location location2 = entity.getLocation();
                if (location2.getWorld() != location.getWorld() || location2.distanceSquared(location) > 1.0E-8) {
                    SpigotUtil.b(entity, location, PlayerTeleportEvent.TeleportCause.PLUGIN);
                }
            }
            finally {
                this.interactionUpdateQueued.set(false);
            }
        };
        if (NexusCoreAPI.in().i(entity)) {
            runnable.run();
        } else if (NexusCoreAPI.in().b(entity, runnable) == null) {
            this.interactionUpdateQueued.set(false);
            this.destroyInteraction();
        }
    }

    private void ensureBase() {
        Entity entity;
        if (this.base != null) {
            return;
        }
        Entity entity2 = entity = this.npc == null ? null : this.npc.jw();
        if (entity == null) {
            this.base = new EntityDim(0.6f, 1.8f);
        } else {
            this.captureBase();
        }
    }

    static {
        $e$0 = nL.h("xEs4EQe2XWjNWkU=", -1998207839);
        $e$1 = nL.h("CE/Tpa6w05VRtPGjhQ==", -1453512925);
        $e$2 = nL.h("iLgj1aNe7/keM4yV", -1616092028);
        $e$3 = nL.h("VEVA2MgM5pxHnPcCVT0Cn6jrwQsuhA==", 2112915638);
        ZERO = new Vector(0, 0, 0);
    }
}

