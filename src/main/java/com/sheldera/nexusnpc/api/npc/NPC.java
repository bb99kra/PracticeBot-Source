package com.sheldera.nexusnpc.api.npc;

import com.google.common.base.Optional;
import com.sheldera.nexusnpc.api.ai.BehaviorController;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCRemoveByCommandSenderEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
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
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;

public interface NPC extends Agent, Cloneable {
   void g(Runnable var1);

   void k(Class<? extends Trait> var1);

   void a(Trait var1);

   NPC mS();

   NPC mT();

   MetadataStore mU();

   default boolean np() {
      return this.a(DespawnReason.PLUGIN);
   }

   boolean a(DespawnReason var1);

   void mV();

   default void j(CommandSender var1) {
      Bukkit.getPluginManager().callEvent(new NPCRemoveByCommandSenderEvent(this, var1));
      this.mV();
   }

   void g(Location var1);

   BlockBreaker a(Block var1, BlockBreaker$BlockBreakerConfiguration var2);

   default Entity getCosmeticEntity() {
      return this.jw();
   }

   default EntityType nq() {
      return this.l(MobType.class).getType();
   }

   BehaviorController mW();

   Entity jw();

   String mX();

   int mY();

   Supplier<ItemStack> mZ();

   UUID na();

   String jx();

   Navigator jn();

   <T extends Trait> T l(Class<T> var1);

   NPCRegistry nb();

   String nc();

   Location nr();

   @Deprecated
   <T extends Trait> T m(Class<T> var1);

   <T extends Trait> T n(Class<T> var1);

   default <T extends Trait> Optional<T> q(Class<T> var1) {
      return Optional.fromNullable(this.n(var1));
   }

   Iterable<Trait> nd();

   UUID iE();

   boolean o(Class<? extends Trait> var1);

   default boolean ns() {
      return this.mU().a(NPC$Metadata.FLYABLE, false);
   }

   default boolean q(Player var1) {
      PlayerFilter var2 = this.n(PlayerFilter.class);
      return var2 != null ? var2.isHidden(var1) : false;
   }

   default boolean nt() {
      return this.mU().a(NPC$Metadata.DEFAULT_PROTECTED, true);
   }

   default boolean nu() {
      return this.mU().a(NPC$Metadata.FLUID_PUSHABLE, !this.nt());
   }

   boolean nv();

   boolean a(NPC$NPCUpdate var1);

   void load(DataKey var1);

   void p(Class<? extends Trait> var1);

   boolean ne();

   void save(DataKey var1);

   void b(NPC$NPCUpdate var1);

   default void aa(boolean var1) {
      this.mU().c(NPC$Metadata.ALWAYS_USE_NAME_HOLOGRAM, var1);
   }

   void c(EntityType var1);

   default void ab(boolean var1) {
      this.mU().c(NPC$Metadata.FLYABLE, var1);
   }

   void k(Supplier<ItemStack> var1);

   void h(Location var1);

   void s0(String var1);

   default void ac(boolean var1) {
      this.mU().c(NPC$Metadata.DEFAULT_PROTECTED, var1);
   }

   void setSneaking(boolean var1);

   default void ad(boolean var1) {
      this.mU().c(NPC$Metadata.USE_MINECRAFT_AI, var1);
   }

   boolean nw();

   boolean nx();

   default boolean i(Location var1) {
      return this.a(var1, SpawnReason.PLUGIN);
   }

   default boolean a(Location var1, Consumer<Entity> var2) {
      return this.a(var1, SpawnReason.PLUGIN, var2);
   }

   default boolean a(Location var1, SpawnReason var2) {
      return this.a(var1, var2, null);
   }

   boolean a(Location var1, SpawnReason var2, Consumer<Entity> var3);

   void a(SpeechContext var1);

   void a(Location var1, TeleportCause var2);

   default boolean ny() {
      return this.mU().a(NPC$Metadata.USE_MINECRAFT_AI, false);
   }
}
