/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat$Fixed;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat$Styled;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.RelocatedGson;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util.ModernComponentProvider;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ConstructorAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.jetbrains.annotations.Nullable;

public final class ScoreFormatConverter {
    private static final Object STYLE_CODEC;
    private static final Object BLANK;
    private static final ConstructorAccessor<?> STYLED_CONSTRUCTOR;
    private static final ConstructorAccessor<?> FIXED_CONSTRUCTOR;

    private ScoreFormatConverter() {
    }

    @Nullable
    public static Object convert(@Nullable Locale locale, @Nullable ScoreFormat scoreFormat) {
        if (scoreFormat == null || !PacketAccessors.IS_1_20_3_OR_ABOVE) {
            return null;
        }
        if (scoreFormat == ScoreFormat.blank()) {
            return BLANK;
        }
        if (scoreFormat instanceof ScoreFormat$Styled) {
            Object object = RelocatedGson.convertToServerGson(GsonComponentSerializer.gson().serializer().toJsonTree((Object)((ScoreFormat$Styled)scoreFormat).style()));
            Object object2 = PacketAccessors.CODEC_PARSE.invoke(STYLE_CODEC, PacketAccessors.JSON_OPS, object);
            Object t2 = ((Optional)PacketAccessors.RESULT_UNWRAP_METHOD.invoke(object2)).get();
            return STYLED_CONSTRUCTOR.invoke(t2);
        }
        if (scoreFormat instanceof ScoreFormat$Fixed) {
            return FIXED_CONSTRUCTOR.invoke(ModernComponentProvider.fromAdventure(((ScoreFormat$Fixed)scoreFormat).content(), locale));
        }
        throw new IllegalArgumentException("Invalid score format: " + scoreFormat);
    }

    static {
        if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
            STYLE_CODEC = ReflectUtil.findFieldUnchecked(PacketAccessors.STYLE_SERIALIZER_CLASS, 0, PacketAccessors.CODEC_CLASS, true).get(null);
            Class<?> clazz = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.BlankFormat");
            BLANK = ReflectUtil.findFieldUnchecked(clazz, 0, clazz, true).get(null);
            Class<?> clazz2 = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.StyledFormat");
            STYLED_CONSTRUCTOR = ReflectUtil.findConstructor(clazz2, PacketAccessors.STYLE_CLASS);
            Class<?> clazz3 = ReflectUtil.getClassOrThrow("net.minecraft.network.chat.numbers.FixedFormat");
            FIXED_CONSTRUCTOR = ReflectUtil.findConstructor(clazz3, PacketAccessors.COMPONENT_CLASS);
        } else {
            STYLE_CODEC = null;
            BLANK = null;
            STYLED_CONSTRUCTOR = null;
            FIXED_CONSTRUCTOR = null;
        }
    }
}

