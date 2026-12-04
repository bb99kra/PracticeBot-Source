package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.PracticeBotApi;
import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.bot.PracticeBotStateSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
import com.sheldera.practicebot.api.cart.CartSettingsSnapshot;
import com.sheldera.practicebot.api.cart.CartSettingsUpdateRequest;
import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest;
import com.sheldera.practicebot.api.event.PracticeBotCombatStartEvent;
import com.sheldera.practicebot.api.event.PracticeBotCombatStopEvent;
import com.sheldera.practicebot.api.event.PracticeBotDeathEvent;
import com.sheldera.practicebot.api.event.PracticeBotDespawnEvent;
import com.sheldera.practicebot.api.event.PracticeBotKillEvent;
import com.sheldera.practicebot.api.event.PracticeBotRemovalReason;
import com.sheldera.practicebot.api.event.PracticeBotSpawnEvent;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeEvent;
import com.sheldera.practicebot.api.event.PracticeBotTemplateApplyCause;
import com.sheldera.practicebot.api.event.PracticeBotTemplateApplyEvent;
import com.sheldera.practicebot.api.inventory.PracticeBotInventorySnapshot;
import com.sheldera.practicebot.api.inventory.PracticeBotInventoryUpdateRequest;
import com.sheldera.practicebot.api.mace.MaceSettingsSnapshot;
import com.sheldera.practicebot.api.mace.MaceSettingsUpdateRequest;
import com.sheldera.practicebot.api.metadata.PracticeBotMetadataType;
import com.sheldera.practicebot.api.metadata.PracticeBotMetadataValue;
import com.sheldera.practicebot.api.spawn.BotSpawnRequest;
import com.sheldera.practicebot.api.template.BotTemplateView;
import com.sheldera.practicebot.api.uhc.UhcSettingsSnapshot;
import com.sheldera.practicebot.api.uhc.UhcSettingsUpdateRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.util.Vector;

public final class tt implements PracticeBotApi {
   private static final String djV = nL.h("YwdvthHF", -2066727704);
   private final PracticeBotPlugin djW;
   private volatile boolean djX = false;
   private final Map<UUID, ConcurrentHashMap<NamespacedKey, PracticeBotMetadataValue>> djY = new ConcurrentHashMap<>();
   private final Map<UUID, Boolean> djZ = new ConcurrentHashMap<>();
   private final Map<UUID, PracticeBotTargetSnapshot> dka = new ConcurrentHashMap<>();
   private final Set<CompletableFuture<?>> dkb = ConcurrentHashMap.newKeySet();
   private final Set<UUID> dkc = ConcurrentHashMap.newKeySet();

   public tt(PracticeBotPlugin var1) {
      this.djW = Objects.requireNonNull(var1, dkd);
   }

   PracticeBotPlugin Nf() {
      return this.djW;
   }

   public void Ng() {
      if (!this.djX) {
         this.Ni();
         Bukkit.getServicesManager().register(PracticeBotApi.class, this, this.djW, ServicePriority.Normal);
         this.djX = true;
      }
   }

   public void Nh() {
      if (this.djX) {
         Bukkit.getServicesManager().unregister(PracticeBotApi.class, this);
         this.djX = false;
      }

      this.djY.clear();
      this.djZ.clear();
      this.dka.clear();
      this.dkb.forEach(var0 -> var0.completeExceptionally(new IllegalStateException(dkJ)));
      this.dkb.clear();
   }

   void Ni() {
      if (!this.djW.Bl()) {
         throw new IllegalStateException(dke);
      }
   }

   private List<uH> Nj() {
      return this.djW.BJ().Qy().stream().map(this.djW.BJ()::eS).filter(Objects::nonNull).toList();
   }

   public void ap(ud var1) {
      this.Nk();
      if (this.djW.Bl()) {
         PracticeBotHandle var2 = this.av(var1);
         Bukkit.getPluginManager().callEvent(new PracticeBotSpawnEvent(var2));
         this.aq(var1);
      }
   }

   public void e(ud var1, oi var2) {
      this.Nk();
      if (this.djW.Bl()) {
         if (this.djW.BE().g(var1)) {
            PracticeBotHandle var3 = this.as(var1);
            UUID var4 = var1.iE();
            boolean var5 = this.djZ.getOrDefault(var4, false);
            PracticeBotTargetSnapshot var6 = this.dka.remove(var4);
            if (var5) {
               if (var6 == null) {
                  var6 = this.at(var1).target();
               }

               Bukkit.getPluginManager().callEvent(new PracticeBotCombatStopEvent(var3, var6));
               this.djZ.remove(var4);
            }

            Bukkit.getPluginManager().callEvent(new PracticeBotDespawnEvent(var3, this.c(var2)));
         }
      }
   }

