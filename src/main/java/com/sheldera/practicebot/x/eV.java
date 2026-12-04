package com.sheldera.practicebot.x;

import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Level;
import org.bukkit.configuration.file.YamlConfiguration;

final class eV {
   private static final long PU = 1500L;
   private final ConcurrentMap<String, eX> PV = new ConcurrentHashMap<>();
   private final fw PW;
   private final ScheduledExecutorService PX;
   private volatile boolean PY;

   eV(fw var1) {
      this.PW = var1;
      this.PX = Executors.newSingleThreadScheduledExecutor(new eW(this));
   }

   void close() {
      this.PY = true;

      for (eX var2 : this.PV.values()) {
         var2.cancel();
         this.a(var2);
      }

      this.PX.shutdown();

      try {
         if (!this.PX.awaitTermination(8L, TimeUnit.SECONDS)) {
            this.PX.shutdownNow();
         }
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
         this.PX.shutdownNow();
      }

      this.PV.clear();
   }

   YamlConfiguration a(File var1) {
      return var1.exists() ? YamlConfiguration.loadConfiguration(var1) : new YamlConfiguration();
   }

   void a(String var1, File var2, Supplier<Map<String, Object>> var3) {
      if (!this.PY) {
         eX var4 = this.PV.computeIfAbsent(var1, var2x -> new eX(var2, var3));
         var4.a(var2, var3);
         synchronized (var4) {
            var4.Qe = true;
            if (var4.Qf == null || var4.Qf.isDone()) {
               var4.Qf = this.PX.schedule(() -> this.a(var4), 1500L, TimeUnit.MILLISECONDS);
            }
         }
      }
   }

   void b(String var1, File var2, Supplier<Map<String, Object>> var3) {
      eX var4 = this.PV.computeIfAbsent(var1, var2x -> new eX(var2, var3));
      var4.a(var2, var3);
      var4.cancel();
      this.a(var4);
   }

   private void a(eX var1) {
      File var3;
      Supplier var4;
      synchronized (var1) {
         var1.Qf = null;
         var1.Qe = false;
         var3 = var1.Nb;
         var4 = var1.Qg;
      }

      Map var2;
      try {
         var2 = (Map)var4.get();
      } catch (RuntimeException var9) {
         this.PW.getLogger().log(Level.SEVERE, PZ, (Throwable)var9);
         return;
      }

      if (var2 == null) {
         var2 = Collections.emptyMap();
      }

      try {
         this.a(var3, var2);
      } catch (IOException var8) {
         this.PW.getLogger().log(Level.SEVERE, Qa + var3.getAbsolutePath(), (Throwable)var8);
      }

      synchronized (var1) {
         if (!this.PY && var1.Qe && (var1.Qf == null || var1.Qf.isDone())) {
            var1.Qf = this.PX.schedule(() -> this.a(var1), 1500L, TimeUnit.MILLISECONDS);
         }
      }
   }

   private void a(File var1, Map<String, Object> var2) {
      File var3 = var1.getParentFile();
      if (var3 != null && !var3.exists() && !var3.mkdirs()) {
         throw new IOException(Qb + var3.getAbsolutePath());
      } else {
         YamlConfiguration var4 = new YamlConfiguration();

         for (Entry var6 : new LinkedHashMap(var2).entrySet()) {
            var4.set((String)var6.getKey(), var6.getValue());
         }

         File var8 = new File(var3, var1.getName() + Qc);
         var4.save(var8);

         try {
            Files.move(var8.toPath(), var1.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var8.toPath(), var1.toPath(), StandardCopyOption.REPLACE_EXISTING);
         }
      }
   }
}
