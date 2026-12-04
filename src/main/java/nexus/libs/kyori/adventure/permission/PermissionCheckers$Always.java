/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.permission;

import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.permission.PermissionCheckers$1;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PermissionCheckers$Always
implements PermissionChecker {
    private final TriState value;

    private PermissionCheckers$Always(TriState triState) {
        this.value = triState;
    }

    @Override
    @NotNull
    public TriState value(@NotNull String string) {
        return this.value;
    }

    public String toString() {
        return PermissionChecker.class.getSimpleName() + ".always(" + (Object)((Object)this.value) + ")";
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PermissionCheckers$Always permissionCheckers$Always = (PermissionCheckers$Always)object;
        return this.value == permissionCheckers$Always.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* synthetic */ PermissionCheckers$Always(TriState triState, PermissionCheckers$1 permissionCheckers$1) {
        this(triState);
    }
}