   public void a(ud var1, UUID var2, UUID var3, PracticeBotTargetChangeCause var4) {
      this.Nk();
      if (this.djW.Bl()) {
         Bukkit.getPluginManager()
            .callEvent(new PracticeBotTargetChangeEvent(this.av(var1), tr.av(var2), tr.av(var3), var4 == null ? PracticeBotTargetChangeCause.UNKNOWN : var4));
      }
   }

   public void a(ud var1, String var2, String var3, PracticeBotTemplateApplyCause var4) {
      this.Nk();
      if (this.djW.Bl()) {
         Bukkit.getPluginManager()
            .callEvent(new PracticeBotTemplateApplyEvent(this.av(var1), this.eG(var2), this.eG(var3), var4 == null ? PracticeBotTemplateApplyCause.API : var4));
      }
   }

   public void h(ud var1, UUID var2) {
      this.Nk();
      if (this.djW.Bl()) {
         if (this.djW.BE().g(var1)) {
            Bukkit.getPluginManager().callEvent(new PracticeBotDeathEvent(this.av(var1), var2));
         }
      }
   }

   public void i(ud var1, UUID var2) {
      this.Nk();
      if (this.djW.Bl()) {
         if (this.djW.BE().g(var1)) {
            Bukkit.getPluginManager().callEvent(new PracticeBotKillEvent(this.av(var1), var2));
         }
      }
   }

   public void aq(ud var1) {
      this.Nk();
      if (this.djW.Bl()) {
         nM var2 = this.aw(var1);
         PracticeBotStateSnapshot var3 = this.at(var1);
         boolean var4 = this.g(var1, var2);
         boolean var5 = this.djZ.getOrDefault(var3.npcUuid(), false);
         if (var4 != var5) {
            PracticeBotHandle var6 = this.av(var1);
            if (var4) {
               if (var3.target() != null) {
                  this.dka.put(var3.npcUuid(), var3.target());
               }

               Bukkit.getPluginManager().callEvent(new PracticeBotCombatStartEvent(var6, var3.target()));
            } else {
               PracticeBotTargetSnapshot var7 = this.dka.remove(var3.npcUuid());
               Bukkit.getPluginManager().callEvent(new PracticeBotCombatStopEvent(var6, var7 != null ? var7 : var3.target()));
            }

            if (var4) {
               this.djZ.put(var3.npcUuid(), true);
            } else {
               this.djZ.remove(var3.npcUuid());
            }
         } else {
            if (var4 && var3.target() != null) {
               this.dka.put(var3.npcUuid(), var3.target());
            } else if (!var4) {
               this.dka.remove(var3.npcUuid());
            }
         }
      }
   }

   public void ar(ud var1) {
      this.djY.remove(var1.iE());
      this.djZ.remove(var1.iE());
      this.dka.remove(var1.iE());
   }

   boolean g(ud var1, nM var2) {
      if (var1 == null || var2 == null || !var1.nv() || !(var1.jw() instanceof Player var3 && !var3.isDead())) {
         return false;
      } else if (var2.tO() || var2.wP() || var2.us() && var2.uv() || var2.ut() && var2.uQ() || var2.uu() && var2.vy()) {
         Player var5 = var2.tJ();
         return nM.al(var5) && var5.getWorld().getUID().equals(var3.getWorld().getUID());
      } else {
         return false;
      }
   }

   @Override
   public String getApiVersion() {
      this.Ni();
      return dkf;
   }

   @Override
   public Optional<PracticeBotHandle> getBotByNpcUuid(UUID var1) {
      this.Nk();
      this.Ni();
      if (var1 != null && this.djW.Br()) {
         ud var2 = uk.Oa().getByUniqueId(var1);
         return this.au(var2) ? Optional.of(this.as(var2)) : Optional.empty();
      } else {
         return Optional.empty();
      }
   }

   @Override
   public Optional<PracticeBotHandle> getBotByEntityUuid(UUID var1) {
      this.Nk();
      this.Ni();
      if (var1 != null && this.djW.Br()) {
         Entity var2 = Bukkit.getEntity(var1);
         if (var2 == null) {
            return Optional.empty();
         } else {
            ud var3 = uk.Oa().at(var2);
            return this.au(var3) ? Optional.of(this.as(var3)) : Optional.empty();
         }
      } else {
         return Optional.empty();
      }
   }

   @Override
   public List<PracticeBotHandle> getActiveBots() {
      this.Nk();
      this.Ni();
      return !this.djW.Br() ? List.of() : this.Nl().stream().map(this::as).toList();
   }

