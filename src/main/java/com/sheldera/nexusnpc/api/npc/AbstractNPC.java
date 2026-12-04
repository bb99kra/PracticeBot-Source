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
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;

public abstract class AbstractNPC implements NPC {
   private final List<String> aEo = new ArrayList<>();
   protected Object aEp;
   protected String aEq;
   private final BehaviorController aEr = new SimpleBehaviorController();
   private final int aEs;
   private Supplier<ItemStack> aEt = () -> {
      Material var1x = this.mU().b(NPC$Metadata.ITEM_ID) ? Material.getMaterial(this.mU().a(NPC$Metadata.ITEM_ID), false) : null;
      int var2x = this.mU().a(NPC$Metadata.ITEM_DATA, this.mU().b(aEX, 0));
      if (var1x == Material.AIR || var1x == null) {
         var1x = Material.STONE;
         Messaging.f(this.mY(), aEY);
      }

      return new ItemStack(var1x, this.mU().a(NPC$Metadata.ITEM_AMOUNT, 1), (short)var2x);
   };
   private final MetadataStore aEu = new SimpleMetadataStore();
   private String name;
   protected final NexusPlugin aEv;
   private final NPCRegistry aEw;
   private final List<Runnable> aEx = new ArrayList<>();
   public final TraitLookup aEy;
   private final UUID aEz;
   private static final String[] aEA = new String[]{AbstractNPC.aEZ, AbstractNPC.aFa};

   public AbstractNPC(UUID var1, int var2, String var3, NPCRegistry var4, NexusPlugin var5) {
      this.aEz = var1;
      this.aEs = var2;
      this.aEw = var4;
      this.aEv = var5;
      this.aEy = new TraitLookup$ArrayTraitLookup(var5.iq().nP().size() + 32);
      this.s1(var3);
   }

   @Override
   public void g(Runnable var1) {
      this.aEx.add(var1);
   }

   @Override
   public void k(Class<? extends Trait> var1) {
      this.a(this.aEv.iq().m(var1));
   }

   @Override
   public void a(Trait var1) {
      if (var1 == null) {
         Messaging.f(aEB);
      } else {
         Trait var2 = this.aEy.O(var1.getTraitId());
         if (var2 != null) {
            Messaging.d(aEC, this, aED, var2, aEE, var1);
            var2.onRemove();
            this.aEx.remove(var2);
         }

         var1.linkToNPC(this);
         Bukkit.getPluginManager().registerEvents(var1, this.aEv);
         this.aEy.a(var1.getTraitId(), var1);
         if (this.nv()) {
            var1.onSpawn();
         }

         if (var1.isRunImplemented()) {
            this.aEx.add(var1);
         }

         Bukkit.getPluginManager().callEvent(new NPCAddTraitEvent(this, var1));
      }
   }

   @Override
   public NPC mS() {
      return this.mT();
   }

   @Override
   public NPC mT() {
      NPC var1 = this.aEw.a(this.l(MobType.class).getType(), this.nc());
      MemoryDataKey var2 = new MemoryDataKey();
      this.save(var2);
      var1.load(var2);

      for (Trait var4 : var1.nd()) {
         var4.onCopy();
      }

      Bukkit.getPluginManager().callEvent(new NPCCloneEvent(this, var1));
      return var1;
   }

   @Override
   public MetadataStore mU() {
      return this.aEu;
   }

   @Override
   public void mV() {
      Bukkit.getPluginManager().callEvent(new NPCRemoveEvent(this));
      this.aEx.clear();
      this.aEy.forEach(var0 -> {
         HandlerList.unregisterAll(var0);
         var0.onRemove(RemoveReason.DESTROYED);
      });
      this.aEy.clear();
      this.aEr.clear();
      this.aEw.aj(this);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         AbstractNPC var2 = (AbstractNPC)var1;
         return Objects.equals(this.aEz, var2.aEz);
      } else {
         return false;
      }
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
      int var1 = SpigotUtil.d(this.iB());
      String var2 = Placeholders.b(this.aEq != null ? this.aEq : Messaging.H(this.name), null, this);
      if (Messaging.K(var2).length() > var1) {
         Messaging.f(aEF, this.aEs, aEG + var1 + aEH, var2, aEI, var2.substring(0, var1));
         var2 = var2.substring(0, var1);
      }

