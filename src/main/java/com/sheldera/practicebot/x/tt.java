/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.NamespacedKey
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.ServicePriority
 *  org.bukkit.util.Vector
 */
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
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.tq;
import com.sheldera.practicebot.x.tr;
import com.sheldera.practicebot.x.tv;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.util.Vector;

public final class tt
implements PracticeBotApi {
    private static final String djV = nL.h("YwdvthHF", -2066727704);
    private final PracticeBotPlugin djW;
    private volatile boolean djX = false;
    private final Map<UUID, ConcurrentHashMap<NamespacedKey, PracticeBotMetadataValue>> djY = new ConcurrentHashMap<UUID, ConcurrentHashMap<NamespacedKey, PracticeBotMetadataValue>>();
    private final Map<UUID, Boolean> djZ = new ConcurrentHashMap<UUID, Boolean>();
    private final Map<UUID, PracticeBotTargetSnapshot> dka = new ConcurrentHashMap<UUID, PracticeBotTargetSnapshot>();
    private final Set<CompletableFuture<?>> dkb = ConcurrentHashMap.newKeySet();
    private final Set<UUID> dkc = ConcurrentHashMap.newKeySet();
    private static final /* synthetic */ String dkd;
    private static final /* synthetic */ String dke;
    private static final /* synthetic */ String dkf;
    private static final /* synthetic */ String dkg;
    private static final /* synthetic */ String dkh;
    private static final /* synthetic */ String dki;
    private static final /* synthetic */ String dkj;
    private static final /* synthetic */ String dkk;
    private static final /* synthetic */ String dkl;
    private static final /* synthetic */ String dkm;
    private static final /* synthetic */ String dkn;
    private static final /* synthetic */ String dko;
    private static final /* synthetic */ String dkp;
    private static final /* synthetic */ String dkq;
    private static final /* synthetic */ String dkr;
    private static final /* synthetic */ String dks;
    private static final /* synthetic */ String dkt;
    private static final /* synthetic */ String dku;
    private static final /* synthetic */ String dkv;
    private static final /* synthetic */ String dkw;
    private static final /* synthetic */ String dkx;
    private static final /* synthetic */ String dky;
    private static final /* synthetic */ String dkz;
    private static final /* synthetic */ String dkA;
    private static final /* synthetic */ String dkB;
    private static final /* synthetic */ String dkC;
    private static final /* synthetic */ String dkD;
    private static final /* synthetic */ String dkE;
    private static final /* synthetic */ String dkF;
    private static final /* synthetic */ String dkG;
    private static final /* synthetic */ String dkH;
    private static final /* synthetic */ String dkI;
    private static final /* synthetic */ String dkJ;

    public tt(PracticeBotPlugin practiceBotPlugin) {
        this.djW = Objects.requireNonNull(practiceBotPlugin, dkd);
    }

    PracticeBotPlugin Nf() {
        return this.djW;
    }

    public void Ng() {
        if (this.djX) {
            return;
        }
        this.Ni();
        Bukkit.getServicesManager().register(PracticeBotApi.class, (Object)this, (Plugin)this.djW, ServicePriority.Normal);
        this.djX = true;
    }

    public void Nh() {
        if (this.djX) {
            Bukkit.getServicesManager().unregister(PracticeBotApi.class, (Object)this);
            this.djX = false;
        }
        this.djY.clear();
        this.djZ.clear();
        this.dka.clear();
        this.dkb.forEach(completableFuture -> completableFuture.completeExceptionally(new IllegalStateException(dkJ)));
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

    public void ap(ud ud2) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        PracticeBotHandle practiceBotHandle = this.av(ud2);
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotSpawnEvent(practiceBotHandle));
        this.aq(ud2);
    }

    public void e(ud ud2, oi oi2) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        if (!this.djW.BE().g(ud2)) {
            return;
        }
        PracticeBotHandle practiceBotHandle = this.as(ud2);
        UUID uUID = ud2.iE();
        boolean bl2 = this.djZ.getOrDefault(uUID, false);
        PracticeBotTargetSnapshot practiceBotTargetSnapshot = this.dka.remove(uUID);
        if (bl2) {
            if (practiceBotTargetSnapshot == null) {
                practiceBotTargetSnapshot = this.at(ud2).target();
            }
            Bukkit.getPluginManager().callEvent((Event)new PracticeBotCombatStopEvent(practiceBotHandle, practiceBotTargetSnapshot));
            this.djZ.remove(uUID);
        }
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotDespawnEvent(practiceBotHandle, this.c(oi2)));
    }

    public void a(ud ud2, UUID uUID, UUID uUID2, PracticeBotTargetChangeCause practiceBotTargetChangeCause) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotTargetChangeEvent(this.av(ud2), tr.av(uUID), tr.av(uUID2), practiceBotTargetChangeCause == null ? PracticeBotTargetChangeCause.UNKNOWN : practiceBotTargetChangeCause));
    }

    public void a(ud ud2, String string, String string2, PracticeBotTemplateApplyCause practiceBotTemplateApplyCause) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotTemplateApplyEvent(this.av(ud2), this.eG(string), this.eG(string2), practiceBotTemplateApplyCause == null ? PracticeBotTemplateApplyCause.API : practiceBotTemplateApplyCause));
    }

    public void h(ud ud2, UUID uUID) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        if (!this.djW.BE().g(ud2)) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotDeathEvent(this.av(ud2), uUID));
    }

    public void i(ud ud2, UUID uUID) {
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        if (!this.djW.BE().g(ud2)) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new PracticeBotKillEvent(this.av(ud2), uUID));
    }

    public void aq(ud ud2) {
        boolean bl2;
        this.Nk();
        if (!this.djW.Bl()) {
            return;
        }
        nM nM2 = this.aw(ud2);
        PracticeBotStateSnapshot practiceBotStateSnapshot = this.at(ud2);
        boolean bl3 = this.g(ud2, nM2);
        if (bl3 == (bl2 = this.djZ.getOrDefault(practiceBotStateSnapshot.npcUuid(), false).booleanValue())) {
            if (bl3 && practiceBotStateSnapshot.target() != null) {
                this.dka.put(practiceBotStateSnapshot.npcUuid(), practiceBotStateSnapshot.target());
            } else if (!bl3) {
                this.dka.remove(practiceBotStateSnapshot.npcUuid());
            }
            return;
        }
        PracticeBotHandle practiceBotHandle = this.av(ud2);
        if (bl3) {
            if (practiceBotStateSnapshot.target() != null) {
                this.dka.put(practiceBotStateSnapshot.npcUuid(), practiceBotStateSnapshot.target());
            }
            Bukkit.getPluginManager().callEvent((Event)new PracticeBotCombatStartEvent(practiceBotHandle, practiceBotStateSnapshot.target()));
        } else {
            PracticeBotTargetSnapshot practiceBotTargetSnapshot = this.dka.remove(practiceBotStateSnapshot.npcUuid());
            Bukkit.getPluginManager().callEvent((Event)new PracticeBotCombatStopEvent(practiceBotHandle, practiceBotTargetSnapshot != null ? practiceBotTargetSnapshot : practiceBotStateSnapshot.target()));
        }
        if (bl3) {
            this.djZ.put(practiceBotStateSnapshot.npcUuid(), true);
        } else {
            this.djZ.remove(practiceBotStateSnapshot.npcUuid());
        }
    }

    public void ar(ud ud2) {
        this.djY.remove(ud2.iE());
        this.djZ.remove(ud2.iE());
        this.dka.remove(ud2.iE());
    }

    boolean g(ud ud2, nM nM2) {
        Player player;
        Entity entity;
        if (ud2 == null || nM2 == null || !ud2.nv() || !((entity = ud2.jw()) instanceof Player) || (player = (Player)entity).isDead()) {
            return false;
        }
        if (!(nM2.tO() || nM2.wP() || nM2.us() && nM2.uv() || nM2.ut() && nM2.uQ() || nM2.uu() && nM2.vy())) {
            return false;
        }
        entity = nM2.tJ();
        return nM.al((Player)entity) && entity.getWorld().getUID().equals(player.getWorld().getUID());
    }

    @Override
    public String getApiVersion() {
        this.Ni();
        return dkf;
    }

    @Override
    public Optional<PracticeBotHandle> getBotByNpcUuid(UUID uUID) {
        this.Nk();
        this.Ni();
        if (uUID == null || !this.djW.Br()) {
            return Optional.empty();
        }
        ud ud2 = uk.Oa().getByUniqueId(uUID);
        return this.au(ud2) ? Optional.of(this.as(ud2)) : Optional.empty();
    }

    @Override
    public Optional<PracticeBotHandle> getBotByEntityUuid(UUID uUID) {
        this.Nk();
        this.Ni();
        if (uUID == null || !this.djW.Br()) {
            return Optional.empty();
        }
        Entity entity = Bukkit.getEntity((UUID)uUID);
        if (entity == null) {
            return Optional.empty();
        }
        ud ud2 = uk.Oa().at(entity);
        return this.au(ud2) ? Optional.of(this.as(ud2)) : Optional.empty();
    }

    @Override
    public List<PracticeBotHandle> getActiveBots() {
        this.Nk();
        this.Ni();
        if (!this.djW.Br()) {
            return List.of();
        }
        return this.Nl().stream().map(this::as).toList();
    }

    @Override
    public Optional<BotTemplateView> getTemplate(String string) {
        this.Nk();
        this.Ni();
        return Optional.ofNullable(this.eG(string));
    }

    @Override
    public List<BotTemplateView> getTemplates() {
        this.Nk();
        this.Ni();
        return this.Nj().stream().map(tr::b).toList();
    }

    @Override
    public Optional<MaceSettingsSnapshot> getTemplateMaceSettings(String string) {
        this.Nk();
        this.Ni();
        if (string == null || string.isBlank()) {
            return Optional.empty();
        }
        uH uH2 = this.eH(string);
        if (uH2 == null || uH2.tp() != nN.MACE) {
            return Optional.empty();
        }
        return Optional.of(tr.a(uH2.OR()));
    }

    @Override
    public Optional<CartSettingsSnapshot> getTemplateCartSettings(String string) {
        this.Nk();
        this.Ni();
        if (string == null || string.isBlank()) {
            return Optional.empty();
        }
        uH uH2 = this.eH(string);
        if (uH2 == null || uH2.tp() != nN.CART) {
            return Optional.empty();
        }
        return Optional.of(tr.a(uH2.OS()));
    }

    @Override
    public Optional<UhcSettingsSnapshot> getTemplateUhcSettings(String string) {
        this.Nk();
        this.Ni();
        if (string == null || string.isBlank()) {
            return Optional.empty();
        }
        uH uH2 = this.eH(string);
        if (uH2 == null || uH2.tp() != nN.UHC) {
            return Optional.empty();
        }
        return Optional.of(tr.a(uH2.OT()));
    }

    @Override
    public PracticeBotHandle spawnBot(BotSpawnRequest botSpawnRequest) {
        this.Nk();
        this.Ni();
        Objects.requireNonNull(botSpawnRequest, dkg);
        this.Nm();
        uH uH2 = this.eF(botSpawnRequest.templateKey());
        this.ao(botSpawnRequest.spawnLocation());
        this.a(uH2, botSpawnRequest.targetEntityUuid());
        Player player = botSpawnRequest.targetEntityUuid() == null ? null : this.bc(botSpawnRequest.targetEntityUuid());
        ud ud2 = this.djW.BE().a(uH2, botSpawnRequest.spawnLocation(), player);
        if (ud2 == null) {
            throw new IllegalStateException(dkh);
        }
        return this.as(ud2);
    }

    @Override
    public boolean despawnBot(UUID uUID) {
        this.Nk();
        this.Ni();
        this.Nm();
        Optional<PracticeBotHandle> optional = this.getBotByNpcUuid(uUID);
        optional.ifPresent(PracticeBotHandle::despawn);
        return optional.isPresent();
    }

    @Override
    public PracticeBotHandle applyTemplate(UUID uUID, String string, UUID uUID2) {
        UUID uUID3;
        this.Nk();
        this.Ni();
        this.Nm();
        ud ud2 = this.ba(uUID);
        uH uH2 = this.eF(string);
        this.a(uH2, uUID2);
        UUID uUID4 = uUID3 = uUID2 == null ? null : this.bc(uUID2).getUniqueId();
        if (ud2.nv() && ud2.jw() != null && uUID3 != null && uUID3.equals(ud2.jw().getUniqueId())) {
            throw new IllegalArgumentException(dki);
        }
        boolean bl2 = this.djW.BE().a(ud2, uH2, uUID3);
        if (!bl2) {
            throw new IllegalStateException(dkj);
        }
        return this.av(ud2);
    }

    @Override
    public PracticeBotHandle updateCpvpSettings(UUID uUID, CpvpSettingsUpdateRequest cpvpSettingsUpdateRequest) {
        this.Nk();
        this.Ni();
        Objects.requireNonNull(cpvpSettingsUpdateRequest, dkg);
        ud ud2 = this.az(uUID);
        nM nM2 = this.aw(ud2);
        if (!nM2.wP()) {
            throw new IllegalStateException(dkk);
        }
        if (cpvpSettingsUpdateRequest.hasChanges()) {
            Entity entity;
            qQ qQ2 = nM2.wQ();
            boolean[] blArray = new boolean[]{false};
            cpvpSettingsUpdateRequest.anchoringModeOptional().ifPresent(bl2 -> {
                qQ2.M((boolean)bl2);
                blArray[0] = true;
            });
            cpvpSettingsUpdateRequest.lowHpCrystalLethalReserveOptional().ifPresent(d2 -> {
                qQ2.ak((double)d2);
                blArray[0] = true;
            });
            if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                Player player = (Player)entity;
                if (blArray[0]) {
                    this.djW.Bv().r(player, nM2);
                }
            }
        }
        return this.av(ud2);
    }

    @Override
    public MaceSettingsSnapshot getMaceSettings(UUID uUID) {
        this.Nk();
        this.Ni();
        ud ud2 = this.az(uUID);
        nM nM2 = this.ax(ud2);
        return tr.z(nM2);
    }

    @Override
    public PracticeBotHandle updateMaceSettings(UUID uUID, MaceSettingsUpdateRequest maceSettingsUpdateRequest) {
        Entity entity;
        this.Nk();
        this.Ni();
        Objects.requireNonNull(maceSettingsUpdateRequest, dkg);
        ud ud2 = this.az(uUID);
        nM nM2 = this.ax(ud2);
        if (!maceSettingsUpdateRequest.hasChanges()) {
            return this.av(ud2);
        }
        boolean bl2 = nM2.uv();
        boolean bl3 = nM2.uG();
        boolean bl4 = nM2.uw();
        maceSettingsUpdateRequest.enabledOptional().ifPresent(nM2::bq);
        maceSettingsUpdateRequest.skillLevelOptional().ifPresent(nM2::aO);
        maceSettingsUpdateRequest.aggressionOptional().ifPresent(nM2::aP);
        maceSettingsUpdateRequest.aimSuccessChancePercentOptional().ifPresent(nM2::aQ);
        maceSettingsUpdateRequest.stunSlamSuccessChancePercentOptional().ifPresent(nM2::aR);
        maceSettingsUpdateRequest.breachSwapSuccessChancePercentOptional().ifPresent(nM2::aS);
        maceSettingsUpdateRequest.pearlWindSuccessChancePercentOptional().ifPresent(nM2::aT);
        maceSettingsUpdateRequest.useGroundPopOptional().ifPresent(nM2::bs);
        maceSettingsUpdateRequest.usePearlsOptional().ifPresent(nM2::bt);
        maceSettingsUpdateRequest.useElytraOptional().ifPresent(nM2::bu);
        maceSettingsUpdateRequest.useShieldDefenseOptional().ifPresent(nM2::bv);
        maceSettingsUpdateRequest.useCounterSlamOptional().ifPresent(nM2::bw);
        maceSettingsUpdateRequest.useGapplesOptional().ifPresent(nM2::bx);
        maceSettingsUpdateRequest.usePotionsOptional().ifPresent(nM2::by);
        maceSettingsUpdateRequest.useAxeDisableOptional().ifPresent(nM2::bz);
        maceSettingsUpdateRequest.useBreachSwapOptional().ifPresent(nM2::c0);
        maceSettingsUpdateRequest.useWindBurstChainOptional().ifPresent(nM2::c1);
        maceSettingsUpdateRequest.aerialLandingChancePercentOptional().ifPresent(nM2::aU);
        maceSettingsUpdateRequest.elytraUnbreakingThreeOptional().ifPresent(nM2::br);
        if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
            Player player = (Player)entity;
            if (this.djW.Bx() != null) {
                if (!nM2.uv()) {
                    this.djW.Bx().p(ud2, player, nM2);
                } else if (!bl2 || bl3 && !nM2.uG()) {
                    this.djW.Bx().v(player, nM2);
                }
                if (!bl2 || bl4 != nM2.uw()) {
                    this.djW.Bx().u(player, nM2);
                }
            }
        }
        this.aq(ud2);
        return this.av(ud2);
    }

    @Override
    public CartSettingsSnapshot getCartSettings(UUID uUID) {
        this.Nk();
        this.Ni();
        ud ud2 = this.az(uUID);
        return tr.ab(this.ay(ud2));
    }

    @Override
    public PracticeBotHandle updateCartSettings(UUID uUID, CartSettingsUpdateRequest cartSettingsUpdateRequest) {
        this.Nk();
        this.Ni();
        Objects.requireNonNull(cartSettingsUpdateRequest, dkg);
        ud ud2 = this.az(uUID);
        nM nM2 = this.ay(ud2);
        if (!cartSettingsUpdateRequest.hasChanges()) {
            return this.av(ud2);
        }
        boolean bl2 = nM2.uQ();
        boolean bl3 = nM2.vt();
        cartSettingsUpdateRequest.enabledOptional().ifPresent(nM2::d1);
        cartSettingsUpdateRequest.skillLevelOptional().ifPresent(nM2::aV);
        cartSettingsUpdateRequest.aggressionOptional().ifPresent(nM2::aW);
        cartSettingsUpdateRequest.placeSuccessChancePercentOptional().ifPresent(nM2::aX);
        cartSettingsUpdateRequest.igniteTimingSuccessChancePercentOptional().ifPresent(nM2::aY);
        cartSettingsUpdateRequest.useChainCartOptional().ifPresent(nM2::k1);
        cartSettingsUpdateRequest.useGapplesOptional().ifPresent(nM2::f0);
        cartSettingsUpdateRequest.useMeleePressureOptional().ifPresent(nM2::f1);
        cartSettingsUpdateRequest.useObsidianPlatformOptional().ifPresent(nM2::g0);
        cartSettingsUpdateRequest.defensiveAwarenessOptional().ifPresent(nM2::g1);
        cartSettingsUpdateRequest.usePreCartOptional().ifPresent(nM2::h0);
        cartSettingsUpdateRequest.usePreRailOptional().ifPresent(nM2::h1);
        cartSettingsUpdateRequest.useInstaCartOptional().ifPresent(nM2::i0);
        cartSettingsUpdateRequest.useCrossbowOptional().ifPresent(nM2::i1);
        cartSettingsUpdateRequest.useBlockCartOptional().ifPresent(nM2::j1);
        cartSettingsUpdateRequest.useLedgeCartOptional().ifPresent(nM2::k0);
        cartSettingsUpdateRequest.preCartFrequencyPercentOptional().ifPresent(nM2::aZ);
        cartSettingsUpdateRequest.preRailFrequencyPercentOptional().ifPresent(nM2::bA);
        cartSettingsUpdateRequest.instaCartFrequencyPercentOptional().ifPresent(nM2::bB);
        cartSettingsUpdateRequest.crossbowFrequencyPercentOptional().ifPresent(nM2::bC);
        cartSettingsUpdateRequest.pearlCartFrequencyPercentOptional().ifPresent(nM2::bD);
        cartSettingsUpdateRequest.blockCartFrequencyPercentOptional().ifPresent(nM2::bE);
        cartSettingsUpdateRequest.ledgeCartFrequencyPercentOptional().ifPresent(nM2::bF);
        cartSettingsUpdateRequest.chainCartFrequencyPercentOptional().ifPresent(nM2::bG);
        cartSettingsUpdateRequest.defensiveAwarenessPercentOptional().ifPresent(nM2::bH);
        cartSettingsUpdateRequest.infiniteInventoryOptional().ifPresent(nM2::l0);
        cartSettingsUpdateRequest.adaptiveMindGamesOptional().ifPresent(nM2::l1);
        cartSettingsUpdateRequest.humanizationPercentOptional().ifPresent(nM2::bI);
        cartSettingsUpdateRequest.usePearlCartOptional().ifPresent(nM2::j0);
        cartSettingsUpdateRequest.usePearlsOptional().ifPresent(nM2::e1);
        nM2.cf(Math.min(2, nM2.uS()));
        if (this.djW.Bz() != null) {
            Entity entity;
            if (!nM2.uQ()) {
                Entity entity2;
                if (ud2.nv() && (entity2 = ud2.jw()) instanceof Player) {
                    Player player = (Player)entity2;
                    this.djW.Bz().i(ud2, player, nM2);
                }
            } else if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                Player player = (Player)entity;
                if (!bl2) {
                    this.djW.Bz().i(player, nM2);
                }
                if (!bl2 || bl3 != nM2.vt()) {
                    this.djW.Bz().h(player, nM2);
                }
            }
        }
        this.aq(ud2);
        return this.av(ud2);
    }

    @Override
    public UhcSettingsSnapshot getUhcSettings(UUID uUID) {
        this.Nk();
        this.Ni();
        ud ud2 = this.az(uUID);
        nM nM2 = this.az(ud2);
        return tr.aa(nM2);
    }

    @Override
    public PracticeBotHandle updateUhcSettings(UUID uUID, UhcSettingsUpdateRequest uhcSettingsUpdateRequest) {
        this.Nk();
        this.Ni();
        Objects.requireNonNull(uhcSettingsUpdateRequest, dkg);
        ud ud2 = this.az(uUID);
        nM nM2 = this.az(ud2);
        if (!uhcSettingsUpdateRequest.hasChanges()) {
            return this.av(ud2);
        }
        boolean bl2 = nM2.vy();
        uhcSettingsUpdateRequest.enabledOptional().ifPresent(nM2::m0);
        uhcSettingsUpdateRequest.skillLevelOptional().ifPresent(nM2::bL);
        uhcSettingsUpdateRequest.aggressionOptional().ifPresent(nM2::bM);
        uhcSettingsUpdateRequest.bowAccuracyPercentOptional().ifPresent(nM2::bN);
        uhcSettingsUpdateRequest.useBowOptional().ifPresent(nM2::m1);
        uhcSettingsUpdateRequest.useCrossbowOptional().ifPresent(nM2::n0);
        uhcSettingsUpdateRequest.useLavaOptional().ifPresent(nM2::n1);
        uhcSettingsUpdateRequest.useWaterOptional().ifPresent(nM2::o0);
        uhcSettingsUpdateRequest.useWebsOptional().ifPresent(nM2::o1);
        uhcSettingsUpdateRequest.useGapplesOptional().ifPresent(nM2::p0);
        uhcSettingsUpdateRequest.useShieldStunOptional().ifPresent(nM2::q0);
        uhcSettingsUpdateRequest.useAxeDisableOptional().ifPresent(nM2::p1);
        uhcSettingsUpdateRequest.webTrapFrequencyPercentOptional().ifPresent(nM2::bO);
        uhcSettingsUpdateRequest.webLavaComboFrequencyPercentOptional().ifPresent(nM2::bP);
        uhcSettingsUpdateRequest.fullBoxFrequencyPercentOptional().ifPresent(n2 -> nM2.bQ(0));
        uhcSettingsUpdateRequest.meleeAccuracyPercentOptional().ifPresent(nM2::bR);
        uhcSettingsUpdateRequest.rangedFrequencyPercentOptional().ifPresent(nM2::bS);
        uhcSettingsUpdateRequest.adaptiveMindGamesOptional().ifPresent(nM2::q1);
        uhcSettingsUpdateRequest.useShieldDefenseOptional().ifPresent(nM2::r0);
        uhcSettingsUpdateRequest.infiniteInventoryOptional().ifPresent(nM2::r1);
        uhcSettingsUpdateRequest.rageEnabledOptional().ifPresent(nM2::s0);
        nM2.cf(Math.min(2, nM2.vA()));
        if (this.djW.BB() != null) {
            Entity entity;
            if (!nM2.vy()) {
                Entity entity2;
                if (ud2.nv() && (entity2 = ud2.jw()) instanceof Player) {
                    Player player = (Player)entity2;
                    this.djW.BB().s(ud2, player, nM2);
                } else {
                    this.djW.BB().cw(ud2.mY());
                }
            } else if (!bl2 && ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                Player player = (Player)entity;
                this.djW.BB().as(player, nM2);
            }
        }
        this.aq(ud2);
        return this.av(ud2);
    }

    PracticeBotHandle as(ud ud2) {
        this.Ni();
        return new tq(this, ud2.iE());
    }

    PracticeBotStateSnapshot at(ud ud2) {
        this.Ni();
        nM nM2 = this.aw(ud2);
        return tr.a(this, ud2, nM2);
    }

    CompletableFuture<PracticeBotInventorySnapshot> aw(UUID uUID) {
        this.Ni();
        return this.a(uUID, (ud ud2, Player player, nM nM2) -> this.a(player.getInventory(), nM2));
    }

    CompletableFuture<PracticeBotInventorySnapshot> a(UUID uUID, PracticeBotInventoryUpdateRequest practiceBotInventoryUpdateRequest) {
        this.Ni();
        Objects.requireNonNull(practiceBotInventoryUpdateRequest, dkg);
        if (!practiceBotInventoryUpdateRequest.hasChanges()) {
            return CompletableFuture.failedFuture(new IllegalArgumentException(dkl));
        }
        return this.a(uUID, (ud ud2, Player player, nM nM2) -> {
            this.djW.BE().b(ud2, player, nM2);
            PlayerInventory playerInventory = player.getInventory();
            if (practiceBotInventoryUpdateRequest.clearStorage()) {
                playerInventory.setStorageContents(new ItemStack[36]);
            }
            if (practiceBotInventoryUpdateRequest.clearArmor()) {
                playerInventory.setArmorContents(new ItemStack[4]);
            }
            for (Map.Entry<Integer, ItemStack> entry : practiceBotInventoryUpdateRequest.storageItems().entrySet()) {
                playerInventory.setItem(entry.getKey().intValue(), entry.getValue());
            }
            if (practiceBotInventoryUpdateRequest.helmetSet()) {
                playerInventory.setHelmet(practiceBotInventoryUpdateRequest.helmet());
            }
            if (practiceBotInventoryUpdateRequest.chestplateSet()) {
                playerInventory.setChestplate(practiceBotInventoryUpdateRequest.chestplate());
            }
            if (practiceBotInventoryUpdateRequest.leggingsSet()) {
                playerInventory.setLeggings(practiceBotInventoryUpdateRequest.leggings());
            }
            if (practiceBotInventoryUpdateRequest.bootsSet()) {
                playerInventory.setBoots(practiceBotInventoryUpdateRequest.boots());
            }
            if (practiceBotInventoryUpdateRequest.offHandSet()) {
                playerInventory.setItemInOffHand(practiceBotInventoryUpdateRequest.offHand());
            }
            if (practiceBotInventoryUpdateRequest.heldHotbarSlot() != null) {
                playerInventory.setHeldItemSlot(practiceBotInventoryUpdateRequest.heldHotbarSlot().intValue());
            }
            this.djW.BE().Cn().at(player);
            player.updateInventory();
            return this.a(playerInventory, nM2);
        });
    }

    CompletableFuture<PracticeBotInventorySnapshot> ax(UUID uUID) {
        this.Ni();
        return this.a(uUID, (ud ud2, Player player, nM nM2) -> {
            this.djW.BE().c(ud2, player, nM2);
            player.updateInventory();
            return this.a(player.getInventory(), nM2);
        });
    }

    CompletableFuture<Boolean> a(UUID uUID, Location location) {
        Location location2;
        try {
            location2 = tt.an(location);
        }
        catch (RuntimeException runtimeException) {
            return CompletableFuture.failedFuture(runtimeException);
        }
        if (!this.dkc.add(uUID)) {
            return CompletableFuture.failedFuture(new IllegalStateException(dkm));
        }
        CompletableFuture completableFuture = new CompletableFuture();
        this.dkb.add(completableFuture);
        completableFuture.whenComplete((bl2, throwable) -> {
            this.dkb.remove(completableFuture);
            this.dkc.remove(uUID);
        });
        this.a(uUID, (ud ud2, Player player, nM nM2) -> {
            if (completableFuture.isDone()) {
                return null;
            }
            ud2.NX().cancelNavigation();
            Location location2 = nM2.uc() ? nM2.wV() : null;
            boolean bl2 = nM2.uc();
            if (bl2) {
                nM2.y(location2);
            }
            try {
                player.teleportAsync(location2).whenComplete((bl3, throwable) -> {
                    try {
                        this.djW.BD().b((Entity)player, () -> {
                            try {
                                if (completableFuture.isDone()) {
                                    return;
                                }
                                if (this.djW.BE().y(uUID) != ud2 || ud2.jw() != player || !ud2.nv() || !player.isValid()) {
                                    completableFuture.completeExceptionally(new IllegalStateException(dkr));
                                    return;
                                }
                                if (throwable != null || !Boolean.TRUE.equals(bl3)) {
                                    if (bl2 && nM2.uc()) {
                                        if (location2 == null) {
                                            nM2.wW();
                                        } else {
                                            nM2.y(location2);
                                        }
                                    }
                                    if (throwable != null) {
                                        completableFuture.completeExceptionally((Throwable)throwable);
                                    } else {
                                        completableFuture.complete(false);
                                    }
                                } else {
                                    player.setVelocity(new Vector());
                                    player.setFallDistance(0.0f);
                                    if (nM2.uc()) {
                                        nM2.y(player.getLocation());
                                    }
                                    completableFuture.complete(true);
                                }
                            }
                            catch (Throwable throwable2) {
                                completableFuture.completeExceptionally(throwable2);
                            }
                        }, () -> completableFuture.completeExceptionally(new IllegalStateException(dkr)));
                    }
                    catch (Throwable throwable2) {
                        completableFuture.completeExceptionally(throwable2);
                    }
                });
            }
            catch (Throwable throwable2) {
                if (bl2 && nM2.uc()) {
                    if (location2 == null) {
                        nM2.wW();
                    } else {
                        nM2.y(location2);
                    }
                }
                throw throwable2;
            }
            return null;
        }).whenComplete((object, throwable) -> {
            if (throwable != null) {
                completableFuture.completeExceptionally((Throwable)throwable);
            }
        });
        return completableFuture.copy();
    }

    static Location an(Location location) {
        Location location2 = Objects.requireNonNull(location, dkn).clone();
        location2.checkFinite();
        if (location2.getWorld() == null) {
            throw new IllegalArgumentException(dko);
        }
        return location2;
    }

    private <T> CompletableFuture<T> a(UUID uUID, tv<T> tv2) {
        Entity entity;
        Objects.requireNonNull(uUID, dkp);
        CompletableFuture completableFuture = new CompletableFuture();
        this.dkb.add(completableFuture);
        completableFuture.whenComplete((object, throwable) -> this.dkb.remove(completableFuture));
        if (!this.djW.isEnabled() || !this.djW.Br()) {
            completableFuture.completeExceptionally(new IllegalStateException(dkq));
            return completableFuture;
        }
        ud ud2 = this.djW.BE().y(uUID);
        if (ud2 == null || !ud2.nv() || !((entity = ud2.jw()) instanceof Player)) {
            completableFuture.completeExceptionally(new IllegalStateException(dkr));
            return completableFuture;
        }
        Player player = (Player)entity;
        try {
            this.djW.BD().b((Entity)player, () -> {
                try {
                    this.Ni();
                    ud ud3 = this.djW.BE().y(uUID);
                    if (ud3 != ud2 || !ud2.nv() || ud2.jw() != player || !player.isValid()) {
                        throw new IllegalStateException(dkr);
                    }
                    completableFuture.complete(tv2.apply(ud2, player, this.aw(ud2)));
                }
                catch (Throwable throwable) {
                    completableFuture.completeExceptionally(throwable);
                }
            }, () -> completableFuture.completeExceptionally(new IllegalStateException(dkr)));
        }
        catch (Throwable throwable2) {
            completableFuture.completeExceptionally(throwable2);
        }
        return completableFuture;
    }

    private PracticeBotInventorySnapshot a(PlayerInventory playerInventory, nM nM2) {
        ItemStack[] itemStackArray = playerInventory.getStorageContents();
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>(36);
        for (int i2 = 0; i2 < 36; ++i2) {
            arrayList.add(i2 < itemStackArray.length ? itemStackArray[i2] : null);
        }
        return new PracticeBotInventorySnapshot(arrayList, playerInventory.getHelmet(), playerInventory.getChestplate(), playerInventory.getLeggings(), playerInventory.getBoots(), playerInventory.getItemInOffHand(), playerInventory.getHeldItemSlot(), nM2.tU());
    }

    PracticeBotMetadataValue a(UUID uUID, NamespacedKey namespacedKey) {
        this.Ni();
        Map map = this.djY.get(uUID);
        return map == null ? null : (PracticeBotMetadataValue)map.get(namespacedKey);
    }

    Map<NamespacedKey, PracticeBotMetadataValue> ay(UUID uUID) {
        this.Ni();
        Map map = this.djY.get(uUID);
        if (map == null || map.isEmpty()) {
            return Map.of();
        }
        return Map.copyOf(map);
    }

    void a(UUID uUID2, NamespacedKey namespacedKey, PracticeBotMetadataType practiceBotMetadataType, Object object) {
        this.Nk();
        this.Ni();
        this.az(uUID2);
        Objects.requireNonNull(namespacedKey, dks);
        Objects.requireNonNull(practiceBotMetadataType, dkt);
        this.a(practiceBotMetadataType, object);
        this.djY.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap()).put(namespacedKey, new PracticeBotMetadataValue(practiceBotMetadataType, object));
    }

    void b(UUID uUID, NamespacedKey namespacedKey) {
        this.Nk();
        this.Ni();
        this.az(uUID);
        Objects.requireNonNull(namespacedKey, dks);
        Map map = this.djY.get(uUID);
        if (map == null) {
            return;
        }
        map.remove(namespacedKey);
        if (map.isEmpty()) {
            this.djY.remove(uUID);
        }
    }

    ud az(UUID uUID) {
        this.Ni();
        ud ud2 = this.ba(uUID);
        if (!this.djW.BE().g(ud2)) {
            throw new IllegalStateException(dku);
        }
        return ud2;
    }

    ud ba(UUID uUID) {
        this.Nk();
        this.Ni();
        this.Nm();
        Objects.requireNonNull(uUID, dkp);
        ud ud2 = uk.Oa().getByUniqueId(uUID);
        if (ud2 == null) {
            throw new IllegalArgumentException("No PracticeBot NPC exists with UUID " + String.valueOf(uUID) + ".");
        }
        return ud2;
    }

    void Nk() {
        if (!Bukkit.isPrimaryThread()) {
            throw new IllegalStateException(dkv);
        }
    }

    private List<ud> Nl() {
        if (!this.djW.Bl()) {
            return List.of();
        }
        if (!this.djW.Br()) {
            return List.of();
        }
        return this.djW.BE().Cp();
    }

    private boolean au(ud ud2) {
        return this.djW.BE().h(ud2);
    }

    private void Nm() {
        this.Ni();
        if (!this.djW.Br()) {
            throw new IllegalStateException(dkw);
        }
    }

    private PracticeBotHandle av(ud ud2) {
        if (!this.djW.BE().g(ud2)) {
            throw new IllegalStateException(dku);
        }
        return this.as(ud2);
    }

    private nM aw(ud ud2) {
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            throw new IllegalStateException(dkx);
        }
        return nM2;
    }

    private nM ax(ud ud2) {
        nM nM2 = this.aw(ud2);
        if (!nM2.us()) {
            throw new IllegalStateException(dky);
        }
        return nM2;
    }

    private nM ay(ud ud2) {
        nM nM2 = this.aw(ud2);
        if (!nM2.ut()) {
            throw new IllegalStateException(dkz);
        }
        return nM2;
    }

    private nM az(ud ud2) {
        nM nM2 = this.aw(ud2);
        if (!nM2.uu()) {
            throw new IllegalStateException(dkA);
        }
        return nM2;
    }

    private uH eF(String string) {
        Objects.requireNonNull(string, dkB);
        uH uH2 = this.eH(string);
        if (uH2 == null) {
            throw new IllegalArgumentException("Unknown PracticeBot template: " + string);
        }
        return uH2;
    }

    private BotTemplateView eG(String string) {
        if (string == null || string.isBlank()) {
            return null;
        }
        uH uH2 = this.eH(string);
        return tr.b(uH2);
    }

    private uH eH(String string) {
        uH uH3 = this.djW.BJ().eS(string);
        if (uH3 != null) {
            return uH3;
        }
        return this.Nj().stream().filter(uH2 -> uH2.jx().equalsIgnoreCase(string) || uH2.iA() != null && uH2.iA().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    private void a(uH uH2, UUID uUID) {
        uR uR2 = uH2.OI();
        if (uR2 == uR.REQUIRED && uUID == null) {
            throw new IllegalArgumentException(dkC);
        }
        if ((uR2 == uR.NONE || uR2 == uR.BOT) && uUID != null) {
            throw new IllegalArgumentException(dkD);
        }
        if (uUID != null) {
            this.bc(uUID);
        }
    }

    UUID bb(UUID uUID) {
        return this.bc(uUID).getUniqueId();
    }

    private Player bc(UUID uUID) {
        Entity entity;
        Player player = Bukkit.getPlayer((UUID)uUID);
        if (player == null && (entity = Bukkit.getEntity((UUID)uUID)) instanceof Player) {
            Player player2;
            player = player2 = (Player)entity;
        }
        if (player == null || !nM.al(player)) {
            throw new IllegalArgumentException(dkE);
        }
        return player;
    }

    private void ao(Location location) {
        World world = location.getWorld();
        if (world == null || Bukkit.getWorld((UUID)world.getUID()) != world) {
            throw new IllegalArgumentException(dkF);
        }
        if (!(Double.isFinite(location.getX()) && Double.isFinite(location.getY()) && Double.isFinite(location.getZ()) && Float.isFinite(location.getYaw()) && Float.isFinite(location.getPitch()))) {
            throw new IllegalArgumentException(dkG);
        }
        if (location.getY() < (double)world.getMinHeight() || location.getY() >= (double)world.getMaxHeight()) {
            throw new IllegalArgumentException(dkH);
        }
        if (!world.getWorldBorder().isInside(location)) {
            throw new IllegalArgumentException(dkI);
        }
    }

    private void a(PracticeBotMetadataType practiceBotMetadataType, Object object) {
        if (!practiceBotMetadataType.supports(object)) {
            throw new IllegalArgumentException("Metadata value does not match declared type " + String.valueOf((Object)practiceBotMetadataType) + ".");
        }
    }

    private PracticeBotRemovalReason c(oi oi2) {
        if (oi2 == null) {
            return PracticeBotRemovalReason.UNKNOWN;
        }
        return switch (oi2) {
            default -> throw new MatchException(null, null);
            case oi.MANUAL -> PracticeBotRemovalReason.MANUAL;
            case oi.BOT_DEATH -> PracticeBotRemovalReason.BOT_DEATH;
            case oi.OWNER_QUIT -> PracticeBotRemovalReason.OWNER_QUIT;
            case oi.OWNER_DEATH -> PracticeBotRemovalReason.OWNER_DEATH;
            case oi.OWNER_WORLD_CHANGE -> PracticeBotRemovalReason.OWNER_WORLD_CHANGE;
            case oi.TARGET_QUIT -> PracticeBotRemovalReason.TARGET_QUIT;
            case oi.TARGET_KILLED -> PracticeBotRemovalReason.TARGET_KILLED;
            case oi.TEMPLATE_DESPAWN -> PracticeBotRemovalReason.TEMPLATE_DESPAWN;
            case oi.WORLD_UNLOAD -> PracticeBotRemovalReason.WORLD_UNLOAD;
            case oi.PLUGIN_DISABLE -> PracticeBotRemovalReason.SHUTDOWN;
            case oi.STARTUP_CLEANUP -> PracticeBotRemovalReason.CITIZENS_CLEANUP;
            case oi.REPLACED -> PracticeBotRemovalReason.REPLACED;
        };
    }

    static {
        dkd = nL.h("v2pG/S3e", -1043903463);
        dke = nL.h("n4FPQg/s6Q7RFRjTYosDWqSwTAI3eGABOu2C0k+Lu/j/Z23XSiEatVM2BCYDy2hg7M9KFFVjNzKwOFk=", 263749261);
        dkf = nL.h("37bTHtnM", 277478635);
        dkg = nL.h("eXlfj+eMAQ==", -645546110);
        dkh = nL.h("sycQ0h7HWay0Y2UEerX7YX73DdY+FVWrs65Fics1lMNAM2EhhkVpRteUjrPAUFXkRVutuANtiQ==", 615373307);
        dki = nL.h("hQXgXfmF6qM8wsE6nYj1guZrp60hNSVXuHJ1J6r1ASiwdOE=", -1690289996);
        dkj = nL.h("RGLAFlpran5Jvg2T74+KleWZ7vdRYpeuJVJ1y+HjyIJ+5od+y889ssZXhWXP9qZ1XgYWHMc7VEImdATyUL7d", 456005523);
        dkk = nL.h("Q5FioXaZ//AzCvFO5OkX6SEz0ZZ7fLt0xM7zq30kEgAg3y66pELGhjm/iGOh", 1701273453);
        dkl = nL.h("n+AP69pjnOjHEZaAYmCPqnJXCH6FW4lOCLggP5gJMV7aHC+4GfxLbY8klYfw", 1999110875);
        dkm = nL.h("qxk92I7kRhfFceHujpmCaxdTGaMymcMdgjpjQFxdyzQ0PKC2jGnwYfpVYQ==", 716361671);
        dkn = nL.h("t0seGJVSUnp2LAE=", -77585076);
        dko = nL.h("/2aD+IqsE7YHH385iYsVbk0TnCH11cllnxorhAhhHAtO9ybMETSx", 1273298797);
        dkp = nL.h("hUw/9xTX/Q==", 1939232826);
        dkq = nL.h("UX8Gi8yXJDOp7hWQmOcGkDZC4Gv1KyRJUA==", -584640114);
        dkr = nL.h("LBK+6CYkkm6zOhaWFw+LvhIaLNBvCyU2vEvumzD5L281VAcAeA==", -581552302);
        dks = nL.h("re4A", 753175505);
        dkt = nL.h("nbj/aA==", 2018951003);
        dku = nL.h("9gWWi0lX//XA+ENPSxkTgnhqqRAVw801vZW1y+4jClkHqHBXnlnpASy4ZMWFYGfUYYBk5KKr+Q==", 1289640579);
        dkv = nL.h("QOqY86SHWJA51s5DrS1aQ63G9/1Ed7F3w2mt1S7nnURB7NOfXOYidIbAznrWcw1TlPJTn9VPwkBS", -891414135);
        dkw = nL.h("pe/tUYqTR31/8Zx4CHkcd4rnNRcMqbqb/X5D1DuTECZNo3UxXxQZnefOrDsvu7gRzwNbvQV8/tpY", 1451867373);
        dkx = nL.h("I+SkGk5EXBX52IQ724kkA/CARS5LArIPiIVYpVM8LsZqK5PN7fwXGaaYFA==", -670297551);
        dky = nL.h("mUl7AZT2CUgclhyyMiUPo9kU6Cf1+KwhQaPszbixEb94S8KxuCR2", 1283303977);
        dkz = nL.h("LaHI5RUa9bNOkxP2Ex3STLTtdlEeaMnpNmrYkbziwkxtI1O3ZeUv", 442241498);
        dkA = nL.h("qhQNus5ryAGx0AP1saVvWGPQZWKNq5Qf/G2K/ZOWUSRWqgobiPI=", -1625187022);
        dkB = nL.h("ZWGbXUkLBvNKUsZ2912kYmk=", -1711280030);
        dkC = nL.h("4hCWkq+0m8zNGX78bkm0se/MhLp5r3U0fugzRo89cyUBW4Ah+qpo5KK4ZRo=", 18871904);
        dkD = nL.h("Jn2ZCOEw6e0uVJBteK9s3eIMuCCK5XjYDSaoxWMJHDKBzuwyXpDebL/eydkP/Y+FLSIZ6cR4kAw=", -631601395);
        dkE = nL.h("k7MwMPVQGx5gNzY93GS92UfzcL8xMH7qW/lnPILOBZHm1NOoRGZ6dCgc/DCEUtdf5leLpIkF", 1269961414);
        dkF = nL.h("/hEaTyDJERj65vH/J6A187Aask2BL7LOvQCAZsqw0+SbMggvCg==", 928645541);
        dkG = nL.h("UWDMVA1WlM51zM3frgU28UIPBWMIvcxkhlvq7/fqWLEK7GfAX2n3q8i7WK+V5tdOLnYW1NGOo3Vylj5DRUdvTgY=", -269876026);
        dkH = nL.h("RKb2G1bi6l/4/fEauRzFBqsXJ+H6iKFg8sfiQMjjlARr2dlQJ0Tiv9t3E2RUV2V2WNl4", 1560993680);
        dkI = nL.h("Z4fsNoLmhHEHt6VjeCJwOw78e/GNSIUP7U9Dx142Dqn0xeel2NkJ2NDN3A==", 328177338);
        dkJ = nL.h("i3tR5x/VDB02kyaLz5CcLNY83vTp0HCTn/1FKRsIVu3usmce0E5PuckzmccK7mK6jDE8XfaOebU68JV1iqXP41/nC8Ui9w==", 1158284050);
    }
}