   @Override
   public Optional<BotTemplateView> getTemplate(String var1) {
      this.Nk();
      this.Ni();
      return Optional.ofNullable(this.eG(var1));
   }

   @Override
   public List<BotTemplateView> getTemplates() {
      this.Nk();
      this.Ni();
      return this.Nj().stream().map(tr::b).toList();
   }

   @Override
   public Optional<MaceSettingsSnapshot> getTemplateMaceSettings(String var1) {
      this.Nk();
      this.Ni();
      if (var1 != null && !var1.isBlank()) {
         uH var2 = this.eH(var1);
         return var2 != null && var2.tp() == nN.MACE ? Optional.of(tr.a(var2.OR())) : Optional.empty();
      } else {
         return Optional.empty();
      }
   }

   @Override
   public Optional<CartSettingsSnapshot> getTemplateCartSettings(String var1) {
      this.Nk();
      this.Ni();
      if (var1 != null && !var1.isBlank()) {
         uH var2 = this.eH(var1);
         return var2 != null && var2.tp() == nN.CART ? Optional.of(tr.a(var2.OS())) : Optional.empty();
      } else {
         return Optional.empty();
      }
   }

   @Override
   public Optional<UhcSettingsSnapshot> getTemplateUhcSettings(String var1) {
      this.Nk();
      this.Ni();
      if (var1 != null && !var1.isBlank()) {
         uH var2 = this.eH(var1);
         return var2 != null && var2.tp() == nN.UHC ? Optional.of(tr.a(var2.OT())) : Optional.empty();
      } else {
         return Optional.empty();
      }
   }

   @Override
   public PracticeBotHandle spawnBot(BotSpawnRequest var1) {
      this.Nk();
      this.Ni();
      Objects.requireNonNull(var1, dkg);
      this.Nm();
      uH var2 = this.eF(var1.templateKey());
      this.ao(var1.spawnLocation());
      this.a(var2, var1.targetEntityUuid());
      Player var3 = var1.targetEntityUuid() == null ? null : this.bc(var1.targetEntityUuid());
      ud var4 = this.djW.BE().a(var2, var1.spawnLocation(), var3);
      if (var4 == null) {
         throw new IllegalStateException(dkh);
      } else {
         return this.as(var4);
      }
   }

   @Override
   public boolean despawnBot(UUID var1) {
      this.Nk();
      this.Ni();
      this.Nm();
      Optional var2 = this.getBotByNpcUuid(var1);
      var2.ifPresent(PracticeBotHandle::despawn);
      return var2.isPresent();
   }

   @Override
   public PracticeBotHandle applyTemplate(UUID var1, String var2, UUID var3) {
      this.Nk();
      this.Ni();
      this.Nm();
      ud var4 = this.ba(var1);
      uH var5 = this.eF(var2);
      this.a(var5, var3);
      UUID var6 = var3 == null ? null : this.bc(var3).getUniqueId();
      if (var4.nv() && var4.jw() != null && var6 != null && var6.equals(var4.jw().getUniqueId())) {
         throw new IllegalArgumentException(dki);
      } else {
         boolean var7 = this.djW.BE().a(var4, var5, var6);
         if (!var7) {
            throw new IllegalStateException(dkj);
         } else {
            return this.av(var4);
         }
      }
   }

   @Override
   public PracticeBotHandle updateCpvpSettings(UUID var1, CpvpSettingsUpdateRequest var2) {
      this.Nk();
      this.Ni();
      Objects.requireNonNull(var2, dkg);
      ud var3 = this.az(var1);
      nM var4 = this.aw(var3);
      if (!var4.wP()) {
         throw new IllegalStateException(dkk);
      } else {
         if (var2.hasChanges()) {
            qQ var5 = var4.wQ();
            boolean[] var6 = new boolean[]{false};
            var2.anchoringModeOptional().ifPresent(var2x -> {
               var5.M(var2x);
               var6[0] = true;
            });
            var2.lowHpCrystalLethalReserveOptional().ifPresent(var2x -> {
               var5.ak(var2x);
               var6[0] = true;
            });
            if (var3.nv() && var3.jw() instanceof Player var7 && var6[0]) {
               this.djW.Bv().r(var7, var4);
            }
         }

         return this.av(var3);
      }
   }

   @Override
   public MaceSettingsSnapshot getMaceSettings(UUID var1) {
      this.Nk();
      this.Ni();
      ud var2 = this.az(var1);
      nM var3 = this.ax(var2);
      return tr.z(var3);
   }

