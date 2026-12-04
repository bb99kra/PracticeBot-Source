/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.Age;
import com.sheldera.nexusnpc.core.trait.Anchors;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.BatTrait;
import com.sheldera.nexusnpc.core.trait.BehaviorTrait;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.ChunkTicketTrait;
import com.sheldera.nexusnpc.core.trait.ClickRedirectTrait;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import com.sheldera.nexusnpc.core.trait.Controllable;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.DisguiseTrait;
import com.sheldera.nexusnpc.core.trait.DropsTrait;
import com.sheldera.nexusnpc.core.trait.EnderCrystalTrait;
import com.sheldera.nexusnpc.core.trait.EndermanTrait;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.GameModeTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.HorseModifiers;
import com.sheldera.nexusnpc.core.trait.ItemFrameTrait;
import com.sheldera.nexusnpc.core.trait.LeashedTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.MountTrait;
import com.sheldera.nexusnpc.core.trait.OcelotModifiers;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.PaintingTrait;
import com.sheldera.nexusnpc.core.trait.PausePathfindingTrait;
import com.sheldera.nexusnpc.core.trait.Poses;
import com.sheldera.nexusnpc.core.trait.Powered;
import com.sheldera.nexusnpc.core.trait.RabbitType;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.Saddle;
import com.sheldera.nexusnpc.core.trait.ScaledMaxHealthTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SheepTrait;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.nexusnpc.core.trait.SitTrait;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.nexusnpc.core.trait.SleepTrait;
import com.sheldera.nexusnpc.core.trait.SlimeSize;
import com.sheldera.nexusnpc.core.trait.SneakTrait;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.VillagerProfession;
import com.sheldera.nexusnpc.core.trait.WitherTrait;
import com.sheldera.nexusnpc.core.trait.WolfModifiers;
import com.sheldera.nexusnpc.core.trait.WoolColor;
import com.sheldera.nexusnpc.core.trait.text.Text;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.hk;
import com.sheldera.practicebot.x.kV;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class hj
implements TraitFactory,
Listener {
    private final List<TraitInfo> bhI = new ArrayList<TraitInfo>();
    private final ClassValue<Integer> bhJ = new hk(this);
    final AtomicInteger bhK = new AtomicInteger(0);
    private final Map<String, TraitInfo> bhL = new HashMap<String, TraitInfo>();
    private static final /* synthetic */ String bhM;
    private static final /* synthetic */ String bhN;
    private static final /* synthetic */ String bhO;

    public hj(gh gh2) {
        this.b(TraitInfo.x(Age.class));
        this.b(TraitInfo.x(ArmorStandTrait.class));
        this.b(TraitInfo.x(AttributeTrait.class));
        this.b(TraitInfo.x(Anchors.class).nV());
        this.b(TraitInfo.x(BatTrait.class));
        this.b(TraitInfo.x(BehaviorTrait.class).nV().a(BehaviorTrait.createTemplateParser()));
        this.b(TraitInfo.x(BoundingBoxTrait.class));
        this.b(TraitInfo.x(ClickRedirectTrait.class));
        this.b(TraitInfo.x(ChunkTicketTrait.class).nQ());
        this.b(TraitInfo.x(CommandTrait.class).nV());
        this.b(TraitInfo.x(Controllable.class).nV());
        this.b(TraitInfo.x(CurrentLocation.class));
        this.b(TraitInfo.x(DisguiseTrait.class).nV());
        this.b(TraitInfo.x(DropsTrait.class).nV());
        this.b(TraitInfo.x(EnderCrystalTrait.class));
        this.b(TraitInfo.x(EndermanTrait.class));
        this.b(TraitInfo.x(EntityPoseTrait.class));
        this.b(TraitInfo.x(Equipment.class));
        this.b(TraitInfo.x(FollowTrait.class).nV());
        this.b(TraitInfo.x(ForcefieldTrait.class).nV());
        this.b(TraitInfo.x(LeashedTrait.class).nV().nQ());
        this.b(TraitInfo.x(GameModeTrait.class));
        this.b(TraitInfo.x(Gravity.class));
        this.b(TraitInfo.x(HomeTrait.class).nV());
        this.b(TraitInfo.x(HorseModifiers.class));
        this.b(TraitInfo.x(HologramTrait.class).nV());
        this.b(TraitInfo.x(Inventory.class));
        this.b(TraitInfo.x(ItemFrameTrait.class));
        this.b(TraitInfo.x(LookClose.class).nV());
        this.b(TraitInfo.x(PaintingTrait.class));
        this.b(TraitInfo.x(MirrorTrait.class).nV());
        this.b(TraitInfo.x(MountTrait.class));
        this.b(TraitInfo.x(MobType.class).nQ());
        this.b(TraitInfo.x(OcelotModifiers.class));
        this.b(TraitInfo.x(Owner.class));
        this.b(TraitInfo.x(PacketNPC.class).nV());
        this.b(TraitInfo.x(PausePathfindingTrait.class).nV());
        this.b(TraitInfo.x(PlayerFilter.class).nV().l(() -> new PlayerFilter((player, entity) -> {
            if (SpigotUtil.oF()) {
                NexusCoreAPI.in().a((Entity)player, () -> player.hideEntity((Plugin)gh2, entity));
                return;
            }
            kV kV2 = lc.getPacketTracker(entity);
            if (kV2 != null) {
                kV2.unlink((Player)player);
            }
        }, (player, entity) -> {
            if (SpigotUtil.oF()) {
                NexusCoreAPI.in().a((Entity)player, () -> player.showEntity((Plugin)gh2, entity));
                return;
            }
            kV kV2 = lc.getPacketTracker(entity);
            if (kV2 != null) {
                kV2.link((Player)player);
            }
        })));
        this.b(TraitInfo.x(Poses.class).nV());
        this.b(TraitInfo.x(Powered.class));
        this.b(TraitInfo.x(RabbitType.class));
        this.b(TraitInfo.x(RotationTrait.class));
        this.b(TraitInfo.x(Saddle.class));
        this.b(TraitInfo.x(ScaledMaxHealthTrait.class));
        this.b(TraitInfo.x(ScoreboardTrait.class));
        this.b(TraitInfo.x(SitTrait.class).nV());
        this.b(TraitInfo.x(ShopTrait.class).nV().l(() -> new ShopTrait(gh2.pd())));
        this.b(TraitInfo.x(SleepTrait.class));
        this.b(TraitInfo.x(SheepTrait.class));
        this.b(TraitInfo.x(SkinLayers.class));
        this.b(TraitInfo.x(SkinTrait.class));
        this.b(TraitInfo.x(SneakTrait.class));
        this.b(TraitInfo.x(SlimeSize.class));
        this.b(TraitInfo.x(Spawned.class));
        this.b(TraitInfo.x(Text.class).nV());
        this.b(TraitInfo.x(TargetableTrait.class));
        this.b(TraitInfo.x(Waypoints.class).nV());
        this.b(TraitInfo.x(WitherTrait.class));
        this.b(TraitInfo.x(WoolColor.class));
        this.b(TraitInfo.x(WolfModifiers.class));
        this.b(TraitInfo.x(VillagerProfession.class));
    }

    @Override
    public void a(TraitInfo traitInfo) {
        this.bhI.remove(traitInfo);
        this.bhJ.remove(traitInfo.lG());
        this.bhL.values().remove(traitInfo);
    }

    @Override
    public int w(Class<? extends Trait> clazz) {
        return this.bhJ.get(clazz);
    }

    @Override
    public Collection<TraitInfo> nP() {
        return this.bhL.values();
    }

    @Override
    public TraitTemplateParser v1(String string) {
        TraitInfo traitInfo = this.bhL.get(string.toLowerCase(Locale.ROOT));
        return traitInfo == null ? null : traitInfo.nS();
    }

    @Override
    public <T extends Trait> T m(Class<T> clazz) {
        for (TraitInfo traitInfo : this.bhL.values()) {
            if (clazz != traitInfo.lG()) continue;
            return traitInfo.nX();
        }
        return null;
    }

    @Override
    public <T extends Trait> T w0(String string) {
        TraitInfo traitInfo = this.bhL.get(string.toLowerCase(Locale.ROOT));
        return traitInfo == null ? null : (T)traitInfo.nX();
    }

    @Override
    public Class<? extends Trait> w1(String string) {
        TraitInfo traitInfo = this.bhL.get(string.toLowerCase(Locale.ROOT));
        return traitInfo == null ? null : traitInfo.lG();
    }

    @EventHandler(ignoreCancelled=true)
    public void onNPCCreate(NPCCreateEvent nPCCreateEvent) {
        for (TraitInfo traitInfo : this.bhI) {
            nPCCreateEvent.getNPC().a((Trait)traitInfo.nX());
        }
    }

    @Override
    public void b(TraitInfo traitInfo) {
        Objects.requireNonNull(traitInfo, bhM);
        traitInfo.nR();
        if (this.bhL.containsKey(traitInfo.nT())) {
            throw new IllegalArgumentException(bhN + traitInfo.nT() + bhO);
        }
        this.bhL.put(traitInfo.nT(), traitInfo);
        if (traitInfo.nU()) {
            this.bhI.add(traitInfo);
        }
        traitInfo.a(NexusCoreAPI.im());
    }

    public boolean e(Trait trait) {
        return this.bhL.get(trait.getName()).nW();
    }

    static {
        bhM = nL.h("7XC9ZiA8MfUzbTw+D5xCSAwudw==", -1895005447);
        bhN = nL.h("atKHNBSId/rItNw=", 1785494563);
        bhO = nL.h("T0JtHxFwB3ImwsgEYJeZmBArQw==", -57679086);
    }
}

