/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package com.sheldera.practicebot.npc.nexus;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sheldera.practicebot.npc.nexus.MojangSkinResolver$AccountProfile;
import com.sheldera.practicebot.x.un;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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
    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(HttpClient.Redirect.NEVER).build();
    private final ConcurrentHashMap<String, CompletableFuture<un>> cache = new ConcurrentHashMap();

    MojangSkinResolver() {
    }

    CompletableFuture<un> resolve(String string) {
        String string2;
        String string4 = string2 = string == null ? "" : string.trim();
        if (!MojangSkinResolver.isJavaAccountName(string2)) {
            return CompletableFuture.completedFuture(null);
        }
        String string5 = string2.toLowerCase(Locale.ROOT);
        return this.cache.computeIfAbsent(string5, string3 -> this.resolveUncached(string2).whenComplete((un2, throwable) -> {
            if (throwable != null || un2 == null || !un2.CI()) {
                this.cache.remove(string5);
            }
        }));
    }

    private CompletableFuture<un> resolveUncached(String string) {
        HttpRequest httpRequest = MojangSkinResolver.request(PROFILE_API.resolve(string));
        return this.client.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).thenCompose(httpResponse2 -> {
            if (httpResponse2.statusCode() == 204 || httpResponse2.statusCode() == 404) {
                return CompletableFuture.completedFuture(null);
            }
            MojangSkinResolver.requireSuccess(httpResponse2.statusCode(), "profile");
            MojangSkinResolver$AccountProfile mojangSkinResolver$AccountProfile = MojangSkinResolver.parseAccountProfile((String)httpResponse2.body());
            if (mojangSkinResolver$AccountProfile == null) {
                return CompletableFuture.completedFuture(null);
            }
            URI uRI = URI.create(String.valueOf(SESSION_API) + mojangSkinResolver$AccountProfile.id() + "?unsigned=false");
            return this.client.sendAsync(MojangSkinResolver.request(uRI), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)).thenApply(httpResponse -> {
                if (httpResponse.statusCode() == 204 || httpResponse.statusCode() == 404) {
                    return null;
                }
                MojangSkinResolver.requireSuccess(httpResponse.statusCode(), "session profile");
                return MojangSkinResolver.parseSkinProfile((String)httpResponse.body(), mojangSkinResolver$AccountProfile.name());
            });
        });
    }

    private static HttpRequest request(URI uRI) {
        return HttpRequest.newBuilder(uRI).timeout(REQUEST_TIMEOUT).header("Accept", "application/json").header("User-Agent", "PracticeBot-SkinResolver").GET().build();
    }

    private static void requireSuccess(int n2, String string) {
        if (n2 == 200) {
            return;
        }
        if (n2 == 429) {
            throw new IllegalStateException("Mojang rate limit reached while resolving " + string);
        }
        throw new IllegalStateException("Mojang " + string + " request returned HTTP " + n2);
    }

    static MojangSkinResolver$AccountProfile parseAccountProfile(String string) {
        JsonObject jsonObject = MojangSkinResolver.parseObject(string);
        String string2 = MojangSkinResolver.string(jsonObject, "id");
        String string3 = MojangSkinResolver.string(jsonObject, "name");
        if (string2 == null || !string2.matches("[0-9a-fA-F]{32}") || !MojangSkinResolver.isJavaAccountName(string3)) {
            return null;
        }
        return new MojangSkinResolver$AccountProfile(string2, string3);
    }

    static un parseSkinProfile(String string, String string2) {
        JsonElement jsonElement;
        JsonObject jsonObject = MojangSkinResolver.parseObject(string);
        UUID uUID = MojangSkinResolver.parseUndashedUuid(MojangSkinResolver.string(jsonObject, "id"));
        String string3 = MojangSkinResolver.string(jsonObject, "name");
        if (!MojangSkinResolver.isJavaAccountName(string3)) {
            string3 = string2;
        }
        if ((jsonElement = jsonObject.get("properties")) == null || !jsonElement.isJsonArray()) {
            return null;
        }
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        for (JsonElement jsonElement2 : jsonArray) {
            JsonObject jsonObject2;
            if (!jsonElement2.isJsonObject() || !"textures".equals(MojangSkinResolver.string(jsonObject2 = jsonElement2.getAsJsonObject(), "name"))) continue;
            String string4 = MojangSkinResolver.string(jsonObject2, "value");
            String string5 = MojangSkinResolver.string(jsonObject2, "signature");
            if (string4 == null || string4.isBlank()) {
                return null;
            }
            return new un(uUID, string3, string4, string5 == null ? "" : string5);
        }
        return null;
    }

    private static UUID parseUndashedUuid(String string) {
        if (string == null || !string.matches("[0-9a-fA-F]{32}")) {
            return null;
        }
        String string2 = string.substring(0, 8) + "-" + string.substring(8, 12) + "-" + string.substring(12, 16) + "-" + string.substring(16, 20) + "-" + string.substring(20);
        return UUID.fromString(string2);
    }

    private static JsonObject parseObject(String string) {
        if (string == null || string.isBlank()) {
            return new JsonObject();
        }
        JsonElement jsonElement = JsonParser.parseString((String)string);
        return jsonElement.isJsonObject() ? jsonElement.getAsJsonObject() : new JsonObject();
    }

    private static String string(JsonObject jsonObject, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        return jsonElement == null || jsonElement.isJsonNull() || !jsonElement.isJsonPrimitive() ? null : jsonElement.getAsString();
    }

    private static boolean isJavaAccountName(String string) {
        if (string == null || string.length() < 3 || string.length() > 16) {
            return false;
        }
        for (int i2 = 0; i2 < string.length(); ++i2) {
            boolean bl2;
            char c2 = string.charAt(i2);
            boolean bl3 = bl2 = c2 >= 'A' && c2 <= 'Z' || c2 >= 'a' && c2 <= 'z';
            if (bl2 || c2 >= '0' && c2 <= '9' || c2 == '_') continue;
            return false;
        }
        return true;
    }
}

