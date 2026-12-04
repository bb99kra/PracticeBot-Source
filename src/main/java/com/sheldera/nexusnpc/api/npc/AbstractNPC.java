/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.npc;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.ai.BehaviorController;
import com.sheldera.nexusnpc.api.ai.SimpleBehaviorController;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCAddTraitEvent;
import com.sheldera.nexusnpc.api.event.NPCCloneEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveTraitEvent;
import com.sheldera.nexusnpc.api.event.NPCRenameEvent;
import com.sheldera.nexusnpc.api.event.NPCTeleportEvent;
import com.sheldera.nexusnpc.api.npc.MetadataStore;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.npc.SimpleMetadataStore;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitLookup;
import com.sheldera.nexusnpc.api.trait.TraitLookup$ArrayTraitLookup;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public abstract class AbstractNPC
implements NPC {
    private final List<String> aEo = new ArrayList<String>();
    protected Object aEp;
    protected String aEq;
    private final BehaviorController aEr = new SimpleBehaviorController();
    private final int aEs;
    private Supplier<ItemStack> aEt = () -> {
        Material material = this.mU().b(NPC$Metadata.ITEM_ID) ? Material.getMaterial((String)((String)this.mU().a(NPC$Metadata.ITEM_ID)), (boolean)false) : null;
        int n2 = this.mU().a(NPC$Metadata.ITEM_DATA, this.mU().b(aEX, 0));
        if (material == Material.AIR || material == null) {
            material = Material.STONE;
            Messaging.f(this.mY(), aEY);
        }
        return new ItemStack(material, this.mU().a(NPC$Metadata.ITEM_AMOUNT, 1).intValue(), (short)n2);
    };
    private final MetadataStore aEu = new SimpleMetadataStore();
    private String name;
    protected final NexusPlugin aEv;
    private final NPCRegistry aEw;
    private final List<Runnable> aEx = new ArrayList<Runnable>();
    public final TraitLookup aEy;
    private final UUID aEz;
    private static final String[] aEA;
    private static final /* synthetic */ String aEB;
    private static final /* synthetic */ String aEC;
    private static final /* synthetic */ String aED;
    private static final /* synthetic */ String aEE;
    private static final /* synthetic */ String aEF;
    private static final /* synthetic */ String aEG;
    private static final /* synthetic */ String aEH;
    private static final /* synthetic */ String aEI;
    private static final /* synthetic */ String aEJ;
    private static final /* synthetic */ String aEK;
    private static final /* synthetic */ String aEL;
    private static final /* synthetic */ String aEM;
    private static final /* synthetic */ String aEN;
    private static final /* synthetic */ String aEO;
    private static final /* synthetic */ String aEP;
    private static final /* synthetic */ String aEQ;
    private static final /* synthetic */ String aER;
    private static final /* synthetic */ String aES;
    private static final /* synthetic */ String aET;
    private static final /* synthetic */ String aEU;
    private static final /* synthetic */ String aEV;
    private static final /* synthetic */ String aEW;
    private static final /* synthetic */ String aEX;
    private static final /* synthetic */ String aEY;
    private static final /* synthetic */ String aEZ;
    private static final /* synthetic */ String aFa;

    public AbstractNPC(UUID uUID, int n2, String string, NPCRegistry nPCRegistry, NexusPlugin nexusPlugin) {
        this.aEz = uUID;
        this.aEs = n2;
        this.aEw = nPCRegistry;
        this.aEv = nexusPlugin;
        this.aEy = new TraitLookup$ArrayTraitLookup(nexusPlugin.iq().nP().size() + 32);
        this.s1(string);
    }

    @Override
    public void g(Runnable runnable) {
        this.aEx.add(runnable);
    }

    @Override
    public void k(Class<? extends Trait> clazz) {
        this.a(this.aEv.iq().m(clazz));
    }

    @Override
    public void a(Trait trait) {
        if (trait == null) {
            Messaging.f(aEB);
            return;
        }
        Trait trait2 = this.aEy.O(trait.getTraitId());
        if (trait2 != null) {
            Messaging.d(aEC, this, aED, trait2, aEE, trait);
            trait2.onRemove();
            this.aEx.remove(trait2);
        }
        trait.linkToNPC(this);
        Bukkit.getPluginManager().registerEvents((Listener)trait, (Plugin)this.aEv);
        this.aEy.a(trait.getTraitId(), trait);
        if (this.nv()) {
            trait.onSpawn();
        }
        if (trait.isRunImplemented()) {
            this.aEx.add(trait);
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCAddTraitEvent((NPC)this, trait));
    }

    @Override
    public NPC mS() {
        return this.mT();
    }

    @Override
    public NPC mT() {
        NPC nPC = this.aEw.a(this.l(MobType.class).getType(), this.nc());
        MemoryDataKey memoryDataKey = new MemoryDataKey();
        this.save(memoryDataKey);
        nPC.load(memoryDataKey);
        for (Trait trait : nPC.nd()) {
            trait.onCopy();
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCCloneEvent((NPC)this, nPC));
        return nPC;
    }

    @Override
    public MetadataStore mU() {
        return this.aEu;
    }

    @Override
    public void mV() {
        Bukkit.getPluginManager().callEvent((Event)new NPCRemoveEvent(this));
        this.aEx.clear();
        this.aEy.forEach(trait -> {
            HandlerList.unregisterAll((Listener)trait);
            trait.onRemove(RemoveReason.DESTROYED);
        });
        this.aEy.clear();
        this.aEr.clear();
        this.aEw.aj(this);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        AbstractNPC abstractNPC = (AbstractNPC)object;
        return Objects.equals(this.aEz, abstractNPC.aEz);
    }

    @Override
    public BehaviorController mW() {
        return this.aEr;
    }

    protected EntityType iB() {
        return this.nv() ? this.jw().getType() : this.l(MobType.class).getType();
    }

    @Override
    public String mX() {
        int n2 = SpigotUtil.d(this.iB());
        String string = Placeholders.b(this.aEq != null ? this.aEq : Messaging.H(this.name), null, this);
        if (Messaging.K(string).length() > n2) {
            Messaging.f(aEF, this.aEs, aEG + n2 + aEH, string, aEI, string.substring(0, n2));
            string = string.substring(0, n2);
        }
        return string;
    }

    @Override
    public int mY() {
        return this.aEs;
    }

    @Override
    public Supplier<ItemStack> mZ() {
        return this.aEt;
    }

    @Override
    public UUID na() {
        UUID uUID;
        if (this.iB() == EntityType.PLAYER && (uUID = this.iE()).version() == 4) {
            long l2 = uUID.getMostSignificantBits();
            l2 &= 0xFFFFFFFFFFFFBFFFL;
            return new UUID(l2 |= 0x2000L, uUID.getLeastSignificantBits());
        }
        return this.iE();
    }

    @Override
    public String jx() {
        return Messaging.K(this.aEq);
    }

    @Override
    public <T extends Trait> T l(Class<T> clazz) {
        Trait trait = this.aEy.O(this.aEv.iq().w(clazz));
        if (trait == null) {
            trait = this.aEv.iq().m(clazz);
            this.a(trait);
        }
        return (T)((Trait)clazz.cast(trait));
    }

    @Override
    public NPCRegistry nb() {
        return this.aEw;
    }

    @Override
    public String nc() {
        return this.name;
    }

    @Override
    public <T extends Trait> T m(Class<T> clazz) {
        return this.l(clazz);
    }

    @Override
    public <T extends Trait> T n(Class<T> clazz) {
        return (T)((Trait)clazz.cast(this.aEy.O(NexusCoreAPI.iq().w(clazz))));
    }

    @Override
    public Iterable<Trait> nd() {
        return this.aEy.nY();
    }

    @Override
    public UUID iE() {
        return this.aEz;
    }

    public int hashCode() {
        return 31 + this.aEz.hashCode();
    }

    @Override
    public boolean o(Class<? extends Trait> clazz) {
        return this.aEy.P(this.aEv.iq().w(clazz));
    }

    @Override
    public void load(DataKey dataKey) {
        Object object;
        this.s1(dataKey.getString(aEJ));
        if (dataKey.A(aEK)) {
            object = ItemStorage.u(dataKey.z1(aEK));
            this.k(() -> AbstractNPC.d((ItemStack)object));
        }
        this.aEu.a(dataKey.z1(aEL));
        object = dataKey.getString(aEM);
        if (((String)object).isEmpty()) {
            Messaging.f(aEN, this);
            return;
        }
        HashSet hashSet = Sets.newHashSet((Iterable)Splitter.on((char)',').omitEmptyStrings().split((CharSequence)object));
        DataKey dataKey2 = dataKey.z1(aEO);
        for (String string : aEA) {
            DataKey dataKey3 = dataKey2.z1(string);
            if (!dataKey3.op()) continue;
            this.c(dataKey3);
            hashSet.remove(string);
        }
        for (DataKey dataKey4 : Iterables.transform((Iterable)hashSet, dataKey2::z1)) {
            this.c(dataKey4);
        }
    }

    private void c(DataKey dataKey) {
        Trait trait;
        Class<? extends Trait> clazz = this.aEv.iq().w1(dataKey.name());
        if (clazz == null) {
            Messaging.b(aEP, dataKey.name(), this.mY());
            return;
        }
        if (this.o(clazz)) {
            trait = this.n(clazz);
        } else {
            trait = this.aEv.iq().m(clazz);
            if (trait == null) {
                Messaging.b(aEP, dataKey.name(), this.mY());
                return;
            }
            this.a(trait);
        }
        try {
            PersistenceLoader.b(trait, dataKey);
            trait.load(dataKey);
        }
        catch (Throwable throwable) {
            if (Messaging.ow()) {
                throwable.printStackTrace();
            }
            Messaging.a(aEP, dataKey.name(), this.mY());
        }
    }

    @Override
    public void p(Class<? extends Trait> clazz) {
        Trait trait = this.aEy.Q(this.aEv.iq().w(clazz));
        if (trait != null) {
            Bukkit.getPluginManager().callEvent((Event)new NPCRemoveTraitEvent((NPC)this, trait));
            this.aEo.add(aEQ + trait.getName());
            if (trait.isRunImplemented()) {
                this.aEx.remove(trait);
            }
            HandlerList.unregisterAll((Listener)trait);
            trait.onRemove(RemoveReason.REMOVAL);
        }
    }

    @Override
    public boolean ne() {
        return this.aEq != null && this.aEq.length() > 16 && this.iB() == EntityType.PLAYER || this.mU().a(NPC$Metadata.ALWAYS_USE_NAME_HOLOGRAM, false) != false || this.aEq != null && this.aEq.contains(aER) && this.iB() != EntityType.PLAYER || !Placeholders.b(this.name, null, this).equals(this.name);
    }

    @Override
    public void save(DataKey dataKey) {
        Object object;
        if (!this.aEu.a(NPC$Metadata.SHOULD_SAVE, true).booleanValue()) {
            return;
        }
        this.aEu.b(dataKey.z1(aEL));
        dataKey.setString(aEJ, this.name);
        dataKey.setString(aES, this.aEz.toString());
        if (this.mU().b(NPC$Metadata.ITEM_ID)) {
            object = this.aEt.get();
            ItemStorage.a(dataKey.z1(aEK), (ItemStack)object);
        } else {
            dataKey.B(aEK);
        }
        object = Splitter.on((char)',').omitEmptyStrings().splitToStream((CharSequence)dataKey.getString(aEM)).collect(Collectors.toSet());
        this.aEy.forEach(arg_0 -> this.a((Set)object, dataKey, arg_0));
        for (String string : this.aEo) {
            if (string.startsWith(aEQ)) {
                object.remove(string.replace(aEQ, ""));
            }
            dataKey.B(string);
        }
        dataKey.setString(aEM, Joiner.on((char)',').join((Iterable)object));
        this.aEo.clear();
    }

    @Override
    public void k(Supplier<ItemStack> supplier) {
        this.aEt = supplier;
        ItemStack itemStack = supplier.get();
        if (itemStack != null) {
            this.mU().b(NPC$Metadata.ITEM_ID, itemStack.getType().name());
            this.mU().b(NPC$Metadata.ITEM_DATA, (Object)itemStack.getData().getData());
            this.mU().b(NPC$Metadata.ITEM_AMOUNT, (Object)itemStack.getAmount());
        }
    }

    @Override
    public void s0(String string) {
        if (string.equals(this.name)) {
            return;
        }
        NPCRenameEvent nPCRenameEvent = new NPCRenameEvent(this, this.name, string);
        Bukkit.getPluginManager().callEvent((Event)nPCRenameEvent);
        this.s1(nPCRenameEvent.lA());
        if (!this.nv()) {
            return;
        }
        Entity entity = this.jw();
        if (entity.getType() == EntityType.PLAYER && !this.ne()) {
            Location location = entity.getLocation();
            this.a(DespawnReason.PENDING_RESPAWN);
            this.i(location);
        }
    }

    public void s1(String string) {
        this.name = string;
        this.aEp = Messaging.G(this.name);
        this.aEq = Messaging.H(this.name);
    }

    private void a(Entity entity, Location location, int n2, PlayerTeleportEvent.TeleportCause teleportCause) {
        Entity entity2 = entity.getPassenger();
        entity.eject();
        if (!location.getWorld().equals((Object)entity.getWorld())) {
            NexusCoreAPI.in().a(entity, () -> SpigotUtil.b(entity, location, teleportCause), (long)n2++);
        } else {
            SpigotUtil.b(entity, location, teleportCause);
        }
        if (entity2 == null) {
            return;
        }
        this.a(entity2, location, n2++, teleportCause);
        Runnable runnable = () -> entity.setPassenger(entity2);
        if (!location.getWorld().equals((Object)entity.getWorld())) {
            NexusCoreAPI.in().a(entity, runnable, (long)n2);
        } else {
            runnable.run();
        }
    }

    @Override
    public void a(Location location, PlayerTeleportEvent.TeleportCause teleportCause) {
        if (!this.nv()) {
            return;
        }
        NPCTeleportEvent nPCTeleportEvent = new NPCTeleportEvent((NPC)this, location);
        Bukkit.getPluginManager().callEvent((Event)nPCTeleportEvent);
        if (nPCTeleportEvent.isCancelled()) {
            return;
        }
        Entity entity = this.jw();
        while (entity.getVehicle() != null) {
            entity = entity.getVehicle();
        }
        location.getBlock().getChunk();
        this.a(entity, location, 5, teleportCause);
    }

    public void update() {
        for (int i2 = 0; i2 < this.aEx.size(); ++i2) {
            this.aEx.get(i2).run();
        }
        if (this.nv()) {
            this.aEr.run();
        }
    }

    public /* synthetic */ Object clone() {
        return this.mS();
    }

    private /* synthetic */ void a(Set set, DataKey dataKey, Trait trait) {
        this.aEo.remove(aEQ + trait.getName());
        set.add(trait.getName());
        DataKey dataKey2 = dataKey.z1(aEQ + trait.getName());
        try {
            trait.save(dataKey2);
        }
        catch (Throwable throwable) {
            Messaging.f(aET, trait, aEU, this);
            throwable.printStackTrace();
            return;
        }
        try {
            PersistenceLoader.a(trait, dataKey2);
        }
        catch (Throwable throwable) {
            Messaging.f(aEV, trait, aEW, this);
            throwable.printStackTrace();
            return;
        }
    }

    private static /* synthetic */ ItemStack d(ItemStack itemStack) {
        return itemStack.clone();
    }

    static {
        aEB = nL.h("w4Pq87fshNcsWpksnal2jx7GTzYSDS/R/juGcx0GARhaNZTDux8DEs9CUwQGP6H/3FSr8XHNe326", -477016359);
        aEC = nL.h("ihq9", -36778064);
        aED = nL.h("h4NiVv64TH7blx9jUvRe", 785236818);
        aEE = nL.h("dVPQjQ==", 1349067541);
        aEF = nL.h("5YI=", 1100276409);
        aEG = nL.h("095L7wpzT7jYbtcqFOuzThwX4SDYt2TIsdpJJnucMcXUB3YhsvI=", 1335579630);
        aEH = nL.h("50zKvCevtmaLt5O6", 1371450879);
        aEI = nL.h("U2c=", 227861300);
        aEJ = nL.h("cC/Y8Q==", 1575901672);
        aEK = nL.h("v5kyz1mQ76lGBR8o", -510448541);
        aEL = nL.h("65CDh0ly5vc=", 1603911316);
        aEM = nL.h("bZj+xMZU2FlXwQ==", -2063587290);
        aEN = nL.h("OsSyizMAwP1wwu/HvOEvPIwLwZ5ssBhUY7bdfQTcJOK+gKe5Y2bdePIwMyYWGg==", 437669093);
        aEO = nL.h("EsEBoRES", -1399768646);
        aEP = nL.h("oYEiFqVOUyQdSOk2/WwRcynU3v3lAUK0CYO129ctv7264GKJUYYRbw==", 601497634);
        aEQ = nL.h("a/qFlFtZVw==", 1890449838);
        aER = nL.h("tg8=", -1428115417);
        aES = nL.h("YKWk0g==", 927262917);
        aET = nL.h("1ZeC4IHL/e0yGx31", -1455363145);
        aEU = nL.h("TpDd85iNdmnrdEGeJ+A=", 991472229);
        aEV = nL.h("ohiBXYphC2VnF+XCOUrVCZeeT/JMPxasfNWv2AYKWlQiuRBjlA==", 1369626650);
        aEW = nL.h("xlnhiQnUBg==", 1088785422);
        aEX = nL.h("0Niu7IMmXpc4qqi8P4Xn+dqJ", 1017742719);
        aEY = nL.h("e7AIVbb18VHdr4UQqwzxKN4oncbV2wh3mw9LwQ3wY1mgvc4h", 869044412);
        aEZ = nL.h("u2D3sNMob4E=", 1727984121);
        aFa = nL.h("5qiGqg==", 394323694);
        aEA = new String[]{aEZ, aFa};
    }
}

