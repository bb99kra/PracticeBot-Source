/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Provider;
import nexus.libs.kyori.adventure.text.event.ClickCallbackInternals$Fallback;
import nexus.libs.kyori.adventure.util.Services;
import nexus.libs.kyori.adventure.util.TriState;

final class ClickCallbackInternals {
    static final PermissionChecker ALWAYS_FALSE = PermissionChecker.always(TriState.FALSE);
    static final ClickCallback$Provider PROVIDER = Services.service(ClickCallback$Provider.class).orElseGet(ClickCallbackInternals$Fallback::new);

    private ClickCallbackInternals() {
    }
}

