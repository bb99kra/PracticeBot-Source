package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ConstructorAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.FieldAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MethodAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.PacketConstructor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketAccessors {
   public static final boolean IS_1_17_OR_ABOVE;
   public static final boolean IS_1_20_2_OR_ABOVE;
   public static final boolean IS_1_20_3_OR_ABOVE;
   public static final boolean IS_1_20_5_OR_ABOVE;
   public static final boolean IS_1_21_5_OR_ABOVE;
   public static final boolean IS_1_21_6_OR_ABOVE;
   private static final String OLD_NMS_VERSION_STRING;
   public static final Class<?> PKT_CLASS;
   public static final Class<?> SET_OBJECTIVE_PKT_CLASS;
   public static final Class<?> SET_DISPLAY_OBJECTIVE_PKT_CLASS;
   public static final Class<?> SET_SCORE_PKT_CLASS;
   public static final Class<?> RESET_SCORE_PKT_CLASS;
   public static final Class<?> SET_PLAYER_TEAM_PKT_CLASS;
   public static final Class<?> TEAM_PARAMETERS_PKT_CLASS;
   public static final Class<?> COMPONENT_CLASS;
   public static final Class<?> CHAT_SERIALIZER_CLASS;
   public static final Class<?> COMPONENT_SERIALIZATION_CLASS;
   public static final Class<?> STYLE_CLASS;
   public static final Class<?> STYLE_SERIALIZER_CLASS;
   public static final Class<?> NUMBER_FORMAT_CLASS;
   public static final Class<?> DISPLAY_SLOT_CLASS;
   public static final Class<?> OBJECTIVE_CLASS;
   public static final Class<?> TEAM_VISIBILITY_CLASS;
   public static final Class<?> TEAM_COLLISION_RULE_CLASS;
   public static final Class<?> CHAT_FORMATTING_CLASS;
   public static final Class<?> OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS;
   public static final Class<?> DATA_RESULT_CLASS;
   public static final Class<?> DYNAMIC_OPS_CLASS;
   public static final Class<?> JSON_OPS_CLASS;
   public static final Class<?> CODEC_CLASS;
   public static final Class<?> SERVER_PLAYER_CLASS;
   public static final Class<?> PLAYER_CONNECTION_CLASS;
   public static final Class<?> ADVENTURE_COMPONENT_CLASS;
   public static final MethodAccessor RESULT_UNWRAP_METHOD;
   public static final MethodAccessor CODEC_PARSE;
   public static final Object JSON_OPS;
   public static final Map<NamedTextColor, Object> NMS_CHAT_FORMATTING_MAP;
   public static final Object NAME_TAG_VISIBILITY_ALWAYS;
   public static final Object NAME_TAG_VISIBILITY_NEVER;
   public static final Object NAME_TAG_VISIBILITY_HIDE_FOR_OTHER_TEAMS;
   public static final Object NAME_TAG_VISIBILITY_HIDE_FOR_OWN_TEAM;
   public static final Object COLLISION_RULE_ALWAYS;
   public static final Object COLLISION_RULE_NEVER;
   public static final Object COLLISION_RULE_PUSH_OTHER_TEAMS;
   public static final Object COLLISION_RULE_PUSH_OWN_TEAM;
   public static final Object RENDER_TYPE_INTEGER;
   public static final Object RENDER_TYPE_HEARTS;
   public static final List<Object> DISPLAY_SLOT_VALUES;
   public static final ConstructorAccessor<?> ADVENTURE_COMPONENT_CONSTRUCTOR;
   public static final PacketConstructor<?> OBJECTIVE_PACKET_CONSTRUCTOR;
   public static final FieldAccessor<Object, String> OBJECTIVE_NAME_FIELD;
   public static final FieldAccessor<Object, Object> OBJECTIVE_VALUE_FIELD;
   public static final FieldAccessor<Object, Object> OBJECTIVE_RENDER_TYPE_FIELD;
   public static final FieldAccessor<Object, Object> OBJECTIVE_NUMBER_FORMAT_FIELD;
   public static final FieldAccessor<Object, Integer> OBJECTIVE_MODE_FIELD;
   public static final ConstructorAccessor<?> DISPLAY_CONSTRUCTOR;
   public static final FieldAccessor<Object, String> DISPLAY_OBJECTIVE_NAME;
   public static final FieldAccessor<Object, Object> DISPLAY_SLOT;
   public static final ConstructorAccessor<?> RESET_SCORE_CONSTRUCTOR;
   public static final ConstructorAccessor<?> SCORE_CONSTRUCTOR;
   public static final Object SCORE_1_20_2_METHOD_CHANGE;
   public static final Object SCORE_1_20_2_METHOD_REMOVE;
   public static final PacketConstructor<?> PARAMETERS_CONSTRUCTOR;
   public static final ConstructorAccessor<?> TEAM_PACKET_CONSTRUCTOR;
   public static final FieldAccessor<Object, String> TEAM_NAME_FIELD;
   public static final FieldAccessor<Object, Integer> TEAM_MODE_FIELD;
   public static final FieldAccessor<Object, Collection<String>> TEAM_ENTRIES_FIELD;
   public static final FieldAccessor<Object, Object> DISPLAY_NAME_FIELD;
   public static final FieldAccessor<Object, Object> PREFIX_FIELD;
   public static final FieldAccessor<Object, Object> SUFFIX_FIELD;
   public static final FieldAccessor<Object, Object> NAME_TAG_VISIBILITY_FIELD;
   public static final FieldAccessor<Object, Object> COLLISION_RULE_FIELD;
   public static final FieldAccessor<Object, Object> COLOR_FIELD;
   public static final FieldAccessor<Object, Integer> OPTIONS_FIELD;

   private PacketAccessors() {
   }

   public static Object nameTagVisibility(NameTagVisibility var0) {
      switch (var0) {
         case NEVER:
            return NAME_TAG_VISIBILITY_NEVER;
         case ALWAYS:
            return NAME_TAG_VISIBILITY_ALWAYS;
         case HIDE_FOR_OTHER_TEAMS:
            return NAME_TAG_VISIBILITY_HIDE_FOR_OTHER_TEAMS;
         case HIDE_FOR_OWN_TEAM:
            return NAME_TAG_VISIBILITY_HIDE_FOR_OWN_TEAM;
         default:
            throw new IllegalStateException("unknown name tag visibility " + var0.name());
      }
   }

   public static Object collisionRule(CollisionRule var0) {
      switch (var0) {
         case NEVER:
            return COLLISION_RULE_NEVER;
         case ALWAYS:
            return COLLISION_RULE_ALWAYS;
         case PUSH_OTHER_TEAMS:
            return COLLISION_RULE_PUSH_OTHER_TEAMS;
         case PUSH_OWN_TEAM:
            return COLLISION_RULE_PUSH_OWN_TEAM;
         default:
            throw new IllegalStateException("unknown collision rule " + var0.name());
      }
   }

   @NotNull
   public static Object fromAdventureComponent(@NotNull Component var0) {
      return Objects.requireNonNull(ADVENTURE_COMPONENT_CONSTRUCTOR).invoke(var0);
   }

   @Nullable
   public static String oldSpigotClassName(String var0) {
      return OLD_NMS_VERSION_STRING != null ? "net.minecraft.server." + OLD_NMS_VERSION_STRING + "." + var0 : null;
   }

   static {
      boolean var0 = false;

      try {
         Class.forName("net.minecraft.world.item.BundleItem");
         var0 = true;
      } catch (ClassNotFoundException var15) {
      }

      IS_1_17_OR_ABOVE = var0;
      if (!var0) {
         OLD_NMS_VERSION_STRING = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
      } else {
         OLD_NMS_VERSION_STRING = null;
      }

      boolean var1 = false;

      try {
         Class.forName("net.minecraft.world.scores.DisplaySlot");
         var1 = true;
      } catch (ClassNotFoundException var14) {
      }

      IS_1_20_2_OR_ABOVE = var1;
      boolean var2 = false;

      try {
         Class.forName("net.minecraft.network.chat.numbers.NumberFormat");
         var2 = true;
      } catch (ClassNotFoundException var13) {
      }

      IS_1_20_3_OR_ABOVE = var2;
      boolean var3 = false;

      try {
         Class.forName("net.minecraft.network.protocol.common.ClientboundTransferPacket");
         var3 = true;
      } catch (ClassNotFoundException var12) {
      }

      IS_1_20_5_OR_ABOVE = var3;
      char var4 = '\u0000';

      try {
         Class.forName("net.minecraft.world.item.component.BlocksAttacks");
         var4 = '\u0001';
      } catch (ClassNotFoundException var11) {
      }

      IS_1_21_5_OR_ABOVE = (boolean)var4;
      boolean var5 = false;

      try {
         Class.forName("net.minecraft.server.dialog.Dialog");
         var5 = true;
      } catch (ClassNotFoundException var10) {
      }

      IS_1_21_6_OR_ABOVE = var5;
      PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.Packet", oldSpigotClassName("Packet"));
      SET_OBJECTIVE_PKT_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.protocol.game.ClientboundSetObjectivePacket",
         "net.minecraft.network.protocol.game.PacketPlayOutScoreboardObjective",
         oldSpigotClassName("PacketPlayOutScoreboardObjective")
      );
      SET_DISPLAY_OBJECTIVE_PKT_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket",
         "net.minecraft.network.protocol.game.PacketPlayOutScoreboardDisplayObjective",
         oldSpigotClassName("PacketPlayOutScoreboardDisplayObjective")
      );
      SET_SCORE_PKT_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.protocol.game.ClientboundSetScorePacket",
         "net.minecraft.network.protocol.game.PacketPlayOutScoreboardScore",
         oldSpigotClassName("PacketPlayOutScoreboardScore")
      );
      RESET_SCORE_PKT_CLASS = ReflectUtil.getOptionalClass(
         "net.minecraft.network.protocol.game.ClientboundResetScorePacket", "net.minecraft.network.protocol.game.ClientboundResetScorePacket"
      );
      SET_PLAYER_TEAM_PKT_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket",
         "net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam",
         oldSpigotClassName("PacketPlayOutScoreboardTeam")
      );
      TEAM_PARAMETERS_PKT_CLASS = ReflectUtil.getOptionalClass(
         "net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket$Parameters", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam$b"
      );
      COMPONENT_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.chat.Component", "net.minecraft.network.chat.IChatBaseComponent", oldSpigotClassName("IChatBaseComponent")
      );
      CHAT_SERIALIZER_CLASS = ReflectUtil.getOptionalClass(
         "net.minecraft.network.chat.Component$Serializer",
         "net.minecraft.network.chat.IChatBaseComponent$ChatSerializer",
         oldSpigotClassName("IChatBaseComponent$ChatSerializer")
      );
      COMPONENT_SERIALIZATION_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.chat.ComponentSerialization");
      STYLE_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.chat.Style", "net.minecraft.network.chat.ChatModifier", oldSpigotClassName("ChatModifier")
      );
      STYLE_SERIALIZER_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.network.chat.Style$Serializer",
         "net.minecraft.network.chat.ChatModifier$ChatModifierSerializer",
         oldSpigotClassName("ChatModifier$ChatModifierSerializer")
      );
      NUMBER_FORMAT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.chat.numbers.NumberFormat");
      DISPLAY_SLOT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.world.scores.DisplaySlot");
      OBJECTIVE_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.world.scores.Objective", "net.minecraft.world.scores.ScoreboardObjective", oldSpigotClassName("ScoreboardObjective")
      );
      TEAM_VISIBILITY_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.world.scores.Team$Visibility",
         "net.minecraft.world.scores.ScoreboardTeamBase$EnumNameTagVisibility",
         oldSpigotClassName("ScoreboardTeamBase$EnumNameTagVisibility")
      );
      TEAM_COLLISION_RULE_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.world.scores.Team$CollisionRule",
         "net.minecraft.world.scores.ScoreboardTeamBase$EnumTeamPush",
         oldSpigotClassName("ScoreboardTeamBase$EnumTeamPush")
      );
      CHAT_FORMATTING_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.ChatFormatting", "net.minecraft.EnumChatFormat", oldSpigotClassName("EnumChatFormat"));
      OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.world.scores.criteria.ObjectiveCriteria$RenderType",
         "net.minecraft.world.scores.criteria.IScoreboardCriteria$EnumScoreboardHealthDisplay",
         oldSpigotClassName("IScoreboardCriteria$EnumScoreboardHealthDisplay")
      );
      DATA_RESULT_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.DataResult");
      DYNAMIC_OPS_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.DynamicOps");
      JSON_OPS_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.JsonOps");
      CODEC_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.Codec");
      SERVER_PLAYER_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.server.level.ServerPlayer", "net.minecraft.server.level.EntityPlayer", oldSpigotClassName("EntityPlayer")
      );
      PLAYER_CONNECTION_CLASS = ReflectUtil.getClassOrThrow(
         "net.minecraft.server.network.ServerGamePacketListenerImpl", "net.minecraft.server.network.PlayerConnection", oldSpigotClassName("PlayerConnection")
      );
      ADVENTURE_COMPONENT_CLASS = ReflectUtil.getOptionalClass("io.papermc.paper.adventure.AdventureComponent");
      if (IS_1_20_3_OR_ABOVE) {
         RESET_SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(Objects.requireNonNull(RESET_SCORE_PKT_CLASS), String.class, String.class);
      } else {
         RESET_SCORE_CONSTRUCTOR = null;
      }

      if (IS_1_20_5_OR_ABOVE) {
         OBJECTIVE_NUMBER_FORMAT_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, Optional.class);
         SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, String.class, String.class, int.class, Optional.class, Optional.class);
         SCORE_1_20_2_METHOD_CHANGE = null;
         SCORE_1_20_2_METHOD_REMOVE = null;
      } else if (IS_1_20_3_OR_ABOVE) {
         assert NUMBER_FORMAT_CLASS != null;

         OBJECTIVE_NUMBER_FORMAT_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, NUMBER_FORMAT_CLASS);
         SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, String.class, String.class, int.class, COMPONENT_CLASS, NUMBER_FORMAT_CLASS);
         SCORE_1_20_2_METHOD_CHANGE = null;
         SCORE_1_20_2_METHOD_REMOVE = null;
      } else {
         OBJECTIVE_NUMBER_FORMAT_FIELD = null;
         Class var16 = ReflectUtil.getClassOrThrow(
            "net.minecraft.server.ServerScoreboard$Method", "net.minecraft.server.ScoreboardServer$Action", oldSpigotClassName("ScoreboardServer$Action")
         );
         SCORE_1_20_2_METHOD_CHANGE = ReflectUtil.getEnumInstance(var16, "CHANGE", "a");
         SCORE_1_20_2_METHOD_REMOVE = ReflectUtil.getEnumInstance(var16, "REMOVE", "b");
         SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, var16, String.class, String.class, int.class);
      }

      if (DATA_RESULT_CLASS != null) {
         RESULT_UNWRAP_METHOD = ReflectUtil.findMethod(DATA_RESULT_CLASS, false, MethodType.methodType(Optional.class), "result");

         try {
            JSON_OPS = JSON_OPS_CLASS.getField("INSTANCE").get(null);
         } catch (NoSuchFieldException | IllegalAccessException var9) {
            throw new RuntimeException(var9);
         }

         CODEC_PARSE = ReflectUtil.findMethod(CODEC_CLASS, false, MethodType.methodType(DATA_RESULT_CLASS, DYNAMIC_OPS_CLASS, Object.class), "parse");
      } else {
         RESULT_UNWRAP_METHOD = null;
         JSON_OPS = null;
         CODEC_PARSE = null;
      }

      NMS_CHAT_FORMATTING_MAP = new HashMap<>();
      Object[] var17 = CHAT_FORMATTING_CLASS.getEnumConstants();
      FieldAccessor var18 = ReflectUtil.findFieldUnchecked(CHAT_FORMATTING_CLASS, 0, char.class);

      label154:
      for (NamedTextColor var20 : NamedTextColor.NAMES.values()) {
         var4 = LegacyFormatUtil.getChar(var20);

         for (Object var8 : var17) {
            if (var4 == (Character)var18.get(var8)) {
               NMS_CHAT_FORMATTING_MAP.put(var20, var8);
               continue label154;
            }
         }

         throw new RuntimeException("No chat formatting enum constant found for " + var20.toString());
      }

      NAME_TAG_VISIBILITY_ALWAYS = ReflectUtil.getEnumInstance(TEAM_VISIBILITY_CLASS, "ALWAYS");
      NAME_TAG_VISIBILITY_NEVER = ReflectUtil.getEnumInstance(TEAM_VISIBILITY_CLASS, "NEVER");
      NAME_TAG_VISIBILITY_HIDE_FOR_OTHER_TEAMS = ReflectUtil.getEnumInstance(TEAM_VISIBILITY_CLASS, "HIDE_FOR_OTHER_TEAMS");
      NAME_TAG_VISIBILITY_HIDE_FOR_OWN_TEAM = ReflectUtil.getEnumInstance(TEAM_VISIBILITY_CLASS, "HIDE_FOR_OWN_TEAM");
      COLLISION_RULE_ALWAYS = ReflectUtil.getEnumInstance(TEAM_COLLISION_RULE_CLASS, "ALWAYS");
      COLLISION_RULE_NEVER = ReflectUtil.getEnumInstance(TEAM_COLLISION_RULE_CLASS, "NEVER");
      COLLISION_RULE_PUSH_OTHER_TEAMS = ReflectUtil.getEnumInstance(TEAM_COLLISION_RULE_CLASS, "PUSH_OTHER_TEAMS");
      COLLISION_RULE_PUSH_OWN_TEAM = ReflectUtil.getEnumInstance(TEAM_COLLISION_RULE_CLASS, "PUSH_OWN_TEAM");
      RENDER_TYPE_INTEGER = ReflectUtil.getEnumInstance(OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS, "INTEGER");
      RENDER_TYPE_HEARTS = ReflectUtil.getEnumInstance(OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS, "HEARTS");
      DISPLAY_SLOT_VALUES = DISPLAY_SLOT_CLASS == null ? null : Arrays.asList(DISPLAY_SLOT_CLASS.getEnumConstants());
      ADVENTURE_COMPONENT_CONSTRUCTOR = ADVENTURE_COMPONENT_CLASS != null
         ? ReflectUtil.findOptionalConstructor(ADVENTURE_COMPONENT_CLASS, Component.class)
         : null;
      OBJECTIVE_PACKET_CONSTRUCTOR = ReflectUtil.getEmptyConstructor(SET_OBJECTIVE_PKT_CLASS);
      OBJECTIVE_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, String.class);
      OBJECTIVE_VALUE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, COMPONENT_CLASS);
      OBJECTIVE_RENDER_TYPE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS);
      OBJECTIVE_MODE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, int.class);
      DISPLAY_OBJECTIVE_NAME = ReflectUtil.findFieldUnchecked(SET_DISPLAY_OBJECTIVE_PKT_CLASS, 0, String.class);
      if (IS_1_20_2_OR_ABOVE) {
         assert DISPLAY_SLOT_CLASS != null;

         DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS, DISPLAY_SLOT_CLASS, OBJECTIVE_CLASS);
         DISPLAY_SLOT = null;
      } else if (IS_1_17_OR_ABOVE) {
         DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS, int.class, OBJECTIVE_CLASS);
         DISPLAY_SLOT = null;
      } else {
         DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS);
         DISPLAY_SLOT = ReflectUtil.findFieldUnchecked(SET_DISPLAY_OBJECTIVE_PKT_CLASS, 0, int.class);
      }

      if (IS_1_17_OR_ABOVE) {
         assert TEAM_PARAMETERS_PKT_CLASS != null;

         PARAMETERS_CONSTRUCTOR = ReflectUtil.getEmptyConstructor(TEAM_PARAMETERS_PKT_CLASS);
         TEAM_PACKET_CONSTRUCTOR = ReflectUtil.findConstructor(SET_PLAYER_TEAM_PKT_CLASS, String.class, int.class, Optional.class, Collection.class);
         TEAM_NAME_FIELD = null;
         TEAM_MODE_FIELD = null;
         TEAM_ENTRIES_FIELD = null;
         DISPLAY_NAME_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, COMPONENT_CLASS);
         PREFIX_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 1, COMPONENT_CLASS);
         SUFFIX_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 2, COMPONENT_CLASS);
         if (IS_1_21_5_OR_ABOVE) {
            NAME_TAG_VISIBILITY_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, TEAM_VISIBILITY_CLASS);
            COLLISION_RULE_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, TEAM_COLLISION_RULE_CLASS);
         } else {
            NAME_TAG_VISIBILITY_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, String.class);
            COLLISION_RULE_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 1, String.class);
         }

         COLOR_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, CHAT_FORMATTING_CLASS);
         OPTIONS_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, int.class);
      } else {
         PARAMETERS_CONSTRUCTOR = null;
         TEAM_PACKET_CONSTRUCTOR = ReflectUtil.findConstructor(SET_PLAYER_TEAM_PKT_CLASS);
         TEAM_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, String.class);
         TEAM_MODE_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, int.class);
         TEAM_ENTRIES_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, Collection.class);
         DISPLAY_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, COMPONENT_CLASS);
         PREFIX_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, COMPONENT_CLASS);
         SUFFIX_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 2, COMPONENT_CLASS);
         NAME_TAG_VISIBILITY_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, String.class);
         COLLISION_RULE_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 2, String.class);
         COLOR_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, CHAT_FORMATTING_CLASS);
         OPTIONS_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, int.class);
      }
   }
}
