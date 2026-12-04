/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Throwables
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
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
import com.sheldera.nexusnpc.api.trait.TraitLookup;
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
import com.sheldera.practicebot.x.gg;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hA;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.hc;
import com.sheldera.practicebot.x.hf;
import com.sheldera.practicebot.x.hg;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.ls;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class he
extends AbstractNPC {
    hb bgb;
    private int bgc = 1;
    private long bgd = Long.MIN_VALUE;
    private int bge;
    final hA bgf = new hA(this);
    private int bgg = 0;
    static boolean SUPPORT_ATTRIBUTES;
    private static boolean bgh;
    private static boolean bgi;
    private static boolean bgj;
    private static boolean bgk;
    private static final /* synthetic */ String bgl;
    private static final /* synthetic */ String bgm;
    private static final /* synthetic */ String bgn;
    private static final /* synthetic */ String bgo;
    private static final /* synthetic */ String bgp;
    private static final /* synthetic */ String bgq;
    private static final /* synthetic */ String bgr;
    private static final /* synthetic */ String bgs;
    private static final /* synthetic */ String bgt;
    private static final /* synthetic */ String bgu;
    private static final /* synthetic */ String bgv;
    private static final /* synthetic */ String bgw;
    private static final /* synthetic */ String bgx;
    private static final /* synthetic */ String bgy;
    private static final /* synthetic */ String bgz;
    private static final /* synthetic */ String bgA;
    private static final /* synthetic */ String bgB;
    private static final /* synthetic */ String bgC;
    private static final /* synthetic */ String bgD;
    private static final /* synthetic */ String bgE;
    private static final /* synthetic */ String bgF;
    private static final /* synthetic */ String bgG;
    private static final /* synthetic */ String bgH;
    private static final /* synthetic */ String bgI;
    private static final /* synthetic */ String bgJ;
    private static final /* synthetic */ String bgK;
    private static final /* synthetic */ String bgL;
    private static final /* synthetic */ String bgM;
    private static final /* synthetic */ String bgN;
    private static final /* synthetic */ String bgO;
    private static final /* synthetic */ String bgP;
    private static final /* synthetic */ String bgQ;
    private static final /* synthetic */ String bgR;
    private static final /* synthetic */ String bgS;
    private static final /* synthetic */ String bgT;
    private static final /* synthetic */ String bgU;
    private static final /* synthetic */ String bgV;
    private static final /* synthetic */ String bgW;
    private static final /* synthetic */ String bgX;
    private static final /* synthetic */ String bgY;

    public he(UUID uUID, int n2, String string, hb hb2, NPCRegistry nPCRegistry, NexusPlugin nexusPlugin) {
        super(uUID, n2, string, nPCRegistry, nexusPlugin);
        this.a(hb2);
    }

    @Override
    public boolean a(DespawnReason despawnReason) {
        boolean bl2;
        if (despawnReason == DespawnReason.RELOAD) {
            this.aEy.forEach(HandlerList::unregisterAll);
        }
        if (this.jw() == null && despawnReason != DespawnReason.DEATH) {
            Messaging.d(bgl, this, bgm + (Object)((Object)despawnReason));
            return true;
        }
        NPCDespawnEvent nPCDespawnEvent = new NPCDespawnEvent((NPC)this, despawnReason);
        if (despawnReason == DespawnReason.CHUNK_UNLOAD) {
            nPCDespawnEvent.setCancelled(this.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, gw.KEEP_CHUNKS_LOADED.asBoolean()));
        }
        Bukkit.getPluginManager().callEvent((Event)nPCDespawnEvent);
        if (nPCDespawnEvent.isCancelled() && despawnReason != DespawnReason.DEATH) {
            Messaging.d(bgn, this, bgo, this.jw().isValid(), bgp + (Object)((Object)despawnReason));
            return false;
        }
        boolean bl3 = bl2 = this.o(Spawned.class) ? this.n(Spawned.class).shouldSpawn() : false;
        if (!bl2) {
            this.mU().n0(bgq);
        }
        if (this.jw() instanceof Player) {
            lk.w(this.jw());
            if (!this.nx()) {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    lc.a(player, (Player)this.jw());
                }
            }
        }
        this.bgf.onDespawn();
        this.aEy.forEach(trait -> trait.onDespawn(despawnReason));
        Messaging.d(bgr, this, bgs + (Object)((Object)despawnReason));
        if (despawnReason == DespawnReason.DEATH) {
            this.bgb.die();
        } else {
            this.bgb.remove();
        }
        return true;
    }

    @Override
    public void g(Location location) {
        if (!this.nv()) {
            return;
        }
        lp.d(this.jw(), location);
    }

    @Override
    public BlockBreaker a(Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        return lc.getBlockBreaker(this.jw(), block, blockBreaker$BlockBreakerConfiguration);
    }

    @Override
    public Entity getCosmeticEntity() {
        DisguiseTrait disguiseTrait = this.n(DisguiseTrait.class);
        return disguiseTrait == null || disguiseTrait.getCosmeticEntity() == null ? this.jw() : disguiseTrait.getCosmeticEntity();
    }

    @Override
    public EntityType nq() {
        DisguiseTrait disguiseTrait = this.n(DisguiseTrait.class);
        return disguiseTrait == null || disguiseTrait.getDisguiseType() == null ? this.l(MobType.class).getType() : disguiseTrait.getDisguiseType();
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
    public boolean a(NPC$NPCUpdate nPC$NPCUpdate) {
        return nPC$NPCUpdate == NPC$NPCUpdate.PACKET ? this.bgg > ls.d(this, this.mU().a(NPC$Metadata.PACKET_UPDATE_DELAY, gw.PACKET_UPDATE_DELAY.asTicks())) : false;
    }

    @Override
    public void load(DataKey dataKey) {
        super.load(dataKey);
        if (this.l(Spawned.class).shouldSpawn()) {
            CurrentLocation currentLocation = this.l(CurrentLocation.class);
            Location location = currentLocation.getLocation();
            if (location != null) {
                NexusCoreAPI.in().a(location, () -> this.a(location, SpawnReason.RESPAWN));
            } else if (currentLocation.getChunkCoord() != null) {
                Bukkit.getPluginManager().callEvent((Event)new gg((NPC)this, currentLocation.getChunkCoord()));
            }
        }
        this.bgf.load(dataKey.z1(bgt));
    }

    @Override
    public boolean ne() {
        return !this.mU().b(NPC$Metadata.HOLOGRAM_RENDERER) && (super.ne() || gw.ALWAYS_USE_NAME_HOLOGRAM.asBoolean());
    }

    @Override
    public void save(DataKey dataKey) {
        super.save(dataKey);
        if (!this.mU().a(NPC$Metadata.SHOULD_SAVE, true).booleanValue()) {
            return;
        }
        this.bgf.save(dataKey.z1(bgt));
    }

    @Override
    public void b(NPC$NPCUpdate nPC$NPCUpdate) {
        if (nPC$NPCUpdate == NPC$NPCUpdate.PACKET) {
            this.bgg = this.mU().a(NPC$Metadata.PACKET_UPDATE_DELAY, gw.PACKET_UPDATE_DELAY.asTicks()) + 1;
        }
    }

    @Override
    public void c(EntityType entityType) {
        hb hb2 = hc.f(entityType);
        if (hb2 == null) {
            throw new IllegalArgumentException(bgu + entityType);
        }
        this.a(hb2);
    }

    public void a(hb hb2) {
        PacketNPC packetNPC;
        Objects.requireNonNull(hb2);
        boolean bl2 = this.bgb == null ? false : this.nv();
        Location location = null;
        if (bl2) {
            location = this.jw().getLocation();
            this.a(DespawnReason.PENDING_RESPAWN);
        }
        if ((packetNPC = this.n(PacketNPC.class)) != null) {
            hb2 = packetNPC.wrap(hb2);
        }
        this.bgb = hb2;
        if (bl2) {
            this.a(location, SpawnReason.RESPAWN);
        }
    }

    @Override
    public void ab(boolean bl2) {
        super.ab(bl2);
        this.pE();
    }

    @Override
    public void h(Location location) {
        if (!this.nv()) {
            return;
        }
        if (location == null) {
            lc.cancelMoveDestination(this.jw());
        } else {
            lc.setDestination(this.jw(), location.getX(), location.getY(), location.getZ(), this.jn().iI().jh());
        }
    }

    @Override
    public void s1(String string) {
        iI iI2;
        super.s1(string);
        if (this.ne() && (iI2 = this.l(HologramTrait.class).getNameRenderer()) != null) {
            iI2.k(this, this.nc());
        }
        this.pC();
    }

    @Override
    public void setSneaking(boolean bl2) {
        this.l(SneakTrait.class).setSneaking(bl2);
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
    public boolean a(Location location, SpawnReason spawnReason, Consumer<Entity> consumer) {
        Objects.requireNonNull(location, bgv);
        Objects.requireNonNull(spawnReason, bgw);
        if (this.jw() != null) {
            Messaging.d(bgx, this, bgy + (Object)((Object)spawnReason));
            return false;
        }
        if (location.getWorld() == null) {
            Messaging.d(bgx, this, bgz + (Object)((Object)spawnReason));
            return false;
        }
        location = location.clone();
        if (spawnReason == SpawnReason.CHUNK_LOAD || spawnReason == SpawnReason.COMMAND) {
            location.getChunk().load();
        }
        this.l(CurrentLocation.class).setLocation(location);
        this.bgb.create(location.clone(), this);
        if (this.jw() instanceof hZ && !this.o(SkinLayers.class)) {
            ((hZ)this.jw()).d(EnumSet.allOf(jo.class));
        }
        this.aEy.forEach(trait -> {
            try {
                trait.onPreSpawn();
            }
            catch (Throwable throwable) {
                Messaging.b(bgU, trait.getName(), this.mY());
                throwable.printStackTrace();
            }
        });
        this.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS, (Object)true);
        boolean bl2 = Messaging.ow() ? lp.w(location) : false;
        Location location2 = location;
        this.bgb.spawn(location2, bl3 -> {
            if (!bl3.booleanValue()) {
                if (Messaging.ow()) {
                    Messaging.d(bgQ, this, bgR + (Object)((Object)spawnReason) + bgS, bl2, bgT, lp.w(location2));
                }
                this.bgb.remove();
                Bukkit.getPluginManager().callEvent((Event)new gg((NPC)this, location2));
                this.mU().c(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS);
                return;
            }
            lc.setLocationDirectly(this.jw(), location2);
            lc.setHeadAndBodyYaw(this.jw(), location2.getYaw());
            Location location2 = location2;
            hf hf2 = new hf(this, location2, spawnReason, consumer);
            if (this.jw() != null && this.jw().isValid()) {
                hf2.accept(() -> {});
            } else {
                new hg(this, hf2).a((Plugin)this.aEv, this.jw(), null, 0L, 1L);
            }
        });
        return true;
    }

    @Override
    public void a(SpeechContext speechContext) {
        NPCSpeechEvent nPCSpeechEvent = new NPCSpeechEvent((NPC)this, speechContext);
        Bukkit.getPluginManager().callEvent((Event)nPCSpeechEvent);
        if (nPCSpeechEvent.isCancelled()) {
            return;
        }
        if (!speechContext.jv()) {
            String string = gw.CHAT_FORMAT.asString().replace(bgA, speechContext.getMessage());
            he.a(this, string, speechContext);
            return;
        }
        if (speechContext.size() <= 1) {
            String string = gw.CHAT_FORMAT_TO_TARGET.asString().replace(bgA, speechContext.getMessage());
            String string2 = "";
            for (Talkable talkable : speechContext) {
                talkable.b(speechContext, string);
                string2 = talkable.jx();
            }
            if (!gw.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
                return;
            }
            String string3 = gw.CHAT_FORMAT_TO_BYSTANDERS.asString().replace(bgB, string2).replace(bgA, speechContext.getMessage());
            he.a(this, string3, speechContext);
            return;
        }
        String string = gw.CHAT_FORMAT_TO_TARGET.asString().replace(bgA, speechContext.getMessage());
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Talkable talkable : speechContext) {
            talkable.b(speechContext, string);
            arrayList.add(talkable.jx());
        }
        if (!gw.CHAT_BYSTANDERS_HEAR_TARGETED_CHAT.asBoolean()) {
            return;
        }
        Object object = "";
        int n2 = gw.CHAT_MAX_NUMBER_OF_TARGETS.asInt();
        String[] stringArray = gw.CHAT_MULTIPLE_TARGETS_FORMAT.asString().split(bgC);
        if (stringArray.length != 4) {
            Messaging.f(bgD);
        }
        if (n2 == 1) {
            object = stringArray[0].replace(bgB, (CharSequence)arrayList.get(0)) + stringArray[3];
        } else if (n2 == 2 || arrayList.size() == 2) {
            object = arrayList.size() == 2 ? stringArray[0].replace(bgB, (CharSequence)arrayList.get(0)) + stringArray[2].replace(bgB, (CharSequence)arrayList.get(1)) : stringArray[0].replace(bgB, (CharSequence)arrayList.get(0)) + stringArray[1].replace(bgB, (CharSequence)arrayList.get(1)) + stringArray[3];
        } else if (n2 >= 3) {
            object = stringArray[0].replace(bgB, (CharSequence)arrayList.get(0));
            int n3 = 1;
            for (n3 = 1; n3 < n2 - 1 && arrayList.size() - 1 != n3; ++n3) {
                object = (String)object + stringArray[1].replace(bgE, (CharSequence)arrayList.get(n3));
            }
            object = arrayList.size() == n2 ? (String)object + stringArray[2].replace(bgE, (CharSequence)arrayList.get(n3)) : (String)object + stringArray[3];
        }
        String string4 = gw.CHAT_FORMAT_WITH_TARGETS_TO_BYSTANDERS.asString().replace(bgF, (CharSequence)object).replace(bgA, speechContext.getMessage());
        he.a(this, string4, speechContext);
    }

    @Override
    public void a(Location location, PlayerTeleportEvent.TeleportCause teleportCause) {
        if (!this.nv()) {
            return;
        }
        if (this.o(SitTrait.class) && this.l(SitTrait.class).isSitting()) {
            this.l(SitTrait.class).setSitting(location);
        }
        Location location2 = this.jw().getLocation();
        if (this.nv() && location2.getWorld() == location.getWorld()) {
            if (location2.distance(location) < 1.0) {
                lc.setHeadAndBodyYaw(this.jw(), location.getYaw());
            }
            if (this.jw().getType() == EntityType.PLAYER && !this.jw().isInsideVehicle() && lc.getPassengers(this.jw()).size() == 0) {
                NPCTeleportEvent nPCTeleportEvent = new NPCTeleportEvent((NPC)this, location);
                Bukkit.getPluginManager().callEvent((Event)nPCTeleportEvent);
                if (nPCTeleportEvent.isCancelled()) {
                    return;
                }
                lc.setLocationDirectly(this.jw(), location);
                return;
            }
        }
        super.a(location, teleportCause);
    }

    public String toString() {
        EntityType entityType = this.o(MobType.class) ? this.n(MobType.class).getType() : null;
        return this.mY() + bgG + this.nc() + bgH + entityType + bgI;
    }

    @Override
    public void update() {
        try {
            Gravity gravity;
            int n2;
            boolean bl2;
            super.update();
            if (!this.nv()) {
                return;
            }
            Location location = this.jw().getLocation();
            boolean bl3 = this.pB();
            EntityPoseTrait entityPoseTrait = this.n(EntityPoseTrait.class);
            boolean bl4 = bl2 = entityPoseTrait != null && entityPoseTrait.isMovementLocked();
            if (bl2) {
                this.jw().setVelocity(new Vector());
                lc.setNoGravity(this.jw(), true);
            }
            if (this.mU().b(NPC$Metadata.ACTIVATION_RANGE) && ((n2 = ((Integer)this.mU().a(NPC$Metadata.ACTIVATION_RANGE)).intValue()) == -1 || this.aEv.ii().b(location, (double)n2).iterator().hasNext())) {
                lc.activate(this.jw());
            }
            int n3 = !bl2 && this.mU().a(NPC$Metadata.SWIM, !this.ny() && MinecraftBlockExaminer.d(this.jw())) != false && MinecraftBlockExaminer.b(location.getBlock().getType()) ? 1 : (n2 = 0);
            if (this.bgf.isNavigating()) {
                if (n2 != 0) {
                    this.jw().setVelocity(this.jw().getVelocity().multiply(this.mU().a(NPC$Metadata.WATER_SPEED_MODIFIER, Float.valueOf(gw.NPC_WATER_SPEED_MODIFIER.asFloat())).floatValue()));
                    gravity = this.bgf.iL().getCurrentDestination();
                    if (gravity == null || gravity.getY() > location.getY()) {
                        lc.trySwim(this.jw());
                    }
                }
            } else if (n2 != 0 && ((gravity = this.n(Gravity.class)) == null || gravity.hasGravity())) {
                lc.trySwim(this.jw());
            }
            if (bl3 && bgh && this.mU().b(NPC$Metadata.GLOWING)) {
                this.jw().setGlowing(this.mU().a(NPC$Metadata.GLOWING, false).booleanValue());
            }
            if (bl3 && bgj && this.mU().b(NPC$Metadata.SILENT)) {
                this.jw().setSilent(this.mU().a(NPC$Metadata.SILENT, false).booleanValue());
            }
            if (bl3 && this.mU().b(NPC$Metadata.AGGRESSIVE)) {
                lc.setAggressive(this.jw(), this.mU().a(NPC$Metadata.AGGRESSIVE, false));
            }
            boolean bl5 = this.jw() instanceof LivingEntity;
            if (this.a(NPC$NPCUpdate.PACKET)) {
                if (bl5) {
                    this.pF();
                }
                this.bgg = 0;
            }
            if (bl3) {
                this.pD();
            }
            if (bl5) {
                if (!(!bl3 || SUPPORT_ATTRIBUTES && this.o(AttributeTrait.class) && this.n(AttributeTrait.class).hasAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, bgJ, bgK)))) {
                    lc.a((LivingEntity)this.jw(), this.nt() ? 1.0 : 0.0);
                }
                if (bl3 && bgi) {
                    ((LivingEntity)this.jw()).setCanPickupItems(this.mU().a(NPC$Metadata.PICKUP_ITEMS, false).booleanValue());
                }
                if (this.jw() instanceof Player) {
                    this.t((Player)this.jw());
                }
            }
            this.bgf.run();
            ++this.bgg;
        }
        catch (Exception exception) {
            Throwable throwable = Throwables.getRootCause((Throwable)exception);
            Messaging.a(bgL, this.mY(), throwable.getMessage());
            throwable.printStackTrace();
        }
    }

    private boolean pB() {
        long l2 = this.mU().hl();
        if (l2 != this.bgd) {
            this.bgd = l2;
            this.bge = 0;
            return true;
        }
        if (++this.bge < this.bgc) {
            return false;
        }
        this.bge = 0;
        this.bgc = ls.d0(this);
        return true;
    }

    void pC() {
        if (this.jw() == null) {
            return;
        }
        if (this.aEp != null) {
            lc.setCustomName(this.jw(), this.aEp, this.aEq);
        } else {
            this.jw().setCustomName(this.mX());
        }
    }

    void pD() {
        if (!this.nv()) {
            return;
        }
        String string = ((Object)this.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true)).toString();
        if (this.ne()) {
            string = bgM;
        }
        if (string.equals(bgN) || string.equals(bgO)) {
            this.pC();
        }
        this.jw().setCustomNameVisible(Boolean.parseBoolean(string));
    }

    void pE() {
        EntityType entityType;
        EntityType entityType2 = entityType = this.nv() ? this.jw().getType() : this.l(MobType.class).getType();
        if (entityType == null || !lp.g(entityType)) {
            return;
        }
        if (!this.mU().b(NPC$Metadata.FLYABLE)) {
            this.mU().c(NPC$Metadata.FLYABLE, true);
        }
        if (!this.o(Gravity.class)) {
            this.l(Gravity.class).setHasGravity(false);
        }
    }

    void pF() {
        if (this.nv() && this.mU().b(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME)) {
            this.l(ScoreboardTrait.class).update();
        }
    }

    private void t(Player player) {
        boolean bl2 = this.mU().a(NPC$Metadata.USING_HELD_ITEM, false);
        boolean bl3 = this.mU().a(NPC$Metadata.USING_OFFHAND_ITEM, false);
        if (!bgk) {
            return;
        }
        if (!bl2 && !bl3 && this.mU().has(bgP)) {
            lh.STOP_USE_ITEM.play(player, 64);
            this.mU().n0(bgP);
        }
        try {
            if (bl2) {
                lh.START_USE_MAINHAND_ITEM.play(player, 64);
                this.mU().a(bgP, (Object)true);
            } else if (bl3) {
                lh.START_USE_OFFHAND_ITEM.play(player, 64);
                this.mU().a(bgP, (Object)true);
            }
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            bgk = false;
        }
    }

    private static void a(NPC nPC, String string, SpeechContext speechContext) {
        List list = nPC.jw().getNearbyEntities(gw.CHAT_RANGE.asDouble(), gw.CHAT_RANGE.asDouble(), gw.CHAT_RANGE.asDouble());
        for (Entity entity : list) {
            boolean bl2 = true;
            if (!gw.TALK_CLOSE_TO_NPCS.asBoolean() && NexusCoreAPI.il().f(entity)) {
                bl2 = false;
            }
            if (speechContext.jv()) {
                for (Talkable talkable : speechContext) {
                    if (!talkable.jw().equals((Object)entity)) continue;
                    bl2 = false;
                    break;
                }
            }
            if (!bl2) continue;
            new TalkableEntity(entity).a(speechContext, string);
        }
    }

    static /* synthetic */ TraitLookup a(he he2) {
        return he2.aEy;
    }

    static {
        bgl = nL.h("FTKIoKwapz6PBNdKqLSmIA==", -830444832);
        bgm = nL.h("cIcsos3N3pPAxRjTxHW5RqwQIvrjWRVS9hvJ2mlxHNar/q3rn8NM", 156870763);
        bgn = nL.h("8uf4wLUwnd95Z+KDZcV+xg==", -782844743);
        bgo = nL.h("3YePuapOdsMoObDjQF5T2ONvvdi+/AiY7jKQxGYMrOlxhKh54jfJXbve1vqBR5n/WiFL", -680801113);
        bgp = nL.h("zXuc8Yz1QBNPf8f8aJhTVA==", 1588628945);
        bgq = nL.h("ebCGbOn/wKkY", -1385755588);
        bgr = nL.h("E+Z560eZ9CZ7", -2124978432);
        bgs = nL.h("7tm6C4H3ci4YO1pCRTc=", -1918119386);
        bgt = nL.h("1tH38F3Shumf", 2078724875);
        bgu = nL.h("PC/JUNV5TYNUXz407Z3o101wUywq8LNR", 1619180234);
        bgv = nL.h("WqSTIQ24NFWJ4G2aF0BVvT3zo9C9Vc4=", -1779348126);
        bgw = nL.h("ZF6J8yCf7BS2UbPeEjk8XX4bFYEN", 918500871);
        bgx = nL.h("cdRu+giMVCEw7NFihLI=", -487812850);
        bgy = nL.h("zCteIWoOHx7fKPQWTcYoAVARiRiBsyDIkmYj2sLzTyhJaA8=", 499096436);
        bgz = nL.h("t6dSsnjOuSmM2ga82QNJQm4plagV/9f8o8/Q2TgFunUXy2V5", -1777314097);
        bgA = nL.h("8MtNrGwq", -1148381342);
        bgB = nL.h("IrofxWCK2m8=", 1986466200);
        bgC = nL.h("RKQ=", -1055623470);
        bgD = nL.h("mdrMm9YqARdLnIGlZsYvx+IEtBE009FgVGyKTnkk4ZPNivLoRKHtwxjPWqT908GgIA==", 562087960);
        bgE = nL.h("6fU4SCM=", 1167373986);
        bgF = nL.h("eUO+6eIY3vmr", 1289268471);
        bgG = nL.h("TA==", 1359744384);
        bgH = nL.h("4E0=", 1466926979);
        bgI = nL.h("eQ==", -116637657);
        bgJ = nL.h("ndDwYG+W6+Qc7e/EeV8slATRq4BHxcnPOepGTg==", 554206146);
        bgK = nL.h("GHlgQgbTbC4XQNVCjVQfNINkgEU=", 491860598);
        bgL = nL.h("7Ji++AznsgsLOiFiFGeRcwXZ2gQ3078io18niTGAKvxdaggqGFIkS+oUSufn", 1902186129);
        bgM = nL.h("Syy4weE=", -987141032);
        bgN = nL.h("R5/TbQ==", -1677396636);
        bgO = nL.h("QLMaA84=", 1876166410);
        bgP = nL.h("PjM5/G6RvVkKxJv5MqyUnGvkl2QkSoU=", -1297488004);
        bgQ = nL.h("7NQxHEmfSJuvrv1tAnsqMF4=", 754617243);
        bgR = nL.h("U256MJuxdnHTgLxbzD2/fJVC9Q==", 1109625100);
        bgS = nL.h("riVq1LO8RU1hRwMF", -935234846);
        bgT = nL.h("C7nooOXRWis/", 1908035696);
        bgU = nL.h("ocUtSmyPXzRCoBoa1BkENV9HgXZHs8SsWplt0xXRMjVOee8K61LnHrGc3Q==", -1697651523);
        bgV = nL.h("DP3qB9VEZDYdbQ==", 1711591018);
        bgW = nL.h("Ay8MQdbn2P43", -2021262634);
        bgX = nL.h("ASaIkfCWa63esAUyYhZuxaI=", 907111281);
        bgY = nL.h("ck2YfEZtdTFQHAFEstneiVW9TfXhIdrzK+kCR+Zv", 1602882840);
        SUPPORT_ATTRIBUTES = false;
        bgh = false;
        bgi = false;
        bgj = false;
        bgk = true;
        try {
            Entity.class.getMethod(bgV, Boolean.TYPE);
            bgh = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
        try {
            Entity.class.getMethod(bgW, Boolean.TYPE);
            bgj = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
        try {
            LivingEntity.class.getMethod(bgX, Boolean.TYPE);
            bgi = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
        try {
            Class.forName(bgY);
            SUPPORT_ATTRIBUTES = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
    }
}

