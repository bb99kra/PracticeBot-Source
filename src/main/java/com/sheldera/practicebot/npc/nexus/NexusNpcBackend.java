/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.npc.nexus.MojangSkinResolver;
import com.sheldera.practicebot.npc.nexus.NexusBotTrait;
import com.sheldera.practicebot.npc.nexus.NexusFollowTrait;
import com.sheldera.practicebot.npc.nexus.NexusLookClose;
import com.sheldera.practicebot.npc.nexus.NexusNavigator;
import com.sheldera.practicebot.npc.nexus.NexusNpcEventBridge;
import com.sheldera.practicebot.npc.nexus.NexusSkinTrait;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.uc;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.ue;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uh;
import com.sheldera.practicebot.x.un;
import com.sheldera.practicebot.x.uo;
import com.sheldera.practicebot.x.up;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public final class NexusNpcBackend
implements uh {
    private static volatile NexusNpcBackend instance;
    private final ConcurrentHashMap<UUID, ud> wrappers = new ConcurrentHashMap();
    private final MojangSkinResolver skinResolver = new MojangSkinResolver();

    public NexusNpcBackend() {
        instance = this;
    }

    static NexusNpcBackend instance() {
        NexusNpcBackend nexusNpcBackend = instance;
        if (nexusNpcBackend == null) {
            throw new IllegalStateException("Nexus backend has not been created");
        }
        return nexusNpcBackend;
    }

    @Override
    public String id() {
        return "embedded";
    }

    @Override
    public String pluginName() {
        return "Embedded NPC Engine";
    }

    @Override
    public boolean isReady() {
        return NexusCoreAPI.ir();
    }

    @Override
    public void initialize(PracticeBotPlugin practiceBotPlugin) {
        block2: {
            try {
                NexusCoreAPI.iq().b(TraitInfo.x(NexusBotTrait.class).x0("practicebot"));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                String string = illegalArgumentException.getMessage();
                if (string != null && string.toLowerCase().contains("already")) break block2;
                throw illegalArgumentException;
            }
        }
        Bukkit.getPluginManager().registerEvents((Listener)new NexusNpcEventBridge(practiceBotPlugin, this), (Plugin)practiceBotPlugin);
    }

    @Override
    public List<ud> allNpcs() {
        ArrayList<ud> arrayList = new ArrayList<ud>();
        for (NPC nPC : NexusCoreAPI.il()) {
            arrayList.add(this.wrap(nPC));
        }
        return arrayList;
    }

    @Override
    public ud createNpc(EntityType entityType, String string) {
        return this.wrap(NexusCoreAPI.il().a(entityType, string));
    }

    @Override
    public ud createNpc(EntityType entityType, UUID uUID, int n2, String string) {
        return this.wrap(NexusCoreAPI.il().a(entityType, uUID, n2, string));
    }

    @Override
    public ud getById(int n2) {
        return this.wrapNullable(NexusCoreAPI.il().N(n2));
    }

    @Override
    public ud getByUniqueId(UUID uUID) {
        return this.wrapNullable(NexusCoreAPI.il().h(uUID));
    }

    @Override
    public ud getByEntity(Entity entity) {
        return this.wrapNullable(NexusCoreAPI.il().e(entity));
    }

    @Override
    public boolean isNpc(Entity entity) {
        return entity != null && NexusCoreAPI.il().f(entity);
    }

    @Override
    public void deregister(ud ud2) {
        NPC nPC = this.handle(ud2);
        NexusCoreAPI.il().aj(nPC);
        this.wrappers.remove(nPC.iE(), ud2);
    }

    @Override
    public ud wrap(Object object) {
        NPC nPC = (NPC)object;
        return this.wrappers.compute(nPC.iE(), (uUID, ud2) -> ud2 != null && ud2.NV() == nPC ? ud2 : new ud(this, nPC));
    }

    private ud wrapNullable(Object object) {
        return object == null ? null : this.wrap(object);
    }

    private NPC handle(ud ud2) {
        return (NPC)ud2.NV();
    }

    @Override
    public Entity getEntity(ud ud2) {
        return this.handle(ud2).jw();
    }

    @Override
    public int getId(ud ud2) {
        return this.handle(ud2).mY();
    }

    @Override
    public String getName(ud ud2) {
        return this.handle(ud2).jx();
    }

    @Override
    public void setName(ud ud2, String string) {
        this.handle(ud2).s0(string);
    }

    @Override
    public UUID getUniqueId(ud ud2) {
        return this.handle(ud2).iE();
    }

    @Override
    public Location getStoredLocation(ud ud2) {
        return this.handle(ud2).nr();
    }

    @Override
    public boolean isSpawned(ud ud2) {
        return this.handle(ud2).nv();
    }

    @Override
    public boolean spawn(ud ud2, Location location, up up2, Consumer<Entity> consumer) {
        return this.handle(ud2).a(location, SpawnReason.PLUGIN, consumer);
    }

    @Override
    public void despawn(ud ud2) {
        this.handle(ud2).np();
    }

    @Override
    public void setProtected(ud ud2, boolean bl2) {
        this.handle(ud2).ac(bl2);
    }

    @Override
    public void useExternalNameplate(ud ud2) {
        this.handle(ud2).p(ScoreboardTrait.class);
    }

    @Override
    public void resetProviderRotation(ud ud2) {
        NPC nPC = this.handle(ud2);
        Navigator navigator = nPC.jn();
        if (navigator.iH()) {
            navigator.q(false);
        }
        navigator.cancelNavigation();
        RotationTrait rotationTrait = nPC.n(RotationTrait.class);
        Entity entity = nPC.jw();
        if (rotationTrait == null || entity == null) {
            return;
        }
        rotationTrait.clearPacketSessions();
        rotationTrait.getPhysicalSession().clear();
    }

    @Override
    public void applyPlayerRotation(Player player, float f2, float f3) {
        player.setRotation(f2, f3);
        lc.setHeadAndBodyYaw((Entity)player, f2);
    }

    @Override
    public uf navigator(ud ud2) {
        return new NexusNavigator(this.handle(ud2));
    }

    @Override
    public boolean hasTrait(ud ud2, Class<?> clazz) {
        if (clazz == nM.class) {
            return this.handle(ud2).o(NexusBotTrait.class);
        }
        if (clazz == ub.class) {
            return this.handle(ud2).o(FollowTrait.class);
        }
        if (clazz == uc.class) {
            return this.handle(ud2).o(LookClose.class);
        }
        if (clazz == uo.class) {
            return this.handle(ud2).o(SkinTrait.class);
        }
        return false;
    }

    @Override
    public <T> T getTrait(ud ud2, Class<T> clazz, boolean bl2) {
        Object object;
        if (clazz == nM.class) {
            NexusBotTrait nexusBotTrait = bl2 ? this.handle(ud2).l(NexusBotTrait.class) : this.handle(ud2).n(NexusBotTrait.class);
            object = nexusBotTrait == null ? null : nexusBotTrait.state();
        } else if (clazz == ub.class) {
            FollowTrait followTrait = bl2 ? this.handle(ud2).l(FollowTrait.class) : this.handle(ud2).n(FollowTrait.class);
            object = followTrait == null ? null : new NexusFollowTrait(followTrait, this.handle(ud2).jn());
        } else if (clazz == uc.class) {
            LookClose lookClose = bl2 ? this.handle(ud2).l(LookClose.class) : this.handle(ud2).n(LookClose.class);
            object = lookClose == null ? null : new NexusLookClose(lookClose);
        } else if (clazz == uo.class) {
            SkinTrait skinTrait = bl2 ? this.handle(ud2).l(SkinTrait.class) : this.handle(ud2).n(SkinTrait.class);
            object = skinTrait == null ? null : new NexusSkinTrait(skinTrait);
        } else {
            object = null;
        }
        return clazz.cast(object);
    }

    @Override
    public Object dataGet(ud ud2, Object object) {
        if (object == ue.PLAYER_FOOD_TICK) {
            return this.handle(ud2).mU().a(NPC$Metadata.PLAYER_FOOD_TICK);
        }
        return this.handle(ud2).mU().l1(this.resolveMetadata(object));
    }

    @Override
    public boolean dataHas(ud ud2, Object object) {
        if (object == ue.PLAYER_FOOD_TICK) {
            return this.handle(ud2).mU().b(NPC$Metadata.PLAYER_FOOD_TICK);
        }
        return this.handle(ud2).mU().has(this.resolveMetadata(object));
    }

    @Override
    public void dataSet(ud ud2, Object object, Object object2, boolean bl2) {
        if (object == ue.PLAYER_FOOD_TICK) {
            if (bl2) {
                this.handle(ud2).mU().c(NPC$Metadata.PLAYER_FOOD_TICK, object2);
            } else {
                this.handle(ud2).mU().b(NPC$Metadata.PLAYER_FOOD_TICK, object2);
            }
            return;
        }
        String string = this.resolveMetadata(object);
        if (bl2) {
            this.handle(ud2).mU().f(string, object2);
        } else {
            this.handle(ud2).mU().a(string, object2);
        }
    }

    @Override
    public void dataRemove(ud ud2, Object object) {
        if (object == ue.PLAYER_FOOD_TICK) {
            this.handle(ud2).mU().c(NPC$Metadata.PLAYER_FOOD_TICK);
            return;
        }
        this.handle(ud2).mU().n0(this.resolveMetadata(object));
    }

    private String resolveMetadata(Object object) {
        if (!(object instanceof ue)) {
            return String.valueOf(object);
        }
        ue ue2 = (ue)((Object)object);
        return switch (ue2) {
            default -> throw new MatchException(null, null);
            case ue.COLLIDABLE -> NPC$Metadata.COLLIDABLE.getKey();
            case ue.FLUID_PUSHABLE -> NPC$Metadata.FLUID_PUSHABLE.getKey();
            case ue.FORCE_PACKET_UPDATE -> NPC$Metadata.FORCE_PACKET_UPDATE.getKey();
            case ue.KNOCKBACK -> NPC$Metadata.KNOCKBACK.getKey();
            case ue.PLAYER_FOOD_TICK -> NPC$Metadata.PLAYER_FOOD_TICK.getKey();
            case ue.REMOVE_FROM_PLAYERLIST -> NPC$Metadata.REMOVE_FROM_PLAYERLIST.getKey();
            case ue.REMOVE_FROM_TABLIST -> NPC$Metadata.REMOVE_FROM_TABLIST.getKey();
            case ue.SHOULD_SAVE -> NPC$Metadata.SHOULD_SAVE.getKey();
            case ue.SWIM -> NPC$Metadata.SWIM.getKey();
        };
    }

    @Override
    public CompletableFuture<un> fetchSkin(String string) {
        return this.skinResolver.resolve(string);
    }
}

