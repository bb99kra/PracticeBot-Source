package com.sheldera.practicebot.x;

import java.util.LinkedHashMap;
import java.util.Map;

final class fm {
   private final String aeV;
   private final long aeW;
   final Map<String, Object> aeX;
   final String aeY;
   final long aeZ;

   fm(long var1, long var3, String var5, String var6, Map<String, Object> var7) {
      this.aeZ = var1;
      this.aeW = var3;
      this.aeV = var5;
      this.aeY = var6;
      this.aeX = var7;
   }

   String hi() {
      return this.aeV;
   }

   long hj() {
      return this.aeW;
   }

   String hk() {
      return this.aeY;
   }

   long hl() {
      return this.aeZ;
   }

   Map<String, Object> hm() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(afa, this.aeZ);
      var1.put(afb, this.aeW);
      var1.put(afc, this.aeV);
      var1.put(afd, this.aeY);
      var1.put(afe, this.aeX);
      return var1;
   }
}
