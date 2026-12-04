package com.sheldera.practicebot.npc.nexus;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sheldera.practicebot.x.un;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

final class MojangSkinResolver {
   private static final URI PROFILE_API = URI.create("https://api.mojang.com/users/profiles/minecraft/");
   private static final URI SESSION_API = URI.create("https://sessionserver.mojang.com/session/minecraft/profile/");
   private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(8L);
   private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NEVER).build();
   private final ConcurrentHashMap<String, CompletableFuture<un>> cache = new ConcurrentHashMap<>();

   CompletableFuture<un> resolve(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!isJavaAccountName(var2)) {
         return CompletableFuture.completedFuture(null);
      } else {
         String var3 = var2.toLowerCase(Locale.ROOT);
         return this.cache.computeIfAbsent(var3, var3x -> this.resolveUncached(var2).whenComplete((var2xx, var3xx) -> {
            if (var3xx != null || var2xx == null || !var2xx.CI()) {
               this.cache.remove(var3);
            }
         }));
      }
   }

   private CompletableFuture<un> resolveUncached(String var1) {
      HttpRequest var2 = request(PROFILE_API.resolve(var1));
      return this.client.sendAsync(var2, BodyHandlers.ofString(StandardCharsets.UTF_8)).thenCompose(var1x -> {
         if (var1x.statusCode() != 204 && var1x.statusCode() != 404) {
            requireSuccess(var1x.statusCode(), "profile");
            MojangSkinResolver$AccountProfile var2x = parseAccountProfile(var1x.body());
            if (var2x == null) {
               return CompletableFuture.completedFuture(null);
            } else {
               URI var3 = URI.create(SESSION_API + var2x.id() + "?unsigned=false");
               return this.client.sendAsync(request(var3), BodyHandlers.ofString(StandardCharsets.UTF_8)).thenApply(var1xx -> {
                  if (var1xx.statusCode() != 204 && var1xx.statusCode() != 404) {
                     requireSuccess(var1xx.statusCode(), "session profile");
                     return parseSkinProfile(var1xx.body(), var2x.name());
                  } else {
                     return null;
                  }
               });
            }
         } else {
            return CompletableFuture.completedFuture(null);
         }
      });
   }

   private static HttpRequest request(URI var0) {
      return HttpRequest.newBuilder(var0)
         .timeout(REQUEST_TIMEOUT)
         .header("Accept", "application/json")
         .header("User-Agent", "PracticeBot-SkinResolver")
         .GET()
         .build();
   }

   private static void requireSuccess(int var0, String var1) {
      if (var0 != 200) {
         if (var0 == 429) {
            throw new IllegalStateException("Mojang rate limit reached while resolving " + var1);
         } else {
            throw new IllegalStateException("Mojang " + var1 + " request returned HTTP " + var0);
         }
      }
   }

   static MojangSkinResolver$AccountProfile parseAccountProfile(String var0) {
      JsonObject var1 = parseObject(var0);
      String var2 = string(var1, "id");
      String var3 = string(var1, "name");
      return var2 != null && var2.matches("[0-9a-fA-F]{32}") && isJavaAccountName(var3) ? new MojangSkinResolver$AccountProfile(var2, var3) : null;
   }

   static un parseSkinProfile(String var0, String var1) {
      JsonObject var2 = parseObject(var0);
      UUID var3 = parseUndashedUuid(string(var2, "id"));
      String var4 = string(var2, "name");
      if (!isJavaAccountName(var4)) {
         var4 = var1;
      }

      JsonElement var5 = var2.get("properties");
      if (var5 != null && var5.isJsonArray()) {
         for (JsonElement var8 : var5.getAsJsonArray()) {
            if (var8.isJsonObject()) {
               JsonObject var9 = var8.getAsJsonObject();
               if ("textures".equals(string(var9, "name"))) {
                  String var10 = string(var9, "value");
                  String var11 = string(var9, "signature");
                  if (var10 != null && !var10.isBlank()) {
                     return new un(var3, var4, var10, var11 == null ? "" : var11);
                  }

                  return null;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static UUID parseUndashedUuid(String var0) {
      if (var0 != null && var0.matches("[0-9a-fA-F]{32}")) {
         String var1 = var0.substring(0, 8)
            + "-"
            + var0.substring(8, 12)
            + "-"
            + var0.substring(12, 16)
            + "-"
            + var0.substring(16, 20)
            + "-"
            + var0.substring(20);
         return UUID.fromString(var1);
      } else {
         return null;
      }
   }

   private static JsonObject parseObject(String var0) {
      if (var0 != null && !var0.isBlank()) {
         JsonElement var1 = JsonParser.parseString(var0);
         return var1.isJsonObject() ? var1.getAsJsonObject() : new JsonObject();
      } else {
         return new JsonObject();
      }
   }

   private static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() && var2.isJsonPrimitive() ? var2.getAsString() : null;
   }

   private static boolean isJavaAccountName(String var0) {
      if (var0 != null && var0.length() >= 3 && var0.length() <= 16) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            boolean var3 = var2 >= 'A' && var2 <= 'Z' || var2 >= 'a' && var2 <= 'z';
            if (!var3 && (var2 < '0' || var2 > '9') && var2 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
