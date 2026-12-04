package com.sheldera.practicebot.x;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

public class gb {
   private final Consumer<fZ> aQw;
   private final Consumer<fZ> aQx;
   private final Supplier<Boolean> aQy;
   private final Set<fX> aQz = new HashSet<>();
   private final boolean aQA;
   private final BiConsumer<String, Throwable> aQB;
   private final Consumer<String> aQC;
   private final boolean logErrors;
   private final boolean logResponseStatusText;
   private final boolean logSentData;
   private final String aQD;
   private final String aQE;
   private final int aQF;
   private final Consumer<Runnable> aQG;
   public static String aQH = gb.aRh;
   private static String aQI = gb.aRi;
   private static ScheduledExecutorService aQJ = Executors.newScheduledThreadPool(1, var0 -> new Thread(var0, gb.aRf));

   public gb(
      String var1,
      String var2,
      int var3,
      boolean var4,
      Consumer<fZ> var5,
      Consumer<fZ> var6,
      Consumer<Runnable> var7,
      Supplier<Boolean> var8,
      BiConsumer<String, Throwable> var9,
      Consumer<String> var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      this.aQD = var1;
      this.aQE = var2;
      this.aQF = var3;
      this.aQA = var4;
      this.aQw = var5;
      this.aQx = var6;
      this.aQG = var7;
      this.aQy = var8;
      this.aQB = var9;
      this.aQC = var10;
      this.logErrors = var11;
      this.logSentData = var12;
      this.logResponseStatusText = var13;
      this.checkRelocation();
      if (var4) {
         this.startSubmitting();
      }
   }

   public void a(fX var1) {
      this.aQz.add(var1);
   }

   private void checkRelocation() {
      if (System.getProperty(aQK) == null || !System.getProperty(aQK).equals(aQL)) {
         String var1 = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115});
         String var2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
         if (gb.class.getPackage().getName().startsWith(var1) || gb.class.getPackage().getName().startsWith(var2)) {
            throw new IllegalStateException(aQM);
         }
      }
   }

   private void a(ga var1) {
      if (this.logSentData) {
         this.aQC.accept(aQN + var1.toString());
      }

      String var2 = String.format(aQI, this.aQD);
      HttpsURLConnection var3 = (HttpsURLConnection)new URL(var2).openConnection();
      byte[] var4 = compress(var1.toString());
      var3.setRequestMethod(aQO);
      var3.addRequestProperty(aQP, aQQ);
      var3.addRequestProperty(aQR, aQS);
      var3.addRequestProperty(aQT, aQU);
      var3.addRequestProperty(aQV, String.valueOf(var4.length));
      var3.setRequestProperty(aQW, aQQ);
      var3.setRequestProperty(aQX, aQY);
      var3.setDoOutput(true);

      try (DataOutputStream var5 = new DataOutputStream(var3.getOutputStream())) {
         var5.write(var4);
      }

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
         this.aQC.accept(aQZ + var13);
      }
   }

   private void startSubmitting() {
      Runnable var1 = () -> {
         if (this.aQA && this.aQy.get()) {
            if (this.aQG != null) {
               this.aQG.accept(this::submitData);
            } else {
               this.submitData();
            }
         } else {
            aQJ.shutdown();
         }
      };
      long var2 = (long)(60000.0 * (3.0 + Math.random() * 3.0));
      long var4 = (long)(60000.0 * (Math.random() * 30.0));
      aQJ.schedule(var1, var2, TimeUnit.MILLISECONDS);
      aQJ.scheduleAtFixedRate(var1, var2 + var4, 1800000L, TimeUnit.MILLISECONDS);
   }

   private void submitData() {
      fZ var1 = new fZ();
      this.aQw.accept(var1);
      fZ var2 = new fZ();
      this.aQx.accept(var2);
      ga[] var3 = this.aQz.stream().map(var1x -> var1x.a(this.aQB, this.logErrors)).filter(Objects::nonNull).toArray(ga[]::new);
      var2.g(aRa, this.aQF);
      var2.a(aRb, var3);
      var1.a(aRc, var2.oV());
      var1.s(aRd, this.aQE);
      var1.s(aRe, aQH);
      ga var4 = var1.oV();
      aQJ.execute(() -> {
         try {
            this.a(var4);
         } catch (Exception var3x) {
            if (this.logErrors) {
               this.aQB.accept(aRg, var3x);
            }
         }
      });
   }

   private static byte[] compress(String var0) {
      if (var0 == null) {
         return null;
      } else {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();

         try (GZIPOutputStream var2 = new GZIPOutputStream(var1)) {
            var2.write(var0.getBytes(StandardCharsets.UTF_8));
         }

         return var1.toByteArray();
      }
   }
}
