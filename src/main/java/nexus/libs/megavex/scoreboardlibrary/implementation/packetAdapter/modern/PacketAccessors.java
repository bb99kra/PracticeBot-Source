/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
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

    public static Object nameTagVisibility(NameTagVisibility nameTagVisibility) {
        switch (nameTagVisibility) {
            case NEVER: {
                return NAME_TAG_VISIBILITY_NEVER;
            }
            case ALWAYS: {
                return NAME_TAG_VISIBILITY_ALWAYS;
            }
            case HIDE_FOR_OTHER_TEAMS: {
                return NAME_TAG_VISIBILITY_HIDE_FOR_OTHER_TEAMS;
            }
            case HIDE_FOR_OWN_TEAM: {
                return NAME_TAG_VISIBILITY_HIDE_FOR_OWN_TEAM;
            }
        }
        throw new IllegalStateException("unknown name tag visibility " + nameTagVisibility.name());
    }

    public static Object collisionRule(CollisionRule collisionRule) {
        switch (collisionRule) {
            case NEVER: {
                return COLLISION_RULE_NEVER;
            }
            case ALWAYS: {
                return COLLISION_RULE_ALWAYS;
            }
            case PUSH_OTHER_TEAMS: {
                return COLLISION_RULE_PUSH_OTHER_TEAMS;
            }
            case PUSH_OWN_TEAM: {
                return COLLISION_RULE_PUSH_OWN_TEAM;
            }
        }
        throw new IllegalStateException("unknown collision rule " + collisionRule.name());
    }

    @NotNull
    public static Object fromAdventureComponent(@NotNull Component component) {
        return Objects.requireNonNull(ADVENTURE_COMPONENT_CONSTRUCTOR).invoke(component);
    }

    @Nullable
    public static String oldSpigotClassName(String string) {
        if (OLD_NMS_VERSION_STRING != null) {
            return "net.minecraft.server." + OLD_NMS_VERSION_STRING + "." + string;
        }
        return null;
    }

    static {
        boolean bl2 = false;
        try {
            Class.forName("net.minecraft.world.item.BundleItem");
            bl2 = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_17_OR_ABOVE = bl2;
        OLD_NMS_VERSION_STRING = !bl2 ? Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3] : null;
        boolean bl3 = false;
        try {
            Class.forName("net.minecraft.world.scores.DisplaySlot");
            bl3 = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_20_2_OR_ABOVE = bl3;
        boolean bl4 = false;
        try {
            Class.forName("net.minecraft.network.chat.numbers.NumberFormat");
            bl4 = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_20_3_OR_ABOVE = bl4;
        boolean bl5 = false;
        try {
            Class.forName("net.minecraft.network.protocol.common.ClientboundTransferPacket");
            bl5 = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_20_5_OR_ABOVE = bl5;
        char c2 = '\u0000';
        try {
            Class.forName("net.minecraft.world.item.component.BlocksAttacks");
            c2 = '\u0001';
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_21_5_OR_ABOVE = c2;
        boolean bl6 = false;
        try {
            Class.forName("net.minecraft.server.dialog.Dialog");
            bl6 = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            // empty catch block
        }
        IS_1_21_6_OR_ABOVE = bl6;
        PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.Packet", PacketAccessors.oldSpigotClassName("Packet"));
        SET_OBJECTIVE_PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.game.ClientboundSetObjectivePacket", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardObjective", PacketAccessors.oldSpigotClassName("PacketPlayOutScoreboardObjective"));
        SET_DISPLAY_OBJECTIVE_PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardDisplayObjective", PacketAccessors.oldSpigotClassName("PacketPlayOutScoreboardDisplayObjective"));
        SET_SCORE_PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.game.ClientboundSetScorePacket", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardScore", PacketAccessors.oldSpigotClassName("PacketPlayOutScoreboardScore"));
        RESET_SCORE_PKT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.protocol.game.ClientboundResetScorePacket", "net.minecraft.network.protocol.game.ClientboundResetScorePacket");
        SET_PLAYER_TEAM_PKT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam", PacketAccessors.oldSpigotClassName("PacketPlayOutScoreboardTeam"));
        TEAM_PARAMETERS_PKT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket$Parameters", "net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam$b");
        COMPONENT_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.Component", "net.minecraft.network.chat.IChatBaseComponent", PacketAccessors.oldSpigotClassName("IChatBaseComponent"));
        CHAT_SERIALIZER_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.chat.Component$Serializer", "net.minecraft.network.chat.IChatBaseComponent$ChatSerializer", PacketAccessors.oldSpigotClassName("IChatBaseComponent$ChatSerializer"));
        COMPONENT_SERIALIZATION_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.chat.ComponentSerialization");
        STYLE_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.Style", "net.minecraft.network.chat.ChatModifier", PacketAccessors.oldSpigotClassName("ChatModifier"));
        STYLE_SERIALIZER_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.Style$Serializer", "net.minecraft.network.chat.ChatModifier$ChatModifierSerializer", PacketAccessors.oldSpigotClassName("ChatModifier$ChatModifierSerializer"));
        NUMBER_FORMAT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.network.chat.numbers.NumberFormat");
        DISPLAY_SLOT_CLASS = ReflectUtil.getOptionalClass("net.minecraft.world.scores.DisplaySlot");
        OBJECTIVE_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.world.scores.Objective", "net.minecraft.world.scores.ScoreboardObjective", PacketAccessors.oldSpigotClassName("ScoreboardObjective"));
        TEAM_VISIBILITY_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.world.scores.Team$Visibility", "net.minecraft.world.scores.ScoreboardTeamBase$EnumNameTagVisibility", PacketAccessors.oldSpigotClassName("ScoreboardTeamBase$EnumNameTagVisibility"));
        TEAM_COLLISION_RULE_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.world.scores.Team$CollisionRule", "net.minecraft.world.scores.ScoreboardTeamBase$EnumTeamPush", PacketAccessors.oldSpigotClassName("ScoreboardTeamBase$EnumTeamPush"));
        CHAT_FORMATTING_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.ChatFormatting", "net.minecraft.EnumChatFormat", PacketAccessors.oldSpigotClassName("EnumChatFormat"));
        OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.world.scores.criteria.ObjectiveCriteria$RenderType", "net.minecraft.world.scores.criteria.IScoreboardCriteria$EnumScoreboardHealthDisplay", PacketAccessors.oldSpigotClassName("IScoreboardCriteria$EnumScoreboardHealthDisplay"));
        DATA_RESULT_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.DataResult");
        DYNAMIC_OPS_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.DynamicOps");
        JSON_OPS_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.JsonOps");
        CODEC_CLASS = ReflectUtil.getOptionalClass("com.mojang.serialization.Codec");
        SERVER_PLAYER_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.server.level.ServerPlayer", "net.minecraft.server.level.EntityPlayer", PacketAccessors.oldSpigotClassName("EntityPlayer"));
        PLAYER_CONNECTION_CLASS = ReflectUtil.getClassOrThrow("net.minecraft.server.network.ServerGamePacketListenerImpl", "net.minecraft.server.network.PlayerConnection", PacketAccessors.oldSpigotClassName("PlayerConnection"));
        ADVENTURE_COMPONENT_CLASS = ReflectUtil.getOptionalClass("io.papermc.paper.adventure.AdventureComponent");
        RESET_SCORE_CONSTRUCTOR = IS_1_20_3_OR_ABOVE ? ReflectUtil.findConstructor(Objects.requireNonNull(RESET_SCORE_PKT_CLASS), String.class, String.class) : null;
        if (IS_1_20_5_OR_ABOVE) {
            OBJECTIVE_NUMBER_FORMAT_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, Optional.class);
            SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, String.class, String.class, Integer.TYPE, Optional.class, Optional.class);
            SCORE_1_20_2_METHOD_CHANGE = null;
            SCORE_1_20_2_METHOD_REMOVE = null;
        } else if (IS_1_20_3_OR_ABOVE) {
            assert (NUMBER_FORMAT_CLASS != null);
            OBJECTIVE_NUMBER_FORMAT_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, NUMBER_FORMAT_CLASS);
            SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, String.class, String.class, Integer.TYPE, COMPONENT_CLASS, NUMBER_FORMAT_CLASS);
            SCORE_1_20_2_METHOD_CHANGE = null;
            SCORE_1_20_2_METHOD_REMOVE = null;
        } else {
            OBJECTIVE_NUMBER_FORMAT_FIELD = null;
            Class<?> clazz = ReflectUtil.getClassOrThrow("net.minecraft.server.ServerScoreboard$Method", "net.minecraft.server.ScoreboardServer$Action", PacketAccessors.oldSpigotClassName("ScoreboardServer$Action"));
            SCORE_1_20_2_METHOD_CHANGE = ReflectUtil.getEnumInstance(clazz, "CHANGE", "a");
            SCORE_1_20_2_METHOD_REMOVE = ReflectUtil.getEnumInstance(clazz, "REMOVE", "b");
            SCORE_CONSTRUCTOR = ReflectUtil.findConstructor(SET_SCORE_PKT_CLASS, clazz, String.class, String.class, Integer.TYPE);
        }
        if (DATA_RESULT_CLASS != null) {
            RESULT_UNWRAP_METHOD = ReflectUtil.findMethod(DATA_RESULT_CLASS, false, MethodType.methodType(Optional.class), "result");
            try {
                JSON_OPS = JSON_OPS_CLASS.getField("INSTANCE").get(null);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                throw new RuntimeException(reflectiveOperationException);
            }
            CODEC_PARSE = ReflectUtil.findMethod(CODEC_CLASS, false, MethodType.methodType(DATA_RESULT_CLASS, DYNAMIC_OPS_CLASS, Object.class), "parse");
        } else {
            RESULT_UNWRAP_METHOD = null;
            JSON_OPS = null;
            CODEC_PARSE = null;
        }
        NMS_CHAT_FORMATTING_MAP = new HashMap<NamedTextColor, Object>();
        ?[] objArray = CHAT_FORMATTING_CLASS.getEnumConstants();
        FieldAccessor fieldAccessor = ReflectUtil.findFieldUnchecked(CHAT_FORMATTING_CLASS, 0, Character.TYPE);
        block14: for (NamedTextColor namedTextColor : NamedTextColor.NAMES.values()) {
            c2 = LegacyFormatUtil.getChar(namedTextColor);
            for (Object obj : objArray) {
                if (c2 != ((Character)fieldAccessor.get(obj)).charValue()) continue;
                NMS_CHAT_FORMATTING_MAP.put(namedTextColor, obj);
                continue block14;
            }
            throw new RuntimeException("No chat formatting enum constant found for " + namedTextColor.toString());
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
        ADVENTURE_COMPONENT_CONSTRUCTOR = ADVENTURE_COMPONENT_CLASS != null ? ReflectUtil.findOptionalConstructor(ADVENTURE_COMPONENT_CLASS, Component.class) : null;
        OBJECTIVE_PACKET_CONSTRUCTOR = ReflectUtil.getEmptyConstructor(SET_OBJECTIVE_PKT_CLASS);
        OBJECTIVE_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, String.class);
        OBJECTIVE_VALUE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, COMPONENT_CLASS);
        OBJECTIVE_RENDER_TYPE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, OBJECTIVE_CRITERIA_RENDER_TYPE_CLASS);
        OBJECTIVE_MODE_FIELD = ReflectUtil.findFieldUnchecked(SET_OBJECTIVE_PKT_CLASS, 0, Integer.TYPE);
        DISPLAY_OBJECTIVE_NAME = ReflectUtil.findFieldUnchecked(SET_DISPLAY_OBJECTIVE_PKT_CLASS, 0, String.class);
        if (IS_1_20_2_OR_ABOVE) {
            assert (DISPLAY_SLOT_CLASS != null);
            DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS, DISPLAY_SLOT_CLASS, OBJECTIVE_CLASS);
            DISPLAY_SLOT = null;
        } else if (IS_1_17_OR_ABOVE) {
            DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS, Integer.TYPE, OBJECTIVE_CLASS);
            DISPLAY_SLOT = null;
        } else {
            DISPLAY_CONSTRUCTOR = ReflectUtil.findConstructor(SET_DISPLAY_OBJECTIVE_PKT_CLASS, new Class[0]);
            DISPLAY_SLOT = ReflectUtil.findFieldUnchecked(SET_DISPLAY_OBJECTIVE_PKT_CLASS, 0, Integer.TYPE);
        }
        if (IS_1_17_OR_ABOVE) {
            assert (TEAM_PARAMETERS_PKT_CLASS != null);
            PARAMETERS_CONSTRUCTOR = ReflectUtil.getEmptyConstructor(TEAM_PARAMETERS_PKT_CLASS);
            TEAM_PACKET_CONSTRUCTOR = ReflectUtil.findConstructor(SET_PLAYER_TEAM_PKT_CLASS, String.class, Integer.TYPE, Optional.class, Collection.class);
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
            OPTIONS_FIELD = ReflectUtil.findFieldUnchecked(TEAM_PARAMETERS_PKT_CLASS, 0, Integer.TYPE);
        } else {
            PARAMETERS_CONSTRUCTOR = null;
            TEAM_PACKET_CONSTRUCTOR = ReflectUtil.findConstructor(SET_PLAYER_TEAM_PKT_CLASS, new Class[0]);
            TEAM_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, String.class);
            TEAM_MODE_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, Integer.TYPE);
            TEAM_ENTRIES_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, Collection.class);
            DISPLAY_NAME_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, COMPONENT_CLASS);
            PREFIX_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, COMPONENT_CLASS);
            SUFFIX_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 2, COMPONENT_CLASS);
            NAME_TAG_VISIBILITY_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, String.class);
            COLLISION_RULE_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 2, String.class);
            COLOR_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 0, CHAT_FORMATTING_CLASS);
            OPTIONS_FIELD = ReflectUtil.findFieldUnchecked(SET_PLAYER_TEAM_PKT_CLASS, 1, Integer.TYPE);
        }
    }
}

