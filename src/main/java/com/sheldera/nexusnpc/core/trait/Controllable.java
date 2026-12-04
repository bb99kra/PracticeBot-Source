/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EnderDragon
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Vehicle
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iA;
import com.sheldera.practicebot.x.iu;
import com.sheldera.practicebot.x.iv;
import com.sheldera.practicebot.x.iw;
import com.sheldera.practicebot.x.iy;
import com.sheldera.practicebot.x.iz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import java.util.Locale;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Vehicle;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

@TraitName(value="controllable")
public class Controllable
extends Trait {
    private iz controller;
    @Persist
    private iu controls;
    @Persist
    private boolean enabled = true;
    @Persist(value="owner_required")
    private boolean ownerRequired;
    private static boolean SUPPORTS_PLAYER_INPUT_EVENT;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public Controllable() {
        super($e$0);
    }

    private Player getFirstPlayer() {
        return lc.getPassengers(this.npc.jw()).stream().filter(entity -> entity instanceof Player).findFirst().orElse(null);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean mount(Player player) {
        List<Entity> list = lc.getPassengers(this.npc.jw());
        boolean bl2 = false;
        for (Entity entity : list) {
            if (entity == null || entity != player) continue;
            bl2 = true;
            break;
        }
        if (bl2) {
            return false;
        }
        lc.mount(this.npc.jw(), (Entity)player);
        return true;
    }

    @EventHandler(priority=EventPriority.MONITOR)
    private void onPlayerInteract(PlayerInteractEvent playerInteractEvent) {
        if (!this.npc.nv() || !this.enabled) {
            return;
        }
        Action action = playerInteractEvent.getAction();
        if (!lc.getPassengers(this.npc.jw()).contains(playerInteractEvent.getPlayer())) {
            return;
        }
        switch (action) {
            case RIGHT_CLICK_BLOCK: {
                if (playerInteractEvent.isCancelled()) {
                    return;
                }
            }
            case RIGHT_CLICK_AIR: {
                this.controller.b(playerInteractEvent);
                break;
            }
            case LEFT_CLICK_BLOCK: {
                if (playerInteractEvent.isCancelled()) {
                    return;
                }
            }
            case LEFT_CLICK_AIR: {
                this.controller.a(playerInteractEvent);
                break;
            }
        }
    }

    @TraitEventHandler
    private void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        if (!this.enabled || !this.npc.nv()) {
            return;
        }
        if (!nPCRightClickEvent.kY().hasPermission($e$1) || !nPCRightClickEvent.kY().hasPermission($e$2 + this.npc.jw().getType().name().toLowerCase(Locale.ROOT)) || this.ownerRequired && !this.npc.l(Owner.class).isOwnedBy((CommandSender)nPCRightClickEvent.kY())) {
            return;
        }
        this.mount(nPCRightClickEvent.kY());
        this.controller.a(nPCRightClickEvent);
        nPCRightClickEvent.y(true);
    }

    @Override
    public void onSpawn() {
        if (this.controls != null) {
            this.controller = this.controls.factory.apply(this.npc);
            return;
        }
        if (!(this.npc.jw() instanceof LivingEntity) && !(this.npc.jw() instanceof Vehicle)) {
            this.controller = new iy(this.npc);
            return;
        }
        this.controller = lp.g(this.npc.jw().getType()) ? new iA(this.npc) : new iw(this.npc);
    }

    @Override
    public void run() {
        if (!this.enabled || !this.npc.nv()) {
            return;
        }
        if (this.npc.jn().isNavigating()) {
            return;
        }
        Player player = this.getFirstPlayer();
        if (player == null) {
            return;
        }
        iv iv2 = new iv();
        if (SUPPORTS_PLAYER_INPUT_EVENT) {
            double d2 = player.getCurrentInput().isForward() ? 1.0 : (iv2.boe = player.getCurrentInput().isBackward() ? -1.0 : 0.0);
            iv2.bof = player.getCurrentInput().isLeft() ? 1.0 : (player.getCurrentInput().isRight() ? -1.0 : 0.0);
            iv2.bog = player.getCurrentInput().isJump();
            iv2.boh = player.getCurrentInput().isSneak();
            iv2.boi = player.getCurrentInput().isSprint();
        } else {
            iv2.boe = lc.getForwardBackwardMovement((Entity)player);
            iv2.bof = lc.getXZMovement((Entity)player);
            iv2.bog = lc.shouldJump((Entity)player);
            iv2.boh = lc.isSneaking((Entity)player);
            iv2.boi = player.isSprinting();
        }
        this.controller.a(player, iv2);
    }

    public void setControls(iu iu2) {
        this.controls = iu2;
    }

    public boolean setEnabled(boolean bl2) {
        this.enabled = bl2;
        return bl2;
    }

    public void setOwnerRequired(boolean bl2) {
        this.ownerRequired = bl2;
    }

    public boolean toggle() {
        Player player;
        boolean bl2 = this.enabled = !this.enabled;
        if (!this.enabled && (player = this.getFirstPlayer()) != null) {
            player.leaveVehicle();
        }
        return this.enabled;
    }

    public static void setMountedYaw(Entity entity) {
        if (entity instanceof EnderDragon || !gw.USE_BOAT_CONTROLS.asBoolean()) {
            return;
        }
        Location location = entity.getLocation();
        Vector vector = entity.getVelocity();
        if (vector.lengthSquared() == 0.0) {
            return;
        }
        double d2 = location.getX() + vector.getX();
        double d3 = location.getZ() + vector.getZ();
        if (location.getZ() > d3) {
            location.setYaw((float)(-Math.toDegrees(Math.atan((location.getX() - d2) / (location.getZ() - d3)))) + 180.0f);
        } else if (location.getZ() < d3) {
            location.setYaw((float)(-Math.toDegrees(Math.atan((location.getX() - d2) / (location.getZ() - d3)))));
        }
        lc.look(entity, location.getYaw(), location.getPitch());
    }

    public static double updateSpeed(Entity entity, double d2, iv iv2, double d3, float f2, double d4) {
        d2 = Math.toRadians(d2);
        Vector vector = entity.getVelocity();
        double d5 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (iv2.boe > 0.0) {
            vector = vector.setX(-Math.sin(d2) * d3 * (double)f2).setZ(Math.cos(d2) * d3 * (double)f2);
        }
        vector.add(new Vector(Math.sin(d2 + 1.5707963267948966), 0.0, -Math.cos(d2 + 1.5707963267948966)).multiply((double)f2 * gw.CONTROLLABLE_GROUND_DIRECTION_MODIFIER.asDouble() * iv2.bof));
        vector.multiply(0.98);
        double d6 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d6 > d4) {
            vector = vector.multiply(new Vector(d4 / d6, 1.0, d4 / d6));
            d6 = d4;
        }
        entity.setVelocity(vector);
        if (d6 > d5 && d3 < d4) {
            return (float)Math.min(d4, d3 + (d4 - d3) / 50.0);
        }
        return (float)Math.max(0.0, d3 - d3 / 50.0);
    }

    static {
        $e$0 = nL.h("Sezw8WIeewVpzLx3", 1144585740);
        $e$1 = nL.h("lQysodXboR2K2YxgX0ted2tpdYMh7fW/nA==", -211445894);
        $e$2 = nL.h("GqN2TU++/ROr5GltoKmKSefh4x0T6lZGv6w=", -979881023);
        $e$3 = nL.h("mmiBoDPUmKgsxB/lvZ4cz4BnP37BlHuTa2cr/JPkkkodhAwy1F/mEw==", 408478880);
        SUPPORTS_PLAYER_INPUT_EVENT = true;
        try {
            Class.forName($e$3);
        }
        catch (ClassNotFoundException classNotFoundException) {
            SUPPORTS_PLAYER_INPUT_EVENT = false;
        }
    }
}

