/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Server
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.FacetComponentFlattener$Translator;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$Translator
extends FacetBase<Server>
implements FacetComponentFlattener$Translator<Server> {
    private static final Class<?> CLASS_LANGUAGE = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("LocaleLanguage"), MinecraftReflection.findMcClassName("locale.LocaleLanguage"), MinecraftReflection.findMcClassName("locale.Language"));
    private static final MethodHandle LANGUAGE_GET_INSTANCE;
    private static final MethodHandle LANGUAGE_GET_OR_DEFAULT;

    private static MethodHandle unreflectUnchecked(Method method) {
        try {
            method.setAccessible(true);
            return MinecraftReflection.lookup().unreflect(method);
        }
        catch (IllegalAccessException illegalAccessException) {
            return null;
        }
    }

    CraftBukkitFacet$Translator() {
        super(Server.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && LANGUAGE_GET_INSTANCE != null && LANGUAGE_GET_OR_DEFAULT != null;
    }

    @Override
    @NotNull
    public String valueOrDefault(@NotNull Server server, @NotNull String string) {
        try {
            return LANGUAGE_GET_OR_DEFAULT.invoke(LANGUAGE_GET_INSTANCE.invoke(), string);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to transate key '%s'", string);
            return string;
        }
    }

    static {
        if (CLASS_LANGUAGE == null) {
            LANGUAGE_GET_INSTANCE = null;
            LANGUAGE_GET_OR_DEFAULT = null;
        } else {
            LANGUAGE_GET_INSTANCE = Arrays.stream(CLASS_LANGUAGE.getDeclaredMethods()).filter(method -> Modifier.isStatic(method.getModifiers()) && !Modifier.isPrivate(method.getModifiers()) && method.getReturnType().equals(CLASS_LANGUAGE) && method.getParameterCount() == 0).findFirst().map(CraftBukkitFacet$Translator::unreflectUnchecked).orElse(null);
            LANGUAGE_GET_OR_DEFAULT = Arrays.stream(CLASS_LANGUAGE.getDeclaredMethods()).filter(method -> !Modifier.isStatic(method.getModifiers()) && Modifier.isPublic(method.getModifiers()) && method.getParameterCount() == 1 && method.getParameterTypes()[0] == String.class && method.getReturnType().equals(String.class)).findFirst().map(CraftBukkitFacet$Translator::unreflectUnchecked).orElse(null);
        }
    }
}

