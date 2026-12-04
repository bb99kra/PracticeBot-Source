/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.npc;

import com.google.common.base.Optional;
import com.sheldera.nexusnpc.api.ai.BehaviorController;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCRemoveByCommandSenderEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.MetadataStore;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

public interface NPC
extends Agent,
Cloneable {
    public void g(Runnable var1);

    public void k(Class<? extends Trait> var1);

    public void a(Trait var1);

    public NPC mS();

    public NPC mT();

    public MetadataStore mU();

    default public boolean np() {
        return this.a(DespawnReason.PLUGIN);
    }

    public boolean a(DespawnReason var1);

    public void mV();

    default public void j(CommandSender commandSender) {
        Bukkit.getPluginManager().callEvent((Event)new NPCRemoveByCommandSenderEvent(this, commandSender));
        this.mV();
    }

    public void g(Location var1);

    public BlockBreaker a(Block var1, BlockBreaker$BlockBreakerConfiguration var2);

    default public Entity getCosmeticEntity() {
        return this.jw();
    }

    default public EntityType nq() {
        return this.l(MobType.class).getType();
    }

    public BehaviorController mW();

    public Entity jw();

    public String mX();

    public int mY();

    public Supplier<ItemStack> mZ();

    public UUID na();

    public String jx();

    public Navigator jn();

    public <T extends Trait> T l(Class<T> var1);

    public NPCRegistry nb();

    public String nc();

    public Location nr();

    @Deprecated
    public <T extends Trait> T m(Class<T> var1);

    public <T extends Trait> T n(Class<T> var1);

    default public <T extends Trait> Optional<T> q(Class<T> clazz) {
        return Optional.fromNullable(this.n(clazz));
    }

    public Iterable<Trait> nd();

    public UUID iE();

    public boolean o(Class<? extends Trait> var1);

    default public boolean ns() {
        return this.mU().a(NPC$Metadata.FLYABLE, false);
    }

    default public boolean q(Player player) {
        PlayerFilter playerFilter = this.n(PlayerFilter.class);
        return playerFilter != null ? playerFilter.isHidden(player) : false;
    }

    default public boolean nt() {
        return this.mU().a(NPC$Metadata.DEFAULT_PROTECTED, true);
    }

    default public boolean nu() {
        return this.mU().a(NPC$Metadata.FLUID_PUSHABLE, !this.nt());
    }

    public boolean nv();

    public boolean a(NPC$NPCUpdate var1);

    public void load(DataKey var1);

    public void p(Class<? extends Trait> var1);

    public boolean ne();

    public void save(DataKey var1);

    public void b(NPC$NPCUpdate var1);

    default public void aa(boolean bl2) {
        this.mU().c(NPC$Metadata.ALWAYS_USE_NAME_HOLOGRAM, bl2);
    }

    public void c(EntityType var1);

    default public void ab(boolean bl2) {
        this.mU().c(NPC$Metadata.FLYABLE, bl2);
    }

    public void k(Supplier<ItemStack> var1);

    public void h(Location var1);

    public void s0(String var1);

    default public void ac(boolean bl2) {
        this.mU().c(NPC$Metadata.DEFAULT_PROTECTED, bl2);
    }

    public void setSneaking(boolean var1);

    default public void ad(boolean bl2) {
        this.mU().c(NPC$Metadata.USE_MINECRAFT_AI, bl2);
    }

    public boolean nw();

    public boolean nx();

    default public boolean i(Location location) {
        return this.a(location, SpawnReason.PLUGIN);
    }

    default public boolean a(Location location, Consumer<Entity> consumer) {
        return this.a(location, SpawnReason.PLUGIN, consumer);
    }

    default public boolean a(Location location, SpawnReason spawnReason) {
        return this.a(location, spawnReason, null);
    }

    public boolean a(Location var1, SpawnReason var2, Consumer<Entity> var3);

    public void a(SpeechContext var1);

    public void a(Location var1, PlayerTeleportEvent.TeleportCause var2);

    default public boolean ny() {
        return this.mU().a(NPC$Metadata.USE_MINECRAFT_AI, false);
    }
}