   @Override
   public PracticeBotHandle updateMaceSettings(UUID var1, MaceSettingsUpdateRequest var2) {
      this.Nk();
      this.Ni();
      Objects.requireNonNull(var2, dkg);
      ud var3 = this.az(var1);
      nM var4 = this.ax(var3);
      if (!var2.hasChanges()) {
         return this.av(var3);
      } else {
         boolean var5 = var4.uv();
         boolean var6 = var4.uG();
         boolean var7 = var4.uw();
         var2.enabledOptional().ifPresent(var4::bq);
         var2.skillLevelOptional().ifPresent(var4::aO);
         var2.aggressionOptional().ifPresent(var4::aP);
         var2.aimSuccessChancePercentOptional().ifPresent(var4::aQ);
         var2.stunSlamSuccessChancePercentOptional().ifPresent(var4::aR);
         var2.breachSwapSuccessChancePercentOptional().ifPresent(var4::aS);
         var2.pearlWindSuccessChancePercentOptional().ifPresent(var4::aT);
         var2.useGroundPopOptional().ifPresent(var4::bs);
         var2.usePearlsOptional().ifPresent(var4::bt);
         var2.useElytraOptional().ifPresent(var4::bu);
         var2.useShieldDefenseOptional().ifPresent(var4::bv);
         var2.useCounterSlamOptional().ifPresent(var4::bw);
         var2.useGapplesOptional().ifPresent(var4::bx);
         var2.usePotionsOptional().ifPresent(var4::by);
         var2.useAxeDisableOptional().ifPresent(var4::bz);
         var2.useBreachSwapOptional().ifPresent(var4::c0);
         var2.useWindBurstChainOptional().ifPresent(var4::c1);
         var2.aerialLandingChancePercentOptional().ifPresent(var4::aU);
         var2.elytraUnbreakingThreeOptional().ifPresent(var4::br);
         if (var3.nv() && var3.jw() instanceof Player var8 && this.djW.Bx() != null) {
            if (!var4.uv()) {
               this.djW.Bx().p(var3, var8, var4);
            } else if (!var5 || var6 && !var4.uG()) {
               this.djW.Bx().v(var8, var4);
            }

            if (!var5 || var7 != var4.uw()) {
               this.djW.Bx().u(var8, var4);
            }
         }

         this.aq(var3);
         return this.av(var3);
      }
   }

   @Override
   public CartSettingsSnapshot getCartSettings(UUID var1) {
      this.Nk();
      this.Ni();
      ud var2 = this.az(var1);
      return tr.ab(this.ay(var2));
   }

   @Override
   public PracticeBotHandle updateCartSettings(UUID var1, CartSettingsUpdateRequest var2) {
      this.Nk();
      this.Ni();
      Objects.requireNonNull(var2, dkg);
      ud var3 = this.az(var1);
      nM var4 = this.ay(var3);
      if (!var2.hasChanges()) {
         return this.av(var3);
      } else {
         boolean var5 = var4.uQ();
         boolean var6 = var4.vt();
         var2.enabledOptional().ifPresent(var4::d1);
         var2.skillLevelOptional().ifPresent(var4::aV);
         var2.aggressionOptional().ifPresent(var4::aW);
         var2.placeSuccessChancePercentOptional().ifPresent(var4::aX);
         var2.igniteTimingSuccessChancePercentOptional().ifPresent(var4::aY);
         var2.useChainCartOptional().ifPresent(var4::k1);
         var2.useGapplesOptional().ifPresent(var4::f0);
         var2.useMeleePressureOptional().ifPresent(var4::f1);
         var2.useObsidianPlatformOptional().ifPresent(var4::g0);
         var2.defensiveAwarenessOptional().ifPresent(var4::g1);
         var2.usePreCartOptional().ifPresent(var4::h0);
         var2.usePreRailOptional().ifPresent(var4::h1);
         var2.useInstaCartOptional().ifPresent(var4::i0);
         var2.useCrossbowOptional().ifPresent(var4::i1);
         var2.useBlockCartOptional().ifPresent(var4::j1);
         var2.useLedgeCartOptional().ifPresent(var4::k0);
         var2.preCartFrequencyPercentOptional().ifPresent(var4::aZ);
         var2.preRailFrequencyPercentOptional().ifPresent(var4::bA);
         var2.instaCartFrequencyPercentOptional().ifPresent(var4::bB);
         var2.crossbowFrequencyPercentOptional().ifPresent(var4::bC);
         var2.pearlCartFrequencyPercentOptional().ifPresent(var4::bD);
         var2.blockCartFrequencyPercentOptional().ifPresent(var4::bE);
         var2.ledgeCartFrequencyPercentOptional().ifPresent(var4::bF);
         var2.chainCartFrequencyPercentOptional().ifPresent(var4::bG);
         var2.defensiveAwarenessPercentOptional().ifPresent(var4::bH);
         var2.infiniteInventoryOptional().ifPresent(var4::l0);
         var2.adaptiveMindGamesOptional().ifPresent(var4::l1);
         var2.humanizationPercentOptional().ifPresent(var4::bI);
         var2.usePearlCartOptional().ifPresent(var4::j0);
         var2.usePearlsOptional().ifPresent(var4::e1);
         var4.cf(Math.min(2, var4.uS()));
         if (this.djW.Bz() != null) {
            if (!var4.uQ()) {
               if (var3.nv() && var3.jw() instanceof Player var8) {
                  this.djW.Bz().i(var3, var8, var4);
               }
            } else if (var3.nv() && var3.jw() instanceof Player var7) {
               if (!var5) {
                  this.djW.Bz().i(var7, var4);
               }

               if (!var5 || var6 != var4.vt()) {
                  this.djW.Bz().h(var7, var4);
               }
            }
         }

         this.aq(var3);
         return this.av(var3);
      }
   }