      return var2;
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
      if (this.iB() == EntityType.PLAYER) {
         UUID var1 = this.iE();
         if (var1.version() == 4) {
            long var2 = var1.getMostSignificantBits();
            var2 &= -16385L;
            var2 |= 8192L;
            return new UUID(var2, var1.getLeastSignificantBits());
         }
      }

      return this.iE();
   }

   @Override
   public String jx() {
      return Messaging.K(this.aEq);
   }

   @Override
   public <T extends Trait> T l(Class<T> var1) {
      Trait var2 = this.aEy.O(this.aEv.iq().w(var1));
      if (var2 == null) {
         var2 = this.aEv.iq().m(var1);
         this.a(var2);
      }

      return (T)var1.cast(var2);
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
   public <T extends Trait> T m(Class<T> var1) {
      return this.l(var1);
   }

   @Override
   public <T extends Trait> T n(Class<T> var1) {
      return (T)var1.cast(this.aEy.O(NexusCoreAPI.iq().w(var1)));
   }

   @Override
   public Iterable<Trait> nd() {
      return this.aEy.nY();
   }

   @Override
   public UUID iE() {
      return this.aEz;
   }

   @Override
   public int hashCode() {
      return 31 + this.aEz.hashCode();
   }

   @Override
   public boolean o(Class<? extends Trait> var1) {
      return this.aEy.P(this.aEv.iq().w(var1));
   }

   @Override
   public void load(DataKey var1) {
      this.s1(var1.getString(aEJ));
      if (var1.A(aEK)) {
         ItemStack var2 = ItemStorage.u(var1.z1(aEK));
         this.k(() -> var2.clone());
      }

      this.aEu.a(var1.z1(aEL));
      String var10 = var1.getString(aEM);
      if (var10.isEmpty()) {
         Messaging.f(aEN, this);
      } else {
         HashSet var3 = Sets.newHashSet(Splitter.on(',').omitEmptyStrings().split(var10));
         DataKey var4 = var1.z1(aEO);

         for (String var8 : aEA) {
            DataKey var9 = var4.z1(var8);
            if (var9.op()) {
               this.c(var9);
               var3.remove(var8);
            }
         }

         for (DataKey var12 : Iterables.transform(var3, var4::z1)) {
            this.c(var12);
         }
      }
   }

   private void c(DataKey var1) {
      Class var2 = this.aEv.iq().w1(var1.name());
      if (var2 == null) {
         Messaging.b(aEP, var1.name(), this.mY());
      } else {
         Trait var3;
         if (this.o(var2)) {
            var3 = this.n(var2);
         } else {
            var3 = this.aEv.iq().m(var2);
            if (var3 == null) {
               Messaging.b(aEP, var1.name(), this.mY());
               return;
            }

            this.a(var3);
         }

         try {
            PersistenceLoader.b(var3, var1);
            var3.load(var1);
         } catch (Throwable var5) {
            if (Messaging.ow()) {
               var5.printStackTrace();
            }

            Messaging.a(aEP, var1.name(), this.mY());
         }
      }
   }

   @Override
   public void p(Class<? extends Trait> var1) {
      Trait var2 = this.aEy.Q(this.aEv.iq().w(var1));
      if (var2 != null) {
         Bukkit.getPluginManager().callEvent(new NPCRemoveTraitEvent(this, var2));
         this.aEo.add(aEQ + var2.getName());
         if (var2.isRunImplemented()) {
            this.aEx.remove(var2);
         }

         HandlerList.unregisterAll(var2);
         var2.onRemove(RemoveReason.REMOVAL);
      }
   }

   @Override
   public boolean ne() {
      return this.aEq != null && this.aEq.length() > 16 && this.iB() == EntityType.PLAYER
         || this.mU().a(NPC$Metadata.ALWAYS_USE_NAME_HOLOGRAM, false)
         || this.aEq != null && this.aEq.contains(aER) && this.iB() != EntityType.PLAYER
         || !Placeholders.b(this.name, null, this).equals(this.name);
   }

   @Override
   public void save(DataKey var1) {
      if (this.aEu.a(NPC$Metadata.SHOULD_SAVE, true)) {
         this.aEu.b(var1.z1(aEL));
         var1.setString(aEJ, this.name);
         var1.setString(aES, this.aEz.toString());
         if (this.mU().b(NPC$Metadata.ITEM_ID)) {
            ItemStack var2 = this.aEt.get();
            ItemStorage.a(var1.z1(aEK), var2);
         } else {
            var1.B(aEK);
         }

         Set var5 = Splitter.on(',').omitEmptyStrings().splitToStream(var1.getString(aEM)).collect(Collectors.toSet());
         this.aEy.forEach(var3 -> {
            this.aEo.remove(aEQ + var3.getName());
            var5.add(var3.getName());
            DataKey var4x = var1.z1(aEQ + var3.getName());

            try {
               var3.save(var4x);
            } catch (Throwable var7) {
               Messaging.f(aET, var3, aEU, this);
               var7.printStackTrace();
               return;
            }

            try {
               PersistenceLoader.a(var3, var4x);
            } catch (Throwable var6) {
               Messaging.f(aEV, var3, aEW, this);
               var6.printStackTrace();
            }
         });

         for (String var4 : this.aEo) {
            if (var4.startsWith(aEQ)) {
               var5.remove(var4.replace(aEQ, ""));
            }

            var1.B(var4);
         }

         var1.setString(aEM, Joiner.on(',').join(var5));
         this.aEo.clear();
      }
   }

   @Override
   public void k(Supplier<ItemStack> var1) {
      this.aEt = var1;
      ItemStack var2 = (ItemStack)var1.get();
      if (var2 != null) {
         this.mU().b(NPC$Metadata.ITEM_ID, var2.getType().name());
         this.mU().b(NPC$Metadata.ITEM_DATA, var2.getData().getData());
         this.mU().b(NPC$Metadata.ITEM_AMOUNT, var2.getAmount());
      }
   }

   @Override
   public void s0(String var1) {
      if (!var1.equals(this.name)) {
         NPCRenameEvent var2 = new NPCRenameEvent(this, this.name, var1);
         Bukkit.getPluginManager().callEvent(var2);
         this.s1(var2.lA());
         if (this.nv()) {
            Entity var3 = this.jw();
            if (var3.getType() == EntityType.PLAYER && !this.ne()) {
               Location var4 = var3.getLocation();
               this.a(DespawnReason.PENDING_RESPAWN);
               this.i(var4);
            }
         }
      }
   }

   public void s1(String var1) {
      this.name = var1;
      this.aEp = Messaging.G(this.name);
      this.aEq = Messaging.H(this.name);
   }

   private void a(Entity var1, Location var2, int var3, TeleportCause var4) {
      Entity var5 = var1.getPassenger();
      var1.eject();
      if (!var2.getWorld().equals(var1.getWorld())) {
         NexusCoreAPI.in().a(var1, () -> SpigotUtil.b(var1, var2, var4), (long)(var3++));
      } else {
         SpigotUtil.b(var1, var2, var4);
      }

      if (var5 != null) {
         this.a(var5, var2, var3++, var4);
         Runnable var6 = () -> var1.setPassenger(var5);
         if (!var2.getWorld().equals(var1.getWorld())) {
            NexusCoreAPI.in().a(var1, var6, (long)var3);
         } else {
            var6.run();
         }
      }
   }

   @Override
   public void a(Location var1, TeleportCause var2) {
      if (this.nv()) {
         NPCTeleportEvent var3 = new NPCTeleportEvent(this, var1);
         Bukkit.getPluginManager().callEvent(var3);
         if (!var3.isCancelled()) {
            Entity var4 = this.jw();

            while (var4.getVehicle() != null) {
               var4 = var4.getVehicle();
            }

            var1.getBlock().getChunk();
            this.a(var4, var1, 5, var2);
         }
      }
   }

   public void update() {
      for (int var1 = 0; var1 < this.aEx.size(); var1++) {
         this.aEx.get(var1).run();
      }

      if (this.nv()) {
         this.aEr.run();
      }
   }
}
