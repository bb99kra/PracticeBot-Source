package com.sheldera.practicebot.x;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

final class oS {
   final pO cBX;
   oN cBY;
   final List<oT> cBZ;
   final po cCa;
   final boolean cCb;
   final boolean cCc;
   boolean cCd;
   private final long cCe;
   final long cCf;
   final List<UUID> cCg = new CopyOnWriteArrayList<>();
   int index;
   long cCh;
   long cCi;
   long cCj;
   long cCk;
   long cCl;
   long cCm;
   long cCn;
   int cCo;
   boolean cCp;
   boolean cCq;
   volatile boolean cCr;
   boolean cCs;
   boolean cCt;
   volatile long cCu;
   volatile UUID cCv;
   UUID cCw;
   UUID cCx;
   long cCy;
   Location cCz;
   volatile UUID cCA;
   volatile boolean cCB;
   volatile boolean cCC;
   volatile boolean cCD;
   boolean cCE;
   boolean cCF;
   volatile long cCG;
   volatile Location cCH;
   volatile Location cCI;
   volatile Vector cCJ;
   Block cCK;
   pT cCL;

   oS(pO var1, oN var2, List<oT> var3, po var4, boolean var5, boolean var6, boolean var7, long var8, long var10) {
      this.cBX = var1;
      this.cBY = var2;
      this.cBZ = List.copyOf(var3);
      this.cCa = var4;
      this.cCb = var5;
      this.cCc = var6;
      this.cCd = var7;
      this.cCe = var8;
      this.cCf = var10;
      this.cCK = var2.czl;
   }

   oT DX() {
      return this.index >= 0 && this.index < this.cBZ.size() ? this.cBZ.get(this.index) : oT.EVADE;
   }
}