   @Override
   public UhcSettingsSnapshot getUhcSettings(UUID var1) {
      this.Nk();
      this.Ni();
      ud var2 = this.az(var1);
      nM var3 = this.az(var2);
      return tr.aa(var3);
   }

   @Override
   public PracticeBotHandle updateUhcSettings(UUID var1, UhcSettingsUpdateRequest var2) {
      this.Nk();
      this.Ni();
      Objects.requireNonNull(var2, dkg);
      ud var3 = this.az(var1);
      nM var4 = this.az(var3);
      if (!var2.hasChanges()) {
         return this.av(var3);
      } else {
         boolean var5 = var4.vy();
         var2.enabledOptional().ifPresent(var4::m0);
         var2.skillLevelOptional().ifPresent(var4::bL);
         var2.aggressionOptional().ifPresent(var4::bM);
         var2.bowAccuracyPercentOptional().ifPresent(var4::bN);
         var2.useBowOptional().ifPresent(var4::m1);
         var2.useCrossbowOptional().ifPresent(var4::n0);
         var2.useLavaOptional().ifPresent(var4::n1);
         var2.useWaterOptional().ifPresent(var4::o0);
         var2.useWebsOptional().ifPresent(var4::o1);
         var2.useGapplesOptional().ifPresent(var4::p0);
         var2.useShieldStunOptional().ifPresent(var4::q0);
         var2.useAxeDisableOptional().ifPresent(var4::p1);
         var2.webTrapFrequencyPercentOptional().ifPresent(var4::bO);
         var2.webLavaComboFrequencyPercentOptional().ifPresent(var4::bP);
         var2.fullBoxFrequencyPercentOptional().ifPresent(var1x -> var4.bQ(0));
         var2.meleeAccuracyPercentOptional().ifPresent(var4::bR);
         var2.rangedFrequencyPercentOptional().ifPresent(var4::bS);
         var2.adaptiveMindGamesOptional().ifPresent(var4::q1);
         var2.useShieldDefenseOptional().ifPresent(var4::r0);
         var2.infiniteInventoryOptional().ifPresent(var4::r1);
         var2.rageEnabledOptional().ifPresent(var4::s0);
         var4.cf(Math.min(2, var4.vA()));
         if (this.djW.BB() != null) {
            if (!var4.vy()) {
               if (var3.nv() && var3.jw() instanceof Player var7) {
                  this.djW.BB().s(var3, var7, var4);
               } else {
                  this.djW.BB().cw(var3.mY());
               }
            } else if (!var5 && var3.nv() && var3.jw() instanceof Player var6) {
               this.djW.BB().as(var6, var4);
            }
         }

         this.aq(var3);
         return this.av(var3);
      }
   }

   PracticeBotHandle as(ud var1) {
      this.Ni();
      return new tq(this, var1.iE());
   }

   PracticeBotStateSnapshot at(ud var1) {
      this.Ni();
      nM var2 = this.aw(var1);
      return tr.a(this, var1, var2);
   }

   CompletableFuture<PracticeBotInventorySnapshot> aw(UUID var1) {
      this.Ni();
      return this.a(var1, (var1x, var2, var3) -> this.a(var2.getInventory(), var3));
   }

