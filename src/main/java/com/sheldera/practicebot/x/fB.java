package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.entity.EntityType;

final class fB {
   private fB() {
   }

   static List<String> b(EntityType var0) {
      ArrayList var1 = new ArrayList();
      var1.add(akG);
      var1.add(akH);
      if (var0 == EntityType.PLAYER) {
         var1.addAll(Arrays.asList(akI, akJ, akK, akL, akM, akN, akO));
      } else if (var0 == EntityType.CAT) {
         var1.addAll(Arrays.asList(akJ, akK));
      } else if (var0 == EntityType.WOLF || var0 == EntityType.PARROT) {
         var1.add(akJ);
      } else if (var0 == EntityType.FOX) {
         var1.addAll(Arrays.asList(akJ, akK, akI));
      } else if (var0 == EntityType.PANDA) {
         var1.addAll(Arrays.asList(akJ, akP, akQ, akR));
      } else if (var0 == EntityType.CAMEL) {
         var1.add(akJ);
      } else if (var0 == EntityType.WARDEN) {
         var1.addAll(Arrays.asList(akS, akT, akU, akV, akO));
      } else if (var0 == EntityType.FROG) {
         var1.addAll(Arrays.asList(akW, akX, akY, akO));
      } else if (var0 == EntityType.GOAT) {
         var1.addAll(Arrays.asList(akY, akO));
      } else if (var0 == EntityType.BREEZE) {
         var1.addAll(Arrays.asList(akZ, ala, alb, akO));
      } else if (var0 != null && var0.isAlive()) {
         var1.add(akO);
      }

      return var1;
   }
}
