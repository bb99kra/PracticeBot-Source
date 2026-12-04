package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class kf implements ky {
   private kh buK;
   final List<kv> buL = new ArrayList<>();
   float buM = -1.0F;
   final List<kv> buN = new ArrayList<>();
   NPC npc;
   boolean apl;
   final ac<kv> buO = ac.d(3);
   final ac<kv> buP = ac.d(3);
   static final AStarMachine<kk, ki> buQ = AStarMachine.jP();

   public void a(kv var1) {
      this.buL.add(var1);
      this.rN();
   }

   public void k(Collection<kv> var1) {
      this.buL.addAll(var1);
      this.rN();
   }

   public void b(kv var1) {
      this.buN.add(var1);
      this.rN();
   }

   public void l(Collection<kv> var1) {
      this.buN.addAll(var1);
      this.rN();
   }

   @Override
   public kw a(CommandSender var1, CommandContext var2) {
      if (!(var1 instanceof Player var3)) {
         Messaging.a(var1, buR);
         return null;
      } else {
         return new kg(this, var3, var1);
      }
   }

   @Override
   public boolean iH() {
      return this.apl;
   }

   @Override
   public void load(DataKey var1) {
      DataKey var2 = var1.A(buS) ? var1.z1(buS) : var1.z1(buT);

      for (DataKey var4 : var2.ok()) {
         kv var5 = PersistenceLoader.a(kv.class, var4);
         if (var5 != null) {
            this.buL.add(var5);
         }
      }

      DataKey var7 = var1.A(buU) ? var1.z1(buU) : var1.z1(buV);

      for (DataKey var9 : var7.ok()) {
         kv var6 = PersistenceLoader.a(kv.class, var9);
         if (var6 != null) {
            this.buN.add(var6);
         }
      }

      if (var1.A(buW)) {
         this.buM = (float)var1.getDouble(buW);
      }

      this.rN();
   }

   @Override
   public void onRemove() {
      if (this.buK != null) {
         this.buK.rT();
         this.npc.mW().b(this.buK);
         this.buK = null;
      }
   }

   @Override
   public void bx(NPC var1) {
      this.npc = var1;
      if (this.buK == null) {
         this.buK = new kh(this);
         var1.mW().a(this.buK);
      }
   }

   void rN() {
      this.buO.clear();
      this.buP.clear();

      for (kv var2 : this.buN) {
         Location var3 = var2.getLocation();
         this.buO.a(new long[]{var3.getBlockX(), var3.getBlockY(), var3.getBlockZ()}, var2);
         this.buP.a(new long[]{var3.getBlockX(), var3.getBlockY(), var3.getBlockZ()}, var2);
      }

      for (kv var5 : this.buL) {
         Location var6 = var5.getLocation();
         this.buP.a(new long[]{var6.getBlockX(), var6.getBlockY(), var6.getBlockZ()}, var5);
      }

      if (this.buK != null) {
         this.buK.rT();
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.B(buS);
      DataKey var2 = var1.z1(buT);

      for (int var3 = 0; var3 < this.buL.size(); var3++) {
         PersistenceLoader.a(this.buL.get(var3), var2.S(var3));
      }

      var1.B(buU);
      var2 = var1.z1(buV);

      for (int var5 = 0; var5 < this.buN.size(); var5++) {
         PersistenceLoader.a(this.buN.get(var5), var2.S(var5));
      }

      if (this.buM != -1.0F) {
         var1.setDouble(buW, this.buM);
      }
   }

   @Override
   public void q(boolean var1) {
      this.apl = var1;
      if (this.buK != null) {
         this.buK.rT();
      }
   }

   @Override
   public Iterable<kv> rO() {
      return Iterables.concat(this.buL, this.buN);
   }
}
