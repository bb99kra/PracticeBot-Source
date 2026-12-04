package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.event.NavigatorCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class NavigatorParameters implements Cloneable {
   private int aoK = 20;
   private double aoL;
   private AttackStrategy aoM;
   private boolean aoN;
   private float aoO = 1.0F;
   private List<NavigatorCallback> aoP = new ArrayList<>();
   private boolean aoQ;
   private AttackStrategy aoR;
   private double aoS = -1.0;
   private double aoT = 2.0;
   private BlockExaminer[] aoU;
   private int aoV = -1;
   private NavigatorParameters$PathStrategyFactory aoW;
   private Function<Navigator, Location> aoX;
   private Function<Entity, Location> aoY;
   private double aoZ = 1.0;
   private PathfinderType apa;
   private float apb;
   private List<Runnable> apc = new ArrayList<>();
   private float apd = 1.0F;
   private int ape = -1;
   private float apf;
   private StuckAction apg;
   private int aph;
   private static final Function<Entity, Location> api = Entity::getLocation;
   private static final BlockExaminer[] apj = new BlockExaminer[0];

   public NavigatorParameters a(Runnable var1) {
      this.apc.add(var1);
      return this;
   }

   public NavigatorParameters a(NavigatorCallback var1) {
      this.aoP.add(var1);
      return this;
   }

   public int iM() {
      return this.aoK;
   }

   public NavigatorParameters x0(int var1) {
      this.aoK = var1;
      return this;
   }

   public double iN() {
      return this.aoL;
   }

   public NavigatorParameters h(double var1) {
      this.aoL = var1;
      return this;
   }

   public AttackStrategy iO() {
      return this.aoM == null ? this.aoR : this.aoM;
   }

   public void a(AttackStrategy var1) {
      this.aoM = var1;
   }

   public boolean iP() {
      return this.aoN;
   }

   public NavigatorParameters r(boolean var1) {
      this.aoN = var1;
      return this;
   }

   public float iQ() {
      return this.aoO;
   }

   public NavigatorParameters c(float var1) {
      this.aoO = var1;
      return this;
   }

   public Iterable<NavigatorCallback> iR() {
      return this.aoP;
   }

   public NavigatorParameters iS() {
      this.aoU = null;
      return this;
   }

   public NavigatorParameters iT() {
      try {
         NavigatorParameters var1 = (NavigatorParameters)super.clone();
         if (this.aoP instanceof ArrayList) {
            var1.aoP = (List<NavigatorCallback>)((ArrayList)this.aoP).clone();
         }

         if (this.aoU != null) {
            var1.aoU = Arrays.copyOf(this.aoU, this.aoU.length);
         }

         if (this.apc instanceof ArrayList) {
            var1.apc = (List<Runnable>)((ArrayList)this.apc).clone();
         }

         return var1;
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public boolean iU() {
      return this.aoQ;
   }

   public NavigatorParameters s(boolean var1) {
      this.aoQ = var1;
      return this;
   }

   public AttackStrategy iV() {
      return this.aoR;
   }

   public NavigatorParameters b(AttackStrategy var1) {
      this.aoR = var1;
      return this;
   }

   public double iW() {
      return this.aoS;
   }

   public NavigatorParameters i(double var1) {
      this.aoS = var1;
      return this;
   }

   public double iX() {
      return this.aoT;
   }

   public NavigatorParameters j(double var1) {
      this.aoT = var1;
      return this;
   }

   public Function<Entity, Location> iY() {
      return this.aoY != null ? this.aoY : api;
   }

   public NavigatorParameters b(Function<Entity, Location> var1) {
      this.aoY = var1;
      return this;
   }

   public NavigatorParameters a(BlockExaminer var1) {
      if (this.aoU == null) {
         this.aoU = new BlockExaminer[]{var1};
         return this;
      } else {
         this.aoU = Arrays.copyOf(this.aoU, this.aoU.length + 1);
         this.aoU[this.aoU.length - 1] = var1;
         return this;
      }
   }

   public BlockExaminer[] iZ() {
      return this.aoU == null ? apj : this.aoU;
   }

   public int ja() {
      return this.aoV;
   }

   public NavigatorParameters x1(int var1) {
      this.aoV = var1;
      return this;
   }

   public boolean c(Class<? extends BlockExaminer> var1) {
      if (this.aoU == null) {
         return false;
      } else {
         for (BlockExaminer var5 : this.aoU) {
            if (var1.isAssignableFrom(var5.getClass())) {
               return true;
            }
         }

         return false;
      }
   }

   public NavigatorParameters$PathStrategyFactory jb() {
      return this.aoW;
   }

   public NavigatorParameters a(NavigatorParameters$PathStrategyFactory var1) {
      this.aoW = var1;
      return this;
   }

   public Function<Navigator, Location> jc() {
      return this.aoX;
   }

   public NavigatorParameters c(Function<Navigator, Location> var1) {
      this.aoX = var1;
      return this;
   }

   public float d(float var1) {
      return var1 * this.jh();
   }

   public double jd() {
      return this.aoZ;
   }

   public NavigatorParameters k(double var1) {
      this.aoZ = var1;
      return this;
   }

   public PathfinderType je() {
      return this.apa;
   }

   public NavigatorParameters a(PathfinderType var1) {
      this.apa = var1;
      return this;
   }

   public float jf() {
      return this.apb;
   }

   public NavigatorParameters e(float var1) {
      this.apb = var1;
      return this;
   }

   public NavigatorParameters b(Runnable var1) {
      this.apc.remove(var1);
      return this;
   }

   public void run() {
      for (int var1 = 0; var1 < this.apc.size(); var1++) {
         this.apc.get(var1).run();
      }
   }

   public float jg() {
      return this.d(this.aoO);
   }

   @Deprecated
   public NavigatorParameters f(float var1) {
      this.aoO = var1;
      return this;
   }

   public float jh() {
      return this.apd;
   }

   public NavigatorParameters g(float var1) {
      this.apd = var1;
      return this;
   }

   public int ji() {
      return this.ape;
   }

   public NavigatorParameters y0(int var1) {
      this.ape = var1;
      return this;
   }

   public float jj() {
      return this.apf;
   }

   public NavigatorParameters h(float var1) {
      this.apf = var1;
      return this;
   }

   public StuckAction jk() {
      return this.apg;
   }

   public NavigatorParameters a(StuckAction var1) {
      this.apg = var1;
      return this;
   }

   public int jl() {
      return this.aph;
   }

   public NavigatorParameters y1(int var1) {
      this.aph = var1;
      return this;
   }

   @Deprecated
   public boolean jm() {
      return this.je() == PathfinderType.NEXUS;
   }

   @Deprecated
   public NavigatorParameters t(boolean var1) {
      if (var1) {
         this.a(PathfinderType.NEXUS);
      } else {
         this.a(PathfinderType.MINECRAFT);
      }

      return this;
   }

   public boolean a(Location var1, Location var2) {
      return this.a(var1, var2, this.iX());
   }

   public boolean a(Location var1, Location var2, double var3) {
      double var5 = var1.getX() - var2.getX();
      double var7 = var1.getY() - var2.getY();
      double var9 = var1.getZ() - var2.getZ();
      return Math.abs(var7) < 1.0 && Math.sqrt(var5 * var5 + var9 * var9) <= var3;
   }

   public boolean a(Vector var1, Vector var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getY() - var2.getY();
      double var7 = var1.getZ() - var2.getZ();
      return Math.abs(var5) < 1.0 && Math.sqrt(var3 * var3 + var7 * var7) <= this.iX();
   }
}
