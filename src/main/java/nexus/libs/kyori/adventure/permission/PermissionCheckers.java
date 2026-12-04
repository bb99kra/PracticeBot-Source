/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.permission;

import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.permission.PermissionCheckers$Always;
import nexus.libs.kyori.adventure.util.TriState;

final class PermissionCheckers {
    static final PermissionChecker NOT_SET = new PermissionCheckers$Always(TriState.NOT_SET, null);
    static final PermissionChecker FALSE = new PermissionCheckers$Always(TriState.FALSE, null);
    static final PermissionChecker TRUE = new PermissionCheckers$Always(TriState.TRUE, null);

    private PermissionCheckers() {
    }
}