   CompletableFuture<PracticeBotInventorySnapshot> a(UUID var1, PracticeBotInventoryUpdateRequest var2) {
      this.Ni();
      Objects.requireNonNull(var2, dkg);
      return !var2.hasChanges() ? CompletableFuture.failedFuture(new IllegalArgumentException(dkl)) : this.a(var1, (var2x, var3, var4) -> {
         this.djW.BE().b(var2x, var3, var4);
         PlayerInventory var5 = var3.getInventory();
         if (var2.clearStorage()) {
            var5.setStorageContents(new ItemStack[36]);
         }

         if (var2.clearArmor()) {
            var5.setArmorContents(new ItemStack[4]);
         }

         for (Entry var7 : var2.storageItems().entrySet()) {
            var5.setItem((Integer)var7.getKey(), (ItemStack)var7.getValue());
         }

         if (var2.helmetSet()) {
            var5.setHelmet(var2.helmet());
         }

         if (var2.chestplateSet()) {
            var5.setChestplate(var2.chestplate());
         }

         if (var2.leggingsSet()) {
            var5.setLeggings(var2.leggings());
         }

         if (var2.bootsSet()) {
            var5.setBoots(var2.boots());
         }

         if (var2.offHandSet()) {
            var5.setItemInOffHand(var2.offHand());
         }

         if (var2.heldHotbarSlot() != null) {
            var5.setHeldItemSlot(var2.heldHotbarSlot());
         }

         this.djW.BE().Cn().at(var3);
         var3.updateInventory();
         return this.a(var5, var4);
      });
   }

   CompletableFuture<PracticeBotInventorySnapshot> ax(UUID var1) {
      this.Ni();
      return this.a(var1, (var1x, var2, var3) -> {
         this.djW.BE().c(var1x, var2, var3);
         var2.updateInventory();
         return this.a(var2.getInventory(), var3);
      });
   }

   CompletableFuture<Boolean> a(UUID var1, Location var2) {
      Location var3;
      try {
         var3 = an(var2);
      } catch (RuntimeException var5) {
         return CompletableFuture.failedFuture(var5);
      }

      if (!this.dkc.add(var1)) {
         return CompletableFuture.failedFuture(new IllegalStateException(dkm));
      } else {
         CompletableFuture var4 = new CompletableFuture();
         this.dkb.add(var4);
         var4.whenComplete((var3x, var4x) -> {
            this.dkb.remove(var4);
            this.dkc.remove(var1);
         });
         this.<Object>a(var1, (var4x, var5x, var6) -> {
            if (var4.isDone()) {
               return null;
            } else {
               var4x.NX().cancelNavigation();
               Location var7 = var6.uc() ? var6.wV() : null;
               boolean var8 = var6.uc();
               if (var8) {
                  var6.y(var3);
               }

               try {
                  var5x.teleportAsync(var3).whenComplete((var8x, var9) -> {
                     try {
                        this.djW.BD().b(var5x, () -> {
                           try {
                              if (var4.isDone()) {
                                 return;
                              }

                              if (this.djW.BE().y(var1) != var4x || var4x.jw() != var5x || !var4x.nv() || !var5x.isValid()) {
                                 var4.completeExceptionally(new IllegalStateException(dkr));
                                 return;
                              }

                              if (var9 == null && Boolean.TRUE.equals(var8x)) {
                                 var5x.setVelocity(new Vector());
                                 var5x.setFallDistance(0.0F);
                                 if (var6.uc()) {
                                    var6.y(var5x.getLocation());
                                 }

                                 var4.complete(true);
                              } else {
                                 if (var8 && var6.uc()) {
                                    if (var7 == null) {
                                       var6.wW();
                                    } else {
                                       var6.y(var7);
                                    }
                                 }

                                 if (var9 != null) {
                                    var4.completeExceptionally(var9);
                                 } else {
                                    var4.complete(false);
                                 }
                              }
                           } catch (Throwable var11x) {
                              var4.completeExceptionally(var11x);
                           }
                        }, () -> var4.completeExceptionally(new IllegalStateException(dkr)));
                     } catch (Throwable var11) {
                        var4.completeExceptionally(var11);
                     }
                  });
                  return null;
               } catch (Throwable var10) {
                  if (var8 && var6.uc()) {
                     if (var7 == null) {
                        var6.wW();
                     } else {
                        var6.y(var7);
                     }
                  }

                  throw var10;
               }
            }
         }).whenComplete((var1x, var2x) -> {
            if (var2x != null) {
               var4.completeExceptionally(var2x);
            }
         });
         return var4.copy();
      }
   }

   static Location an(Location var0) {
      Location var1 = Objects.requireNonNull(var0, dkn).clone();
      var1.checkFinite();
      if (var1.getWorld() == null) {
         throw new IllegalArgumentException(dko);
      } else {
         return var1;
      }
   }

