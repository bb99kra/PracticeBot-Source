package com.sheldera.practicebot.x;

import com.google.common.io.CharStreams;
import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class lb {
   private static final ExecutorService bJN = Executors.newSingleThreadExecutor();

   public static JSONObject a(byte[] var0, boolean var1) {
      return bJN.<JSONObject>submit(() -> {
         DataOutputStream var2 = null;
         InputStreamReader var3 = null;

         JSONObject var7;
         try {
            URL var4 = new URI(bKm + (var1 ? bKn : "")).toURL();
            HttpURLConnection var5 = (HttpURLConnection)var4.openConnection();
            var5.setRequestMethod(bKc);
            var5.setDoOutput(true);
            var5.setRequestProperty(bJQ, bJR);
            var5.setRequestProperty(bKd, bKe);
            var5.setRequestProperty(bKf, bKo);
            var5.setConnectTimeout(2000);
            var5.setReadTimeout(30000);
            var2 = new DataOutputStream(var5.getOutputStream());
            var2.writeBytes(bKp);
            var2.writeBytes(bKq);
            var2.writeBytes(bKr);
            var2.write(var0);
            var2.writeBytes(bKs);
            var2.writeBytes(bKp);
            var2.writeBytes(bKt);
            if (var1) {
               var2.writeBytes(bKp);
               var2.writeBytes(bKu);
               var2.writeBytes(bKv);
            }

            var2.writeBytes(bKw);
            var2.flush();
            var2.close();
            var3 = new InputStreamReader(var5.getInputStream());
            String var6 = CharStreams.toString(var3);
            if (Messaging.ow()) {
               Messaging.d(var6);
            }

            if (var5.getResponseCode() == 200) {
               var7 = (JSONObject)new JSONParser().parse(var6);
               JSONObject var8 = (JSONObject)var7.get(bKl);
               var5.disconnect();
               return var8;
            }

            var7 = null;
         } finally {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (IOException var21) {
               }
            }

            if (var3 != null) {
               try {
                  var3.close();
               } catch (IOException var20) {
               }
            }
         }

         return var7;
      }).get();
   }

   public static JSONObject b(String var0, boolean var1) {
      return bJN.<JSONObject>submit(() -> {
         DataOutputStream var2 = null;
         InputStreamReader var3 = null;

         JSONObject var8;
         try {
            URL var4 = new URI(bKb).toURL();
            HttpURLConnection var5 = (HttpURLConnection)var4.openConnection();
            var5.setRequestMethod(bKc);
            var5.setDoOutput(true);
            var5.setRequestProperty(bJQ, bJR);
            var5.setRequestProperty(bKd, bKe);
            var5.setRequestProperty(bJS, bJT);
            var5.setRequestProperty(bKf, bJT);
            var5.setConnectTimeout(2000);
            var5.setReadTimeout(30000);
            var2 = new DataOutputStream(var5.getOutputStream());
            JSONObject var6 = new JSONObject();
            var6.put(bKg, var0);
            var6.put(bKh, "");
            if (var1) {
               var6.put(bKi, bKj);
            }

            var2.writeBytes(var6.toJSONString().replace(bKk, ""));
            var2.close();
            var3 = new InputStreamReader(var5.getInputStream());
            String var7 = CharStreams.toString(var3);
            if (Messaging.ow()) {
               Messaging.d(var7);
            }

            if (var5.getResponseCode() == 200) {
               var8 = (JSONObject)new JSONParser().parse(var7);
               JSONObject var9 = (JSONObject)var8.get(bKl);
               var5.disconnect();
               return var9;
            }

            var8 = null;
         } finally {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (IOException var22) {
               }
            }

            if (var3 != null) {
               try {
                  var3.close();
               } catch (IOException var21) {
               }
            }
         }

         return var8;
      }).get();
   }

   public static GameProfile c(String var0, long var1) {
      return bJN.<GameProfile>submit(() -> {
         InputStreamReader var3 = null;

         Object var7;
         try {
            URL var4 = new URI(bJV + var1).toURL();
            HttpURLConnection var5 = (HttpURLConnection)var4.openConnection();
            var5.setRequestMethod(bJP);
            var5.setRequestProperty(bJQ, bJR);
            var5.setRequestProperty(bJS, bJT);
            var5.setConnectTimeout(2000);
            var5.setReadTimeout(20000);
            var3 = new InputStreamReader(var5.getInputStream());
            String var6 = CharStreams.toString(var3);
            if (Messaging.ow()) {
               Messaging.d(var6);
            }

            if (var5.getResponseCode() == 200) {
               JSONObject var20 = (JSONObject)new JSONParser().parse(var6);
               var5.disconnect();
               String var8 = Long.toHexString(var1);
               GameProfile var9 = new GameProfile(UUID.fromString(bJW + var8.substring(0, 4) + bJX + var8.substring(4)), var0);
               return new ln((String)var20.get(bJY), (String)var20.get(bJZ), (String)var20.get(bKa)).ap(var9);
            }

            var7 = null;
         } finally {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (IOException var18) {
               }
            }
         }

         return (GameProfile)var7;
      }).get();
   }

   public static Long bI(String var0) {
      return bJN.<Long>submit(() -> {
         InputStreamReader var1 = null;

         Object var6;
         try {
            URL var2 = new URI(bJO + var0).toURL();
            HttpURLConnection var3 = (HttpURLConnection)var2.openConnection();
            var3.setRequestMethod(bJP);
            var3.setRequestProperty(bJQ, bJR);
            var3.setRequestProperty(bJS, bJT);
            var3.setConnectTimeout(2000);
            var3.setReadTimeout(10000);
            var1 = new InputStreamReader(var3.getInputStream());
            String var4 = CharStreams.toString(var1);
            if (Messaging.ow()) {
               Messaging.d(var4);
            }

            if (var3.getResponseCode() != 200) {
               return null;
            }

            JSONObject var5 = (JSONObject)new JSONParser().parse(var4);
            var3.disconnect();
            if (var5.containsKey(bJU)) {
               return ((Number)var5.get(bJU)).longValue();
            }

            var6 = null;
         } finally {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (IOException var15) {
               }
            }
         }

         return (Long)var6;
      }).get();
   }
}
