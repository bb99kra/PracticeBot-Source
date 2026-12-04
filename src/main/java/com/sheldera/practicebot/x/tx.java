/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.event.player.PlayerShieldDisableEvent
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.AbstractArrow
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Projectile
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 *  org.bukkit.event.player.PlayerItemBreakEvent
 *  org.bukkit.event.player.PlayerItemDamageEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.Damageable
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.tz;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import io.papermc.paper.event.player.PlayerShieldDisableEvent;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerItemBreakEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.Vector;

public class tx
implements Listener {
    private static final int dkL = 336;
    private static final long dkM = 350L;
    private final PracticeBotPlugin dkN;
    private final Map<UUID, Long> dkO = new ConcurrentHashMap<UUID, Long>();

    public tx(PracticeBotPlugin practiceBotPlugin) {
        this.dkN = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onBotItemDamage(PlayerItemDamageEvent playerItemDamageEvent) {
        if (!this.isReady()) {
            return;
        }
        Player player = playerItemDamageEvent.getPlayer();
        tz tz2 = this.ap((Entity)player);
        if (tz2 == null) {
            return;
        }
        nM nM2 = tz2.Nn();
        this.dkN.BE().Cn().at(player);
        if (nM2.tU()) {
            return;
        }
        if (nM2.uj() && playerItemDamageEvent.getItem().getType() == Material.SHIELD) {
            playerItemDamageEvent.setCancelled(true);
            return;
        }
        if (nM2.vy() && nM2.vS() && !tx.af(playerItemDamageEvent.getItem().getType())) {
            playerItemDamageEvent.setCancelled(true);
            return;
        }
        if (!nM2.us()) {
            return;
        }
        Material material = playerItemDamageEvent.getItem().getType();
        if (material == Material.MACE || material.name().endsWith("_AXE")) {
            playerItemDamageEvent.setCancelled(true);
        }
    }

    private static boolean af(Material material) {
        if (material == null) {
            return false;
        }
        String string = material.name();
        return string.endsWith("_HELMET") || string.endsWith("_CHESTPLATE") || string.endsWith("_LEGGINGS") || string.endsWith("_BOOTS");
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onBotItemBreak(PlayerItemBreakEvent playerItemBreakEvent) {
        Material material = playerItemBreakEvent.getBrokenItem().getType();
        if (!tx.af(material) && material != Material.SHIELD || !this.isReady()) {
            return;
        }
        tz tz2 = this.ap((Entity)playerItemBreakEvent.getPlayer());
        if (tz2 == null) {
            return;
        }
        nM nM2 = tz2.Nn();
        if (tx.af(material) && !nM2.tU()) {
            nM2.j(playerItemBreakEvent.getBrokenItem().getType());
            Player player = playerItemBreakEvent.getPlayer();
            this.dkN.BD().b((Entity)player, () -> this.dkN.BE().Cn().at(player), 1L);
        }
        if (material != Material.SHIELD || !this.ac(nM2)) {
            return;
        }
        nM2.a(System.currentTimeMillis(), nM2.ue());
        nM2.bf(false);
        nM2.bg(false);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void onPlayerBotExplosionDamage(EntityDamageEvent entityDamageEvent) {
        UUID uUID;
        EnderCrystal enderCrystal;
        EntityDamageByEntityEvent entityDamageByEntityEvent;
        Entity entity;
        Entity entity2 = entityDamageEvent.getEntity();
        if (!(entity2 instanceof Player)) {
            return;
        }
        Player player = (Player)entity2;
        if (entityDamageEvent.getCause() != EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && entityDamageEvent.getCause() != EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) {
            return;
        }
        if (!this.isReady() || uk.Oa().at((Entity)player) != null) {
            return;
        }
        if (entityDamageEvent instanceof EntityDamageByEntityEvent && (entity = (entityDamageByEntityEvent = (EntityDamageByEntityEvent)entityDamageEvent).getDamager()) instanceof EnderCrystal) {
            enderCrystal = (EnderCrystal)entity;
            uUID = enderCrystal.getUniqueId();
        } else {
            uUID = null;
        }
        entity2 = uUID;
        Location location = enderCrystal = entityDamageEvent.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION ? this.dkN.Bv().c(player, (UUID)entity2) : this.dkN.Bv().p0(player);
        if (enderCrystal == null) {
            Location location2 = enderCrystal = entityDamageEvent.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION ? this.dkN.Bv().p0(player) : this.dkN.Bv().c(player, (UUID)entity2);
        }
        if (enderCrystal == null || !this.aO(player) || !this.m(player, (Location)enderCrystal)) {
            return;
        }
        boolean bl2 = this.c(player, entityDamageEvent.getDamage());
        entityDamageEvent.setCancelled(true);
        entityDamageEvent.setDamage(0.0);
        if (!bl2) {
            player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
    }

    @EventHandler(priority=EventPriority.HIGH)
    public void onBotAnyDamage(EntityDamageEvent entityDamageEvent) {
        double d2;
        double d3;
        Object object;
        Object object2;
        if (!this.isReady()) {
            return;
        }
        if (entityDamageEvent instanceof EntityDamageByEntityEvent && (object2 = this.ap((object = (EntityDamageByEntityEvent)entityDamageEvent).getDamager())) != null && ((tz)object2).Nn().tL()) {
            entityDamageEvent.setCancelled(true);
            return;
        }
        object = this.ap(entityDamageEvent.getEntity());
        if (object == null) {
            return;
        }
        object2 = ((tz)object).Hn();
        nM nM2 = ((tz)object).Nn();
        Player player = ((tz)object).player();
        if (nM2.tL()) {
            entityDamageEvent.setCancelled(true);
            return;
        }
        long l2 = System.currentTimeMillis();
        EntityDamageEvent.DamageCause damageCause = entityDamageEvent.getCause();
        if (damageCause == EntityDamageEvent.DamageCause.FALL && qi.g1(player)) {
            entityDamageEvent.setCancelled(true);
            entityDamageEvent.setDamage(0.0);
            player.setFallDistance(0.0f);
            return;
        }
        if (damageCause == EntityDamageEvent.DamageCause.FALL && this.m(player, nM2, l2)) {
            entityDamageEvent.setCancelled(true);
            entityDamageEvent.setDamage(0.0);
            player.setFallDistance(0.0f);
            return;
        }
        if (this.a(entityDamageEvent, player, nM2, l2)) {
            return;
        }
        if (!(nM2.uc() || damageCause != EntityDamageEvent.DamageCause.ENTITY_EXPLOSION && damageCause != EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && damageCause != EntityDamageEvent.DamageCause.SONIC_BOOM)) {
            nM2.ap(l2);
            ((ud)object2).NX().cancelNavigation();
            this.a((ud)object2, player, nM2, null);
        }
        if (nM2.ub() && (d3 = player.getHealth()) - (d2 = entityDamageEvent.getFinalDamage()) <= 0.0) {
            double d4 = d3 - 1.0;
            if (d4 < 0.0) {
                d4 = 0.0;
            }
            entityDamageEvent.setDamage(d4);
        }
        if (entityDamageEvent instanceof EntityDamageByEntityEvent) {
            EntityDamageByEntityEvent entityDamageByEntityEvent = (EntityDamageByEntityEvent)entityDamageEvent;
            if (!entityDamageEvent.isCancelled()) {
                this.a(entityDamageByEntityEvent, (tz)object);
            }
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onTemplateBotDamagedByPlayer(EntityDamageEvent entityDamageEvent) {
        EntityDamageByEntityEvent entityDamageByEntityEvent;
        Entity entity;
        if (entityDamageEvent.getFinalDamage() <= 0.0 || !this.isReady()) {
            return;
        }
        tz tz2 = this.ap(entityDamageEvent.getEntity());
        if (tz2 == null || !this.dkN.BE().l(tz2.Hn())) {
            return;
        }
        ud ud2 = tz2.Hn();
        try {
            entity = entityDamageEvent.getDamageSource().getCausingEntity();
        }
        catch (RuntimeException runtimeException) {
            entity = null;
        }
        if (entity == null && entityDamageEvent instanceof EntityDamageByEntityEvent) {
            Projectile projectile;
            entityDamageByEntityEvent = (EntityDamageByEntityEvent)entityDamageEvent;
            Entity entity2 = entityDamageByEntityEvent.getDamager();
            if (entity2 instanceof Projectile && (entity2 = (projectile = (Projectile)entity2).getShooter()) instanceof Player) {
                Player player = (Player)entity2;
                entity = player;
            } else {
                entity = entityDamageByEntityEvent.getDamager();
            }
        }
        if (entity instanceof Player) {
            entityDamageByEntityEvent = (Player)entity;
            this.dkN.BE().a(ud2, (Player)entityDamageByEntityEvent);
        }
    }

    private boolean m(Player player, nM nM2, long l2) {
        boolean bl2;
        if (nM2 == null || !nM2.us()) {
            return false;
        }
        boolean bl3 = l2 - nM2.cgn <= 3000L;
        boolean bl4 = bl2 = l2 - nM2.cfC <= 3000L;
        if (!bl3 && !bl2) {
            return false;
        }
        double d2 = nM2.cgo;
        if (d2 < 0.025) {
            return false;
        }
        boolean bl5 = nM2.cgp > -2.35 || d2 > 0.14;
        return bl5 && (player.isGliding() || nM2.cfH || bl3);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onUhcBotConfirmedHit(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        boolean bl2;
        Object object;
        Object object2;
        Entity entity;
        if (entityDamageByEntityEvent.getFinalDamage() <= 0.0 || !this.isReady() || !((entity = entityDamageByEntityEvent.getEntity()) instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        if (this.b(entityDamageByEntityEvent) && (object2 = entityDamageByEntityEvent.getDamager()) instanceof Player) {
            object = (Player)object2;
            entity = object;
            bl2 = false;
        } else {
            AbstractArrow abstractArrow;
            object2 = entityDamageByEntityEvent.getDamager();
            if (object2 instanceof AbstractArrow && (abstractArrow = (AbstractArrow)object2).getWeapon() != null && abstractArrow.getWeapon().getType() == Material.CROSSBOW && (object2 = abstractArrow.getShooter()) instanceof Player) {
                Player player2 = (Player)object2;
                entity = player2;
                bl2 = true;
            } else {
                return;
            }
        }
        object = this.ap(entity);
        if (object == null) {
            return;
        }
        object2 = ((tz)object).Hn();
        nM nM2 = ((tz)object).Nn();
        if (nM2 == null || !nM2.uu() || !nM2.vy() || this.dkN.BB() == null) {
            return;
        }
        if (bl2) {
            this.dkN.BB().c((ud)object2, (Player)entity, player, System.currentTimeMillis());
        } else {
            this.dkN.BB().a((ud)object2, (Player)entity, player, System.currentTimeMillis());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onUhcBotShieldDisable(PlayerShieldDisableEvent playerShieldDisableEvent) {
        Player player;
        Object object;
        block6: {
            block5: {
                object = playerShieldDisableEvent.getDamager();
                if (!(object instanceof Player)) break block5;
                player = (Player)object;
                if (this.isReady()) break block6;
            }
            return;
        }
        object = this.ap((Entity)player);
        if (object == null) {
            return;
        }
        ud ud2 = ((tz)object).Hn();
        nM nM2 = ((tz)object).Nn();
        if (nM2 == null || !nM2.uu() || !nM2.vy() || this.dkN.BB() == null) {
            return;
        }
        this.dkN.BB().a(ud2, player, playerShieldDisableEvent.getPlayer(), System.currentTimeMillis(), playerShieldDisableEvent.getCooldown());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onUhcArrowShieldImpact(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        long l2;
        Player player;
        Player player2;
        Object object;
        block8: {
            block7: {
                AbstractArrow abstractArrow;
                object = entityDamageByEntityEvent.getDamager();
                if (!(object instanceof AbstractArrow) || (abstractArrow = (AbstractArrow)object).getPierceLevel() > 0 || !((object = abstractArrow.getShooter()) instanceof Player)) break block7;
                player2 = (Player)object;
                object = entityDamageByEntityEvent.getEntity();
                if (!(object instanceof Player)) break block7;
                player = (Player)object;
                if (this.isReady() && uk.Oa().at((Entity)player) == null) break block8;
            }
            return;
        }
        object = this.ap((Entity)player2);
        if (object == null) {
            return;
        }
        ud ud2 = ((tz)object).Hn();
        nM nM2 = ((tz)object).Nn();
        if (!(nM2 != null && nM2.uu() && nM2.vy() && this.dkN.BF().Dc().j0(player))) {
            return;
        }
        Location location = this.a(entityDamageByEntityEvent, player);
        if (location == null || !this.dkN.BF().Dc().b(player, location)) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (l3 - (l2 = this.dkO.getOrDefault(player.getUniqueId(), 0L).longValue()) < 45L) {
            return;
        }
        this.dkO.put(player.getUniqueId(), l3);
        float f2 = 0.88f + ThreadLocalRandom.current().nextFloat() * 0.24f;
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0f, f2);
    }

    private void a(EntityDamageByEntityEvent entityDamageByEntityEvent, tz tz2) {
        Player player;
        Player player2;
        Object object;
        boolean bl2;
        ud ud2 = tz2.Hn();
        nM nM2 = tz2.Nn();
        Player player3 = tz2.player();
        long l2 = System.currentTimeMillis();
        Location location = this.a(entityDamageByEntityEvent, player3);
        boolean bl3 = location != null && this.dkN.BF().Dc().b(player3, location);
        ItemStack itemStack = player3.getInventory().getItemInOffHand();
        ItemStack itemStack2 = player3.getInventory().getItemInMainHand();
        boolean bl4 = itemStack != null && itemStack.getType() == Material.SHIELD || itemStack2 != null && itemStack2.getType() == Material.SHIELD;
        boolean bl5 = this.R(player3);
        boolean bl6 = bl5 && this.n(player3, nM2, l2);
        boolean bl7 = bl2 = nM2.ua() && bl4 && !nM2.am(l2) && nM2.cdG && bl6;
        if (!bl2 && !bl5) {
            nM2.cdG = false;
            nM2.cdH = false;
        }
        boolean bl8 = switch (entityDamageByEntityEvent.getCause()) {
            case EntityDamageEvent.DamageCause.ENTITY_ATTACK, EntityDamageEvent.DamageCause.ENTITY_SWEEP_ATTACK -> true;
            case EntityDamageEvent.DamageCause.PROJECTILE -> {
                AbstractArrow var17_16;
                object = entityDamageByEntityEvent.getDamager();
                if (!(object instanceof AbstractArrow) || (var17_16 = (AbstractArrow)object).getPierceLevel() <= 0) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
        boolean bl9 = bl2 && bl8 && bl3;
        object = entityDamageByEntityEvent.getDamager().getType().name().toLowerCase();
        boolean bl10 = ((String)object).contains("wind") || ((String)object).contains("breeze") || entityDamageByEntityEvent.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION || entityDamageByEntityEvent.getCause() == EntityDamageEvent.DamageCause.PROJECTILE;
        Entity entity = entityDamageByEntityEvent.getDamager();
        Player player4 = player2 = entity instanceof Player ? (player = (Player)entity) : null;
        if (player2 != null) {
            boolean bl11;
            nM2.cdE = l2;
            if (!bl9) {
                nM2.aw(l2);
            }
            if (!bl9 && this.b(entityDamageByEntityEvent) && nM2.uu() && nM2.vy() && this.dkN.BB() != null) {
                this.dkN.BB().n(ud2, player3, player2, nM2, l2);
            }
            if (nM.an(player2)) {
                this.dkN.ar(player2);
            }
            boolean bl12 = nM2.tI() ? nM.ao(player2) && this.dkN.BE().g(uk.Oa().at((Entity)player2)) : (bl11 = nM.an(player2));
            if (nM2.tH() && this.b(entityDamageByEntityEvent) && bl11 && !nM2.aj(player2)) {
                this.dkN.BE().a(ud2, player2.getUniqueId(), PracticeBotTargetChangeCause.DAMAGED_BY_TARGET);
            }
            if (nM2.ua() && !nM2.am(l2)) {
                nM2.cdK = true;
                nM2.cdJ = l2 + 500L;
            }
        }
        boolean bl13 = false;
        if (player2 != null && (entity = player2.getInventory().getItemInMainHand()) != null && entity.getType().name().endsWith("_AXE")) {
            bl13 = true;
        }
        if (bl9) {
            double d2 = entityDamageByEntityEvent.getDamage();
            entityDamageByEntityEvent.setCancelled(true);
            entityDamageByEntityEvent.setDamage(0.0);
            if (this.a(player3, nM2, itemStack, itemStack2, d2)) {
                this.a(ud2, player3, nM2, player2, location, l2, false);
                return;
            }
            if (bl13) {
                long l3 = nM2.uh();
                this.dkN.BF().Dc().a(player3, nM2, l2, l3);
                player3.getWorld().playSound(player3.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
                this.a(ud2, player3, nM2, player2, location, l2, false);
                return;
            }
            player3.getWorld().playSound(player3.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0f, 1.0f);
            this.a(ud2, player3, nM2, player2, location, l2, true);
            return;
        }
        this.a(ud2, player3, nM2, player2);
        if (!nM2.uu() || bl10) {
            nM2.cee = true;
            nM2.cef = l2;
            nM2.ao(150L);
        }
        if (!nM2.uc() && bl10) {
            ud2.NX().cancelNavigation();
        }
        if (nM2.uc()) {
            nM2.cee = false;
            nM2.cew = false;
            nM2.cev = 0L;
            nM2.cdD = l2;
            ud2.NX().cancelNavigation();
            return;
        }
        nM2.cdD = l2;
        if (!this.R(player3)) {
            nM2.cdG = false;
            nM2.cdH = false;
        }
    }

    private void ba(ud ud2) {
        if (ud2 == null) {
            return;
        }
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        ud2.NX().cancelNavigation();
    }

    private void a(ud ud2, Player player, nM nM2, Player player2, Location location, long l2, boolean bl2) {
        nM2.wT();
        nM2.z0(false);
        nM2.wU();
        nM2.cdL = Math.min(nM2.cdL, l2);
        if (bl2) {
            nM2.m(l2, 350L);
            nM2.cdG = true;
            nM2.cdH = true;
            nM2.cdK = true;
            nM2.cdJ = Math.max(nM2.cdJ, nM2.cdM);
        } else {
            nM2.cdM = l2;
        }
        this.ba(ud2);
        player.setGravity(true);
        player.setSprinting(false);
        this.dkN.BF().Dc().a(player, nM2, location, l2);
        if (bl2 && player2 != null && nM2.uu() && nM2.vy() && this.dkN.BB() != null) {
            this.dkN.BB().o(ud2, player, player2, nM2, l2);
        }
        Location location2 = location == null ? null : location.clone();
        this.dkN.BD().c((Entity)player, () -> {
            if (!player.isValid()) {
                return;
            }
            this.dkN.BF().Dc().a(player, nM2, location2, System.currentTimeMillis());
        });
    }

    private Location a(EntityDamageByEntityEvent entityDamageByEntityEvent, Player player) {
        Projectile projectile;
        Vector vector;
        Entity entity = entityDamageByEntityEvent.getDamager();
        if (entity instanceof Projectile && (vector = (projectile = (Projectile)entity).getVelocity().clone()).lengthSquared() > 1.0E-6) {
            return player.getEyeLocation().clone().subtract(vector.normalize().multiply(1.25));
        }
        if (entity instanceof LivingEntity) {
            projectile = (LivingEntity)entity;
            return projectile.getEyeLocation();
        }
        try {
            projectile = entityDamageByEntityEvent.getDamageSource().getDamageLocation();
            if (projectile != null && projectile.getWorld() != null && projectile.getWorld().equals((Object)player.getWorld()) && projectile.toVector().setY(0.0).distanceSquared(player.getEyeLocation().toVector().setY(0.0)) > 1.0E-6) {
                return projectile;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        projectile = entity.getLocation();
        return projectile.getWorld() != null && projectile.getWorld().equals((Object)player.getWorld()) ? projectile : null;
    }

    private boolean a(Player player, nM nM2, ItemStack itemStack, ItemStack itemStack2, double d2) {
        int n2;
        ItemStack itemStack3;
        EquipmentSlot equipmentSlot;
        if (d2 < 3.0 || !nM2.tU() && (nM2.uj() || nM2.vy() && nM2.vS())) {
            return false;
        }
        if (itemStack != null && itemStack.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.OFF_HAND;
            itemStack3 = itemStack;
        } else if (itemStack2 != null && itemStack2.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.HAND;
            itemStack3 = itemStack2;
        } else {
            return false;
        }
        int n3 = this.a(itemStack3, 1 + (int)Math.floor(d2));
        if (n3 <= 0) {
            return false;
        }
        ItemMeta itemMeta = itemStack3.getItemMeta();
        if (!(itemMeta instanceof Damageable)) {
            return false;
        }
        Damageable damageable = (Damageable)itemMeta;
        if (damageable.isUnbreakable()) {
            damageable.setUnbreakable(false);
        }
        if ((n2 = 336) <= 0) {
            return false;
        }
        int n4 = damageable.getDamage() + n3;
        if (n4 >= n2) {
            this.a(player, nM2, equipmentSlot);
            return true;
        }
        damageable.setDamage(n4);
        itemStack3.setItemMeta((ItemMeta)damageable);
        if (equipmentSlot == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(itemStack3);
        } else {
            player.getInventory().setItemInMainHand(itemStack3);
        }
        return false;
    }

    private int a(ItemStack itemStack, int n2) {
        int n3 = this.ae(itemStack);
        if (n3 <= 0) {
            return n2;
        }
        int n4 = 0;
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (threadLocalRandom.nextInt(n3 + 1) != 0) continue;
            ++n4;
        }
        return n4;
    }

    private int ae(ItemStack itemStack) {
        try {
            Enchantment enchantment = (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft((String)"unbreaking"));
            return enchantment != null ? itemStack.getEnchantmentLevel(enchantment) : 0;
        }
        catch (Exception exception) {
            return 0;
        }
    }

    private void a(Player player, nM nM2, EquipmentSlot equipmentSlot) {
        this.dkN.BF().Dc().i1(player);
        if (equipmentSlot == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(null);
        } else {
            player.getInventory().setItemInMainHand(null);
        }
        nM2.bf(false);
        nM2.bg(false);
        nM2.a(System.currentTimeMillis(), equipmentSlot == EquipmentSlot.HAND);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
        nM2.cdz = 0L;
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
        Player player2 = nM2.tF();
        if (player2 != null) {
            player2.sendMessage(nY.cK("shield-broken"));
        }
    }

    private void a(ud ud2, Player player, nM nM2, Player player2) {
        if (nM2.wP()) {
            this.b(ud2);
            this.dkN.Bv().r(player, player2);
            return;
        }
        if (nM2.us()) {
            ud2.NX().cancelNavigation();
            ud2.NZ();
            if (player2 != null && this.dkN.Bx() != null) {
                this.dkN.Bx().a(player, nM2, player2);
            }
            return;
        }
        if (nM2.uu()) {
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.tO()) {
            Player player3 = nM2.tK();
            if (!nM.al(player3)) {
                player3 = player2;
            }
            this.dkN.BF().Db().a(ud2, player, player3);
        }
    }

    private boolean b(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        return switch (entityDamageByEntityEvent.getCause()) {
            case EntityDamageEvent.DamageCause.ENTITY_ATTACK, EntityDamageEvent.DamageCause.ENTITY_SWEEP_ATTACK -> entityDamageByEntityEvent.getDamager() instanceof Player;
            default -> false;
        };
    }

    private boolean l(Player player, Location location) {
        return this.R(player) && this.m(player, location);
    }

    private boolean aO(Player player) {
        if (player == null || player.getCooldown(Material.SHIELD) > 0) {
            return false;
        }
        try {
            return player.isBlocking() && this.R(player);
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private boolean a(EntityDamageEvent entityDamageEvent, Player player, nM nM2, long l2) {
        EntityDamageEvent.DamageCause damageCause = entityDamageEvent.getCause();
        if (damageCause != EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && damageCause != EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) {
            return false;
        }
        if (!nM2.ua() || nM2.am(l2)) {
            return false;
        }
        Location location = this.dkN.Bv().p0(player);
        if (location == null || !this.l(player, location) || !this.n(player, nM2, l2)) {
            return false;
        }
        ItemStack itemStack = player.getInventory().getItemInOffHand();
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        boolean bl2 = this.a(player, nM2, itemStack, itemStack2, entityDamageEvent.getDamage());
        entityDamageEvent.setCancelled(true);
        entityDamageEvent.setDamage(0.0);
        if (!bl2) {
            player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
        return true;
    }

    private boolean c(Player player, double d2) {
        Damageable damageable;
        ItemStack itemStack;
        EquipmentSlot equipmentSlot;
        if (d2 < 3.0) {
            return false;
        }
        ItemStack itemStack2 = player.getInventory().getItemInOffHand();
        ItemStack itemStack3 = player.getInventory().getItemInMainHand();
        if (itemStack2 != null && itemStack2.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.OFF_HAND;
            itemStack = itemStack2;
        } else if (itemStack3 != null && itemStack3.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.HAND;
            itemStack = itemStack3;
        } else {
            return false;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof Damageable) || (damageable = (Damageable)itemMeta).isUnbreakable()) {
            return false;
        }
        int n2 = this.a(itemStack, 1 + (int)Math.floor(d2));
        if (n2 <= 0) {
            return false;
        }
        int n3 = damageable.getDamage() + n2;
        if (n3 >= 336) {
            this.a(player, equipmentSlot);
            return true;
        }
        damageable.setDamage(n3);
        itemStack.setItemMeta((ItemMeta)damageable);
        if (equipmentSlot == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(itemStack);
        } else {
            player.getInventory().setItemInMainHand(itemStack);
        }
        return false;
    }

    private void a(Player player, EquipmentSlot equipmentSlot) {
        if (equipmentSlot == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(null);
        } else {
            player.getInventory().setItemInMainHand(null);
        }
        try {
            player.setCooldown(Material.SHIELD, 100);
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }

    private boolean R(Player player) {
        boolean bl2;
        try {
            if (player.getCooldown(Material.SHIELD) > 0) {
                return false;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            bl2 = player.isHandRaised();
        }
        catch (Exception exception) {
            return false;
        }
        if (!bl2) {
            return false;
        }
        try {
            ItemStack itemStack = player.getActiveItem();
            return itemStack != null && itemStack.getType() == Material.SHIELD;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean n(Player player, nM nM2, long l2) {
        if (nM2 == null || !nM2.cdG || nM2.cdI <= 0L) {
            return false;
        }
        long l3 = Math.max(250L, this.dkN.Bs().yG());
        return l2 - nM2.cdI >= l3 && this.dkN.BF().Dc().j0(player);
    }

    private boolean ac(nM nM2) {
        return nM2 != null && nM2.tO() && !nM2.wP() && !nM2.us() && !nM2.ut() && !nM2.uu();
    }

    private boolean m(Player player, Location location) {
        if (location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return false;
        }
        Vector vector = player.getLocation().getDirection();
        vector.setY(0.0);
        if (vector.lengthSquared() < 0.001) {
            return false;
        }
        Vector vector2 = location.toVector().subtract(player.getLocation().toVector());
        vector2.setY(0.0);
        if (vector2.lengthSquared() < 0.001) {
            return false;
        }
        vector.normalize();
        vector2.normalize();
        double d2 = Math.max(-1.0, Math.min(1.0, vector.dot(vector2)));
        double d3 = Math.toDegrees(Math.acos(d2));
        double d4 = Math.min(180.0, this.dkN.Bs().yF());
        return d3 <= d4 / 2.0;
    }

    private void b(ud ud2) {
        if (ud2 == null) {
            return;
        }
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        ud2.NZ();
    }

    private boolean isReady() {
        return this.dkN.Br() && this.dkN.Bf();
    }

    private tz ap(Entity entity) {
        if (!(entity instanceof Player)) {
            return null;
        }
        Player player = (Player)entity;
        ud ud2 = uk.Oa().at(entity);
        if (ud2 == null) {
            return null;
        }
        nM nM2 = ud2.ah(nM.class);
        return nM2 == null ? null : new tz(ud2, nM2, player);
    }
}