   private <T> CompletableFuture<T> a(UUID var1, tv<T> var2) {
      Objects.requireNonNull(var1, dkp);
      CompletableFuture var3 = new CompletableFuture();
      this.dkb.add(var3);
      var3.whenComplete((var2x, var3x) -> this.dkb.remove(var3));
      if (this.djW.isEnabled() && this.djW.Br()) {
         ud var4 = this.djW.BE().y(var1);
         if (var4 != null && var4.nv() && var4.jw() instanceof Player var5) {
            try {
               this.djW.BD().b(var5, () -> {
                  try {
                     this.Ni();
                     ud var6 = this.djW.BE().y(var1);
                     if (var6 != var4 || !var4.nv() || var4.jw() != var5 || !var5.isValid()) {
                        throw new IllegalStateException(dkr);
                     }

                     var3.complete(var2.apply(var4, var5, this.aw(var4)));
                  } catch (Throwable var7x) {
                     var3.completeExceptionally(var7x);
                  }
               }, () -> var3.completeExceptionally(new IllegalStateException(dkr)));
            } catch (Throwable var7) {
               var3.completeExceptionally(var7);
            }

            return var3;
         } else {
            var3.completeExceptionally(new IllegalStateException(dkr));
            return var3;
         }
      } else {
         var3.completeExceptionally(new IllegalStateException(dkq));
         return var3;
      }
   }

   private PracticeBotInventorySnapshot a(PlayerInventory var1, nM var2) {
      ItemStack[] var3 = var1.getStorageContents();
      ArrayList var4 = new ArrayList(36);

      for (int var5 = 0; var5 < 36; var5++) {
         var4.add(var5 < var3.length ? var3[var5] : null);
      }

      return new PracticeBotInventorySnapshot(
         var4, var1.getHelmet(), var1.getChestplate(), var1.getLeggings(), var1.getBoots(), var1.getItemInOffHand(), var1.getHeldItemSlot(), var2.tU()
      );
   }

   PracticeBotMetadataValue a(UUID var1, NamespacedKey var2) {
      this.Ni();
      Map var3 = this.djY.get(var1);
      return var3 == null ? null : (PracticeBotMetadataValue)var3.get(var2);
   }

   Map<NamespacedKey, PracticeBotMetadataValue> ay(UUID var1) {
      this.Ni();
      Map var2 = this.djY.get(var1);
      return var2 != null && !var2.isEmpty() ? Map.copyOf(var2) : Map.of();
   }

