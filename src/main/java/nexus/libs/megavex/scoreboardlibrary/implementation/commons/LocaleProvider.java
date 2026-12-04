/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Player$Spigot
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.commons;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Locale;
import java.util.function.Function;
import nexus.libs.kyori.adventure.translation.Translator;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LocaleProvider {
    private static final Locale DEFAULT_LOCALE = Locale.US;
    private static final Function<Player, Locale> PROVIDER = LocaleProvider.get();

    private LocaleProvider() {
    }

    @NotNull
    public static Locale locale(Player player) {
        return PROVIDER.apply(player);
    }

    @NotNull
    private static Function<Player, Locale> get() {
        MethodHandles.Lookup lookup = MethodHandles.publicLookup();
        try {
            MethodHandle methodHandle = lookup.findVirtual(Player.class, "locale", MethodType.methodType(Locale.class));
            return player -> {
                try {
                    return methodHandle.invokeExact((Player)player);
                }
                catch (Throwable throwable) {
                    throw new RuntimeException(throwable);
                }
            };
        }
        catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException) {
            MethodType methodType = MethodType.methodType(String.class);
            try {
                MethodHandle methodHandle = lookup.findVirtual(Player.Spigot.class, "getLocale", methodType);
                return player -> {
                    try {
                        Locale locale = Translator.parseLocale(methodHandle.invokeExact(player.spigot()));
                        return locale == null ? DEFAULT_LOCALE : locale;
                    }
                    catch (Throwable throwable) {
                        throw new RuntimeException(throwable);
                    }
                };
            }
            catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException2) {
                try {
                    MethodHandle methodHandle = lookup.findVirtual(Player.class, "getLocale", methodType);
                    return player -> {
                        try {
                            Locale locale = Translator.parseLocale(methodHandle.invokeExact((Player)player));
                            return locale == null ? DEFAULT_LOCALE : locale;
                        }
                        catch (Throwable throwable) {
                            throw new RuntimeException(throwable);
                        }
                    };
                }
                catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException3) {
                    throw new RuntimeException("No way to get players locale found");
                }
            }
        }
    }
}

