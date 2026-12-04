package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Storage;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import java.util.HashMap;
import java.util.Map;

public class jW {
   @Persist(
      value = "global",
      nG = true
   )
   public Map<String, ja> globalShops = new HashMap<>();
   @Persist(
      value = "npc",
      nG = true
   )
   public Map<String, ja> npcShops = new HashMap<>();
   private final Storage btS;

   public jW(YamlStorage var1) {
      this.btS = var1;
   }

   public ja bD(String var1) {
      return this.globalShops.computeIfAbsent(var1, var0 -> new ja(var0));
   }

   public void a(ja var1) {
      if (Messaging.ow()) {
         Messaging.d(btT, var1.jx());
      }

      if (this.npcShops.containsKey(var1.jx())) {
         this.npcShops.remove(var1.jx());
      } else {
         this.globalShops.remove(var1.jx());
      }
   }

   public ja bE(String var1) {
      return this.globalShops.get(var1);
   }

   public ja getShop(String var1) {
      Integer var2 = Ints.tryParse(var1);
      if (var2 != null && NexusCoreAPI.il().N(var2) != null) {
         var1 = NexusCoreAPI.il().N(var2).iE().toString();
      }

      ja var3 = this.npcShops.get(var1);
      return var3 == null ? this.bE(var1) : var3;
   }

   public void rJ() {
      PersistenceLoader.b(this, this.btS.Y(""));
   }

   public boolean rK() {
      return this.btS.oJ();
   }

   public void nm() {
      this.btS.oK();
   }

   public void nn() {
      this.btS.save();
   }

   public void rL() {
      PersistenceLoader.a(this, this.btS.Y(""));
   }
}
