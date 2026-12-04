package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.MemoryNPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.PracticeBotPlugin;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;

public final class us {
   private final List<NPCRegistry> doL = new ArrayList<>();
   private final Map<String, NPCRegistry> doM = new LinkedHashMap<>();
   private final PracticeBotPlugin doN;
   private AsyncChunkCache aRt;
   private NPCDataStore doO;
   private LocationLookup aRx;
   private NPCRegistry doP;
   private lk doQ;
   private jB aRF;
   private hT aOk;
   private NPCRegistry aRJ;
   private ut doR;
   private boolean enabled;

   public us(PracticeBotPlugin var1) {
      this.doN = var1;
   }

   public void fR() {
      if (!this.enabled) {
         lg.sS();
         NexusCoreAPI.a(this.doN);

         try {
            File var1 = new File(this.doN.getDataFolder(), "npc-engine");
            i(var1);
            new gv(var1);
            lc.sG();
            this.aRF = new jA(this.doN);
            Bukkit.getOnlinePlayers().forEach(this.aRF::addPlayer);
            this.doR = new ut(this.doN, this.aRF);
            Bukkit.getPluginManager().registerEvents(this.doR, this.doN);
            this.doO = new MemoryNPCDataStore();
            this.doP = new hh(this.doO, this.doN, "practicebot");
            this.aRJ = new hh(new MemoryNPCDataStore(), this.doN, "practicebot-temporary");
            this.aRx = new LocationLookup(this.doP);
            this.aRx.a(this.doN, 0L, 5L);
            this.doQ = new lk();
            this.doQ.a(this.doN, 0L, 1L);
            this.aOk = new hT();
            Bukkit.getPluginManager().registerEvents(new ur(this), this.doN);
            this.enabled = true;
         } catch (Throwable var3) {
            this.fQ();
            throw var3 instanceof RuntimeException var2 ? var2 : new IllegalStateException("Could not start embedded NPC engine", var3);
         }
      }
   }

   static void i(File var0) {
      File var1 = new File(var0, "runtime");
      if (!var1.exists() && !var1.mkdirs()) {
         throw new IllegalStateException("Could not create embedded NPC runtime folder");
      } else {
         File var2 = new File(var1, "engine.yml");
         YamlConfiguration var3 = YamlConfiguration.loadConfiguration(var2);
         String var4 = "entity-defaults.enable-scoreboard-teams";
         String var5 = "npc.default.enable-scoreboard-teams";
         boolean var6 = var3.contains(var4) && !var3.getBoolean(var4, true);
         boolean var7 = var3.contains(var5);
         if (!var6 || var7) {
            var3.set(var4, false);
            var3.set(var5, null);

            try {
               var3.save(var2);
            } catch (IOException var9) {
               throw new IllegalStateException("Could not disable embedded NPC scoreboard teams", var9);
            }
         }
      }
   }

   public void fQ() {
      if (this.doP != null && !Bukkit.isStopping()) {
         this.doP.b(DespawnReason.RELOAD);
      }

      if (this.aRJ != null && !Bukkit.isStopping()) {
         this.aRJ.b(DespawnReason.RELOAD);
      }

      for (NPCRegistry var2 : this.doM.values()) {
         if (!Bukkit.isStopping()) {
            var2.b(DespawnReason.RELOAD);
         }
      }

      for (NPCRegistry var4 : this.doL) {
         if (!Bukkit.isStopping()) {
            var4.b(DespawnReason.RELOAD);
         }
      }

      if (this.doQ != null) {
         a(this.doQ);
         this.doQ = null;
      }

      if (this.aRx != null) {
         a(this.aRx);
      }

      if (this.aRt != null) {
         this.aRt.shutdown();
         this.aRt = null;
      }

      if (this.aRF != null) {
         this.aRF.close();
         this.aRF = null;
      }

      IfHelper.shutdown();
      hQ.qg();
      lc.shutdown();
      NexusCoreAPI.shutdown();
      this.doL.clear();
      this.doM.clear();
      this.doO = null;
      this.aRx = null;
      this.doP = null;
      this.aOk = null;
      this.aRJ = null;
      this.doR = null;
      this.enabled = false;
   }

   public NPCRegistry c(NPCDataStore var1) {
      hh var2 = new hh(var1, this.doN, "practicebot-anonymous-" + UUID.randomUUID());
      this.doL.add(var2);
      return var2;
   }

   public NPCRegistry b(String var1, NPCDataStore var2) {
      hh var3 = new hh(var2, this.doN, var1);
      this.doM.put(var1, var3);
      return var3;
   }

   public AsyncChunkCache ia() {
      if (this.aRt == null) {
         this.aRt = new AsyncChunkCache(
            this.doN, Runtime.getRuntime().availableProcessors() > 12 ? 4 : 2, gw.NEXUS_PATHFINDER_ASYNC_CHUNK_CACHE_TTL.asDuration().toMillis()
         );
      }

      return this.aRt;
   }

   public LocationLookup ii() {
      return this.aRx;
   }

   public NPCRegistry eI(String var1) {
      return this.doP != null && this.doP.jx().equals(var1) ? this.doP : this.doM.get(var1);
   }

   public Iterable<NPCRegistry> Oc() {
      ArrayList var1 = new ArrayList();
      if (this.doP != null) {
         var1.add(this.doP);
      }

      var1.addAll(this.doM.values());
      var1.addAll(this.doL);
      if (this.aRJ != null) {
         var1.add(this.aRJ);
      }

      return var1;
   }

   public NPCRegistry Od() {
      return this.doP;
   }

   PracticeBotPlugin Nf() {
      return this.doN;
   }

   public NPCRegistry Oe() {
      return this.aRJ;
   }

   public TraitFactory iq() {
      return this.doR;
   }

   public hT Of() {
      return this.aOk;
   }

   public jB pc() {
      return this.aRF;
   }

   public void eJ(String var1) {
      this.doM.remove(var1);
   }

   public void d(NPCDataStore var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("store must not be null");
      } else {
         if (this.doP != null && !Bukkit.isStopping()) {
            this.doP.b(DespawnReason.RELOAD);
         }

         this.doO = var1;
         this.doP = new hh(this.doO, this.doN, "practicebot");
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   private static void a(SchedulerRunnable var0) {
      try {
         var0.cancel();
      } catch (IllegalStateException var2) {
      }
   }
}
