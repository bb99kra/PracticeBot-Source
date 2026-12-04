package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.trait.Inventory;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.core.trait.ChunkTicketTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

final class ut implements TraitFactory, Listener {
   private final List<TraitInfo> doS = new ArrayList<>();
   private final Map<String, TraitInfo> doT = new HashMap<>();
   final AtomicInteger doU = new AtomicInteger();
   private final ClassValue<Integer> doV = new uu(this);
   private final Plugin doW;

   ut(Plugin var1, jB var2) {
      this.doW = var1;
      this.b(TraitInfo.x(MobType.class).nQ());
      this.b(TraitInfo.x(ChunkTicketTrait.class).nQ());
      this.b(TraitInfo.x(CurrentLocation.class));
      this.b(TraitInfo.x(Spawned.class));
      this.b(TraitInfo.x(Inventory.class));
      this.b(TraitInfo.x(FollowTrait.class));
      this.b(TraitInfo.x(LookClose.class));
      this.b(TraitInfo.x(RotationTrait.class));
      this.b(TraitInfo.x(SkinTrait.class));
      this.b(TraitInfo.x(HologramTrait.class));
      this.b(TraitInfo.x(ScoreboardTrait.class).l(() -> new ScoreboardTrait(var2.rl())));
   }

   @Override
   public void a(TraitInfo var1) {
      if (var1 != null) {
         this.doS.remove(var1);
         this.doT.values().remove(var1);
         this.doV.remove(var1.lG());
      }
   }

   @Override
   public int w(Class<? extends Trait> var1) {
      return this.doV.get(var1);
   }

   @Override
   public Collection<TraitInfo> nP() {
      return List.copyOf(this.doT.values());
   }

   @Override
   public TraitTemplateParser v1(String var1) {
      TraitInfo var2 = this.eK(var1);
      return var2 == null ? null : var2.nS();
   }

   @Override
   public <T extends Trait> T m(Class<T> var1) {
      for (TraitInfo var3 : this.doT.values()) {
         if (var3.lG() == var1) {
            return var3.nX();
         }
      }

      return null;
   }

   @Override
   public <T extends Trait> T w0(String var1) {
      TraitInfo var2 = this.eK(var1);
      return var2 == null ? null : var2.nX();
   }

   @Override
   public Class<? extends Trait> w1(String var1) {
      TraitInfo var2 = this.eK(var1);
      return var2 == null ? null : var2.lG();
   }

   @Override
   public void b(TraitInfo var1) {
      Objects.requireNonNull(var1, "info");
      var1.nR();
      String var2 = Objects.requireNonNull(var1.nT(), "trait name").toLowerCase(Locale.ROOT);
      if (this.doT.putIfAbsent(var2, var1) != null) {
         throw new IllegalArgumentException("Trait name " + var2 + " already registered");
      } else {
         if (var1.nU()) {
            this.doS.add(var1);
         }

         var1.a(this.doW);
      }
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onNpcCreate(NPCCreateEvent var1) {
      for (TraitInfo var3 : this.doS) {
         if (!var1.getNPC().o(var3.lG())) {
            var1.getNPC().a(var3.nX());
         }
      }
   }

   private TraitInfo eK(String var1) {
      return var1 == null ? null : this.doT.get(var1.toLowerCase(Locale.ROOT));
   }
}
