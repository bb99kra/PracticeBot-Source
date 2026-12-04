package com.sheldera.nexusnpc.api.util;

import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Translator {
   private static final String aNi = nL.h("8Maay0B0T097eYkc9uALsjxV6KMI/Jo=", -1383511730);
   private final Map<String, String> aNj = oL();
   private final Locale defaultLocale;
   private final Map<String, MessageFormat> aNk = new HashMap<>();
   private final Map<String, String> aNl;
   private static Translator aNm;
   private static final Pattern aNn = Pattern.compile(Translator.aNL, 2);

   private Translator(File var1, Locale var2) {
      this.defaultLocale = var2;
      this.aNl = a(var1, var2);
   }

   private String a(String var1, Locale var2, Object... var3) {
      String var4 = b(var1, var2);
      MessageFormat var5 = this.Z(var4);
      return var5.format(var3);
   }

   private MessageFormat Z(String var1) {
      MessageFormat var2 = this.aNk.get(var1);
      if (var2 == null) {
         this.aNk.put(var1, var2 = new MessageFormat(var1));
      }

      return var2;
   }

   private String aA(String var1) {
      String var2 = this.aNl.computeIfAbsent(var1, var2x -> this.aNj.get(var1));
      return var2 == null ? aNo + var1 + aNo : var2;
   }

   public static String d(String var0, Object... var1) {
      MessageFormat var2 = aNm.Z(var0);
      return var2.format(var1);
   }

   private static Map<String, String> oL() {
      JSONParser var0 = new JSONParser();

      try {
         JSONObject var2;
         try (InputStreamReader var1 = new InputStreamReader(nL.a(f(aNp, aNq)), StandardCharsets.UTF_8)) {
            var2 = (JSONObject)var0.parse(var1);
         }

         return var2;
      } catch (IOException | ParseException var6) {
         var6.printStackTrace();
         return null;
      }
   }

   private static Charset aB(String var0) {
      return aNn.matcher(var0).find() && Charset.isSupported(aNr) ? Charset.forName(aNr) : StandardCharsets.UTF_8;
   }

   private static Map<String, String> a(File var0, Locale var1) {
      JSONParser var2 = new JSONParser();
      Object var3 = null;
      Charset var4 = aB(var1.toString() + aNs);
      if (new File(var0, var1.toString() + aNs).exists()) {
         try {
            var3 = new FileInputStream(new File(var0, var1.toString() + aNs));
         } catch (FileNotFoundException var12) {
            var12.printStackTrace();
         }
      } else if (new File(var0, var1.getLanguage() + aNs).exists()) {
         try {
            var3 = new FileInputStream(new File(var0, var1.getLanguage() + aNs));
         } catch (FileNotFoundException var11) {
            var11.printStackTrace();
         }
      } else {
         String var5 = b(var1);
         var3 = Translator.class.getResourceAsStream(var5);
         if (var3 != null) {
            if (!var1.getLanguage().equals(aNt)) {
               new Thread(new Translator$SaveResource(var0, c(var1), var5)).start();
            }
         } else {
            String var6 = a(var1);
            var3 = Translator.class.getResourceAsStream(var6);
            if (var3 != null && !var1.getLanguage().equals(aNt)) {
               new Thread(new Translator$SaveResource(var0, var1.getLanguage() + aNs, var6)).start();
            } else if (var3 == null) {
               var3 = d(var1);
            }
         }
      }

      try {
         JSONObject var14;
         try (InputStreamReader var13 = new InputStreamReader(nL.a((InputStream)var3), var4)) {
            var14 = (JSONObject)var2.parse(var13);
         }

         return var14;
      } catch (ParseException | IOException | NullPointerException var10) {
         return new HashMap<>();
      }
   }

   public static void b(File var0, Locale var1) {
      aNm = new Translator(var0, var1);
   }

   private static String a(Locale var0) {
      return aNu + T(var0.getLanguage().toLowerCase(Locale.ROOT).hashCode());
   }

   private static String b(Locale var0) {
      String var1 = var0.getLanguage().toLowerCase(Locale.ROOT);
      String var2 = var0.getCountry().toLowerCase(Locale.ROOT);
      String var3 = var1 + (var2.isEmpty() ? "" : aNv + var2);
      return aNu + T(var3.hashCode());
   }

   private static String T(int var0) {
      return switch (var0) {
         case 3201 -> aNw;
         case 3239 -> aNx;
         case 3241 -> aNy;
         case 3246 -> aNz;
         case 3276 -> aNA;
         case 3325 -> aNB;
         case 3518 -> aND;
         case 3580 -> aNE;
         case 3886 -> aNG;
         case 102218274 -> aNC;
         case 106984555 -> aNF;
         case 115862836 -> aNH;
         default -> aNI;
      };
   }

   private static String c(Locale var0) {
      String var1 = var0.toString();
      return (var1.isEmpty() ? var0.getLanguage() : var1) + aNs;
   }

   private static InputStream d(Locale var0) {
      String var1 = var0.getLanguage();
      String var2 = var0.getCountry();
      return var2.isEmpty()
         ? f(aNJ + var1 + aNs)
         : f(aNJ + var1 + aNK + var2 + aNs, aNJ + var1 + aNK + var2.toLowerCase(Locale.ROOT) + aNs, aNJ + var0.toString() + aNs, aNJ + var1 + aNs);
   }

   private static InputStream f(String... var0) {
      for (String var4 : var0) {
         InputStream var5 = Translator.class.getResourceAsStream(var4);
         if (var5 != null) {
            return var5;
         }
      }

      return null;
   }

   private static String b(String var0, Locale var1, Object... var2) {
      return var2.length == 0 ? aNm.aA(var0) : aNm.a(var0, var1, var2);
   }

   public static String e(String var0, Object... var1) {
      return b(var0, aNm.defaultLocale, var1);
   }
}
