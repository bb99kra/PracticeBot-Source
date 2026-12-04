/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hc;
import com.sheldera.practicebot.x.he;
import com.sheldera.practicebot.x.hi;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

public class hh
implements NPCRegistry {
    private final String bhp;
    final Map<Integer, NPC> bhq = new ConcurrentHashMap<Integer, NPC>();
    private final NexusPlugin bhr;
    private final NPCDataStore bhs;
    final Map<UUID, NPC> bht = Maps.newConcurrentMap();
    private static final /* synthetic */ String bhu;
    private static final /* synthetic */ String bhv;
    private static final /* synthetic */ String bhw;
    private static final /* synthetic */ String bhx;
    private static final /* synthetic */ String bhy;
    private static final /* synthetic */ String bhz;
    private static final /* synthetic */ String bhA;
    private static final /* synthetic */ String bhB;
    private static final /* synthetic */ String bhC;
    private static final /* synthetic */ String bhD;
    private static final /* synthetic */ String bhE;

    public hh(NPCDataStore nPCDataStore, NexusPlugin nexusPlugin) {
        this(nPCDataStore, nexusPlugin, "");
    }

    public hh(NPCDataStore nPCDataStore, NexusPlugin nexusPlugin, String string) {
        this.bhs = nPCDataStore;
        this.bhr = nexusPlugin;
        this.bhp = string;
    }

    @Override
    public NPC a(EntityType entityType, String string) {
        return this.a(entityType, UUID.randomUUID(), this.pH(), string);
    }

    @Override
    public NPC a(EntityType entityType, String string, Location location) {
        NPC nPC = this.a(entityType, string);
        nPC.a(location, SpawnReason.PLUGIN);
        return nPC;
    }

    @Override
    public NPC a(EntityType entityType, UUID uUID, int n2, String string) {
        Objects.requireNonNull(string, bhu);
        Objects.requireNonNull(entityType, bhv);
        he he2 = new he(uUID, n2, string, hc.f(entityType), this, this.bhr);
        he2.l(MobType.class).setType(entityType);
        this.bhq.put(n2, he2);
        this.bht.put(he2.iE(), he2);
        Bukkit.getPluginManager().callEvent((Event)new NPCCreateEvent(he2));
        if (entityType == EntityType.ARMOR_STAND && !he2.o(ArmorStandTrait.class)) {
            he2.k(ArmorStandTrait.class);
        }
        if (gw.DEFAULT_LOOK_CLOSE.asBoolean()) {
            he2.k(LookClose.class);
        }
        return he2;
    }

    @Override
    public NPC a(EntityType entityType, String string, ItemStack itemStack) {
        NPC nPC = this.a(entityType, string);
        if (!(entityType.name().equals(bhw) || entityType.name().equals(bhx) || entityType.name().contains(bhy) || entityType.name().equals(bhz) || entityType == EntityType.FALLING_BLOCK || entityType == EntityType.ITEM_FRAME || entityType.name().equals(bhA) || entityType.name().equals(bhB) || entityType.name().equals(bhC))) {
            throw new UnsupportedOperationException(bhD);
        }
        nPC.mU().b(NPC$Metadata.ITEM_AMOUNT, (Object)itemStack.getAmount());
        nPC.mU().b(NPC$Metadata.ITEM_ID, itemStack.getType().name());
        nPC.mU().b(NPC$Metadata.ITEM_DATA, (Object)itemStack.getData().getData());
        nPC.k(() -> itemStack.clone());
        return nPC;
    }

    @Override
    public void aj(NPC nPC) {
        nPC.a(DespawnReason.REMOVAL);
        this.bhq.remove(nPC.mY());
        this.bht.remove(nPC.iE());
        if (this.bhs != null) {
            this.bhs.ah(nPC);
        }
    }

    @Override
    public void nz() {
        Iterator<NPC> iterator = this.iterator();
        while (iterator.hasNext()) {
            NPC nPC = iterator.next();
            nPC.a(DespawnReason.REMOVAL);
            for (Trait trait : nPC.nd()) {
                HandlerList.unregisterAll((Listener)trait);
                trait.onRemove(RemoveReason.REMOVAL);
            }
            iterator.remove();
            if (this.bhs == null) continue;
            this.bhs.ah(nPC);
        }
    }

    @Override
    public void b(DespawnReason despawnReason) {
        Iterator<NPC> iterator = this.iterator();
        while (iterator.hasNext()) {
            NPC nPC = iterator.next();
            try {
                nPC.a(despawnReason);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
            iterator.remove();
        }
    }

    private int pH() {
        return this.bhs.a(this);
    }

    @Override
    public NPC N(int n2) {
        if (n2 < 0) {
            throw new IllegalArgumentException(bhE);
        }
        return this.bhq.get(n2);
    }

    @Override
    public NPC h(UUID uUID) {
        if (uUID.version() == 2) {
            long l2 = uUID.getMostSignificantBits();
            l2 &= 0xFFFFFFFFFFFFDFFFL;
            uUID = new UUID(l2 |= 0x4000L, uUID.getLeastSignificantBits());
        }
        return this.bht.get(uUID);
    }

    @Override
    public NPC o(UUID uUID) {
        NPC nPC;
        if (uUID.version() == 2) {
            long l2 = uUID.getMostSignificantBits();
            l2 &= 0xFFFFFFFFFFFFDFFFL;
            uUID = new UUID(l2 |= 0x4000L, uUID.getLeastSignificantBits());
        }
        if ((nPC = this.h(uUID)) != null) {
            return nPC;
        }
        for (NPCRegistry nPCRegistry : NexusCoreAPI.ik()) {
            NPC nPC2;
            if (nPCRegistry == this || (nPC2 = nPCRegistry.h(uUID)) == null) continue;
            return nPC2;
        }
        return null;
    }

    @Override
    public String jx() {
        return this.bhp;
    }

    @Override
    public NPC e(Entity entity) {
        return entity instanceof hz ? ((hz)entity).getNPC() : null;
    }

    @Override
    public boolean f(Entity entity) {
        return this.e(entity) != null;
    }

    @Override
    public Iterator<NPC> iterator() {
        return new hi(this);
    }

    @Override
    public void nA() {
        this.bhs.c(this);
        this.bhs.nn();
    }

    @Override
    public Iterable<NPC> nB() {
        ArrayList<NPC> arrayList = new ArrayList<NPC>(this.bhq.values());
        arrayList.sort(Comparator.comparing(NPC::mY));
        return arrayList;
    }

    static {
        bhu = nL.h("JupNEXxWuOIbepno6fBsdSFghw==", -406953416);
        bhv = nL.h("NOW9bZ0OIHhNDfMxK7QW65cKgA==", 1170026581);
        bhw = nL.h("7ACrSwGEqY8jPi76wspmQyv5MZU=", 1717004603);
        bhx = nL.h("6P2efMqsOBKoSMoW", -1027393607);
        bhy = nL.h("/DMiuDEBcis=", -872619279);
        bhz = nL.h("dzJRFA==", 1015071566);
        bhA = nL.h("+ykoja3OTFlJ/GMYk6NC", 1127628454);
        bhB = nL.h("PFiKZ7vJFBEisP+K", -1421183988);
        bhC = nL.h("6unXHkZvGxT8bQ3ExA==", -478342999);
        bhD = nL.h("9KYst8Rjmi2plwhfu/ahzRhjFMOcDvk=", -536470385);
        bhE = nL.h("55ooEXhu6qK2fw==", -1068409640);
    }
}

