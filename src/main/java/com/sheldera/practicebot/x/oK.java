package com.sheldera.practicebot.x;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.util.Vector;

final class oK {
   final long cyJ;
   final int cyK;
   final UUID cyL;
   final long cyM;
   private final pO cyN;
   private final long cyO;
   final long cyP;
   final Set<UUID> cyQ = ConcurrentHashMap.newKeySet();
   final Set<UUID> cyR = ConcurrentHashMap.newKeySet();
   final Set<UUID> cyS = ConcurrentHashMap.newKeySet();
   final Map<UUID, oL> cyT = new ConcurrentHashMap<>();
   volatile Location cyU;
   volatile Location cyV;
   volatile Vector cyW;
   volatile double cyX;
   volatile long cyY;
   volatile int cyZ;
   volatile boolean cza;
   volatile boolean czb;

   oK(long var1, int var3, UUID var4, long var5, pO var7, Location var8, Location var9, Vector var10, long var11, long var13) {
      this.cyJ = var1;
      this.cyK = var3;
      this.cyL = var4;
      this.cyM = var5;
      this.cyN = var7;
      this.cyU = var8.clone();
      this.cyV = var9.clone();
      this.cyW = var10 == null ? new Vector() : var10.clone().setY(0.0);
      this.cyO = var11;
      this.cyP = var13;
   }
}
