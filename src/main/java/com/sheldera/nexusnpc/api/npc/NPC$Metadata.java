package com.sheldera.nexusnpc.api.npc;

import com.google.common.reflect.TypeToken;
import nexus.libs.kyori.adventure.text.Component;

public enum NPC$Metadata {
   ACTIVATION_RANGE(NPC$Metadata.$e$1, Integer.class),
   AGGRESSIVE(NPC$Metadata.$e$3, Boolean.class),
   ALWAYS_USE_NAME_HOLOGRAM(NPC$Metadata.$e$5, Boolean.class),
   AMBIENT_SOUND(NPC$Metadata.$e$7, String.class),
   BOUNDING_BOX_FUNCTION(NPC$Metadata.$e$9, new NPC$Metadata$1(), false),
   COLLIDABLE(NPC$Metadata.$e$b, Boolean.class),
   DAMAGE_OTHERS(NPC$Metadata.$e$d, Boolean.class),
   DEATH_SOUND(NPC$Metadata.$e$f, String.class),
   DEFAULT_PROTECTED(NPC$Metadata.$e$11, Boolean.class),
   DISABLE_DEFAULT_STUCK_ACTION(NPC$Metadata.$e$13, Boolean.class),
   DROPS_ITEMS(NPC$Metadata.$e$15, Boolean.class),
   FLUID_PUSHABLE(NPC$Metadata.$e$17, Boolean.class),
   FLYABLE(NPC$Metadata.$e$19, Boolean.class),
   FORCE_PACKET_UPDATE(NPC$Metadata.$e$1b, Boolean.class),
   GLOWING(NPC$Metadata.$e$1d, Boolean.class),
   HOLOGRAM_RENDERER(NPC$Metadata.$e$1f, TypeToken.of(Object.class), false),
   HURT_SOUND(NPC$Metadata.$e$21, String.class),
   ITEM_AMOUNT(NPC$Metadata.$e$23, Integer.class),
   ITEM_DATA(NPC$Metadata.$e$25, Byte.class),
   ITEM_ID(NPC$Metadata.$e$27, String.class),
   JUMP_POWER_SUPPLIER(NPC$Metadata.$e$29, new NPC$Metadata$2(), false),
   KEEP_CHUNK_LOADED(NPC$Metadata.$e$2b, Boolean.class),
   KNOCKBACK(NPC$Metadata.$e$2d, Boolean.class),
   LEASH_PROTECTED(NPC$Metadata.$e$2f, Boolean.class),
   MINECART_OFFSET(NPC$Metadata.$e$31, Integer.class),
   NAMEPLATE_VISIBLE(NPC$Metadata.$e$33, TypeToken.of(Boolean.class), false),
   NPC_SPAWNING_IN_PROGRESS(NPC$Metadata.$e$35, Boolean.class),
   PACKET_UPDATE_DELAY(NPC$Metadata.$e$37, Integer.class),
   PATHFINDER_OPEN_DOORS(NPC$Metadata.$e$39, Boolean.class),
   PICKUP_ITEMS(NPC$Metadata.$e$3b, Boolean.class),
   PLAYER_FOOD_TICK(NPC$Metadata.$e$3d, Boolean.class),
   REMOVE_FROM_PLAYERLIST(NPC$Metadata.$e$3f, Boolean.class),
   REMOVE_FROM_TABLIST(NPC$Metadata.$e$41, Boolean.class),
   RESET_PITCH_ON_TICK(NPC$Metadata.$e$43, Boolean.class),
   RESET_YAW_ON_SPAWN(NPC$Metadata.$e$45, Boolean.class),
   RESPAWN_DELAY(NPC$Metadata.$e$47, Integer.class),
   SCOREBOARD_FAKE_TEAM_NAME(NPC$Metadata.$e$49, String.class),
   SHOULD_SAVE(NPC$Metadata.$e$4b, Boolean.class),
   SILENT(NPC$Metadata.$e$4d, Boolean.class),
   SPAWN_NODAMAGE_TICKS(NPC$Metadata.$e$4f, Integer.class),
   SWIM(NPC$Metadata.$e$51, Boolean.class),
   TEXT_DISPLAY_COMPONENT(NPC$Metadata.$e$53, TypeToken.of(Component.class), false),
   TRACKING_RANGE(NPC$Metadata.$e$55, Integer.class),
   USE_MINECRAFT_AI(NPC$Metadata.$e$57, Boolean.class),
   USING_HELD_ITEM(NPC$Metadata.$e$59, Boolean.class),
   USING_OFFHAND_ITEM(NPC$Metadata.$e$5b, Boolean.class),
   VILLAGER_BLOCK_TRADES(NPC$Metadata.$e$5d, Boolean.class),
   WATER_SPEED_MODIFIER(NPC$Metadata.$e$5f, Float.class);

   private final String key;
   private final boolean strict;
   private final TypeToken<?> type;

   private NPC$Metadata(String var3, Class<?> var4) {
      this(var3, TypeToken.of(var4), true);
   }

   private NPC$Metadata(String var3, TypeToken<?> var4) {
      this(var3, var4, true);
   }

   private NPC$Metadata(String var3, TypeToken<?> var4, boolean var5) {
      this.key = var3;
      this.type = var4;
      this.strict = var5;
   }

   public boolean accepts(Class<? extends Object> var1) {
      return !this.strict || this.type.isSupertypeOf(var1);
   }

   public String getKey() {
      return this.key;
   }

   public TypeToken<?> getType() {
      return this.type;
   }

   public static NPC$Metadata byKey(String var0) {
      for (NPC$Metadata var4 : values()) {
         if (var4.key.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static NPC$Metadata byName(String var0) {
      try {
         return valueOf(var0);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }
}
