package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.MemoryConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public enum gw {
   ALWAYS_USE_NAME_HOLOGRAM(gw.$e$1f, gw.$e$20, false),
   AUTH_SERVER_URL(gw.$e$22, gw.$e$23, gw.$e$24),
   BOSSBAR_RANGE(gw.$e$26, gw.$e$27, 64),
   CHAT_BYSTANDERS_HEAR_TARGETED_CHAT(gw.$e$29, gw.$e$2a, false),
   CHAT_FORMAT(gw.$e$2c, gw.$e$2d, gw.$e$2e),
   CHAT_FORMAT_TO_BYSTANDERS(gw.$e$30, gw.$e$31, gw.$e$32),
   CHAT_FORMAT_TO_TARGET(gw.$e$34, gw.$e$35, gw.$e$36),
   CHAT_FORMAT_WITH_TARGETS_TO_BYSTANDERS(gw.$e$30, gw.$e$38, gw.$e$39),
   CHAT_MAX_NUMBER_OF_TARGETS(gw.$e$3b, gw.$e$3c, 2),
   CHAT_MULTIPLE_TARGETS_FORMAT(gw.$e$3e, gw.$e$3f),
   CHAT_RANGE(gw.$e$41, gw.$e$42, 5),
   CHECK_MINECRAFT_VERSION(gw.$e$44, gw.$e$45, true),
   NEXUS_PATHFINDER_ASTAR_ITERATIONS_PER_TICK(gw.$e$47, gw.$e$48, 250),
   NEXUS_PATHFINDER_ASYNC_CHUNK_CACHE_TTL(gw.$e$4a, gw.$e$4b, gw.$e$4c),
   NEXUS_PATHFINDER_CHECK_BOUNDING_BOXES(gw.$e$4e, gw.$e$4f, false),
   NEXUS_PATHFINDER_JUMPS(gw.$e$51, gw.$e$52, false),
   NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS(gw.$e$54, gw.$e$55, 1024),
   NEXUS_PATHFINDER_OPENS_DOORS(gw.$e$57, gw.$e$58, false),
   CONTROLLABLE_GROUND_DIRECTION_MODIFIER(gw.$e$5a, gw.$e$5b, 1.0),
   DEBUG_FILE(gw.$e$5d, gw.$e$5e, ""),
   DEBUG_MODE(gw.$e$60, gw.$e$61, false),
   DEBUG_PATHFINDING(gw.$e$63, gw.$e$64, gw.$e$65, false),
   DEFAULT_BLOCK_BREAKER_RADIUS(gw.$e$67, gw.$e$68, gw.$e$69, -1),
   DEFAULT_CACHE_WAYPOINT_PATHS(gw.$e$6b, gw.$e$6c, false),
   DEFAULT_DESTINATION_TELEPORT_MARGIN(gw.$e$6e, gw.$e$6f, gw.$e$70, -1),
   DEFAULT_DISTANCE_MARGIN(gw.$e$72, gw.$e$73, 1),
   DEFAULT_HOLOGRAM_RENDERER(gw.$e$75, gw.$e$76, gw.$e$77),
   DEFAULT_HOLOGRAM_RENDERER_SETTINGS(gw.$e$79, ImmutableMap.of(gw.$e$7a, false, gw.$e$7b, false, gw.$e$7c, gw.$e$7d, gw.$e$7e, 0, gw.$e$7f, 0)),
   DEFAULT_LOOK_CLOSE(gw.$e$81, gw.$e$82, false),
   DEFAULT_LOOK_CLOSE_RANGE(gw.$e$84, gw.$e$85, 10),
   DEFAULT_NPC_HOLOGRAM_LINE_HEIGHT(gw.$e$87, gw.$e$88, 0.4),
   DEFAULT_NPC_LIMIT(gw.$e$8a, gw.$e$8b, 10),
   DEFAULT_PATH_DISTANCE_MARGIN(gw.$e$8d, gw.$e$8e, 0),
   DEFAULT_PATHFINDER_UPDATE_PATH_RATE(gw.$e$90, gw.$e$91, gw.$e$92),
   DEFAULT_PATHFINDING_RANGE(gw.$e$94, gw.$e$95, gw.$e$96, 100.0F),
   DEFAULT_RANDOM_LOOK_CLOSE(gw.$e$98, gw.$e$99, false),
   DEFAULT_RANDOM_LOOK_DELAY(gw.$e$9b, gw.$e$9c, gw.$e$9d),
   DEFAULT_RANDOM_TALKER(gw.$e$9f, gw.$e$a0, gw.$e$a1, false),
   DEFAULT_REALISTIC_LOOKING(gw.$e$a3, gw.$e$a4, gw.$e$a5, false),
   DEFAULT_SPAWN_NODAMAGE_DURATION(gw.$e$a7, gw.$e$a8, gw.$e$a9, gw.$e$92),
   DEFAULT_STATIONARY_DURATION(gw.$e$ab, gw.$e$ac, gw.$e$ad, -1),
   DEFAULT_STRAIGHT_LINE_TARGETING_DISTANCE(gw.$e$af, gw.$e$b0, 5),
   DEFAULT_STUCK_ACTION(gw.$e$b2, gw.$e$b3, gw.$e$b4),
   DEFAULT_TALK_CLOSE(gw.$e$b6, false),
   DEFAULT_TALK_CLOSE_RANGE(gw.$e$b8, gw.$e$b9, 5),
   DEFAULT_TEXT(gw.$e$bb, gw.$e$bc),
   DEFAULT_TEXT_DELAY_MAX(gw.$e$be, gw.$e$bf, gw.$e$c0),
   DEFAULT_TEXT_DELAY_MIN(gw.$e$c2, gw.$e$c3, gw.$e$4c),
   DEFAULT_TEXT_SPEECH_BUBBLE_DURATION(gw.$e$c5, gw.$e$c6, gw.$e$c7, gw.$e$c8),
   DISABLE_LOOKCLOSE_WHILE_NAVIGATING(gw.$e$ca, gw.$e$cb, true),
   DISABLE_MC_NAVIGATION_FALLBACK(gw.$e$cd, gw.$e$ce, gw.$e$cf, true),
   DISABLE_TABLIST(gw.$e$d1, gw.$e$d2, true),
   ENTITY_SPAWN_WAIT_DURATION(gw.$e$d4, gw.$e$d5, gw.$e$d6, gw.$e$92),
   ERROR_COLOUR(gw.$e$d8, gw.$e$d9),
   FOLLOW_ACROSS_WORLDS(gw.$e$db, gw.$e$dc, false),
   HIGHLIGHT_COLOUR(gw.$e$de, gw.$e$df),
   HOLOGRAM_ALWAYS_UPDATE_POSITION(gw.$e$e1, gw.$e$e2, false),
   HOLOGRAM_UPDATE_RATE(gw.$e$e4, gw.$e$e5, gw.$e$e6, gw.$e$92),
   INITIAL_PLAYER_JOIN_SKIN_PACKET_DELAY(gw.$e$e8, gw.$e$e9, gw.$e$ea, gw.$e$92),
   KEEP_CHUNKS_LOADED(gw.$e$ec, gw.$e$ed, false),
   LOCALE(gw.$e$ef, gw.$e$f0, ""),
   MAX_CONTROLLABLE_FLIGHT_SPEED(gw.$e$f2, gw.$e$f3, 0.75),
   MAX_CONTROLLABLE_GROUND_SPEED(gw.$e$f5, gw.$e$f6, 0.5),
   MAX_NPC_LIMIT_CHECKS(gw.$e$f8, gw.$e$f9, 100),
   MAX_NPC_SKIN_RETRIES(gw.$e$fb, gw.$e$fc, -1),
   MESSAGE_COLOUR(gw.$e$fe, gw.$e$ff),
   MINECRAFT_PATHFINDER_MAXIMUM_VISITED_NODES(gw.$e$54, gw.$e$101, 1024),
   NPC_ATTACK_DISTANCE(gw.$e$103, gw.$e$104, 1.75),
   NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN(gw.$e$106, gw.$e$107, gw.$e$108, gw.$e$92),
   NPC_COMMAND_GLOBAL_MAXIMUM_TIMES_USED_MESSAGE(gw.$e$10a, gw.$e$10b),
   NPC_COMMAND_MAXIMUM_TIMES_USED_MESSAGE(gw.$e$10d, gw.$e$10b),
   NPC_COMMAND_MISSING_ITEM_MESSAGE(gw.$e$10f, gw.$e$110),
   NPC_COMMAND_NO_PERMISSION_MESSAGE(gw.$e$112, gw.$e$113),
   NPC_COMMAND_NOT_ENOUGH_EXPERIENCE_MESSAGE(gw.$e$115, gw.$e$116),
   NPC_COMMAND_NOT_ENOUGH_MONEY_MESSAGE(gw.$e$118, gw.$e$119),
   NPC_COMMAND_ON_COOLDOWN_MESSAGE(gw.$e$11b, gw.$e$11c),
   NPC_COMMAND_ON_GLOBAL_COOLDOWN_MESSAGE(gw.$e$11e, gw.$e$11c),
   NPC_COST(gw.$e$120, gw.$e$121, gw.$e$122, 100.0),
   NPC_SKIN_FETCH_DEFAULT(gw.$e$124, gw.$e$125, true),
   NPC_SKIN_RETRY_DELAY(gw.$e$127, gw.$e$128, gw.$e$4c),
   NPC_SKIN_ROTATION_UPDATE_DEGREES(gw.$e$12a, 90.0F),
   NPC_SKIN_USE_LATEST(gw.$e$12c, gw.$e$12d, false),
   NPC_SKIN_VIEW_DISTANCE(gw.$e$12f, gw.$e$130, 100),
   NPC_WATER_SPEED_MODIFIER(gw.$e$132, gw.$e$133, 1.15F),
   PACKET_HOLOGRAMS(gw.$e$135, gw.$e$136, false),
   PACKET_UPDATE_DELAY(gw.$e$138, 30),
   PATHFINDER_FALL_DISTANCE(gw.$e$13a, gw.$e$13b, -1),
   PATHFINDER_TYPE(gw.$e$13d, gw.$e$13e, gw.$e$13f),
   PLACEHOLDER_SKIN_UPDATE_FREQUENCY(gw.$e$141, gw.$e$142, gw.$e$143, gw.$e$144),
   REMOVE_PLAYERS_FROM_PLAYER_LIST(gw.$e$146, gw.$e$147, true),
   RESET_FORMATTING_ON_COLOR_CHANGE(gw.$e$149, gw.$e$14a, false),
   RESET_YAW_ON_SPAWN(gw.$e$14c, gw.$e$14d, true),
   RESOURCE_PACK_PATH(gw.$e$14f, gw.$e$150, gw.$e$151),
   SAVE_TASK_FREQUENCY(gw.$e$153, gw.$e$154, gw.$e$155, gw.$e$156),
   SELECTION_ITEM(gw.$e$158, gw.$e$159, gw.$e$15a),
   SELECTION_MESSAGE(gw.$e$15c, gw.$e$15d),
   SERVER_OWNS_NPCS(gw.$e$15f, gw.$e$160, false),
   SHOP_DEFAULT_ITEM_SETTINGS(
      gw.$e$162, Maps.asMap(Sets.newHashSet(new String[]{gw.$e$163, gw.$e$164, gw.$e$165, gw.$e$166, gw.$e$167, gw.$e$168, gw.$e$169, gw.$e$16a}), var0 -> "")
   ),
   SHOP_GLOBAL_VIEW_PERMISSION(gw.$e$16c, gw.$e$16d, gw.$e$16e, ""),
   SHOP_USE_DEFAULT_DESCRIPTION(gw.$e$170, gw.$e$171, false),
   STORAGE_FILE(gw.$e$173, gw.$e$174),
   TABLIST_REMOVE_PACKET_DELAY(gw.$e$176, gw.$e$177, gw.$e$178),
   TALK_CLOSE_TO_NPCS(gw.$e$17a, gw.$e$17b, true),
   TALK_ITEM(gw.$e$17d, gw.$e$17e, gw.$e$17f),
   USE_BOAT_CONTROLS(gw.$e$181, gw.$e$182, true),
   USE_SCOREBOARD_TEAMS(gw.$e$184, gw.$e$185, true),
   WARN_ON_RELOAD(gw.$e$187, true);

   private String comments;
   private Duration duration;
   private final String legacyPath;
   private String migrateFrom;
   protected final String path;
   protected Object value;

   gw(String var3, Object var4) {
      this.legacyPath = var3;
      this.path = modernPath(var3);
      this.value = var4;
   }

   private gw(String var3, String var4, Object var5) {
      if (var3.contains($e$0) && !var3.contains($e$1)) {
         this.migrateFrom = var3;
      } else {
         this.comments = var3;
      }

      this.legacyPath = var4;
      this.path = modernPath(var4);
      this.value = var5;
   }

   private gw(String var3, String var4, String var5, Object var6) {
      this.migrateFrom = var4;
      this.comments = var3;
      this.legacyPath = var5;
      this.path = modernPath(var5);
      this.value = var6;
   }

   public boolean asBoolean() {
      return (Boolean)this.value;
   }

   public double asDouble() {
      return ((Number)this.value).doubleValue();
   }

   public Duration asDuration() {
      if (this.duration == null) {
         this.duration = SpigotUtil.a(this.asString(), null);
      }

      return this.duration;
   }

   public float asFloat() {
      return ((Number)this.value).floatValue();
   }

   public int asInt() {
      return this.value instanceof String ? Integer.parseInt(this.value.toString()) : ((Number)this.value).intValue();
   }

   public List<String> asList() {
      if (!(this.value instanceof List)) {
         this.value = Lists.newArrayList(new Object[]{this.value});
      }

      return (List<String>)this.value;
   }

   public int asSeconds() {
      if (this.duration == null) {
         this.duration = SpigotUtil.a(this.asString(), null);
      }

      return lp.a(TimeUnit.SECONDS, this.duration);
   }

   public ConfigurationSection asSection() {
      return (ConfigurationSection)(!(this.value instanceof ConfigurationSection) ? new MemoryConfiguration() : (ConfigurationSection)this.value);
   }

   public String asString() {
      return this.value.toString();
   }

   public int asTicks() {
      if (this.duration == null) {
         this.duration = SpigotUtil.a(this.asString(), null);
      }

      return SpigotUtil.toTicks(this.duration);
   }

   protected void loadFromKey(YamlConfiguration var1) {
      if (this.migrateFrom != null && var1.contains(this.migrateFrom) && !var1.contains(this.path)) {
         this.value = var1.get(this.migrateFrom);
         var1.set(this.migrateFrom, null);
      } else {
         this.value = var1.get(this.path);
      }
   }

   void migrateLegacyPath(YamlConfiguration var1) {
      if (!var1.contains(this.path)) {
         String var2 = var1.contains(this.legacyPath)
            ? this.legacyPath
            : (this.migrateFrom != null && var1.contains(this.migrateFrom) ? this.migrateFrom : null);
         if (var2 != null) {
            this.value = var1.get(var2);
            var1.set(this.path, this.value);
            var1.set(var2, null);
         }
      }
   }

   private static String modernPath(String var0) {
      if (var0.startsWith($e$2)) {
         return $e$3 + var0.substring($e$2.length());
      } else if (var0.startsWith($e$4)) {
         return $e$5 + var0.substring($e$4.length());
      } else if (var0.startsWith($e$6)) {
         return $e$7 + var0.substring($e$6.length());
      } else if (var0.startsWith($e$8)) {
         return $e$9 + var0.substring($e$8.length());
      } else if (var0.startsWith($e$a)) {
         return $e$9 + var0.substring($e$a.length());
      } else if (var0.startsWith($e$b)) {
         return $e$c + var0.substring($e$b.length());
      } else if (var0.startsWith($e$d)) {
         return $e$e + var0.substring($e$d.length());
      } else if (var0.startsWith($e$f)) {
         return $e$10 + var0.substring($e$f.length());
      } else if (var0.startsWith($e$11)) {
         return $e$12 + var0.substring($e$11.length());
      } else if (var0.startsWith($e$13)) {
         return $e$14 + var0.substring($e$13.length());
      } else if (var0.startsWith($e$15)) {
         return $e$16 + var0.substring($e$15.length());
      } else if (var0.startsWith($e$17)) {
         return $e$18 + var0.substring($e$17.length());
      } else if (var0.startsWith($e$19)) {
         return $e$1a + var0.substring($e$19.length());
      } else {
         return var0.startsWith($e$1b) ? $e$1c + var0.substring($e$1b.length()) : var0;
      }
   }

   protected void setAtKey(YamlConfiguration var1) {
      var1.set(this.path, this.value);
      this.setComments(var1);
   }

   protected void setComments(YamlConfiguration var1) {
      if (gv.aUe && this.comments != null) {
         var1.setComments(this.path, Arrays.asList(this.comments.split($e$1d)));
      }
   }
}
