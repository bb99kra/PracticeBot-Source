package com.sheldera.practicebot.x;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.sheldera.practicebot.PracticeBotPlugin;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.util.Vector;

public class uV implements Listener {
   private static final int dAQ = 40;
   private static final long dAR = 200L;
   private static final long dAS = 5000000000L;
   private static final double dAT = 2.0;
   private static final double dAU = 1.0E-4;
   private static final float dAV = 1.0F;
   private static final long dAW = 250L;
   private static final List<String> dAX = List.of("protection", "blast_protection", "none");
   private static final List<Integer> dAY = List.of(0, 1, 2, 4, 8, 16, 32, 64, 99);
   private final PracticeBotPlugin dAZ;
   private final Map<UUID, vg> dBa = new ConcurrentHashMap<>();
   private final Map<Integer, UUID> dBb = new ConcurrentHashMap<>();
   private final Map<UUID, uY> dBc = new ConcurrentHashMap<>();

   public uV(PracticeBotPlugin var1) {
      this.dAZ = var1;
   }

   public void De() {
   }

   public void shutdown() {
      for (vg var3 : new ArrayList<>(this.dBa.values())) {
         this.a(var3, false, false, null);
      }

      this.dBa.clear();
      this.dBb.clear();
      this.dBc.clear();
   }

   public boolean aE(Player var1) {
      return this.dAZ.Bf() && var1 != null && this.dBa.containsKey(var1.getUniqueId());
   }

   public boolean r(Player var1, String var2) {
      if (!this.dAZ.Bf()) {
         if (var1 != null) {
            var1.sendMessage(this.dAZ.Bo());
         }

         return true;
      } else if (!this.bS(var1)) {
         return true;
      } else {
         vg var3 = this.dBa.get(var1.getUniqueId());
         if (var3 != null) {
            var1.sendMessage(nY.cK("template-editor.session-active"));
            this.a(var1, var3, vb.MAIN, true);
            return true;
         } else {
            String var4 = this.dAZ.BJ().normalizeTemplateKey(var2);
            if (!this.dAZ.BJ().eV(var4)) {
               var1.sendMessage(nY.d("template-editor.invalid-key", "{key}", var2));
               return true;
            } else if (this.dAZ.BJ().eT(var4)) {
               var1.sendMessage(nY.d("template-editor.key-exists", "{key}", var4));
               return true;
            } else if (this.a(null, var4)) {
               var1.sendMessage(nY.d("template-editor.key-reserved", "{key}", var4));
               return true;
            } else {
               uH var5 = this.dAZ.BJ().eW(var4);
               return this.a(var1, null, var5, "template-editor.created");
            }
         }
      }
   }

