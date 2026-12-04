/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCLookCloseChangeTargetEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iV;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.potion.PotionEffectType;

@TraitName(value="lookclose")
public class LookClose
extends Trait {
    @Persist(value="disablewhilenavigating")
    private boolean disableWhileNavigating = gw.DISABLE_LOOKCLOSE_WHILE_NAVIGATING.asBoolean();
    @Persist(value="enabled")
    private boolean enabled = gw.DEFAULT_LOOK_CLOSE.asBoolean();
    @Persist
    private boolean enableRandomLook = gw.DEFAULT_RANDOM_LOOK_CLOSE.asBoolean();
    private Predicate<Entity> entityFilter;
    @Persist
    private String filter;
    @Persist(value="headonly")
    private boolean headOnly;
    @Persist(value="linkedbody")
    private boolean linkedBody;
    private Player lookingAt;
    @Persist(value="perplayer")
    private boolean perPlayer;
    @Persist
    private int randomLookDelay = gw.DEFAULT_RANDOM_LOOK_DELAY.asTicks();
    @Persist
    private float[] randomPitchRange = new float[]{0.0f, 0.0f};
    @Persist
    private boolean randomSwitchTargets;
    @Persist
    private float[] randomYawRange = new float[]{0.0f, 360.0f};
    @Persist
    private double range = gw.DEFAULT_LOOK_CLOSE_RANGE.asDouble();
    @Persist(value="realisticlooking")
    private boolean realisticLooking = gw.DEFAULT_REALISTIC_LOOKING.asBoolean();
    private final Map<UUID, iV> sessions = Maps.newHashMapWithExpectedSize((int)4);
    private int t;
    @Persist(value="targetnpcs")
    private boolean targetNPCs;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;

    public LookClose() {
        super($e$0);
    }

    private boolean canSee(Player player) {
        if (player == null || !player.isValid()) {
            return false;
        }
        return this.realisticLooking && this.npc.jw() instanceof LivingEntity ? ((LivingEntity)this.npc.jw()).hasLineOfSight((Entity)player) : true;
    }

    public boolean canSeeTarget() {
        return this.canSee(this.lookingAt);
    }

    public boolean disableWhileNavigating() {
        return this.disableWhileNavigating;
    }

    public void findNewTarget() {
        Object object;
        Object object2;
        if (this.perPlayer) {
            this.lookingAt = null;
            RotationTrait rotationTrait = this.npc.l(RotationTrait.class);
            HashSet hashSet = Sets.newHashSet();
            for (Object object3 : this.getNearbyPlayers()) {
                iV iV2 = this.sessions.get(object3.getUniqueId());
                if (iV2 == null) {
                    iV2 = rotationTrait.createPacketSession(rotationTrait.getGlobalParameters().qE().an(this.linkedBody).al(this.headOnly).a(object3.getUniqueId()).ap(true));
                    this.sessions.put(object3.getUniqueId(), iV2);
                }
                iV2.qB().l((Entity)object3);
                hashSet.add(object3.getUniqueId());
            }
            Iterator<Object> iterator = this.sessions.keySet().iterator();
            while (iterator.hasNext()) {
                Object object3;
                object3 = (UUID)iterator.next();
                if (hashSet.contains(object3)) continue;
                rotationTrait.resetPlayerToPhysicalSession((UUID)object3);
                iterator.remove();
            }
            return;
        }
        if (this.sessions.size() > 0) {
            object2 = this.npc.l(RotationTrait.class);
            object = this.sessions.keySet().iterator();
            while (object.hasNext()) {
                UUID uUID = object.next();
                ((RotationTrait)object2).resetPlayerToPhysicalSession(uUID);
            }
            this.sessions.clear();
        }
        if (this.lookingAt != null && !this.isValid(this.lookingAt)) {
            object2 = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
            Bukkit.getPluginManager().callEvent((Event)object2);
            this.lookingAt = ((NPCLookCloseChangeTargetEvent)((Object)object2)).lr() != null && this.isValid(((NPCLookCloseChangeTargetEvent)((Object)object2)).lr()) ? ((NPCLookCloseChangeTargetEvent)((Object)object2)).lr() : null;
        }
        object2 = this.lookingAt;
        if (this.lookingAt != null) {
            if (this.randomSwitchTargets && this.t <= 0 && (object = this.getNearbyPlayers()).size() > 0) {
                this.lookingAt = (Player)object.get(lp.sW().nextInt(object.size()));
                this.t = this.randomLookDelay;
            }
        } else {
            double d2 = Double.MAX_VALUE;
            Location location = this.npc.jw().getLocation();
            for (Player player : this.getNearbyPlayers()) {
                double d3 = player.getLocation().distance(location);
                if (d3 > d2) continue;
                d2 = d3;
                this.lookingAt = player;
            }
        }
        if (object2 != this.lookingAt) {
            NPCLookCloseChangeTargetEvent nPCLookCloseChangeTargetEvent = new NPCLookCloseChangeTargetEvent(this.npc, (Player)object2, this.lookingAt);
            Bukkit.getPluginManager().callEvent((Event)nPCLookCloseChangeTargetEvent);
            if (this.lookingAt != nPCLookCloseChangeTargetEvent.lr() && nPCLookCloseChangeTargetEvent.lr() != null && !this.isValid(nPCLookCloseChangeTargetEvent.lr())) {
                return;
            }
            this.lookingAt = nPCLookCloseChangeTargetEvent.lr();
        }
    }

    private List<Player> getNearbyPlayers() {
        ArrayList<Player> arrayList = new ArrayList<Player>();
        Location location = this.npc.nr();
        Iterable iterable = this.targetNPCs ? (Iterable)this.npc.jw().getNearbyEntities(this.range, this.range, this.range).stream().filter(entity -> entity.getType() == EntityType.PLAYER && entity.getWorld() == location.getWorld()).map(entity -> (Player)entity).collect(Collectors.toList()) : NexusCoreAPI.ii().b(location, this.range);
        for (Player player : iterable) {
            if (player == this.lookingAt || player.getWorld() != this.npc.jw().getWorld() || !this.targetNPCs && NexusCoreAPI.il().e((Entity)player) != null || this.isInvisible(player)) continue;
            arrayList.add(player);
        }
        return arrayList;
    }

    public int getRandomLookDelay() {
        return this.randomLookDelay;
    }

    public float[] getRandomLookPitchRange() {
        return this.randomPitchRange;
    }

    public float[] getRandomLookYawRange() {
        return this.randomYawRange;
    }

    public double getRange() {
        return this.range;
    }

    public Player getTarget() {
        return this.lookingAt;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isHeadOnly() {
        return this.headOnly;
    }

    private boolean isInvisible(Player player) {
        return player.getGameMode() == GameMode.SPECTATOR || player.hasPotionEffect(PotionEffectType.INVISIBILITY) || this.isPluginVanished(player) || !this.canSee(player);
    }

    private boolean isPluginVanished(Player player) {
        for (MetadataValue metadataValue : player.getMetadata($e$1)) {
            if (!metadataValue.asBoolean()) continue;
            return true;
        }
        return false;
    }

    public boolean isRandomLook() {
        return this.enableRandomLook;
    }

    private boolean isValid(Player player) {
        if (this.entityFilter != null && !this.entityFilter.test((Entity)player)) {
            return false;
        }
        return player.isOnline() && player.isValid() && player.getWorld() == this.npc.jw().getWorld() && player.getLocation().distance(this.npc.nr()) <= this.range && !this.isInvisible(player);
    }

    @Override
    public void load(DataKey dataKey) {
        this.entityFilter = null;
        if (this.filter != null) {
            this.entityFilter = SpigotUtil.W(this.filter);
        }
    }

    public void lookClose(boolean bl2) {
        this.enabled = bl2;
    }

    @Override
    public void onDespawn() {
        NPCLookCloseChangeTargetEvent nPCLookCloseChangeTargetEvent = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
        Bukkit.getPluginManager().callEvent((Event)nPCLookCloseChangeTargetEvent);
        this.lookingAt = nPCLookCloseChangeTargetEvent.lr() != null && this.isValid(nPCLookCloseChangeTargetEvent.lr()) ? nPCLookCloseChangeTargetEvent.lr() : null;
    }

    private void randomLook() {
        float f2 = LookClose.isEqual(this.randomPitchRange) ? this.randomPitchRange[0] : lp.sW().doubles(this.randomPitchRange[0], this.randomPitchRange[1]).iterator().next().floatValue();
        float f3 = LookClose.isEqual(this.randomYawRange) ? this.randomYawRange[0] : lp.sW().doubles(this.randomYawRange[0], this.randomYawRange[1]).iterator().next().floatValue();
        this.npc.l(RotationTrait.class).getPhysicalSession().a(f3, f2);
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            this.lookingAt = null;
            return;
        }
        if (this.enableRandomLook && !this.npc.jn().isNavigating() && this.lookingAt == null && this.t <= 0) {
            this.randomLook();
            this.t = this.randomLookDelay;
        }
        --this.t;
        if (!this.enabled || this.npc.jn().isNavigating() && this.disableWhileNavigating()) {
            this.lookingAt = null;
            return;
        }
        this.findNewTarget();
        if (this.npc.jn().isNavigating() || this.npc.jn().iH()) {
            this.npc.jn().q(this.lookingAt != null);
        }
        if (this.lookingAt == null) {
            return;
        }
        RotationTrait rotationTrait = this.npc.l(RotationTrait.class);
        rotationTrait.getGlobalParameters().al(this.headOnly);
        rotationTrait.getGlobalParameters().an(this.linkedBody);
        rotationTrait.getPhysicalSession().l((Entity)this.lookingAt);
        if (this.npc.jw().getType().name().equals($e$2)) {
            boolean bl2 = this.npc.jw().isSilent();
            this.npc.jw().setSilent(true);
            lc.setPeekShulker(this.npc.jw(), 100 - 4 * (int)Math.floor(this.npc.nr().distanceSquared(this.lookingAt.getLocation())));
            this.npc.jw().setSilent(bl2);
        }
    }

    public void setDisableWhileNavigating(boolean bl2) {
        this.disableWhileNavigating = bl2;
    }

    public void setFilter(String string) {
        this.filter = string;
        this.entityFilter = SpigotUtil.W(string);
    }

    public void setHeadOnly(boolean bl2) {
        this.headOnly = bl2;
    }

    public void setLinkedBody(boolean bl2) {
        this.linkedBody = bl2;
    }

    public void setPerPlayer(boolean bl2) {
        this.perPlayer = bl2;
    }

    public void setRandomLook(boolean bl2) {
        this.enableRandomLook = bl2;
    }

    public void setRandomLookDelay(int n2) {
        this.randomLookDelay = n2;
    }

    public void setRandomLookPitchRange(float f2, float f3) {
        this.randomPitchRange = new float[]{f2, f3};
    }

    public void setRandomLookYawRange(float f2, float f3) {
        this.randomYawRange = new float[]{f2, f3};
    }

    public void setRandomlySwitchTargets(boolean bl2) {
        this.randomSwitchTargets = bl2;
    }

    public void setRange(double d2) {
        this.range = d2;
    }

    public void setRealisticLooking(boolean bl2) {
        this.realisticLooking = bl2;
    }

    public void setTargetNPCs(boolean bl2) {
        this.targetNPCs = bl2;
    }

    public boolean targetNPCs() {
        return this.targetNPCs;
    }

    public boolean toggle() {
        this.enabled = !this.enabled;
        return this.enabled;
    }

    public String toString() {
        return $e$3 + this.enabled + $e$4;
    }

    public boolean useRealisticLooking() {
        return this.realisticLooking;
    }

    private static boolean isEqual(float[] fArray) {
        return (double)Math.abs(fArray[0] - fArray[1]) < 0.001;
    }

    static {
        $e$0 = nL.h("Vzu/nIRW1AxG", 1427333296);
        $e$1 = nL.h("mQW9jxeVX7U=", 200893766);
        $e$2 = nL.h("cGYfxBYPRQ==", -1369767458);
        $e$3 = nL.h("v9hqnWgDMdUepA==", -803140556);
        $e$4 = nL.h("hg==", 210162559);
    }
}

