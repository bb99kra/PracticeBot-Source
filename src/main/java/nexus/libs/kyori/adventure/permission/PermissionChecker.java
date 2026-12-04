/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.permission;

import java.util.Objects;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.permission.PermissionCheckers;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

public interface PermissionChecker
extends Predicate<String> {
    public static final Pointer<PermissionChecker> POINTER = Pointer.pointer(PermissionChecker.class, Key.key("adventure", "permission"));

    @NotNull
    public static PermissionChecker always(@NotNull TriState triState) {
        Objects.requireNonNull(triState);
        if (triState == TriState.TRUE) {
            return PermissionCheckers.TRUE;
        }
        if (triState == TriState.FALSE) {
            return PermissionCheckers.FALSE;
        }
        return PermissionCheckers.NOT_SET;
    }

    @NotNull
    public TriState value(@NotNull String var1);

    @Override
    default public boolean test(@NotNull String string) {
        return this.value(string) == TriState.TRUE;
    }
}

