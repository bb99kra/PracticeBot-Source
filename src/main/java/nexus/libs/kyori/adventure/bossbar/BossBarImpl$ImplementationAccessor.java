/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.bossbar;

import java.util.Optional;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.bossbar.BossBarImpl;
import nexus.libs.kyori.adventure.bossbar.BossBarImplementation;
import nexus.libs.kyori.adventure.bossbar.BossBarImplementation$Provider;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
final class BossBarImpl$ImplementationAccessor {
    private static final Optional<BossBarImplementation$Provider> SERVICE = Services.service(BossBarImplementation$Provider.class);

    private BossBarImpl$ImplementationAccessor() {
    }

    @NotNull
    static <I extends BossBarImplementation> I get(@NotNull BossBar bossBar, @NotNull Class<I> clazz) {
        BossBarImplementation bossBarImplementation = ((BossBarImpl)bossBar).implementation;
        if (bossBarImplementation == null) {
            ((BossBarImpl)bossBar).implementation = bossBarImplementation = SERVICE.get().create(bossBar);
        }
        return (I)((BossBarImplementation)clazz.cast(bossBarImplementation));
    }
}

