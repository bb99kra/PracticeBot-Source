package com.sheldera.practicebot.libs.bstats;

import com.sheldera.practicebot.libs.bstats.charts.CustomChart;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$JsonObject;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

public class MetricsBase {
   public static final String METRICS_VERSION = "3.2.1";
   private static final String REPORT_URL = "https://bStats.org/api/v2/data/%s";
   private final ScheduledExecutorService scheduler;
   private final String platform;
   private final String serverUuid;
   private final int serviceId;
   private final Consumer<JsonObjectBuilder> appendPlatformDataConsumer;
   private final Consumer<JsonObjectBuilder> appendServiceDataConsumer;
   private final Consumer<Runnable> submitTaskConsumer;
   private final Supplier<Boolean> checkServiceEnabledSupplier;
   private final BiConsumer<String, Throwable> errorLogger;
   private final Consumer<String> infoLogger;
   private final boolean logErrors;
   private final boolean logSentData;
   private final boolean logResponseStatusText;
   private final Set<CustomChart> customCharts = new HashSet<>();
   private final boolean enabled;

   public MetricsBase(
      String var1,
      String var2,
      int var3,
      boolean var4,
      Consumer<JsonObjectBuilder> var5,
      Consumer<JsonObjectBuilder> var6,
      Consumer<Runnable> var7,
      Supplier<Boolean> var8,
      BiConsumer<String, Throwable> var9,
      Consumer<String> var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14
   ) {
      ScheduledThreadPoolExecutor var15 = new ScheduledThreadPoolExecutor(1, var0 -> {
         Thread var1x = new Thread(var0, "bStats-Metrics");
         var1x.setDaemon(true);
         return var1x;
      });
      var15.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
      this.scheduler = var15;
      this.platform = var1;
      this.serverUuid = var2;
      this.serviceId = var3;
      this.enabled = var4;
      this.appendPlatformDataConsumer = var5;
      this.appendServiceDataConsumer = var6;
      this.submitTaskConsumer = var7;
      this.checkServiceEnabledSupplier = var8;
      this.errorLogger = var9;
      this.infoLogger = var10;
      this.logErrors = var11;
      this.logSentData = var12;
      this.logResponseStatusText = var13;
      if (!var14) {
         this.checkRelocation();
      }

      if (var4) {
         this.startSubmitting();
      }
   }

   public void addCustomChart(CustomChart var1) {
      this.customCharts.add(var1);
   }

   public void shutdown() {
      this.scheduler.shutdown();
   }

   private void startSubmitting() {
      Runnable var1 = () -> {
         if (this.enabled && this.checkServiceEnabledSupplier.get()) {
            if (this.submitTaskConsumer != null) {
               this.submitTaskConsumer.accept(this::submitData);
            } else {
               this.submitData();
            }
         } else {
            this.scheduler.shutdown();
         }
      };
      long var2 = (long)(60000.0 * (3.0 + Math.random() * 3.0));
      long var4 = (long)(60000.0 * (Math.random() * 30.0));
      this.scheduler.schedule(var1, var2, TimeUnit.MILLISECONDS);
      this.scheduler.scheduleAtFixedRate(var1, var2 + var4, 1800000L, TimeUnit.MILLISECONDS);
   }

   private void submitData() {
      JsonObjectBuilder var1 = new JsonObjectBuilder();
      this.appendPlatformDataConsumer.accept(var1);
      JsonObjectBuilder var2 = new JsonObjectBuilder();
      this.appendServiceDataConsumer.accept(var2);
      JsonObjectBuilder$JsonObject[] var3 = this.customCharts
         .stream()
         .map(var1x -> var1x.getRequestJsonObject(this.errorLogger, this.logErrors))
         .filter(Objects::nonNull)
         .toArray(JsonObjectBuilder$JsonObject[]::new);
      var2.appendField("id", this.serviceId);
      var2.appendField("customCharts", var3);
      var1.appendField("service", var2.build());
      var1.appendField("serverUUID", this.serverUuid);
      var1.appendField("metricsVersion", "3.2.1");
      JsonObjectBuilder$JsonObject var4 = var1.build();
      this.scheduler.execute(() -> {
         try {
            this.sendData(var4);
         } catch (Exception var3x) {
            if (this.logErrors) {
               this.errorLogger.accept("Could not submit bStats metrics data", var3x);
            }
         }
      });
   }

   private void sendData(JsonObjectBuilder$JsonObject var1) {
      if (this.logSentData) {
         this.infoLogger.accept("Sent bStats metrics data: " + var1.toString());
      }

      String var2 = String.format("https://bStats.org/api/v2/data/%s", this.platform);
      HttpsURLConnection var3 = (HttpsURLConnection)new URL(var2).openConnection();
      byte[] var4 = compress(var1.toString());
      var3.setRequestMethod("POST");
      var3.addRequestProperty("Accept", "application/json");
      var3.addRequestProperty("Connection", "close");
      var3.addRequestProperty("Content-Encoding", "gzip");
      var3.addRequestProperty("Content-Length", String.valueOf(var4.length));
      var3.setRequestProperty("Content-Type", "application/json");
      var3.setRequestProperty("User-Agent", "Metrics-Service/1");
      var3.setDoOutput(true);
      DataOutputStream var5 = new DataOutputStream(var3.getOutputStream());

      try {
         var5.write(var4);
      } catch (Throwable var11) {
         try {
            var5.close();
         } catch (Throwable var10) {
            var11.addSuppressed(var10);
         }

         throw var11;
      }

      var5.close();
      StringBuilder var13 = new StringBuilder();
      BufferedReader var6 = new BufferedReader(new InputStreamReader(var3.getInputStream()));

      String var7;
      try {
         while ((var7 = var6.readLine()) != null) {
            var13.append(var7);
         }
      } catch (Throwable var12) {
         try {
            var6.close();
         } catch (Throwable var9) {
            var12.addSuppressed(var9);
         }

         throw var12;
      }

      var6.close();
      if (this.logResponseStatusText) {
         this.infoLogger.accept("Sent data to bStats and received response: " + var13);
      }
   }

   private void checkRelocation() {
      if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
         String var1 = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115});
         String var2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
         if (MetricsBase.class.getPackage().getName().startsWith(var1) || MetricsBase.class.getPackage().getName().startsWith(var2)) {
            throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
         }
      }
   }

   private static byte[] compress(String var0) {
      if (var0 == null) {
         return null;
      } else {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         GZIPOutputStream var2 = new GZIPOutputStream(var1);

         try {
            var2.write(var0.getBytes(StandardCharsets.UTF_8));
         } catch (Throwable var6) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }

            throw var6;
         }

         var2.close();
         return var1.toByteArray();
      }
   }
}
