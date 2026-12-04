/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.Nullable;

class PaperFacet<V extends CommandSender>
extends FacetBase<V> {
    private static final boolean SUPPORTED = Knob.isEnabled("paper", true);
    static final Class<?> NATIVE_COMPONENT_CLASS = MinecraftReflection.findClass(String.join((CharSequence)".", "net", "kyori", "adventure", "text", "Component"));
    private static final MethodHandle PAPER_ADVENTURE_AS_VANILLA = PaperFacet.findAsVanillaMethod();
    private static final Class<?> NATIVE_GSON_COMPONENT_SERIALIZER_CLASS = MinecraftReflection.findClass(String.join((CharSequence)".", "net", "kyori", "adventure", "text", "serializer", "gson", "GsonComponentSerializer"));
    private static final Class<?> NATIVE_GSON_COMPONENT_SERIALIZER_IMPL_CLASS = MinecraftReflection.findClass(String.join((CharSequence)".", "net", "kyori", "adventure", "text", "serializer", "gson", "GsonComponentSerializerImpl"));
    private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_GSON_GETTER = MinecraftReflection.findStaticMethod(NATIVE_GSON_COMPONENT_SERIALIZER_CLASS, "gson", NATIVE_GSON_COMPONENT_SERIALIZER_CLASS, new Class[0]);
    private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD = PaperFacet.findNativeDeserializeMethod();

    @Nullable
    private static MethodHandle findAsVanillaMethod() {
        try {
            Class<?> clazz = MinecraftReflection.findClass("io.papermc.paper.adventure.PaperAdventure");
            Method method = clazz.getDeclaredMethod("asVanilla", NATIVE_COMPONENT_CLASS);
            return MinecraftReflection.lookup().unreflect(method);
        }
        catch (IllegalAccessException | NoSuchMethodException | NullPointerException exception) {
            return null;
        }
    }

    @Nullable
    private static MethodHandle findNativeDeserializeMethod() {
        try {
            Method method = NATIVE_GSON_COMPONENT_SERIALIZER_IMPL_CLASS.getDeclaredMethod("deserialize", String.class);
            method.setAccessible(true);
            return MinecraftReflection.lookup().unreflect(method);
        }
        catch (IllegalAccessException | NoSuchMethodException | NullPointerException exception) {
            return null;
        }
    }

    protected PaperFacet(@Nullable Class<? extends V> clazz) {
        super(clazz);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    static /* synthetic */ MethodHandle access$000() {
        return NATIVE_GSON_COMPONENT_SERIALIZER_GSON_GETTER;
    }

    static /* synthetic */ MethodHandle access$100() {
        return NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD;
    }

    static /* synthetic */ MethodHandle access$200() {
        return PAPER_ADVENTURE_AS_VANILLA;
    }
}