   void a(UUID var1, NamespacedKey var2, PracticeBotMetadataType var3, Object var4) {
      this.Nk();
      this.Ni();
      this.az(var1);
      Objects.requireNonNull(var2, dks);
      Objects.requireNonNull(var3, dkt);
      this.a(var3, var4);
      this.djY.computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>()).put(var2, new PracticeBotMetadataValue(var3, var4));
   }

   void b(UUID var1, NamespacedKey var2) {
      this.Nk();
      this.Ni();
      this.az(var1);
      Objects.requireNonNull(var2, dks);
      Map var3 = this.djY.get(var1);
      if (var3 != null) {
         var3.remove(var2);
         if (var3.isEmpty()) {
            this.djY.remove(var1);
         }
      }
   }

   ud az(UUID var1) {
      this.Ni();
      ud var2 = this.ba(var1);
      if (!this.djW.BE().g(var2)) {
         throw new IllegalStateException(dku);
      } else {
         return var2;
      }
   }

   ud ba(UUID var1) {
      this.Nk();
      this.Ni();
      this.Nm();
      Objects.requireNonNull(var1, dkp);
      ud var2 = uk.Oa().getByUniqueId(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("No PracticeBot NPC exists with UUID " + var1 + ".");
      } else {
         return var2;
      }
   }

   void Nk() {
      if (!Bukkit.isPrimaryThread()) {
         throw new IllegalStateException(dkv);
      }
   }

   private List<ud> Nl() {
      if (!this.djW.Bl()) {
         return List.of();
      } else {
         return !this.djW.Br() ? List.of() : this.djW.BE().Cp();
      }
   }

   private boolean au(ud var1) {
      return this.djW.BE().h(var1);
   }

   private void Nm() {
      this.Ni();
      if (!this.djW.Br()) {
         throw new IllegalStateException(dkw);
      }
   }

   private PracticeBotHandle av(ud var1) {
      if (!this.djW.BE().g(var1)) {
         throw new IllegalStateException(dku);
      } else {
         return this.as(var1);
      }
   }

   private nM aw(ud var1) {
      nM var2 = var1.ah(nM.class);
      if (var2 == null) {
         throw new IllegalStateException(dkx);
      } else {
         return var2;
      }
   }

   private nM ax(ud var1) {
      nM var2 = this.aw(var1);
      if (!var2.us()) {
         throw new IllegalStateException(dky);
      } else {
         return var2;
      }
   }

   private nM ay(ud var1) {
      nM var2 = this.aw(var1);
      if (!var2.ut()) {
         throw new IllegalStateException(dkz);
      } else {
         return var2;
      }
   }

   private nM az(ud var1) {
      nM var2 = this.aw(var1);
      if (!var2.uu()) {
         throw new IllegalStateException(dkA);
      } else {
         return var2;
      }
   }

   private uH eF(String var1) {
      Objects.requireNonNull(var1, dkB);
      uH var2 = this.eH(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Unknown PracticeBot template: " + var1);
      } else {
         return var2;
      }
   }

   private BotTemplateView eG(String var1) {
      if (var1 != null && !var1.isBlank()) {
         uH var2 = this.eH(var1);
         return tr.b(var2);
      } else {
         return null;
      }
   }

   private uH eH(String var1) {
      uH var2 = this.djW.BJ().eS(var1);
      return var2 != null
         ? var2
         : this.Nj()
            .stream()
            .filter(var1x -> var1x.jx().equalsIgnoreCase(var1) || var1x.iA() != null && var1x.iA().equalsIgnoreCase(var1))
            .findFirst()
            .orElse(null);
   }

   private void a(uH var1, UUID var2) {
      uR var3 = var1.OI();
      if (var3 == uR.REQUIRED && var2 == null) {
         throw new IllegalArgumentException(dkC);
      } else if ((var3 == uR.NONE || var3 == uR.BOT) && var2 != null) {
         throw new IllegalArgumentException(dkD);
      } else {
         if (var2 != null) {
            this.bc(var2);
         }
      }
   }

   UUID bb(UUID var1) {
      return this.bc(var1).getUniqueId();
   }

   private Player bc(UUID var1) {
      Player var2 = Bukkit.getPlayer(var1);
      if (var2 == null && Bukkit.getEntity(var1) instanceof Player var4) {
         var2 = var4;
      }

      if (var2 != null && nM.al(var2)) {
         return var2;
      } else {
         throw new IllegalArgumentException(dkE);
      }
   }

   private void ao(Location var1) {
      World var2 = var1.getWorld();
      if (var2 == null || Bukkit.getWorld(var2.getUID()) != var2) {
         throw new IllegalArgumentException(dkF);
      } else if (!Double.isFinite(var1.getX())
         || !Double.isFinite(var1.getY())
         || !Double.isFinite(var1.getZ())
         || !Float.isFinite(var1.getYaw())
         || !Float.isFinite(var1.getPitch())) {
         throw new IllegalArgumentException(dkG);
      } else if (var1.getY() < var2.getMinHeight() || var1.getY() >= var2.getMaxHeight()) {
         throw new IllegalArgumentException(dkH);
      } else if (!var2.getWorldBorder().isInside(var1)) {
         throw new IllegalArgumentException(dkI);
      }
   }

   private void a(PracticeBotMetadataType var1, Object var2) {
      if (!var1.supports(var2)) {
         throw new IllegalArgumentException("Metadata value does not match declared type " + var1 + ".");
      }
   }

   private PracticeBotRemovalReason c(oi var1) {
      if (var1 == null) {
         return PracticeBotRemovalReason.UNKNOWN;
      } else {
         return switch (var1) {
            case MANUAL -> PracticeBotRemovalReason.MANUAL;
            case BOT_DEATH -> PracticeBotRemovalReason.BOT_DEATH;
            case OWNER_QUIT -> PracticeBotRemovalReason.OWNER_QUIT;
            case OWNER_DEATH -> PracticeBotRemovalReason.OWNER_DEATH;
            case OWNER_WORLD_CHANGE -> PracticeBotRemovalReason.OWNER_WORLD_CHANGE;
            case TARGET_QUIT -> PracticeBotRemovalReason.TARGET_QUIT;
            case TARGET_KILLED -> PracticeBotRemovalReason.TARGET_KILLED;
            case TEMPLATE_DESPAWN -> PracticeBotRemovalReason.TEMPLATE_DESPAWN;
            case WORLD_UNLOAD -> PracticeBotRemovalReason.WORLD_UNLOAD;
            case PLUGIN_DISABLE -> PracticeBotRemovalReason.SHUTDOWN;
            case STARTUP_CLEANUP -> PracticeBotRemovalReason.CITIZENS_CLEANUP;
            case REPLACED -> PracticeBotRemovalReason.REPLACED;
         };
      }
   }
}