   public boolean s(Player var1, String var2) {
      if (!this.dAZ.Bf()) {
         if (var1 != null) {
            var1.sendMessage(this.dAZ.Bo());
         }

         return true;
      } else if (!this.bS(var1)) {
         return true;
      } else {
         vg var3 = this.dBa.get(var1.getUniqueId());
         if (var3 != null) {
            var1.sendMessage(nY.cK("template-editor.session-active"));
            this.a(var1, var3, vb.MAIN, true);
            return true;
         } else {
            uH var4 = this.dAZ.BJ().eS(var2);
            if (var4 == null) {
               var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2));
               return true;
            } else if (this.a(null, var4.getKey())) {
               var1.sendMessage(nY.d("template-editor.key-reserved", "{key}", var4.getKey()));
               return true;
            } else {
               return this.a(var1, var4.getKey(), var4, "template-editor.loaded");
            }
         }
      }
   }

   public boolean g(Player var1, boolean var2) {
      if (var1 == null) {
         return true;
      } else {
         vg var3 = this.dBa.get(var1.getUniqueId());
         if (var3 == null) {
            var1.sendMessage(nY.cK("template-editor.no-session"));
            return true;
         } else {
            this.a(var3, var2, true, nY.cK("template-editor.cancelled"));
            return true;
         }
      }
   }

   public boolean v(CommandSender var1, String var2) {
      if (!this.dAZ.Bf()) {
         var1.sendMessage(this.dAZ.Bo());
         return true;
      } else {
         String var3 = this.dAZ.BJ().normalizeTemplateKey(var2);
         if (!this.dAZ.BJ().eT(var3)) {
            var1.sendMessage(nY.d("errors.template-not-found", "{template}", var2));
            return true;
         } else if (this.a(null, var3)) {
            var1.sendMessage(nY.d("template-editor.delete-active", "{key}", var3));
            return true;
         } else if (!this.dAZ.BJ().eX(var3)) {
            var1.sendMessage(nY.d("template-editor.delete-failed", "{key}", var3));
            return true;
         } else {
            this.dAZ.BE().a(var3, oi.TEMPLATE_DESPAWN);
            var1.sendMessage(nY.d("template-editor.deleted", "{key}", var3));
            return true;
         }
      }
   }

   public boolean a(Player var1, ud var2) {
      if (!this.dAZ.Bf()) {
         if (var1 != null) {
            var1.sendMessage(this.dAZ.Bo());
         }

         return true;
      } else {
         vg var3 = this.be(var2);
         if (var3 == null) {
            return false;
         } else if (!this.b(var1, var3)) {
            var1.sendMessage(nY.cK("no-permission"));
            return true;
         } else {
            this.a(var1, var3, vb.MAIN, true);
            return true;
         }
      }
   }

   private boolean a(Player var1, String var2, uH var3, String var4) {
      Location var5 = this.bT(var1);
      ud var6 = this.dAZ.BE().a(var3, var5, var1.getUniqueId());
      if (var6 == null) {
         var1.sendMessage(nY.cK("template-editor.preview-spawn-failed"));
         return true;
      } else {
         String var7 = var3.getSkinName() == null ? "" : var3.getSkinName().trim();
         String var8 = var7.isEmpty() ? "SHELDERA" : var7;
         vg var9 = new vg(
            var1.getUniqueId(),
            var2,
            var3.getKey(),
            var3.jx(),
            var3.iA(),
            var3.getSkinName(),
            var3.tp(),
            var3.OG(),
            var3.OH(),
            var3.OI(),
            var3.OJ(),
            var3.OK(),
            var3.OL(),
            var3.OM(),
            var6.mY(),
            var5,
            var8
         );
         this.a(var9, var3);
         this.dBa.put(var1.getUniqueId(), var9);
         this.dBb.put(var6.mY(), var1.getUniqueId());
         this.a(var9, var6);
         var1.sendMessage(nY.d(var4, "{key}", var9.key));
         this.d(var9);
         this.a(var1, var9, var8);
         return true;
      }
   }

   private boolean bS(Player var1) {
      if (!this.dAZ.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return false;
      } else {
         return true;
      }
   }

   private void a(vg var1, ud var2) {
      if (var2.jw() instanceof Player var3) {
         var1.dBz = 0;
         var1.dBB = this.dAZ.BD().b(var3, () -> this.a(var1, var2, var3), () -> this.a(var1), 1L, 1L);
      } else if (!var1.PY) {
         var1.dBz++;
         if (var1.dBz >= 40) {
            this.a(var1, true, true, nY.cK("template-editor.preview-lost"));
         } else {
            var1.dBB = this.dAZ.BD().b(var1.dBp, () -> this.a(var1, var2), 1L);
         }
      }
   }

   private void a(vg var1, ud var2, Player var3) {
      if (var1.PY) {
         if (var1.dBB != null) {
            var1.dBB.cancel();
         }
      } else if (var2.nv() && var2.jw() == var3) {
         var1.dBz = 0;
         if (var1.dBv && var1.dBw != null && var1.dBw != var3.getEntityId()) {
            var1.dBv = false;
            var1.dBw = null;
         } else if (var1.dBv && System.nanoTime() >= var1.dBx) {
            var1.dBv = false;
            var1.dBw = null;
         }

         var2.NX().cancelNavigation();
         ub var4 = var2.ah(ub.class);
         if (var4 != null) {
            var4.follow(null);
         }

         uc var5 = var2.ah(uc.class);
         if (var5 != null) {
            var5.lookClose(false);
            var5.setRandomLook(false);
         }

         var2.NZ();
         var3.setInvulnerable(true);
         var3.setCollidable(false);
         var3.setGravity(false);
         var3.setVelocity(new Vector(0, 0, 0));
         var3.setFireTicks(0);
         var3.setFallDistance(0.0F);
         AttributeInstance var6 = var3.getAttribute(Attribute.MAX_HEALTH);
         if (var6 != null && var3.getHealth() < var6.getBaseValue()) {
            var3.setHealth(var6.getBaseValue());
         }

         Location var7 = var1.dBp;
         if (var7.getWorld() != null) {
            boolean var8 = var1.dBy == null || !var1.dBy.equals(var3.getEntityId());
            if (!var1.dBA && !var8 && !this.ah(var3.getLocation(), var7)) {
               var3.setRotation(var7.getYaw(), var7.getPitch());
            } else {
               this.a(var1, var2, var3, var1.dBA || var8);
            }
         }
      } else {
         var1.dBz++;
         if (var1.dBz >= 40) {
            this.a(var1, true, true, nY.cK("template-editor.preview-lost"));
         }
      }
   }

   private void a(vg var1) {
      if (!var1.PY) {
         if (var1.dBv && System.nanoTime() < var1.dBx) {
            var1.dBB = null;
            this.a(var1, 0);
         } else {
            Player var2 = Bukkit.getPlayer(var1.dBm);
            Runnable var3 = () -> this.a(var1, true, true, nY.cK("template-editor.preview-lost"));
            if (var2 != null) {
               this.dAZ.BD().c(var2, var3);
            } else {
               this.dAZ.BD().n(var3);
            }
         }
      }
   }

   private void a(vg var1, int var2) {
      if (!var1.PY && this.dBa.get(var1.dBm) == var1) {
         ud var3 = this.l(var1);
         if (var3 != null && var3.nv() && var3.jw() instanceof Player) {
            var1.dBv = false;
            var1.dBw = null;
            var1.dBz = 0;
            var1.dBA = true;
            var1.dBy = null;
            this.dAZ.BE().m(var3);
            this.a(var1, var3);
         } else if (var2 < 40 && System.nanoTime() < var1.dBx) {
            var1.dBB = this.dAZ.BD().b(var1.dBp, () -> this.a(var1, var2 + 1), 1L);
         } else {
            var1.dBv = false;
            this.a(var1, true, true, nY.cK("template-editor.preview-lost"));
         }
      }
   }

   private Location bT(Player var1) {
      Location var2 = var1.getLocation().clone();
      Vector var3 = var2.getDirection();
      var3.setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         var3 = new Vector(0, 0, 1);
      }

      Location var4 = var2.clone().add(var3.normalize().multiply(2.0));
      Location var5 = var4.clone().add(0.0, var1.getEyeHeight(), 0.0);
      Vector var6 = var1.getEyeLocation().toVector().subtract(var5.toVector());
      if (var6.lengthSquared() < 1.0E-6) {
         var6 = var2.getDirection().clone().multiply(-1);
         var6.setY(0.0);
      }

      var4.setDirection(var6);
      return var4;
   }

   private boolean ah(Location var1, Location var2) {
      return !var1.getWorld().getUID().equals(var2.getWorld().getUID())
         || var1.distanceSquared(var2) > 1.0E-4
         || this.g(var1.getYaw(), var2.getYaw()) > 1.0F
         || this.g(var1.getPitch(), var2.getPitch()) > 1.0F;
   }

   private float g(float var1, float var2) {
      float var3 = (var1 - var2) % 360.0F;
      if (var3 < -180.0F) {
         var3 += 360.0F;
      } else if (var3 > 180.0F) {
         var3 -= 360.0F;
      }

      return Math.abs(var3);
   }

   private void a(vg var1, ud var2, Player var3, boolean var4) {
      nM var5 = var2.ah(nM.class);
      if (var5 != null) {
         this.dAZ.BE().b(var2, var5);
         if (var4) {
            this.dAZ.BE().c(var2, var5);
         }

         var3.setInvulnerable(true);
         var3.setCollidable(false);
         var3.setGravity(false);
         var3.setVelocity(new Vector(0, 0, 0));
         var3.setFireTicks(0);
         var3.setFallDistance(0.0F);
         AttributeInstance var6 = var3.getAttribute(Attribute.MAX_HEALTH);
         if (var6 != null && var3.getHealth() < var6.getBaseValue()) {
            var3.setHealth(var6.getBaseValue());
         }

         Location var7 = var1.dBp;
         if (var7.getWorld() != null) {
            var3.teleportAsync(var7.clone());
         }

         var1.dBA = false;
         var1.dBy = var3.getEntityId();
      }
   }

   private void a(Player var1, vg var2, vb var3, boolean var4) {
      var3 = this.a(var2, var3);
      sV var5 = this.dAZ.Bt().ej(var3.guiId);
      int var6 = var5 != null ? var5.getSize() : var3.defaultSize;
      String var7 = var5 != null ? var5.getTitle() : var3.defaultTitle;
      Inventory var8 = Bukkit.createInventory(new vf(var2.dBm, var3), var6, var7);
      this.a(var8, var2, var3);
      ti.f(var8);
      this.dAZ.BH().b(var1, var8, var4);
   }

   private void a(Player var1, vg var2, vb var3) {
      this.b(var1, var2, var3, true);
   }

   private void b(Player var1, vg var2, vb var3, boolean var4) {
      var3 = this.a(var2, var3);
      if (var1.getOpenInventory().getTopInventory().getHolder() instanceof vf var5 && var5.dBk.equals(var2.dBm) && var5.dBl == var3) {
         this.a(var1.getOpenInventory().getTopInventory(), var2, var3);
         var1.updateInventory();
         if (var4) {
            this.bU(var1);
         }
      } else {
         this.a(var1, var2, var3, false);
         if (var4) {
            this.bU(var1);
         }
      }
   }

   private void a(Inventory var1, vg var2, vb var3) {
      sV var4 = this.dAZ.Bt().ej(var3.guiId);
      ItemStack var5 = var4 != null ? (var4.LI() ? var4.LD() : null) : this.a(Material.GRAY_STAINED_GLASS_PANE, " ", List.of(), false);

      for (int var6 = 0; var6 < var1.getSize(); var6++) {
         var1.setItem(var6, var5);
      }

      if (var4 != null) {
         HashSet var10 = new HashSet();

         for (tc var8 : var4.LJ().values()) {
            if (var8.Mp() >= 0 && var8.Mp() < var1.getSize() && var10.add(var8.Mp())) {
               ItemStack var9 = this.a(var2, var3, var8);
               if (var9 != null) {
                  var1.setItem(var8.Mp(), var9);
               }
            }
         }
      }

      ti.f(var1);
   }

   private ItemStack a(vg var1, vb var2, tc var3) {
      return switch (var2) {
         case MAIN -> this.a(var1, var3);
         case BEHAVIOR -> this.b(var1, var3);
         case COMBAT -> this.c(var1, var3);
         case INVENTORY -> this.d(var1, var3);
         case CPVP -> this.e(var1, var3);
         case MACE -> this.f(var1, var3);
         case CART -> this.g(var1, var3);
         case UHC -> this.h(var1, var3);
      };
   }

   private ItemStack a(vg var1, tc var2) {
      if (!"gui_enabled".equals(var2.getKey()) && !"behavior_menu".equals(var2.getKey()) && !"cpvp_menu".equals(var2.getKey())) {
         Map var3 = this.b(var1);
         var3.put("{name}", this.am(var1.name, var1.key));
         var3.put("{display_name}", this.am(var1.abW, var1.key));
         var3.put("{skin}", var1.skinName != null && !var1.skinName.isBlank() ? var1.skinName : this.z("auto", "Auto"));
         var3.put("{bot_type}", var1.cco.name());
         var3.put("{target_binding}", this.d(var1.dqH));
         var3.put("{death_mode}", var1.dqI.name());
         var3.put("{kill_mode}", this.b(var1.dqJ));
         var3.put("{respawn_delay}", this.c0(var1.respawnDelayTicks));
         var3.put("{warmup}", this.c0(var1.warmupTicks));

         var3.put("{settings_name}", switch (var1.cco) {
            case CPVP -> this.z("template.cpvp-settings", "CPvP Settings");
            case MACE -> this.z("template.mace-settings", "Mace Settings");
            case CART -> this.z("template.cart-settings", "Cart PvP Settings");
            case UHC -> this.z("template.uhc-settings", "UHC Settings");
            case DUMMY -> this.z("template.behavior-settings", "Behavior Settings");
            default -> this.z("template.combat-settings", "Combat Settings");
         });

         var3.put("{settings_description}", switch (var1.cco) {
            case CPVP -> this.z("template.edit-cpvp-settings", "Edit Crystal PvP settings");
            case MACE -> this.z("template.edit-mace-settings", "Edit Mace PvP settings");
            case CART -> this.z("template.edit-cart-settings", "Edit Cart PvP settings");
            case UHC -> this.z("template.edit-uhc-settings", "Edit UHC combat settings");
            case DUMMY -> this.z("template.edit-dummy-behavior", "Edit dummy behavior settings");
            default -> this.z("template.edit-combat-settings", "Edit reach, crit, and combat logic");
         });
         String var5 = var2.getKey();

         String var4 = switch (var5) {
            case "bot_type", "combat_menu" -> var1.cco.name().toLowerCase(Locale.ROOT);
            case "target_binding" -> var1.dqH.name().toLowerCase(Locale.ROOT);
            case "death_mode" -> var1.dqI.name().toLowerCase(Locale.ROOT);
            case "kill_mode" -> var1.dqJ.name().toLowerCase(Locale.ROOT);
            case "warmup" -> C(var1.warmupTicks > 0L);
            default -> null;
         };
         ItemStack var7 = this.b(var2, var4, var3);
         if ("skin_name".equals(var2.getKey()) || "target_binding".equals(var2.getKey()) && var1.dqH == uR.REQUIRED) {
            this.a(var7, this.e(var1), var1.dBr);
         }

         return var7;
      } else {
         return null;
      }
   }

   private ItemStack b(vg var1, tc var2) {
      if ("pvp_enabled".equals(var2.getKey())) {
         return null;
      } else {
         nM var3 = this.m(var1);
         if (var3 == null) {
            return this.b(var2, this.b(var1), var2.Mq());
         } else {
            Map var4 = this.b(var1);
            var4.put("{look}", this.aC(var3.tN()));
            var4.put("{follow}", this.aC(var3.tX()));
            var4.put("{random}", this.aC(var3.tY()));
            var4.put("{hold_shield}", this.aC(var3.tZ()));
            var4.put("{use_shield}", this.aC(var3.ua()));
            var4.put("{resistance}", this.aC(var3.ub()));
            var4.put("{frozen}", this.aC(var3.uc()));
            var4.put("{shield_hand}", var3.ue() ? this.z("main-hand-upper", "&6MAIN HAND") : this.z("off-hand-upper", "&7OFF HAND"));
            var4.put("{pvp_enabled}", this.aC(var3.tO()));
            String var6 = var2.getKey();

            String var5 = switch (var6) {
               case "look" -> C(var3.tN());
               case "follow" -> C(var3.tX());
               case "random" -> C(var3.tY());
               case "hold_shield" -> C(var3.tZ());
               case "use_shield" -> C(var3.ua());
               case "resistance" -> C(var3.ub());
               case "frozen" -> C(var3.uc());
               case "shield_hand" -> var3.ue() ? "main_hand" : "off_hand";
               case "pvp_enabled" -> C(var3.tO());
               default -> null;
            };
            return this.b(var2, var5, var4);
         }
      }
   }

   private ItemStack c(vg var1, tc var2) {
      nM var3 = this.m(var1);
      if (var3 == null) {
         return this.b(var2, this.b(var1), var2.Mq());
      } else {
         Map var4 = this.b(var1);
         var4.put("{strafe}", this.aC(var3.wu()));
         var4.put("{wtap}", this.aC(var3.wv()));
         var4.put("{stap}", this.aC(var3.ww()));
         var4.put("{crits}", this.aC(var3.wx()));
         var4.put("{shield_breaker}", this.aC(var3.wy()));
         var4.put("{retreat}", this.aC(var3.wz()));

         var4.put("{reach}", switch (var3.wL()) {
            case 0 -> this.z("pvp.short", "SHORT");
            default -> this.z("pvp.normal", "NORMAL");
            case 2 -> this.z("pvp.extended", "EXTENDED");
            case 3 -> this.z("pvp.advanced", "ADVANCED");
         });

         var4.put("{aggression}", switch (var3.wM()) {
            case 0 -> this.z("pvp.low-upper", "LOW");
            case 2 -> this.z("pvp.high-upper", "HIGH");
            default -> this.z("pvp.medium-upper", "MEDIUM");
         });

         var4.put("{crit_chance}", switch (var3.wN()) {
            case 0 -> "25%";
            case 1 -> "50%";
            default -> "75%";
            case 3 -> "100%";
         });

         var4.put("{crit_speed}", switch (var3.wO()) {
            case 1 -> this.z("pvp.normal", "NORMAL");
            case 2 -> this.z("pvp.fast-upper", "FAST");
            default -> this.z("pvp.slow-upper", "SLOW");
         });
         var4.put("{gapple_enabled}", this.aC(var3.wA()));
         var4.put("{gapple_hearts}", String.format(Locale.US, "%.1f", var3.wC()));
         var4.put("{potion_mode}", this.dv(var3.wD()));
         String var6 = var2.getKey();

         String var5 = switch (var6) {
            case "strafe" -> C(var3.wu());
            case "wtap" -> C(var3.wv());
            case "stap" -> C(var3.ww());
            case "crits" -> C(var3.wx());
            case "shield_breaker" -> C(var3.wy());
            case "retreat" -> C(var3.wz());
            case "gapple_enabled" -> C(var3.wA());
            case "potion_effects" -> {
               switch (var3.wD()) {
                  case 0:
                     yield "disabled";
                  case 1:
                     yield "strength";
                  case 2:
                     yield "strength_speed";
                  default:
                     yield "all";
               }
            }
            case "reach" -> "level_" + Math.max(0, Math.min(3, var3.wL()));
            case "crit_chance" -> "level_" + Math.max(0, Math.min(3, var3.wN()));
            case "crit_speed" -> "level_" + Math.max(0, Math.min(2, var3.wO()));
            case "aggression" -> "level_" + Math.max(0, Math.min(2, var3.wM()));
            default -> null;
         };
         return this.b(var2, var5, var4);
      }
   }

   private ItemStack d(vg var1, tc var2) {
      nM var3 = this.m(var1);
      if (var3 == null) {
         return this.b(var2, this.b(var1), var2.Mq());
      } else {
         boolean var4 = var3.us();
         boolean var5 = var3.uu();
         boolean var6 = var1.cco == nN.NORMAL;
         String var7 = var5 ? vm.ft(var3.wb()) : var3.wb();
         String var8 = var5 ? vm.ft(var3.wc()) : var3.wc();
         String var9 = var5 ? vm.ft(var3.wd()) : var3.wd();
         String var10 = var5 ? vm.ft(var3.we()) : var3.we();
         String var11 = var5 ? vm.fv(var3.vZ()) : var3.vZ();
         String var12 = var5 ? vm.fv(var3.wa()) : var3.wa();
         String var13 = var5 ? vm.fv(var3.wf()) : var3.wf();
         String var14 = var5 ? vm.fv(var3.wg()) : var3.wg();
         String var15 = var2.getKey();

         return switch (var15) {
            case "helmet_pattern" -> this.a(var2, Map.of("{value}", this.fm(var3.wm())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(var3.wm())));
            case "helmet_material" -> this.a(var2, Map.of("{value}", this.fm(var3.wn())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(var3.wn())));
            case "chest_pattern" -> this.a(var2, Map.of("{value}", this.fm(var3.wo())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(var3.wo())));
            case "chest_material" -> this.a(var2, Map.of("{value}", this.fm(var3.wp())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(var3.wp())));
            case "legs_pattern" -> this.a(var2, Map.of("{value}", this.fm(var3.wq())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(var3.wq())));
            case "legs_material" -> this.a(var2, Map.of("{value}", this.fm(var3.wr())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(var3.wr())));
            case "boots_pattern" -> this.a(var2, Map.of("{value}", this.fm(var3.ws())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(var3.ws())));
            case "boots_material" -> this.a(var2, Map.of("{value}", this.fm(var3.wt())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(var3.wt())));
            case "helmet_display" -> this.a(
               var2,
               this.b(var11, var7, var3.wm(), var3.wn()),
               this.dAZ.BE().Cn().a(var11, var7, this.dAZ.BE().Cn().cX(var3.wm()), this.dAZ.BE().Cn().cY(var3.wn()))
            );
            case "chest_display" -> this.a(
               var2,
               this.b(var12, var8, var3.wo(), var3.wp()),
               this.dAZ.BE().Cn().b(var12, var8, this.dAZ.BE().Cn().cX(var3.wo()), this.dAZ.BE().Cn().cY(var3.wp()))
            );
            case "legs_display" -> this.a(
               var2,
               this.b(var13, var9, var3.wq(), var3.wr()),
               this.dAZ.BE().Cn().c(var13, var9, this.dAZ.BE().Cn().cX(var3.wq()), this.dAZ.BE().Cn().cY(var3.wr()))
            );
            case "boots_display" -> this.a(
               var2,
               this.b(var14, var10, var3.ws(), var3.wt()),
               this.dAZ.BE().Cn().d(var14, var10, this.dAZ.BE().Cn().cX(var3.ws()), this.dAZ.BE().Cn().cY(var3.wt()))
            );
            case "main_hand" -> {
               ItemStack var19 = var5 ? this.ay(var3) : this.c(var3, var4);
               yield this.a(
                  var2,
                  Map.of(
                     "{value}",
                     this.dAZ.BE().Cn().l(var19.getType()),
                     "{main_hand_rule}",
                     !var4 && !var5 ? "§eSelect any item from cursor, hotbar or hand" : "§eSelect a sword from cursor, hotbar or hand"
                  ),
                  var19
               );
            }
            case "totem_count" -> {
               boolean var17 = var5 || this.e(var3, var6);
               ItemStack var18 = var5 ? this.QE() : this.d(var3, var6);
               yield this.a(
                  var2,
                  Map.of(
                     "{offhand_title}",
                     var17 ? "§6§lOff Hand - Shield" : "§e§lTotem Count",
                     "{value}",
                     var17 ? "Shield" : String.valueOf(var3.wj()),
                     "{offhand_status}",
                     var5
                        ? "§8Locked by the UHC equipment profile"
                        : (var17 ? "§aShield equipped" : (var3.wj() > 0 ? "§aTotem enabled" : "§cNo totem in offhand")),
                     "{offhand_action}",
                     var5
                        ? ""
                        : (
                           var17
                              ? "§eShift + Left-click to equip a totem"
                              : (var6 ? "§eClick to adjust; Shift + Left-click for shield" : "§eLeft/right-click to adjust")
                        )
                  ),
                  var18
               );
            }
            case "helmet_piece_material" -> this.c(var2, Map.of("{value}", this.fn(var11)), this.dAZ.BE().Cn().aa(var11, "HELMET"));
            case "chest_piece_material" -> this.c(var2, Map.of("{value}", this.fn(var12)), this.dAZ.BE().Cn().aa(var12, "CHESTPLATE"));
            case "legs_piece_material" -> this.c(var2, Map.of("{value}", this.fn(var13)), this.dAZ.BE().Cn().aa(var13, "LEGGINGS"));
            case "boots_piece_material" -> this.c(var2, Map.of("{value}", this.fn(var14)), this.dAZ.BE().Cn().aa(var14, "BOOTS"));
            default -> this.b(var2, this.b(var1), var2.Mq());
         };
      }
   }

   private ItemStack e(vg var1, tc var2) {
      if ("enabled".equals(var2.getKey())) {
         return null;
      } else {
         nM var3 = this.m(var1);
         if (var3 == null) {
            return this.b(var2, this.b(var1), var2.Mq());
         } else {
            qQ var4 = var3.wQ();
            Map var5 = this.a(var1, var3, var4, var2.getKey());
            return this.b(var2, this.c(var2.getKey(), var4, var3), var5);
         }
      }
   }

   private ItemStack f(vg var1, tc var2) {
      if ("enabled".equals(var2.getKey())) {
         return null;
      } else {
         nM var3 = this.m(var1);
         if (var3 == null) {
            return this.b(var2, this.b(var1), var2.Mq());
         } else {
            Map var4 = this.b(var1);
            var4.put("{status}", this.N(var3.uv()));
            var4.put("{state}", this.h(var2.getKey(), var3));
            var4.put("{skill}", this.dr(var3.ux()));
            var4.put("{skill_color}", this.ds(var3.ux()));
            var4.put("{aggression}", this.dt(var3.uy()));
            var4.put("{aggression_color}", this.du(var3.uy()));
            var4.put("{landing_chance}", String.valueOf(var3.uO()));
            var4.put("{aim_chance}", String.valueOf(var3.uz()));
            var4.put("{stun_chance}", String.valueOf(var3.uA()));
            var4.put("{breach_chance}", String.valueOf(var3.uB()));
            var4.put("{pearl_chance}", String.valueOf(var3.uC()));
            return this.b(var2, this.e(var2.getKey(), var3), var4);
         }
      }
   }

   private ItemStack g(vg var1, tc var2) {
      if ("enabled".equals(var2.getKey())) {
         return null;
      } else {
         nM var3 = this.m(var1);
         if (var3 == null) {
            return this.b(var2, this.b(var1), var2.Mq());
         } else {
            Map var4 = this.b(var1);
            var4.put("{status}", this.N(var3.uQ()));
            var4.put("{state}", this.i(var2.getKey(), var3));
            var4.put("{skill}", this.dr(var3.uR()));
            var4.put("{skill_color}", this.ds(var3.uR()));
            var4.put("{aggression}", this.dt(var3.uS()));
            var4.put("{aggression_color}", this.du(var3.uS()));
            var4.put("{place_chance}", String.valueOf(var3.uT()));
            var4.put("{ignite_chance}", String.valueOf(var3.uU()));
            var4.put("{pre_cart_frequency}", String.valueOf(var3.vk()));
            var4.put("{pre_rail_frequency}", String.valueOf(var3.vl()));
            var4.put("{insta_frequency}", String.valueOf(var3.vm()));
            var4.put("{crossbow_frequency}", String.valueOf(var3.vn()));
            var4.put("{pearl_cart_frequency}", String.valueOf(var3.vo()));
            var4.put("{block_cart_frequency}", String.valueOf(var3.vp()));
            var4.put("{ledge_cart_frequency}", String.valueOf(var3.vq()));
            var4.put("{chain_cart_frequency}", String.valueOf(var3.vr()));
            var4.put("{defense_chance}", String.valueOf(var3.vs()));
            var4.put("{humanization}", String.valueOf(var3.vw()));
            return this.b(var2, this.f(var2.getKey(), var3), var4);
         }
      }
   }

   private ItemStack h(vg var1, tc var2) {
      nM var3 = this.m(var1);
      if (var3 == null) {
         return this.b(var2, this.b(var1), var2.Mq());
      } else {
         Map var4 = this.b(var1);
         var4.put("{status}", this.N(true));
         var4.put("{state}", this.j(var2.getKey(), var3));
         var4.put("{skill}", this.dr(var3.vz()));
         var4.put("{skill_color}", this.ds(var3.vz()));
         var4.put("{aggression}", this.dt(var3.vA()));
         var4.put("{aggression_color}", this.du(var3.vA()));
         var4.put("{bow_chance}", String.valueOf(var3.vB()));
         var4.put("{web_trap_frequency}", String.valueOf(var3.vL()));
         var4.put("{web_lava_frequency}", String.valueOf(var3.vM()));
         var4.put("{fullbox_frequency}", "0");
         var4.put("{melee_accuracy}", String.valueOf(var3.vO()));
         var4.put("{ranged_frequency}", String.valueOf(var3.vP()));
         return this.b(var2, this.g(var2.getKey(), var3), var4);
      }
   }

   private Map<String, String> b(vg var1) {
      HashMap var2 = new HashMap();
      var2.put("{key}", var1.key);
      var2.put("{display_name}", this.am(var1.abW, var1.key));
      var2.put("{template_name}", this.am(var1.name, var1.key));
      var2.put("{target_binding}", this.d(var1.dqH));
      var2.put("{death_mode}", var1.dqI.name());
      var2.put("{kill_mode}", this.b(var1.dqJ));
      return var2;
   }

   private String d(uR var1) {
      return switch (var1) {
         case NONE -> this.z("template.auto-player", "AUTO PLAYER");
         case BOT -> this.z("template.auto-bot", "AUTO BOT");
         case REQUIRED -> this.z("template.required-player", "REQUIRED PLAYER");
      };
   }

   private String b(uP var1) {
      return switch (var1) {
         case DESPAWN -> this.z("template.remove", "REMOVE");
         case RESPAWN -> this.z("template.respawn", "RESPAWN");
         case NONE -> this.z("template.none", "NONE");
      };
   }

   private String ae(long var1, long var3) {
      long var5 = Math.max(1L, Math.min(var1, var3));
      long var7 = Math.max(1L, Math.max(var1, var3));
      return var5 == var7 ? String.valueOf(var5) : var5 + "-" + var7;
   }

   private String t(qQ var1) {
      if (var1 == null) {
         return this.z("default", "Default");
      } else {
         return !var1.HV()
            ? this.z("clean-no-misses", "Clean / no misses")
            : var1.HO() + "% hesitate, " + var1.HR() + "% miss, " + var1.HU() + "% pearl restraint";
      }
   }

   private Map<String, String> a(vg var1, nM var2, qQ var3, String var4) {
      Map var5 = this.b(var1);
      String var6 = var3.Ht();
      var5.put("{enabled}", this.aC(var2.wP()));
      var5.put("{status}", this.N(var2.wP()));
      var5.put("{state}", this.d(var4, var3, var2));
      var5.put("{skill}", this.dS(var6));
      var5.put("{skill_level}", this.dS(var6));
      var5.put("{skill_color}", this.fk(var6));
      var5.put("{easy_marker}", var6.equalsIgnoreCase("EASY") ? "§a▶ " : "§8  ");
      var5.put("{medium_marker}", var6.equalsIgnoreCase("MEDIUM") ? "§e▶ " : "§8  ");
      var5.put("{hard_marker}", var6.equalsIgnoreCase("HARD") ? "§6▶ " : "§8  ");
      var5.put("{pro_marker}", var6.equalsIgnoreCase("PRO") ? "§c▶ " : "§8  ");
      var5.put("{place_delay}", this.ae(var3.HJ(), var3.HK()));
      var5.put("{break_delay}", this.ae(var3.HM(), var3.HN()));
      var5.put("{realism_profile}", this.t(var3));
      var5.put("{fov_degrees}", String.format(Locale.US, "%.1f", var3.HH()));
      var5.put("{value}", this.c(var4, var3));
      var5.put("{bar}", this.d(var4, var3));
      var5.put("{aggression}", String.format(Locale.US, "%.1f", var3.Hv()));
      var5.put("{pearls}", this.aC(var3.Hx()));
      var5.put("{mace}", this.aC(var3.Hy()));
      var5.put("{gapples}", this.aC(var3.Hz()));
      var5.put("{obsidian}", this.aC(var3.HA()));
      var5.put("{shield_breaker}", this.aC(var2.wy()));
      var5.put("{strafe}", this.aC(var3.HC()));
      var5.put("{anchoring}", this.aC(var3.HD()));
      var5.put("{heal_threshold}", String.valueOf((int)Math.round(var3.HE() * 100.0)));
      var5.put("{pearl_cooldown}", String.format(Locale.US, "%.1f", var3.HG() / 1000.0));
      return var5;
   }

   private String c(String var1, qQ var2, nM var3) {
      return switch (var1) {
         case "enabled" -> C(var3.wP());
         case "pearls" -> C(var2.Hx());
         case "mace" -> C(var2.Hy());
         case "gapples" -> C(var2.Hz());
         case "shield_breaker" -> C(var3.wy());
         case "strafe" -> C(var2.HC());
         case "obsidian" -> C(var2.HA());
         case "anchoring" -> C(var2.HD());
         case "skill", "skill_level" -> "level_" + var2.Ht().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_");
         default -> null;
      };
   }

   private String e(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.uv());
         case "ground_pop" -> C(var2.uE());
         case "pearls" -> C(var2.uF());
         case "elytra" -> C(var2.uG());
         case "shield_defense" -> C(var2.uH());
         case "counter_slam" -> C(var2.uI());
         case "gapples" -> C(var2.uJ());
         case "potions" -> C(var2.uK());
         case "axe_disable" -> C(var2.uL());
         case "breach_swap" -> C(var2.uM());
         case "wind_burst_chain" -> C(var2.uN());
         case "skill" -> "level_" + Math.max(0, var2.ux());
         case "aggression" -> "level_" + Math.max(0, var2.uy());
         default -> null;
      };
   }

   private String f(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.uQ());
         case "stacking" -> C(var2.uW());
         case "pearls" -> C(var2.uX());
         case "gapples" -> C(var2.uY());
         case "melee", "melee_pressure" -> C(var2.uZ());
         case "obsidian", "obsidian_platform" -> C(var2.va());
         case "avoid_carts", "defensive_awareness" -> C(var2.vb());
         case "pre_cart" -> C(var2.vc());
         case "pre_rail" -> C(var2.vd());
         case "insta_cart" -> C(var2.ve());
         case "crossbow" -> C(var2.vf());
         case "pearl_cart" -> C(var2.vg());
         case "block_cart" -> C(var2.vh());
         case "ledge_cart" -> C(var2.vi());
         case "chain_cart" -> C(var2.vj());
         case "infinite_inventory" -> C(var2.vt());
         case "adaptive_mind_games" -> C(var2.vv());
         case "skill" -> "level_" + Math.max(0, var2.uR());
         case "aggression" -> "level_" + Math.max(0, var2.uS());
         default -> null;
      };
   }

   private String g(String var1, nM var2) {
      return switch (var1) {
         case "enabled" -> C(var2.vy());
         case "bow" -> C(var2.vD());
         case "crossbow" -> C(var2.vE());
         case "lava" -> C(var2.vF());
         case "water" -> C(var2.vG());
         case "webs" -> C(var2.vH());
         case "gapples" -> C(var2.vI());
         case "axe_disable" -> C(var2.vJ());
         case "shield_stun" -> C(var2.vK());
         case "adaptive_mind_games" -> C(var2.vQ());
         case "shield_defense" -> C(var2.vR());
         case "infinite_inventory" -> C(var2.vS());
         case "rage" -> C(var2.vT());
         case "skill" -> "level_" + Math.max(0, var2.vz());
         case "aggression" -> "level_" + Math.max(0, var2.vA());
         default -> null;
      };
   }

   private String h(String var1, nM var2) {
      boolean var3 = switch (var1) {
         case "enabled" -> var2.uv();
         case "ground_pop" -> var2.uE();
         case "pearls" -> var2.uF();
         case "elytra" -> var2.uG();
         case "shield_defense" -> var2.uH();
         case "counter_slam" -> var2.uI();
         case "gapples" -> var2.uJ();
         case "potions" -> var2.uK();
         case "axe_disable" -> var2.uL();
         case "breach_swap" -> var2.uM();
         case "wind_burst_chain" -> var2.uN();
         case "elytra_unbreaking" -> var2.uw();
         default -> false;
      };
      return "landing_chance".equals(var1) ? var2.uO() + "%" : this.aC(var3);
   }

   private String i(String var1, nM var2) {
      boolean var3 = switch (var1) {
         case "enabled" -> var2.uQ();
         case "stacking" -> var2.uW();
         case "pearls" -> var2.uX();
         case "gapples" -> var2.uY();
         case "melee_pressure" -> var2.uZ();
         case "obsidian_platform" -> var2.va();
         case "avoid_carts" -> var2.vb();
         case "pre_cart" -> var2.vc();
         case "pre_rail" -> var2.vd();
         case "insta_cart" -> var2.ve();
         case "crossbow" -> var2.vf();
         case "pearl_cart" -> var2.vg();
         case "block_cart" -> var2.vh();
         case "ledge_cart" -> var2.vi();
         case "chain_cart" -> var2.vj();
         case "defensive_awareness" -> var2.vb();
         case "infinite_inventory" -> var2.vt();
         case "adaptive_mind_games" -> var2.vv();
         default -> false;
      };
      return this.aC(var3);
   }

   private String j(String var1, nM var2) {
      boolean var3 = switch (var1) {
         case "enabled" -> var2.vy();
         case "bow" -> var2.vD();
         case "crossbow" -> var2.vE();
         case "lava" -> var2.vF();
         case "water" -> var2.vG();
         case "webs" -> var2.vH();
         case "gapples" -> var2.vI();
         case "axe_disable" -> var2.vJ();
         case "shield_stun" -> var2.vK();
         case "adaptive_mind_games" -> var2.vQ();
         case "shield_defense" -> var2.vR();
         case "infinite_inventory" -> var2.vS();
         case "rage" -> var2.vT();
         default -> false;
      };
      return this.aC(var3);
   }

   private String dr(int var1) {
      return switch (var1) {
         case 0 -> this.z("skill.beginner", "Beginner");
         case 1 -> this.z("skill.normal", "Normal");
         default -> this.z("skill.advanced", "Advanced");
         case 3 -> this.z("combat.pro", "Pro");
      };
   }

   private String ds(int var1) {
      return switch (var1) {
         case 0 -> "§a";
         case 1 -> "§e";
         default -> "§6";
         case 3 -> "§c";
      };
   }

   private String dt(int var1) {
      return switch (var1) {
         case 0 -> this.z("combat.careful", "Careful");
         case 1 -> this.z("combat.normal", "Normal");
         default -> this.z("combat.aggressive", "Aggressive");
         case 3 -> this.z("combat.relentless", "Relentless");
      };
   }

   private String du(int var1) {
      return switch (var1) {
         case 0 -> "§a";
         case 1 -> "§e";
         default -> "§6";
         case 3 -> "§c";
      };
   }

   private String d(String var1, qQ var2, nM var3) {
      return switch (var1) {
         case "enabled" -> this.aC(var3.wP());
         case "pearls" -> this.aC(var2.Hx());
         case "mace" -> this.aC(var2.Hy());
         case "gapples" -> this.aC(var2.Hz());
         case "strafe" -> this.aC(var2.HC());
         case "obsidian" -> this.aC(var2.HA());
         case "shield_breaker" -> this.aC(var3.wy());
         case "anchoring" -> this.aC(var2.HD());
         default -> "";
      };
   }

   private String c(String var1, qQ var2) {
      return switch (var1) {
         case "aggression" -> String.format(Locale.US, "%.1f", var2.Hv());
         case "pearl_cooldown" -> String.format(Locale.US, "%.1f", var2.HG() / 1000.0);
         case "heal_threshold" -> String.valueOf((int)Math.round(var2.HE() * 100.0));
         default -> "";
      };
   }

   private String d(String var1, qQ var2) {
      return switch (var1) {
         case "aggression" -> this.c(var2.Hv(), 0.5, 2.0, "§6");
         case "heal_threshold" -> this.c(var2.HE(), 0.2, 0.8, "§c");
         default -> "";
      };
   }

   private String fk(String var1) {
      if (var1 == null) {
         return "§7";
      } else {
         String var2 = var1.toUpperCase(Locale.ROOT);

         return switch (var2) {
            case "EASY" -> "§a";
            case "MEDIUM" -> "§e";
            case "HARD" -> "§6";
            case "PRO" -> "§c";
            default -> "§d";
         };
      }
   }

   private String c(double var1, double var3, double var5, String var7) {
      byte var8 = 20;
      double var9 = (var1 - var3) / (var5 - var3);
      int var11 = (int)Math.round(var9 * var8);
      var11 = Math.max(0, Math.min(var8, var11));
      StringBuilder var12 = new StringBuilder("§8[");

      for (int var13 = 0; var13 < var8; var13++) {
         var12.append(var13 < var11 ? var7 : "§7").append("|");
      }

      var12.append("§8]");
      return var12.toString();
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onInventoryClick(InventoryClickEvent var1) {
      if (!this.dAZ.Bf()) {
         if (var1.getInventory().getHolder() instanceof vf) {
            var1.setCancelled(true);
            var1.getWhoClicked().closeInventory();
         }
      } else if (var1.getWhoClicked() instanceof Player var2) {
         if (var1.getInventory().getHolder() instanceof vf var9) {
            if (this.dAZ.BH().b(var2, var1.getInventory())) {
               var1.setCancelled(true);
            } else {
               int var10 = var1.getView().getTopInventory().getSize();
               if (var1.getRawSlot() >= 0) {
                  if (var1.getRawSlot() >= var10) {
                     if (this.c(var1)) {
                        var1.setCancelled(true);
                     }
                  } else {
                     var1.setCancelled(true);
                     vg var5 = this.dBa.get(var9.dBk);
                     if (var5 == null) {
                        var2.closeInventory();
                     } else if (!this.b(var2, var5)) {
                        var2.sendMessage(nY.cK("no-permission"));
                     } else {
                        long var6 = System.currentTimeMillis();
                        Long var8 = this.dAZ.BS().get(var2.getUniqueId());
                        if (var8 == null || var6 - var8 >= 250L) {
                           this.dAZ.BS().put(var2.getUniqueId(), var6);
                           switch (var9.dBl) {
                              case MAIN:
                                 this.a(var2, var5, var1);
                                 break;
                              case BEHAVIOR:
                                 this.b(var2, var5, var1);
                                 break;
                              case COMBAT:
                                 this.c(var2, var5, var1);
                                 break;
                              case INVENTORY:
                                 this.d(var2, var5, var1);
                                 break;
                              case CPVP:
                                 this.e(var2, var5, var1);
                                 break;
                              case MACE:
                                 this.f(var2, var5, var1);
                                 break;
                              case CART:
                                 this.g(var2, var5, var1);
                                 break;
                              case UHC:
                                 this.h(var2, var5, var1);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (var1.getInventory().getHolder() instanceof vf) {
         if (var1.getPlayer() instanceof Player var2) {
            if (!this.dBc.containsKey(var2.getUniqueId())) {
               this.dAZ.BD().c(var2, () -> {
                  if (!(var2.getOpenInventory().getTopInventory().getHolder() instanceof vf)) {
                     try {
                        var2.clearActiveItem();
                     } catch (Exception var2x) {
                     }
                  }
               });
            }
         }
      }
   }

   @EventHandler
   public void onPlayerQuit(PlayerQuitEvent var1) {
      this.dBc.remove(var1.getPlayer().getUniqueId());
      vg var2 = this.dBa.get(var1.getPlayer().getUniqueId());
      if (var2 != null) {
         this.a(var2, false, true, null);
      }
   }

   @EventHandler
   public void onPlayerChangedWorld(PlayerChangedWorldEvent var1) {
      vg var2 = this.dBa.get(var1.getPlayer().getUniqueId());
      if (var2 != null) {
         this.a(var2, true, true, nY.cK("template-editor.cancelled-world"));
      }
   }

   @EventHandler
   public void onWorldUnload(WorldUnloadEvent var1) {
      for (vg var4 : new ArrayList<>(this.dBa.values())) {
         if (var4.dBp.getWorld() != null && var4.dBp.getWorld().getUID().equals(var1.getWorld().getUID())) {
            this.a(var4, true, true, nY.cK("template-editor.preview-lost"));
         }
      }
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onAsyncChat(AsyncPlayerChatEvent var1) {
      if (!this.dAZ.Bf()) {
         this.dBc.remove(var1.getPlayer().getUniqueId());
      } else {
         uY var2 = this.dBc.remove(var1.getPlayer().getUniqueId());
         if (var2 != null) {
            var1.setCancelled(true);
            String var3 = var1.getMessage();
            this.dAZ.BD().c(var1.getPlayer(), () -> {
               vg var4 = this.dBa.get(var2.dBh);
               Player var5 = var1.getPlayer();
               if (var4 != null) {
                  if ("cancel".equalsIgnoreCase(var3)) {
                     this.a(var5, var4, var2.dBj, true);
                  } else {
                     this.a(var5, var4, var2, var3);
                  }
               }
            });
         }
      }
   }

   private void a(Player var1, vg var2, InventoryClickEvent var3) {
      String var4 = this.a(vb.MAIN, var3.getRawSlot());
      if (var4 != null) {
         switch (var4) {
            case "template_name":
               this.a(var1, var2, ve.NAME, vb.MAIN);
               break;
            case "display_name":
               this.a(var1, var2, ve.DISPLAY_NAME, vb.MAIN);
               break;
            case "skin_name":
               this.a(var1, var2, ve.SKIN_NAME, vb.MAIN);
               break;
            case "bot_type":
               nM var11 = this.m(var2);
               if (var11 == null) {
                  return;
               }

               nN var8 = this.l(var2.cco);
               this.a(var2, var11, var8);
               this.d(var2);
               this.a(var1, var2, vb.MAIN);
               break;
            case "target_binding":
               var2.dqH = switch (var2.dqH) {
                  case NONE -> uR.BOT;
                  case BOT -> uR.REQUIRED;
                  case REQUIRED -> uR.NONE;
               };
               this.a(var1, var2, vb.MAIN);
               break;
            case "death_mode":
               var2.dqI = var2.dqI == uN.REMOVE ? uN.RESPAWN : uN.REMOVE;
               this.a(var1, var2, vb.MAIN);
               break;
            case "kill_mode":
               var2.dqJ = switch (var2.dqJ) {
                  case DESPAWN -> uP.RESPAWN;
                  case RESPAWN -> uP.NONE;
                  case NONE -> uP.DESPAWN;
               };
               this.a(var1, var2, vb.MAIN);
               break;
            case "respawn_delay":
               if (var3.isShiftClick()) {
                  this.a(var1, var2, ve.RESPAWN_DELAY, vb.MAIN);
               } else {
                  long var10 = var3.isRightClick() ? -20L : 20L;
                  var2.respawnDelayTicks = Math.max(0L, Math.min(12000L, var2.respawnDelayTicks + var10));
                  this.a(var1, var2, vb.MAIN);
               }
               break;
            case "warmup":
               if (var3.isShiftClick()) {
                  this.a(var1, var2, ve.WARMUP, vb.MAIN);
               } else {
                  long var7 = var3.isRightClick() ? -20L : 20L;
                  var2.warmupTicks = Math.max(0L, Math.min(1200L, var2.warmupTicks + var7));
                  nM var9 = this.m(var2);
                  if (var9 != null) {
                     var9.ad(var2.warmupTicks);
                  }

                  this.a(var1, var2, vb.MAIN);
               }
               break;
            case "combat_menu":
               this.a(var1, var2, this.m(var2.cco), true);
               break;
            case "inventory_menu":
               this.a(var1, var2, vb.INVENTORY, true);
               break;
            case "finish":
               this.a(var1, var2);
               break;
            case "cancel":
               this.a(var2, true, true, nY.cK("template-editor.cancelled"));
         }
      }
   }

   private void b(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.f(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            String var5 = this.a(vb.BEHAVIOR, var3.getRawSlot());
            if (var5 != null) {
               switch (var5) {
                  case "look":
                     var4.bb(!var4.tN());
                     if (var4.tN()) {
                        var4.bd(false);
                        var4.be(false);
                     }
                     break;
                  case "follow":
                     var4.bd(!var4.tX());
                     if (var4.tX()) {
                        var4.bb(false);
                        var4.be(false);
                        var4.bi(false);
                        var4.bc(false);
                     }
                     break;
                  case "random":
                     var4.be(!var4.tY());
                     if (var4.tY()) {
                        var4.bb(false);
                        var4.bd(false);
                        var4.bi(false);
                        var4.bc(false);
                     }
                     break;
                  case "hold_shield":
                     var4.bf(!var4.tZ());
                     if (!var4.tZ()) {
                        var4.bg(false);
                        var4.bk(false);
                     }
                     break;
                  case "use_shield":
                     var4.bg(!var4.ua());
                     if (var4.ua()) {
                        var4.bf(true);
                     }
                     break;
                  case "resistance":
                     var4.bh(!var4.ub());
                     break;
                  case "frozen":
                     var4.bi(!var4.uc());
                     if (var4.uc()) {
                        var4.bd(false);
                        var4.be(false);
                     }
                     break;
                  case "shield_hand":
                     if (var4.tZ() || var4.ua()) {
                        var4.bk(!var4.ue());
                     }
                     break;
                  case "pvp_enabled":
                     var4.bc(!var4.tO());
                     if (var4.tO()) {
                        var4.bb(false);
                        var4.bd(false);
                        var4.be(false);
                     }
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.BEHAVIOR);
            }
         }
      }
   }

   private void c(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.g(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            String var5 = this.a(vb.COMBAT, var3.getRawSlot());
            if (var5 != null) {
               switch (var5) {
                  case "strafe":
                     var4.t0(!var4.wu());
                     break;
                  case "wtap":
                     var4.t1(!var4.wv());
                     break;
                  case "stap":
                     var4.u0(!var4.ww());
                     var4.cdV = false;
                     var4.cdY = null;
                     break;
                  case "crits":
                     var4.u1(!var4.wx());
                     break;
                  case "shield_breaker":
                     var4.v0(!var4.wy());
                     break;
                  case "retreat":
                     var4.v1(!var4.wz());
                     break;
                  case "reach":
                     var4.ce((var4.wL() + 1) % 4);
                     break;
                  case "aggression":
                     var4.cf((var4.wM() + 1) % 3);
                     break;
                  case "crit_chance":
                     var4.cg((var4.wN() + 1) % 4);
                     break;
                  case "crit_speed":
                     var4.ch((var4.wO() + 1) % 3);
                     break;
                  case "gapple_enabled":
                     var4.w0(!var4.wA());
                     break;
                  case "gapple_health":
                     var4.t(var3.isShiftClick() ? 4.5 : var4.wC() + (var3.isRightClick() ? -0.5 : 0.5));
                     break;
                  case "potion_effects":
                     var4.cd((var4.wD() + 1) % 4);
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.COMBAT);
            }
         }
      }
   }

   private void d(Player var1, vg var2, InventoryClickEvent var3) {
      nM var4 = this.m(var2);
      if (var4 == null) {
         var1.closeInventory();
      } else {
         String var5 = this.a(vb.INVENTORY, var3.getRawSlot());
         if (var5 != null) {
            ItemStack var6 = var3.getCursor();
            ItemStack var7 = null;
            tg var8 = null;
            if (var4.uu() && this.fp(var5)) {
               this.bb(var4);
               this.d(var2);
               this.a(var1, var2, vb.INVENTORY);
            } else {
               switch (var5) {
                  case "helmet_pattern":
                     this.a(var6, var3.isRightClick(), var4::bZ);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "helmet_material":
                     this.b(var6, var3.isRightClick(), var4::ca);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "chest_pattern":
                     this.a(var6, var3.isRightClick(), var4::cb);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "chest_material":
                     this.b(var6, var3.isRightClick(), var4::cc);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "legs_pattern":
                     this.a(var6, var3.isRightClick(), var4::cd);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "legs_material":
                     this.b(var6, var3.isRightClick(), var4::ce);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "boots_pattern":
                     this.a(var6, var3.isRightClick(), var4::cf);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "boots_material":
                     this.b(var6, var3.isRightClick(), var4::cg);
                     var7 = this.b(var6, var3.isRightClick());
                     break;
                  case "helmet_display":
                     if (var4.uu()) {
                        var4.bR(vm.fr(var4.wb()));
                        var8 = tg.ENCHANTMENT;
                     } else if (!var4.us() && !var4.ut()) {
                        var4.bR(this.fo(var4.wb()));
                        var8 = tg.ENCHANTMENT;
                     } else {
                        var4.bR(ob.d(var4.tp(), var4.wb()));
                        var8 = tg.ENCHANTMENT;
                     }
                     break;
                  case "chest_display":
                     if (var4.uu()) {
                        var4.bS(vm.fr(var4.wc()));
                        var8 = tg.ENCHANTMENT;
                     } else if (!var4.us() && !var4.ut()) {
                        var4.bS(this.fo(var4.wc()));
                        var8 = tg.ENCHANTMENT;
                     } else {
                        var4.bS(ob.d(var4.tp(), var4.wc()));
                        var8 = tg.ENCHANTMENT;
                     }
                     break;
                  case "legs_display":
                     if (var4.uu()) {
                        var4.bT(vm.fr(var4.wd()));
                        var8 = tg.ENCHANTMENT;
                     } else if (!var4.us() && !var4.ut()) {
                        var4.bT(this.fo(var4.wd()));
                        var8 = tg.ENCHANTMENT;
                     } else {
                        var4.bT(ob.d(var4.tp(), var4.wd()));
                        var8 = tg.ENCHANTMENT;
                     }
                     break;
                  case "boots_display":
                     if (var4.uu()) {
                        var4.bU(vm.fr(var4.we()));
                        var8 = tg.ENCHANTMENT;
                     } else if (!var4.us() && !var4.ut()) {
                        var4.bU(this.fo(var4.we()));
                        var8 = tg.ENCHANTMENT;
                     } else {
                        var4.bU(ob.d(var4.tp(), var4.we()));
                        var8 = tg.ENCHANTMENT;
                     }
                     break;
                  case "helmet_piece_material":
                     var4.bP(var4.uu() ? vm.fu(var4.vZ()) : this.dAZ.BE().Cn().e(var4.vZ(), var3.isRightClick()));
                     var8 = tg.MATERIAL;
                     break;
                  case "chest_piece_material":
                     var4.bQ(var4.uu() ? vm.fu(var4.wa()) : this.dAZ.BE().Cn().e(var4.wa(), var3.isRightClick()));
                     var8 = tg.MATERIAL;
                     break;
                  case "legs_piece_material":
                     var4.bV(var4.uu() ? vm.fu(var4.wf()) : this.dAZ.BE().Cn().e(var4.wf(), var3.isRightClick()));
                     var8 = tg.MATERIAL;
                     break;
                  case "boots_piece_material":
                     var4.bW(var4.uu() ? vm.fu(var4.wg()) : this.dAZ.BE().Cn().e(var4.wg(), var3.isRightClick()));
                     var8 = tg.MATERIAL;
                     break;
                  case "totem_count":
                     boolean var14 = var2.cco == nN.NORMAL;
                     if (var14 && var3.isShiftClick() && var3.isLeftClick()) {
                        if (this.e(var4, true)) {
                           int var17 = Math.max(1, this.dAZ.a(nN.NORMAL, "offhand.amount", 99));
                           var4.bY("totem");
                           var4.cc(var17);
                           var4.bf(false);
                           var4.bg(false);
                           var4.bk(false);
                        } else {
                           var4.bY("shield");
                           var4.cc(0);
                           var4.bk(false);
                        }
                     } else if (!"shield".equalsIgnoreCase(var4.wi())) {
                        int var16 = this.b(var4.wj(), var3.isRightClick());
                        var4.cc(var16);
                        var4.bY(var16 > 0 ? "totem" : "none");
                     }
                     break;
                  case "main_hand":
                     ItemStack var11 = var4.wl();
                     if (var3.isRightClick()) {
                        var4.r(null);
                     } else if (var4.uu() || var4.us()) {
                        ItemStack var12 = this.b(var3, var1);
                        if (var12 != null) {
                           var4.r(var12);
                           if (var6 != null && !var6.getType().isAir() && this.dAZ.BE().Cn().k(var6.getType())) {
                              var7 = var6.clone();
                           }
                        }
                     } else if (var6 != null && !var6.getType().isAir()) {
                        var4.r(var6.clone());
                        var7 = var6.clone();
                     }

                     ItemStack var15 = var4.wl();
                     boolean var13 = this.am(var11) || this.am(var15);
                     if (var13 && !Objects.equals(var11, var15)) {
                        var8 = tg.SWORD;
                     }
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.b(var1, var2, vb.INVENTORY, var8 == null);
               if (var8 != null) {
                  this.dAZ.BH().a(var1, var8);
               }

               this.b(var1, var7);
            }
         }
      }
   }

   private void e(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.h(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            qQ var5 = var4.wQ();
            String var6 = this.a(vb.CPVP, var3.getRawSlot());
            if (var6 != null) {
               switch (var6) {
                  case "skill":
                     var5.Hu();
                     break;
                  case "aggression":
                     var5.ai(this.a(var5.Hv(), var3, 0.5, 2.0, 1.0, 0.1));
                     break;
                  case "pearls":
                     var5.G(!var5.Hx());
                     break;
                  case "pearl_cooldown":
                     var5.bn(this.a(var5.HG(), var3, 1000L, 3000L, 1800L, 250L));
                     break;
                  case "mace":
                     var5.H(!var5.Hy());
                     break;
                  case "gapples":
                     var5.I(!var5.Hz());
                     break;
                  case "heal_threshold":
                     var5.aj(this.a(var5.HE(), var3, 0.2, 0.8, 0.4, 0.1));
                     break;
                  case "strafe":
                     var5.L(!var5.HC());
                     break;
                  case "obsidian":
                     var5.J(!var5.HA());
                     break;
                  case "shield_breaker":
                     var4.v0(!var4.wy());
                     break;
                  case "anchoring":
                     var5.M(!var5.HD());
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.CPVP);
            }
         }
      }
   }

   private void f(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.i(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            String var5 = this.a(vb.MACE, var3.getRawSlot());
            if (var5 != null) {
               switch (var5) {
                  case "skill":
                     if (var3.isShiftClick()) {
                        var4.aQ(this.b(var4.uz(), var3));
                     } else {
                        var4.aO(this.c(var4.ux(), var3));
                     }
                     break;
                  case "aggression":
                     var4.aP(this.c(var4.uy(), var3));
                     break;
                  case "ground_pop":
                     var4.bs(!var4.uE());
                     break;
                  case "pearls":
                     if (var3.isShiftClick()) {
                        var4.aT(this.b(var4.uC(), var3));
                     } else {
                        var4.bt(!var4.uF());
                     }
                     break;
                  case "elytra":
                     var4.bu(!var4.uG());
                     break;
                  case "shield_defense":
                     var4.bv(!var4.uH());
                     break;
                  case "wind_burst_chain":
                     var4.c1(!var4.uN());
                     break;
                  case "breach_swap":
                     if (var3.isShiftClick()) {
                        var4.aS(this.b(var4.uB(), var3));
                     } else {
                        var4.c0(!var4.uM());
                     }
                     break;
                  case "axe_disable":
                     if (var3.isShiftClick()) {
                        var4.aR(this.b(var4.uA(), var3));
                     } else {
                        var4.bz(!var4.uL());
                     }
                     break;
                  case "gapples":
                     var4.bx(!var4.uJ());
                     break;
                  case "potions":
                     var4.by(!var4.uK());
                     break;
                  case "counter_slam":
                     var4.bw(!var4.uI());
                     break;
                  case "landing_chance":
                     var4.d0(var3.isRightClick());
                     break;
                  case "elytra_unbreaking":
                     var4.br(!var4.uw());
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.MACE);
            }
         }
      }
   }

   private void g(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.j(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            String var5 = this.a(vb.CART, var3.getRawSlot());
            if (var5 != null) {
               switch (var5) {
                  case "skill":
                     if (var3.isShiftClick()) {
                        var4.aX(this.b(var4.uT(), var3));
                     } else {
                        var4.aV(this.c(var4.uR(), var3));
                     }
                     break;
                  case "aggression":
                     if (var3.isShiftClick()) {
                        var4.aY(this.b(var4.uU(), var3));
                     } else {
                        var4.aW(this.c(var4.uS(), var3));
                     }
                     break;
                  case "humanization":
                     var4.bI(this.b(var4.vw(), var3));
                     break;
                  case "stacking":
                  case "chain_cart":
                     if (var3.isShiftClick()) {
                        var4.bG(this.b(var4.vr(), var3));
                     } else {
                        var4.k1(!var4.vj());
                     }
                     break;
                  case "pre_cart":
                     if (var3.isShiftClick()) {
                        var4.aZ(this.b(var4.vk(), var3));
                     } else {
                        var4.h0(!var4.vc());
                     }
                     break;
                  case "pre_rail":
                     if (var3.isShiftClick()) {
                        var4.bA(this.b(var4.vl(), var3));
                     } else {
                        var4.h1(!var4.vd());
                     }
                     break;
                  case "insta_cart":
                     if (var3.isShiftClick()) {
                        var4.bB(this.b(var4.vm(), var3));
                     } else {
                        var4.i0(!var4.ve());
                     }
                     break;
                  case "crossbow":
                     if (var3.isShiftClick()) {
                        var4.bC(this.b(var4.vn(), var3));
                     } else {
                        var4.i1(!var4.vf());
                     }
                     break;
                  case "pearl_cart":
                     if (var3.isShiftClick()) {
                        var4.bD(this.b(var4.vo(), var3));
                     } else {
                        var4.j0(!var4.vg());
                     }
                     break;
                  case "block_cart":
                     if (var3.isShiftClick()) {
                        var4.bE(this.b(var4.vp(), var3));
                     } else {
                        var4.j1(!var4.vh());
                     }
                     break;
                  case "ledge_cart":
                     if (var3.isShiftClick()) {
                        var4.bF(this.b(var4.vq(), var3));
                     } else {
                        var4.k0(!var4.vi());
                     }
                     break;
                  case "pearls":
                     var4.e1(!var4.uX());
                     break;
                  case "gapples":
                     var4.f0(!var4.uY());
                     break;
                  case "melee_pressure":
                     var4.f1(!var4.uZ());
                     break;
                  case "obsidian_platform":
                     var4.g0(!var4.va());
                     break;
                  case "avoid_carts":
                     var4.g1(!var4.vb());
                     break;
                  case "defensive_awareness":
                     if (var3.isShiftClick()) {
                        var4.bH(this.b(var4.vs(), var3));
                     } else {
                        var4.g1(!var4.vb());
                     }
                     break;
                  case "infinite_inventory":
                     var4.l0(!var4.vt());
                     break;
                  case "adaptive_mind_games":
                     var4.l1(!var4.vv());
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.CART);
            }
         }
      }
   }

   private void h(Player var1, vg var2, InventoryClickEvent var3) {
      if (!this.k(var2)) {
         this.a(var1, var2, vb.MAIN, true);
      } else {
         nM var4 = this.m(var2);
         if (var4 == null) {
            var1.closeInventory();
         } else {
            String var5 = this.a(vb.UHC, var3.getRawSlot());
            if (var5 != null) {
               switch (var5) {
                  case "enabled":
                     var4.m0(true);
                     break;
                  case "skill":
                     if (var3.isShiftClick()) {
                        var4.bN(this.b(var4.vB(), var3));
                     } else {
                        var4.bL(this.c(var4.vz(), var3));
                     }
                     break;
                  case "aggression":
                     var4.bM(this.c(var4.vA(), var3));
                     break;
                  case "bow":
                     if (var3.isShiftClick()) {
                        var4.bN(this.b(var4.vB(), var3));
                     } else {
                        var4.m1(!var4.vD());
                     }
                     break;
                  case "crossbow":
                     var4.n0(!var4.vE());
                     break;
                  case "lava":
                     var4.n1(!var4.vF());
                     break;
                  case "water":
                     var4.o0(!var4.vG());
                     break;
                  case "webs":
                     var4.o1(!var4.vH());
                     break;
                  case "gapples":
                     var4.p0(!var4.vI());
                     break;
                  case "axe_disable":
                     var4.p1(!var4.vJ());
                     break;
                  case "shield_stun":
                     var4.q0(!var4.vK());
                     break;
                  case "web_trap_frequency":
                     var4.bO(this.b(var4.vL(), var3));
                     break;
                  case "web_lava_frequency":
                     var4.bP(this.b(var4.vM(), var3));
                     break;
                  case "fullbox_frequency":
                     var4.bQ(0);
                     return;
                  case "melee_accuracy":
                     var4.bR(this.b(var4.vO(), var3));
                     break;
                  case "ranged_frequency":
                     var4.bS(this.b(var4.vP(), var3));
                     break;
                  case "adaptive_mind_games":
                     var4.q1(!var4.vQ());
                     break;
                  case "shield_defense":
                     var4.r0(!var4.vR());
                     break;
                  case "infinite_inventory":
                     var4.r1(!var4.vS());
                     break;
                  case "rage":
                     var4.s0(!var4.vT());
                     break;
                  case "back":
                     this.a(var1, var2, vb.MAIN, true);
                     return;
                  case "finish":
                     this.a(var1, var2);
                     return;
                  case "cancel":
                     this.a(var2, true, true, nY.cK("template-editor.cancelled"));
                     return;
                  default:
                     return;
               }

               this.a(var2, var4);
               this.d(var2);
               this.a(var1, var2, vb.UHC);
            }
         }
      }
   }

   private int c(int var1, InventoryClickEvent var2) {
      return var2.isRightClick() ? (var1 + 3) % 4 : (var1 + 1) % 4;
   }

   private int b(int var1, InventoryClickEvent var2) {
      int var3 = var2.isRightClick() ? -5 : 5;
      return Math.max(0, Math.min(100, var1 + var3));
   }

   private void a(Player var1, vg var2, ve var3, vb var4) {
      this.dBc.put(var1.getUniqueId(), new uY(var2.dBm, var3, var4));
      var1.closeInventory();
      var1.sendMessage(nY.d("template-editor.prompt", "{field}", var3.displayName));
   }

   private void a(Player var1, vg var2, uY var3, String var4) {
      switch (var3.dBi) {
         case NAME:
            String var11 = var4.trim();
            String var6 = this.dAZ.BJ().eU(var11);
            if (var11.isEmpty() || !this.dAZ.BJ().eV(var6)) {
               var1.sendMessage(nY.d("template-editor.invalid-key", "{key}", var4));
               this.a(var1, var2, var3.dBj, true);
               return;
            }

            var2.name = var11;
            var2.key = var6;
            break;
         case DISPLAY_NAME:
            var2.abW = var4.trim();
            break;
         case SKIN_NAME:
            this.a(var1, var2, var3.dBj, var4);
            return;
         case RESPAWN_DELAY:
            try {
               double var10 = Double.parseDouble(var4);
               var2.respawnDelayTicks = Math.max(0L, Math.round(var10 * 20.0));
               break;
            } catch (NumberFormatException var9) {
               var1.sendMessage(nY.d("template-editor.invalid-number", "{value}", var4));
               this.a(var1, var2, var3.dBj, true);
               return;
            }
         case WARMUP:
            try {
               double var5 = Double.parseDouble(var4);
               var2.warmupTicks = Math.max(0L, Math.round(var5 * 20.0));
               nM var7 = this.m(var2);
               if (var7 != null) {
                  var7.ad(var2.warmupTicks);
               }
            } catch (NumberFormatException var8) {
               var1.sendMessage(nY.d("template-editor.invalid-number", "{value}", var4));
               this.a(var1, var2, var3.dBj, true);
               return;
            }
      }

      this.d(var2);
      this.a(var1, var2, var3.dBj, true);
   }

   private void a(Player var1, vg var2, vb var3, String var4) {
      String var5 = var4 == null ? "" : var4.trim();
      boolean var6 = var5.isEmpty() || "auto".equalsIgnoreCase(var5);
      String var7 = var6 ? "" : var5;
      String var8 = var6 ? "SHELDERA" : var5;
      if (!fl(var8)) {
         var1.sendMessage(nY.d("template-editor.invalid-skin", "{skin}", var5));
         this.a(var1, var2, var3, true);
      } else {
         long var9 = ++var2.dBt;
         var2.dBu = true;
         var1.sendMessage(nY.d("template-editor.skin-resolving", "{skin}", var8));
         this.dAZ.BD().b(var2.dBp, () -> {
            if (!var2.PY && this.dBa.get(var2.dBm) == var2 && var2.dBt == var9 && var2.dBu) {
               var2.dBu = false;
               this.a(var2, nY.d("template-editor.skin-failed", "{skin}", var8), var3);
            }
         }, 200L);
         uk.NU().fetchSkin(var8).whenComplete((var7x, var8x) -> this.dAZ.BD().c(var2.dBp, () -> {
            if (!var2.PY && this.dBa.get(var2.dBm) == var2 && var2.dBt == var9 && var2.dBu) {
               var2.dBu = false;
               if (var8x == null && var7x != null && var7x.CI()) {
                  this.a(var2, var7, var8, var7x, var3);
               } else {
                  this.dAZ.n(() -> "Could not resolve template preview skin '" + var8 + "': " + (var8x == null ? "profile not found" : var8x.getMessage()));
                  this.a(var2, nY.d("template-editor.skin-failed", "{skin}", var8), var3);
               }
            }
         }));
      }
   }

   private void a(vg var1, String var2, String var3, un var4, vb var5) {
      ud var6 = this.l(var1);
      if (var6 != null && var6.nv() && var6.jw() instanceof Player var7) {
         try {
            var1.dBv = true;
            var1.dBw = var7.getEntityId();
            var1.dBx = System.nanoTime() + 5000000000L;
            uo var10 = var6.ag(uo.class);
            var10.setFetchDefaultSkin(false);
            var10.setShouldUpdateSkins(false);
            var10.setSkinPersistent(var3, var4.signature() == null ? "" : var4.signature(), var4.texture());
            var1.skinName = var2;
            var1.dBq = var3;
            var1.dBr = var4;
            var1.dBA = true;
            this.a(var1, nY.d("template-editor.skin-applied", "{skin}", var3), var5);
         } catch (Throwable var9) {
            var1.dBv = false;
            var1.dBw = null;
            this.dAZ.getLogger().warning("Failed to apply template preview skin '" + var3 + "': " + var9.getMessage());
            this.a(var1, nY.d("template-editor.skin-failed", "{skin}", var3), var5);
         }
      } else {
         this.a(var1, true, true, nY.cK("template-editor.preview-lost"));
      }
   }

   private void a(vg var1, String var2, vb var3) {
      Player var4 = Bukkit.getPlayer(var1.dBm);
      if (var4 != null) {
         this.dAZ.BD().c(var4, () -> {
            if (var4.isOnline() && !var1.PY && this.dBa.get(var1.dBm) == var1) {
               if (var2 != null && !var2.isBlank()) {
                  var4.sendMessage(var2);
               }

               this.a(var4, var1, var3, true);
            }
         });
      }
   }

   static boolean fl(String var0) {
      if (var0 != null && var0.length() >= 3 && var0.length() <= 16) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            boolean var3 = var2 >= 'A' && var2 <= 'Z' || var2 >= 'a' && var2 <= 'z';
            boolean var4 = var2 >= '0' && var2 <= '9';
            if (var2 != '_' && !var3 && !var4) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void a(Player var1, vg var2) {
      uH var3 = this.c(var2);
      String var4 = this.dAZ.BJ().normalizeTemplateKey(var3.getKey());
      if (!this.dAZ.BJ().eV(var4)) {
         var1.sendMessage(nY.d("template-editor.invalid-key", "{key}", var3.getKey()));
         this.a(var1, var2, vb.MAIN, true);
      } else if (!this.dAZ.BJ().eT(var4) || var2.dBn != null && var2.dBn.equalsIgnoreCase(var4)) {
         if (this.a(var2, var4)) {
            var1.sendMessage(nY.d("template-editor.key-reserved", "{key}", var4));
            this.a(var1, var2, vb.MAIN, true);
         } else if (!this.dAZ.BJ().a(var3, var2.dBn)) {
            var1.sendMessage(nY.d("template-editor.save-failed", "{key}", var4));
            this.a(var1, var2, vb.MAIN, true);
         } else {
            this.a(var2, true, true, nY.d("template-editor.saved", "{key}", var4));
         }
      } else {
         var1.sendMessage(nY.d("template-editor.key-exists", "{key}", var4));
         this.a(var1, var2, vb.MAIN, true);
      }
   }

   private uH c(vg var1) {
      nM var2 = Objects.requireNonNull(this.m(var1), "Missing preview trait for template session");
      this.a(var1, var2);
      uH var3 = this.dAZ.BJ().eW(var1.key);
      uJ var4 = var3.ON();
      uL var5 = var3.OO();
      uM var6 = var3.OQ();
      uQ var7 = var3.OR();
      uK var8 = var3.OS();
      uS var9 = var3.OT();
      vd var10 = var1.dBC;
      va var11 = var1.dBD;
      uZ var12 = var1.dBE;
      vc var13 = var1.dBF;
      uX var14 = var1.dBG;
      vh var15 = var1.dBH;
      boolean var16 = var1.cco == nN.NORMAL;
      boolean var17 = var1.cco == nN.CPVP;
      boolean var18 = var1.cco == nN.MACE;
      boolean var19 = var1.cco == nN.CART;
      boolean var20 = var1.cco == nN.UHC;
      boolean var21 = var1.cco == nN.DUMMY;
      return new uH(
         var1.key,
         this.am(var1.name, var1.key),
         this.am(var1.abW, var1.key),
         var1.skinName == null ? "" : var1.skinName.trim(),
         var1.cco,
         false,
         var1.dqG,
         var1.dqH,
         var1.dqI,
         var1.dqJ,
         var1.respawnDelayTicks,
         var1.warmupTicks,
         new uJ(
            var16 ? var10.lookAtTarget : (var21 ? var11.lookAtTarget : var4.OX()),
            var16 ? var10.followTarget : (var21 ? var11.followTarget : var4.OY()),
            var16 ? var10.caH : (var21 ? var11.caH : var4.tY()),
            var16 ? var10.caI : (var21 ? var11.caI : var4.tZ()),
            var16 ? var10.caJ : (var21 ? var11.caJ : var4.ua()),
            var16 ? var10.caK : (var21 ? var11.caK : var4.ub()),
            var21 && var11.caL,
            var16 ? var10.caN : (var21 ? var11.caN : var4.ue()),
            var16 ? var10.drd : (var21 ? var11.drd : var4.OZ()),
            var16 ? var10.dre : (var21 ? var11.dre : var4.Pa()),
            var16 ? var10.caQ : (var21 ? var11.caQ : var4.uh()),
            var16 ? var10.caR : (var21 ? var11.caR : var4.ui()),
            var16 ? var10.caS : (var21 ? var11.caS : var4.uj()),
            var16 && var10.caF
         ),
         new uL(
            var16 ? var10.strafe : var5.PF(),
            var16 ? var10.wTap : var5.PG(),
            var16 ? var10.sTap : var5.PH(),
            var16 ? var10.crits : var5.PI(),
            var16 ? var10.shieldBreaker : (var17 ? var12.shieldBreaker : var5.PJ()),
            var16 ? var10.retreat : var5.PK(),
            var16 ? var10.reachMode : var5.PL(),
            var16 ? var10.aggression : var5.Pd(),
            var16 ? var10.critChance : var5.PM(),
            var16 ? var10.critSpeed : var5.PN(),
            var16 ? var10.gappleEnabled : var5.PO(),
            var16 ? var10.gappleHealthHearts : var5.PP(),
            var16 ? var10.potionMode : var5.PQ()
         ),
         new uO(
            var20 ? vm.fv(var2.vZ()) : var2.vZ(),
            var20 ? vm.fv(var2.wa()) : var2.wa(),
            var20 ? vm.fv(var2.wf()) : var2.wf(),
            var20 ? vm.fv(var2.wg()) : var2.wg(),
            var20 ? vm.ft(var2.wb()) : (!var18 && !var19 ? var2.wb() : ob.e(var1.cco, var2.wb())),
            var20 ? vm.ft(var2.wc()) : (!var18 && !var19 ? var2.wc() : ob.e(var1.cco, var2.wc())),
            var20 ? vm.ft(var2.wd()) : (!var18 && !var19 ? var2.wd() : ob.e(var1.cco, var2.wd())),
            var20 ? vm.ft(var2.we()) : (!var18 && !var19 ? var2.we() : ob.e(var1.cco, var2.we())),
            var20 ? "shield" : ("shield".equalsIgnoreCase(var2.wi()) ? "shield" : (var2.wj() <= 0 ? "none" : "totem")),
            var20 ? 0 : var2.wj(),
            var2.uk(),
            var2.ul(),
            var2.wl(),
            new uI(var2.wm(), var2.wn()),
            new uI(var2.wo(), var2.wp()),
            new uI(var2.wq(), var2.wr()),
            new uI(var2.ws(), var2.wt())
         ),
         new uM(
            var17,
            var17 ? var12.skillLevel : var6.PR(),
            var17 ? var12.aggressionWeight : var6.Hv(),
            var17 ? var12.usePearls : var6.Hx(),
            var17 ? var12.useMace : var6.Hy(),
            var17 ? var12.useGoldenApples : var6.Hz(),
            var17 ? var12.placeObsidian : var6.HA(),
            var17 ? var12.breakBlocks : var6.HB(),
            var17 ? var12.strafingEnabled : var6.HC(),
            var17 ? var12.anchoringMode : var6.HD(),
            var17 ? var12.healThreshold : var6.HE(),
            var17 ? var12.lowHpCrystalLethalReserve : var6.HF(),
            var17 ? var12.pearlCooldownMs : var6.HG(),
            var17 ? var12.cLn : var6.HH(),
            var17 ? var12.cLq : var6.HJ(),
            var17 ? var12.cLr : var6.HK(),
            var17 ? var12.cLs : var6.HM(),
            var17 ? var12.cLt : var6.HN(),
            var17 ? var12.cLu : var6.HW(),
            var17 ? var12.cLv : var6.HO(),
            var17 ? var12.cLw : var6.HP(),
            var17 ? var12.cLx : var6.HQ(),
            var17 ? var12.cLy : var6.HR(),
            var17 ? var12.cLz : var6.HS(),
            var17 ? var12.cLA : var6.HT(),
            var17 ? var12.cLB : var6.HU()
         ),
         new uQ(
            var18 && var13.enabled,
            var18 ? var13.skillLevel : var7.Pc(),
            var18 ? var13.aggression : var7.Pd(),
            var18 ? var13.aimSuccessChancePercent : var7.PX(),
            var18 ? var13.stunSlamSuccessChancePercent : var7.PY(),
            var18 ? var13.breachSwapSuccessChancePercent : var7.PZ(),
            var18 ? var13.pearlWindSuccessChancePercent : var7.Qa(),
            var18 ? var13.useGroundPop : var7.Qb(),
            var18 ? var13.usePearls : var7.Hx(),
            var18 ? var13.useElytra : var7.Qc(),
            var18 ? var13.useShieldDefense : var7.Qd(),
            var18 ? var13.useCounterSlam : var7.Qe(),
            var18 ? var13.useGapples : var7.Ph(),
            var18 ? var13.usePotions : var7.Qf(),
            var18 ? var13.useAxeDisable : var7.Qg(),
            var18 ? var13.useBreachSwap : var7.Qh(),
            var18 ? var13.useWindBurstChain : var7.Qi(),
            var18 ? var13.aerialLandingChancePercent : var7.Qj(),
            var18 ? var13.elytraUnbreakingThree : var7.Qk()
         ),
         new uK(
            true,
            var19 ? var14.skillLevel : var8.Pc(),
            var19 ? var14.aggression : var8.Pd(),
            var19 ? var14.placeSuccessChancePercent : var8.Pe(),
            var19 ? var14.igniteTimingSuccessChancePercent : var8.Pf(),
            var19 ? var14.dro : var8.Pg(),
            var19 ? var14.usePearls : var8.Hx(),
            var19 ? var14.useGapples : var8.Ph(),
            var19 ? var14.useMeleePressure : var8.Pi(),
            var19 ? var14.useObsidianPlatform : var8.Pj(),
            var19 ? var14.drt : var8.Pk(),
            var19 ? var14.usePreCart : var8.Pl(),
            var19 ? var14.usePreRail : var8.Pm(),
            var19 ? var14.useInstaCart : var8.Pn(),
            var19 ? var14.useCrossbow : var8.Po(),
            var19 ? var14.usePearlCart : var8.Pp(),
            var19 ? var14.useBlockCart : var8.Pq(),
            var19 ? var14.useLedgeCart : var8.Pr(),
            var19 ? var14.preCartFrequencyPercent : var8.Pt(),
            var19 ? var14.preRailFrequencyPercent : var8.Pu(),
            var19 ? var14.instaCartFrequencyPercent : var8.Pv(),
            var19 ? var14.crossbowFrequencyPercent : var8.Pw(),
            var19 ? var14.pearlCartFrequencyPercent : var8.Px(),
            var19 ? var14.blockCartFrequencyPercent : var8.Py(),
            var19 ? var14.ledgeCartFrequencyPercent : var8.Pz(),
            var19 ? var14.chainCartFrequencyPercent : var8.PA(),
            var19 ? var14.defensiveAwarenessPercent : var8.PB(),
            var19 ? var14.infiniteInventory : var8.PC(),
            var19 ? var14.adaptiveMindGames : var8.PD(),
            var19 ? var14.humanizationPercent : var8.PE()
         ),
         new uS(
            var20,
            var20 ? var15.skillLevel : var9.Pc(),
            var20 ? var15.aggression : var9.Pd(),
            var20 ? var15.bowAccuracyPercent : var9.Qm(),
            var20 ? var15.useBow : var9.Qn(),
            var20 ? var15.useCrossbow : var9.Po(),
            var20 ? var15.useLava : var9.Qo(),
            var20 ? var15.useWater : var9.Qp(),
            var20 ? var15.useWebs : var9.Qq(),
            var20 ? var15.useGapples : var9.Ph(),
            var20 ? var15.useAxeDisable : var9.Qg(),
            var20 ? var15.useShieldStun : var9.Qr(),
            var20 ? var15.webTrapFrequencyPercent : var9.Qs(),
            var20 ? var15.webLavaComboFrequencyPercent : var9.Qt(),
            0,
            var20 ? var15.meleeAccuracyPercent : var9.Qv(),
            var20 ? var15.rangedFrequencyPercent : var9.Qw(),
            var20 ? var15.adaptiveMindGames : var9.PD(),
            var20 ? var15.useShieldDefense : var9.Qd(),
            var20 ? var15.infiniteInventory : var9.PC(),
            var20 ? var15.rageEnabled : var9.Qx()
         )
      );
   }

   private void d(vg var1) {
      ud var2 = this.l(var1);
      nM var3 = this.m(var1);
      if (var2 != null && var3 != null) {
         this.b(var1, var3);
         var3.ba(true);
         var3.v(var1.dBm);
         var3.s1(false);
         this.dAZ.BE().a(var2, this.am(var1.abW, var1.key));
         var1.dBA = true;
         if (var2.nv() && var2.jw() instanceof Player var4) {
            boolean var6 = var1.dBA || var1.dBy == null || !var1.dBy.equals(var4.getEntityId());
            this.a(var1, var2, var4, var6);
         }
      }
   }

   private String e(vg var1) {
      String var2 = var1.dBq == null ? "" : var1.dBq.trim();
      return var2.isEmpty() ? "SHELDERA" : var2;
   }

   private void a(Player var1, vg var2, String var3) {
      CompletableFuture var4 = uk.NU().fetchSkin(var3);
      un var5 = null;

      try {
         var5 = (un)var4.getNow(null);
      } catch (RuntimeException var7) {
      }

      if (var5 != null && var5.CI()) {
         var2.dBr = var5;
         var2.dBs = true;
         this.a(var1, var2, vb.MAIN, true);
      } else {
         var4.whenComplete((var3x, var4x) -> this.dAZ.BD().c(var2.dBp, () -> this.a(var2, var3, var3x)));
         this.dAZ.BD().b(var2.dBp, () -> this.a(var2, var3, null), 200L);
      }
   }

   private void a(vg var1, String var2, un var3) {
      if (!var1.dBs && !var1.PY && this.dBa.get(var1.dBm) == var1 && var2.equalsIgnoreCase(this.e(var1))) {
         var1.dBs = true;
         if (var3 != null && var3.CI()) {
            var1.dBr = var3;
         }

         Player var4 = Bukkit.getPlayer(var1.dBm);
         if (var4 != null && var4.isOnline()) {
            this.dAZ.BD().c(var4, () -> {
               if (!var1.PY && this.dBa.get(var1.dBm) == var1) {
                  this.a(var4, var1, vb.MAIN, true);
               }
            });
         }
      }
   }

   private void a(vg var1, uH var2) {
      uH var3 = this.dAZ.BJ().eW(var1.key);
      var1.dBC = vd.g(var2.tp() == nN.NORMAL ? var2 : var3);
      var1.dBD = va.e(var2.tp() == nN.DUMMY ? var2 : var3);
      var1.dBE = uZ.d(var2.tp() == nN.CPVP ? var2 : var3);
      var1.dBF = vc.f(var2.tp() == nN.MACE ? var2 : var3);
      var1.dBG = uX.c(var2.tp() == nN.CART ? var2 : var3);
      var1.dBH = vh.h(var2.tp() == nN.UHC ? var2 : var3);
   }

   private void a(vg var1, nM var2) {
      if (var1 != null && var2 != null) {
         switch (var1.cco) {
            case CPVP:
               var1.dBE.bc(var2);
               break;
            case MACE:
               var1.dBF.bc(var2);
               break;
            case CART:
               var1.dBG.bc(var2);
               break;
            case UHC:
               var1.dBH.bc(var2);
               break;
            case DUMMY:
               var1.dBD.bc(var2);
               break;
            case NORMAL:
               var1.dBC.bc(var2);
         }
      }
   }

   private void b(vg var1, nM var2) {
      if (var1 != null && var2 != null) {
         var2.a(var1.cco);
         var2.ad(var1.warmupTicks);
         switch (var1.cco) {
            case CPVP:
               var2.bb(false);
               var2.bd(false);
               var2.be(false);
               var2.bf(false);
               var2.bg(false);
               var2.bh(false);
               var2.bi(false);
               var2.bk(false);
               var2.bc(false);
               var2.y1(true);
               qQ var9 = var2.wQ();
               uZ var4 = var1.dBE;
               var2.v0(var4.shieldBreaker);
               var9.dP(var4.skillLevel);
               var9.w(var4.cLq, var4.cLr);
               var9.x(var4.cLs, var4.cLt);
               var9.bq(var4.cLu);
               var9.cH(var4.cLv);
               var9.y(var4.cLw, var4.cLx);
               var9.cI(var4.cLy);
               var9.z(var4.cLz, var4.cLA);
               var9.cJ(var4.cLB);
               var9.ai(var4.aggressionWeight);
               var9.G(var4.usePearls);
               var9.H(var4.useMace);
               var9.I(var4.useGoldenApples);
               var9.J(var4.placeObsidian);
               var9.K(var4.breakBlocks);
               var9.L(var4.strafingEnabled);
               var9.M(var4.anchoringMode);
               var9.aj(var4.healThreshold);
               var9.ak(var4.lowHpCrystalLethalReserve);
               var9.bn(var4.pearlCooldownMs);
               break;
            case MACE:
               vc var8 = var1.dBF;
               var2.bb(false);
               var2.bd(false);
               var2.be(false);
               var2.bf(false);
               var2.bg(false);
               var2.bh(false);
               var2.bi(false);
               var2.bk(true);
               var2.bm(true);
               var2.bc(false);
               var2.y1(false);
               var2.bR(ob.e(nN.MACE, var2.wb()));
               var2.bS(ob.e(nN.MACE, var2.wc()));
               var2.bT(ob.e(nN.MACE, var2.wd()));
               var2.bU(ob.e(nN.MACE, var2.we()));
               var2.bq(var8.enabled);
               var2.aO(var8.skillLevel);
               var2.aP(var8.aggression);
               var2.aQ(var8.aimSuccessChancePercent);
               var2.aR(var8.stunSlamSuccessChancePercent);
               var2.aS(var8.breachSwapSuccessChancePercent);
               var2.aT(var8.pearlWindSuccessChancePercent);
               var2.bs(var8.useGroundPop);
               var2.bt(var8.usePearls);
               var2.bu(var8.useElytra);
               var2.bv(var8.useShieldDefense);
               var2.bw(var8.useCounterSlam);
               var2.bx(var8.useGapples);
               var2.by(var8.usePotions);
               var2.bz(var8.useAxeDisable);
               var2.c0(var8.useBreachSwap);
               var2.c1(var8.useWindBurstChain);
               var2.aU(var8.aerialLandingChancePercent);
               var2.br(var8.elytraUnbreakingThree);
               break;
            case CART:
               uX var7 = var1.dBG;
               var2.bb(false);
               var2.bd(false);
               var2.be(false);
               var2.bf(false);
               var2.bg(false);
               var2.bh(false);
               var2.bi(false);
               var2.bc(false);
               var2.y1(false);
               var2.bR(ob.e(nN.CART, var2.wb()));
               var2.bS(ob.e(nN.CART, var2.wc()));
               var2.bT(ob.e(nN.CART, var2.wd()));
               var2.bU(ob.e(nN.CART, var2.we()));
               var2.t0(true);
               var2.t1(true);
               var2.u1(true);
               var2.v0(false);
               var2.v1(true);
               var2.cf(2);
               var2.d1(true);
               var2.aV(var7.skillLevel);
               var2.aW(var7.aggression);
               var2.aX(var7.placeSuccessChancePercent);
               var2.aY(var7.igniteTimingSuccessChancePercent);
               var2.e0(var7.dro);
               var2.e1(var7.usePearls);
               var2.f0(var7.useGapples);
               var2.f1(var7.useMeleePressure);
               var2.g0(var7.useObsidianPlatform);
               var2.g1(var7.drt);
               var2.h0(var7.usePreCart);
               var2.h1(var7.usePreRail);
               var2.i0(var7.useInstaCart);
               var2.i1(var7.useCrossbow);
               var2.j0(var7.usePearlCart);
               var2.j1(var7.useBlockCart);
               var2.k0(var7.useLedgeCart);
               var2.aZ(var7.preCartFrequencyPercent);
               var2.bA(var7.preRailFrequencyPercent);
               var2.bB(var7.instaCartFrequencyPercent);
               var2.bC(var7.crossbowFrequencyPercent);
               var2.bD(var7.pearlCartFrequencyPercent);
               var2.bE(var7.blockCartFrequencyPercent);
               var2.bF(var7.ledgeCartFrequencyPercent);
               var2.bG(var7.chainCartFrequencyPercent);
               var2.bH(var7.defensiveAwarenessPercent);
               var2.l0(var7.infiniteInventory);
               var2.l1(var7.adaptiveMindGames);
               var2.bI(var7.humanizationPercent);
               break;
            case UHC:
               vh var6 = var1.dBH;
               var2.bb(false);
               var2.bd(false);
               var2.be(false);
               var2.bf(false);
               var2.bg(var6.useShieldDefense);
               var2.bk(false);
               var2.bh(false);
               var2.bi(false);
               var2.bc(false);
               var2.y1(false);
               var2.bP(vm.fv(var2.vZ()));
               var2.bQ(vm.fv(var2.wa()));
               var2.bV(vm.fv(var2.wf()));
               var2.bW(vm.fv(var2.wg()));
               var2.bR(vm.ft(var2.wb()));
               var2.bS(vm.ft(var2.wc()));
               var2.bT(vm.ft(var2.wd()));
               var2.bU(vm.ft(var2.we()));
               var2.bY("shield");
               var2.cc(0);
               var2.t0(true);
               var2.t1(true);
               var2.u1(true);
               var2.v0(false);
               var2.v1(true);
               var2.cf(2);
               var2.m0(true);
               var2.bL(var6.skillLevel);
               var2.bM(var6.aggression);
               var2.bN(var6.bowAccuracyPercent);
               var2.m1(var6.useBow);
               var2.n0(var6.useCrossbow);
               var2.n1(var6.useLava);
               var2.o0(var6.useWater);
               var2.o1(var6.useWebs);
               var2.p0(var6.useGapples);
               var2.p1(var6.useAxeDisable);
               var2.q0(var6.useShieldStun);
               var2.bO(var6.webTrapFrequencyPercent);
               var2.bP(var6.webLavaComboFrequencyPercent);
               var2.bQ(0);
               var2.bR(var6.meleeAccuracyPercent);
               var2.bS(var6.rangedFrequencyPercent);
               var2.q1(var6.adaptiveMindGames);
               var2.r0(var6.useShieldDefense);
               var2.r1(var6.infiniteInventory);
               var2.s0(var6.rageEnabled);
               break;
            case DUMMY:
               va var5 = var1.dBD;
               var2.bb(var5.lookAtTarget);
               var2.bd(var5.followTarget);
               var2.be(var5.caH);
               var2.bf(var5.caI);
               var2.bg(var5.caJ);
               var2.bh(var5.caK);
               var2.bi(var5.caL);
               var2.bk(var5.caN);
               var2.bl(var5.drd);
               var2.aj(var5.dre);
               var2.ak(var5.caQ);
               var2.bm(var5.caR);
               var2.bn(var5.caS);
               var2.y1(false);
               var2.bc(false);
               if (var2.uc()) {
                  var2.bd(false);
                  var2.be(false);
               }
               break;
            case NORMAL:
               vd var3 = var1.dBC;
               var2.bb(var3.lookAtTarget);
               var2.bd(var3.followTarget);
               var2.be(var3.caH);
               var2.bf(var3.caI);
               var2.bg(var3.caJ);
               var2.bh(var3.caK);
               var2.bi(false);
               var2.bk(var3.caN);
               var2.bl(var3.drd);
               var2.aj(var3.dre);
               var2.ak(var3.caQ);
               var2.bm(var3.caR);
               var2.bn(var3.caS);
               var2.bc(var3.caF);
               var2.y1(false);
               var2.t0(var3.strafe);
               var2.t1(var3.wTap);
               var2.u0(var3.sTap);
               var2.u1(var3.crits);
               var2.v0(var3.shieldBreaker);
               var2.v1(var3.retreat);
               var2.ce(var3.reachMode);
               var2.cf(var3.aggression);
               var2.cg(var3.critChance);
               var2.ch(var3.critSpeed);
               var2.w0(var3.gappleEnabled);
               var2.t(var3.gappleHealthHearts);
               var2.cd(var3.potionMode);
         }
      }
   }

   private void a(vg var1, nM var2, nN var3) {
      this.a(var1, var2);
      ud var4 = this.l(var1);
      if (var4 != null && var4.nv() && var4.jw() instanceof Player var5) {
         this.dAZ.BE().Cn().a(var5, var2);
      }

      var1.cco = var3;
      this.dAZ.BE().a(var2, var3);
      this.b(var1, var2);
   }

   private nN l(nN var1) {
      return switch (var1) {
         case CPVP -> nN.MACE;
         case MACE -> nN.CART;
         case CART -> nN.UHC;
         case UHC -> nN.DUMMY;
         case DUMMY -> nN.NORMAL;
         default -> nN.CPVP;
      };
   }

   private vb m(nN var1) {
      return switch (var1) {
         case CPVP -> vb.CPVP;
         case MACE -> vb.MACE;
         case CART -> vb.CART;
         case UHC -> vb.UHC;
         case DUMMY -> vb.BEHAVIOR;
         default -> vb.COMBAT;
      };
   }

   private vb a(vg var1, vb var2) {
      if (var2 == vb.BEHAVIOR && !this.f(var1)) {
         return vb.MAIN;
      } else if (var2 == vb.COMBAT && !this.g(var1)) {
         return vb.MAIN;
      } else if (var2 == vb.CPVP && !this.h(var1)) {
         return vb.MAIN;
      } else if (var2 == vb.MACE && !this.i(var1)) {
         return vb.MAIN;
      } else if (var2 == vb.CART && !this.j(var1)) {
         return vb.MAIN;
      } else {
         return var2 == vb.UHC && !this.k(var1) ? vb.MAIN : var2;
      }
   }

   private boolean f(vg var1) {
      return var1 != null && var1.cco == nN.DUMMY;
   }

   private boolean g(vg var1) {
      return var1 != null && var1.cco == nN.NORMAL;
   }

   private boolean h(vg var1) {
      return var1 != null && var1.cco == nN.CPVP;
   }

   private boolean i(vg var1) {
      return var1 != null && var1.cco == nN.MACE;
   }

   private boolean j(vg var1) {
      return var1 != null && var1.cco == nN.CART;
   }

   private boolean k(vg var1) {
      return var1 != null && var1.cco == nN.UHC;
   }

   private boolean c(InventoryClickEvent var1) {
      if (var1.isShiftClick()) {
         return true;
      } else if (var1.getClick() != ClickType.NUMBER_KEY && var1.getClick() != ClickType.DOUBLE_CLICK) {
         return switch (var1.getAction()) {
            case MOVE_TO_OTHER_INVENTORY, HOTBAR_SWAP, COLLECT_TO_CURSOR -> true;
            default -> false;
         };
      } else {
         return true;
      }
   }

   private void a(vg var1, boolean var2, boolean var3, String var4) {
      if (var1 != null && !var1.PY) {
         var1.PY = true;
         if (var1.dBB != null) {
            var1.dBB.cancel();
            var1.dBB = null;
         }

         this.dBa.remove(var1.dBm);
         this.dBb.remove(var1.dBo);
         this.dBc.entrySet().removeIf(var1x -> var1x.getValue().dBh.equals(var1.dBm));
         if (var3) {
            this.bk(var1.dBm);
         }

         ud var5 = this.l(var1);
         if (var5 != null) {
            Runnable var6 = () -> this.dAZ.BE().a(var5, oi.MANUAL);
            if (var5.jw() instanceof Player var7 && !Bukkit.isOwnedByCurrentRegion(var7)) {
               this.dAZ.BD().c(var7, var6);
            } else {
               var6.run();
            }
         }

         if (var2) {
            Player var9 = Bukkit.getPlayer(var1.dBm);
            if (var9 != null && var4 != null && !var4.isBlank()) {
               Runnable var10 = () -> {
                  if (var9.isOnline()) {
                     var9.sendMessage(var4);
                  }
               };
               if (Bukkit.isOwnedByCurrentRegion(var9)) {
                  var10.run();
               } else {
                  this.dAZ.BD().c(var9, var10);
               }
            }
         }
      }
   }

   private void bk(UUID var1) {
      for (Player var3 : Bukkit.getOnlinePlayers()) {
         Runnable var4 = () -> {
            if (var3.getOpenInventory().getTopInventory().getHolder() instanceof vf var2 && var2.dBk.equals(var1)) {
               var3.closeInventory();
            }
         };
         if (Bukkit.isOwnedByCurrentRegion(var3)) {
            var4.run();
         } else {
            this.dAZ.BD().c(var3, var4);
         }
      }
   }

   private void bd(ud var1) {
      if (var1 != null) {
         UUID var2 = this.dBb.get(var1.mY());
         if (var2 != null) {
            vg var3 = this.dBa.get(var2);
            if (var3 != null && !var3.PY) {
               this.a(var3, true, true, nY.cK("template-editor.preview-lost"));
            } else {
               this.dBb.remove(var1.mY());
            }
         }
      }
   }

   private boolean b(Player var1, vg var2) {
      return var1.getUniqueId().equals(var2.dBm) || var1.hasPermission("practicebot.admin") || var1.hasPermission(this.dAZ.Bs().yJ());
   }

   private boolean a(vg var1, String var2) {
      for (vg var4 : this.dBa.values()) {
         if ((var1 == null || !var4.dBm.equals(var1.dBm)) && (var4.key.equalsIgnoreCase(var2) || var4.dBn != null && var4.dBn.equalsIgnoreCase(var2))) {
            return true;
         }
      }

      return false;
   }

   private vg be(ud var1) {
      if (var1 == null) {
         return null;
      } else {
         UUID var2 = this.dBb.get(var1.mY());
         return var2 != null ? this.dBa.get(var2) : null;
      }
   }

   private ud l(vg var1) {
      return var1 == null ? null : uk.Oa().getById(var1.dBo);
   }

   private nM m(vg var1) {
      ud var2 = this.l(var1);
      return var2 != null ? var2.ah(nM.class) : null;
   }

   private String a(vb var1, int var2) {
      sV var3 = this.dAZ.Bt().ej(var1.guiId);
      if (var3 == null) {
         return null;
      } else {
         tc var4 = var3.cZ(var2);
         return var4 != null ? var4.getKey() : null;
      }
   }

   private ItemStack b(tc var1, Map<String, String> var2, Material var3) {
      return this.d(var1, var2, var3);
   }

   private ItemStack b(tc var1, String var2, Map<String, String> var3) {
      return this.b(var1 == null ? null : var1.et(var2), var3);
   }

   private ItemStack c(tc var1, Map<String, String> var2, Material var3) {
      if (var1 == null) {
         return null;
      } else {
         tc var4 = var1.et("runtime");
         boolean var5 = var1.eu("runtime") != null && var1.eu("runtime").Mq() != null;
         return this.d(var4, var2, var5 ? var4.Mq() : var3);
      }
   }

   private static String C(boolean var0) {
      return var0 ? "enabled" : "disabled";
   }

   private ItemStack b(tc var1, Map<String, String> var2) {
      return this.d(var1, var2, var1 != null ? var1.Mq() : null);
   }

   private ItemStack d(tc var1, Map<String, String> var2, Material var3) {
      if (var1 == null) {
         return null;
      } else {
         Material var4 = var3 != null ? var3 : var1.Mq();
         ItemStack var5 = new ItemStack(var4, var1.Ms());
         ItemMeta var6 = var5.getItemMeta();
         if (var6 == null) {
            return var5;
         } else {
            String var7 = var1.jx();
            ArrayList var8 = new ArrayList<>(var1.Mr());
            if (var2 != null) {
               for (Entry var10 : var2.entrySet()) {
                  var7 = var7.replace((CharSequence)var10.getKey(), (CharSequence)var10.getValue());
                  var8.replaceAll(var1x -> var1x.replace((CharSequence)var10.getKey(), (CharSequence)var10.getValue()));
               }
            }

            var6.setDisplayName(var7);
            var6.setLore(var8);
            this.d(var6);

            for (ItemFlag var12 : var1.MA()) {
               var6.addItemFlags(var12);
            }

            if (var1.Mt()) {
               var6.addEnchant(Enchantment.UNBREAKING, 1, true);
               var6.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            }

            if (var1.Mz() > 0) {
               var6.setCustomModelData(var1.Mz());
            }

            var5.setItemMeta(var6);
            return var5;
         }
      }
   }

   private ItemStack a(tc var1, Map<String, String> var2, ItemStack var3) {
      if (var3 != null && !var3.getType().isAir()) {
         tc var4 = var1 == null ? null : var1.et("runtime");
         boolean var5 = var1 != null && var1.eu("runtime") != null && var1.eu("runtime").Mq() != null;
         ItemStack var6 = this.d(var4, var2, var5 ? var4.Mq() : var3.getType());
         if (var6 == null) {
            return this.ak(var3);
         } else if (var5) {
            return this.ak(var6);
         } else {
            ItemStack var7 = var3.clone();
            var7.setAmount(var6.getAmount());
            ItemMeta var8 = var7.getItemMeta();
            ItemMeta var9 = var6.getItemMeta();
            if (var8 != null && var9 != null) {
               var8.setDisplayName(var9.getDisplayName());
               var8.setLore(var9.getLore());
               this.d(var8);

               for (ItemFlag var11 : var9.getItemFlags()) {
                  var8.addItemFlags(var11);
               }

               var9.getEnchants().forEach((var1x, var2x) -> var8.addEnchant(var1x, var2x, true));
               if (var9.hasCustomModelData()) {
                  var8.setCustomModelData(var9.getCustomModelData());
               }

               var7.setItemMeta(var8);
               return this.ak(var7);
            } else {
               return var6;
            }
         }
      } else {
         return this.b(var1 == null ? null : var1.et("runtime"), var2);
      }
   }

   private String fm(String var1) {
      return var1 != null && !var1.isBlank() ? this.dAZ.BH().eE(var1) : this.z("none-plain", "None");
   }

   private Map<String, String> b(String var1, String var2, String var3, String var4) {
      HashMap var5 = new HashMap();
      var5.put("{material}", this.fn(var1));
      var5.put("{enchant}", this.fq(var2));
      var5.put("{trim}", var3 != null && !var3.isBlank() ? this.fm(var3) + " + " + this.fm(var4) : this.z("none-plain", "None"));
      var5.put("{armor_edit_hint}", "§eClick to cycle enchant");
      return var5;
   }

   private ItemStack a(Material var1, String var2, List<String> var3, boolean var4) {
      ItemStack var5 = new ItemStack(var1);
      ItemMeta var6 = var5.getItemMeta();
      if (var6 == null) {
         return var5;
      } else {
         var6.setDisplayName(var2);
         var6.setLore(var3);
         this.d(var6);
         if (var4) {
            var6.addEnchant(Enchantment.UNBREAKING, 1, true);
            var6.addItemFlags(ItemFlag.HIDE_ENCHANTS);
         }

         var5.setItemMeta(var6);
         return var5;
      }
   }

   private void bU(Player var1) {
      Sound var2 = this.QF();
      var1.playSound(var1.getLocation(), var2, 0.45F, 1.15F);
      var1.playSound(var1.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.18F, 1.75F);
   }

   private ItemStack ak(ItemStack var1) {
      if (var1 == null) {
         return null;
      } else {
         ItemStack var2 = var1.clone();
         ItemMeta var3 = var2.getItemMeta();
         if (var3 != null) {
            this.d(var3);
            var2.setItemMeta(var3);
         }

         return var2;
      }
   }

   private String fn(String var1) {
      String var2 = this.dAZ.BE().Cn().cT(var1);

      return switch (var2) {
         case "chain" -> "CHAIN";
         case "gold" -> "GOLD";
         default -> var2.toUpperCase(Locale.ROOT);
      };
   }

   private ItemStack c(nM var1, boolean var2) {
      ItemStack var3 = var1.wl() != null ? var1.wl().clone() : this.dAZ.BE().Cn().BV();
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         var4.setDisplayName("§c§lMain Hand");
         var4.setLore(
            var2
               ? List.of(
                  "§7Current: §f" + this.dAZ.BE().Cn().l(var3.getType()),
                  "§7Select a sword from cursor, hotbar or hand",
                  "§7Right-click to restore the default sword"
               )
               : List.of(
                  "§7Current: §f" + this.dAZ.BE().Cn().l(var3.getType()), "§7Place any tool, weapon, or item here", "§7Right-click to clear the custom item"
               )
         );
         this.d(var4);
         var3.setItemMeta(var4);
      }

      return this.ak(var3);
   }

   private ItemStack a(ItemStack var1, boolean var2) {
      if (var2 && var1 != null) {
         ItemMeta var3 = var1.getItemMeta();
         if (var3 != null) {
            var3.setLore(List.of("§7Current: §bDIAMOND", " ", "§8Locked by the UHC equipment profile."));
            this.d(var3);
            var1.setItemMeta(var3);
         }

         return var1;
      } else {
         return var1;
      }
   }

   private ItemStack ay(nM var1) {
      ItemStack var2 = var1.wl();
      ItemStack var3 = var2 != null && this.dAZ.BE().Cn().k(var2.getType()) ? var2.clone() : this.dAZ.BE().Cn().Ca();
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         var4.setDisplayName("§c§lMain Hand");
         var4.setLore(
            List.of(
               "§7Current: §f" + this.dAZ.BE().Cn().l(var3.getType()),
               " ",
               "§eClick with a sword to select it",
               "§7Hotbar-number and held-sword selection are supported",
               "§7Right-click to restore the default UHC sword"
            )
         );
         this.d(var4);
         var3.setItemMeta(var4);
      }

      return this.ak(var3);
   }

   private ItemStack QE() {
      return this.a(Material.SHIELD, "§6§lOff Hand - Shield", List.of("§7Current: §fShield", " ", "§8Locked by the UHC equipment profile."), false);
   }

   private ItemStack a(String var1, String var2, ItemStack var3) {
      ItemStack var4 = var3.clone();
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         ArrayList var6 = new ArrayList();
         var6.add("§7Enchant: §f" + this.fq(var2));
         var6.add("§7Left-click to cycle enchant");
         var6.add("§7Use trim slots for pattern/material");
         var5.setDisplayName("§b§l" + var1);
         var5.setLore(var6);
         var5.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private ItemStack az(nM var1) {
      ItemStack var2 = this.dAZ.BH().v(var1);
      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         ArrayList var4 = var3.hasLore() ? new ArrayList<>(var3.getLore()) : new ArrayList();
         var4.add(" ");
         var4.add("§eRight-click to clear custom sword");
         var3.setLore(var4);
         var2.setItemMeta(var3);
      }

      return var2;
   }

   private ItemStack ba(nM var1) {
      String var3 = var1.wi().toLowerCase(Locale.ROOT);

      Material var2 = switch (var3) {
         case "shield" -> Material.SHIELD;
         case "totem" -> Material.TOTEM_OF_UNDYING;
         default -> Material.BARRIER;
      };
      return this.a(var2, "§6§lOffhand Type", List.of("§7Current: §f" + var1.wi().toUpperCase(Locale.ROOT), " ", "§eClick to toggle shield/totem"), false);
   }

   private ItemStack d(nM var1, boolean var2) {
      boolean var3 = this.e(var1, var2);
      boolean var4 = var1.wj() <= 0;
      return this.a(
         var3 ? Material.SHIELD : (var4 ? Material.BARRIER : Material.TOTEM_OF_UNDYING),
         var3 ? "§6§lOff Hand - Shield" : "§e§lTotem Count",
         var3
            ? List.of("§7Current: §fShield", "§aShield equipped", " ", "§eShift + Left-click to equip a totem")
            : (
               var2
                  ? List.of(
                     "§7Current: §f" + var1.wj(),
                     var4 ? "§cNo totem in offhand" : "§aTotem enabled",
                     " ",
                     "§eLeft-click to increase",
                     "§eRight-click to decrease",
                     "§eShift + Left-click to equip a shield"
                  )
                  : List.of(
                     "§7Current: §f" + var1.wj(),
                     var4 ? "§cNo totem in offhand" : "§aTotem enabled",
                     " ",
                     "§eLeft-click to increase",
                     "§eRight-click to decrease"
                  )
            ),
         false
      );
   }

   private boolean e(nM var1, boolean var2) {
      return var2 && !var1.ue() && ("shield".equalsIgnoreCase(var1.wi()) || var1.tZ() || var1.ua());
   }

   private void a(ItemStack var1, boolean var2, Consumer<String> var3) {
      if (var2) {
         var3.accept("");
      } else {
         TrimPattern var4 = this.dAZ.BH().ab(var1);
         if (var4 != null) {
            String var5 = this.dAZ.BE().Cn().a(var4);
            var3.accept(var5 != null ? var5 : "");
         }
      }
   }

   private void b(ItemStack var1, boolean var2, Consumer<String> var3) {
      if (var2) {
         var3.accept("");
      } else {
         TrimMaterial var4 = this.dAZ.BH().ac(var1);
         if (var4 != null) {
            String var5 = this.dAZ.BE().Cn().a(var4);
            var3.accept(var5 != null ? var5 : "");
         }
      }
   }

   private int b(int var1, boolean var2) {
      int var3 = dAY.indexOf(var1);
      if (var3 == -1) {
         return var2 ? dAY.get(dAY.size() - 1) : dAY.get(0);
      } else {
         int var4 = var2 ? (var3 - 1 + dAY.size()) % dAY.size() : (var3 + 1) % dAY.size();
         return dAY.get(var4);
      }
   }

   private String fo(String var1) {
      String var2 = var1 == null ? "protection" : var1.toLowerCase(Locale.ROOT);
      int var3 = dAX.indexOf(var2);
      return var3 == -1 ? dAX.get(0) : dAX.get((var3 + 1) % dAX.size());
   }

   private boolean fp(String var1) {
      byte var3 = -1;
      switch (var1.hashCode()) {
         case -1138951407:
            if (var1.equals("totem_count")) {
               var3 = 0;
            }
         default:
            return switch (var3) {
               case 0 -> true;
               default -> false;
            };
      }
   }

   private void bb(nM var1) {
      var1.bY("shield");
      var1.cc(0);
   }

   private ItemStack b(InventoryClickEvent var1, Player var2) {
      ItemStack var3 = this.al(var1.getCursor());
      if (var3 != null) {
         return var3;
      } else {
         int var4 = var1.getHotbarButton();
         if (var4 >= 0 && var4 < 9) {
            var3 = this.al(var2.getInventory().getItem(var4));
            if (var3 != null) {
               return var3;
            }
         }

         return this.al(var2.getInventory().getItemInMainHand());
      }
   }

   private ItemStack al(ItemStack var1) {
      if (var1 != null && !var1.getType().isAir() && this.dAZ.BE().Cn().k(var1.getType())) {
         ItemStack var2 = var1.clone();
         var2.setAmount(1);
         return var2;
      } else {
         return null;
      }
   }

   private boolean am(ItemStack var1) {
      return var1 != null && !var1.getType().isAir() && this.dAZ.BE().Cn().k(var1.getType());
   }

   private String fq(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);

      return switch (var2) {
         case "protection:1" -> this.z("protection-i", "&aProtection I");
         case "protection:3" -> this.z("protection-iii", "&aProtection III");
         case "protection:2" -> this.z("protection-ii", "&aProtection II");
         case "blast_protection" -> this.z("blast-protection-iv", "&6Blast Protection IV");
         case "none" -> this.z("none-plain", "None");
         default -> this.z("protection-iv", "&aProtection IV");
      };
   }

   private void d(ItemMeta var1) {
      var1.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM);

      try {
         var1.addItemFlags(ItemFlag.valueOf("HIDE_ADDITIONAL_TOOLTIP"));
      } catch (IllegalArgumentException var3) {
      }
   }

   private Sound QF() {
      try {
         return Sound.valueOf(this.dAZ.Bs().yQ().trim().toUpperCase(Locale.ROOT));
      } catch (Exception var2) {
         return Sound.UI_BUTTON_CLICK;
      }
   }

   private void a(ItemStack var1, String var2, un var3) {
      if (var1 != null && var1.getType() == Material.PLAYER_HEAD) {
         if (var1.getItemMeta() instanceof SkullMeta var5) {
            String var6 = var2 != null && !var2.isBlank() ? var2.trim() : "SHELDERA";
            if (var3 != null && var3.CI()) {
               try {
                  UUID var13 = var3.hQ() != null
                     ? var3.hQ()
                     : UUID.nameUUIDFromBytes(("PracticeBotSkin:" + var6.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8));
                  PlayerProfile var8 = Bukkit.createProfileExact(var13, var6);
                  var8.setProperty(new ProfileProperty("textures", var3.texture(), var3.signature()));
                  var5.setPlayerProfile(var8);
                  this.d(var5);
                  var1.setItemMeta(var5);
                  return;
               } catch (LinkageError | RuntimeException var12) {
               }
            }

            try {
               var5.setOwner(var6);
            } catch (Exception var11) {
            }

            try {
               Player var7 = Bukkit.getPlayerExact(var6);
               if (var7 != null) {
                  var5.setOwningPlayer(var7);
               } else {
                  var5.setOwningPlayer(Bukkit.getOfflinePlayer(var6));
               }
            } catch (Exception var10) {
               try {
                  var5.setOwningPlayer(Bukkit.getOfflinePlayer(var6));
               } catch (Exception var9) {
               }
            }

            this.d(var5);
            var1.setItemMeta(var5);
         }
      }
   }

   private ItemStack b(ItemStack var1, boolean var2) {
      return !var2 && var1 != null && !var1.getType().isAir() ? var1.clone() : null;
   }

   private void b(Player var1, ItemStack var2) {
      if (var2 != null) {
         this.dAZ.BD().c(var1, () -> var1.setItemOnCursor(var2.clone()));
      }
   }

   private double a(double var1, ClickType var3, double var4, double var6, double var8, double var10) {
      if (var3.isShiftClick()) {
         return var8;
      } else {
         return var3.isRightClick() ? Math.max(var4, var1 - var10) : Math.min(var6, var1 + var10);
      }
   }

   private double a(double var1, InventoryClickEvent var3, double var4, double var6, double var8, double var10) {
      return this.a(var1, var3.getClick(), var4, var6, var8, var10);
   }

   private long a(long var1, InventoryClickEvent var3, long var4, long var6, long var8, long var10) {
      if (var3.isShiftClick()) {
         return var8;
      } else {
         return var3.isRightClick() ? Math.max(var4, var1 - var10) : Math.min(var6, var1 + var10);
      }
   }

   private String am(String var1, String var2) {
      String var3 = var1 == null ? "" : var1.trim();
      return var3.isEmpty() ? var2 : var3;
   }

   private String aC(boolean var1) {
      return var1 ? this.z("on", "&aON") : this.z("off", "&cOFF");
   }

   private String dv(int var1) {
      return wc.cO(switch (var1) {
         case 1 -> "&cSTR II";
         case 2 -> "&cSTR II &7+ &bSPD II";
         case 3 -> "&cSTR II &7+ &bSPD II &7+ &6FIRE";
         default -> "&cDisabled";
      });
   }

   private String N(boolean var1) {
      return var1 ? this.z("enabled", "&a&lENABLED") : this.z("disabled", "&c&lDISABLED");
   }

   private String dS(String var1) {
      if (var1 == null) {
         return "";
      } else {
         String var2 = var1.toUpperCase(Locale.ROOT);

         return switch (var2) {
            case "EASY" -> this.z("skill.easy", "EASY");
            case "MEDIUM" -> this.z("skill.medium", "MEDIUM");
            case "HARD" -> this.z("skill.hard", "HARD");
            case "PRO" -> this.z("skill.pro", "PRO");
            default -> var1;
         };
      }
   }

   private String z(String var1, String var2) {
      return nY.z(var1, var2);
   }

   private String c0(long var1) {
      return String.format(Locale.US, "%.1fs", var1 / 20.0);
   }
}
