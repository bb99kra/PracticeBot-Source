/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.resource;

import java.util.UUID;
import java.util.function.BiConsumer;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.resource.ResourcePackCallbacks;
import nexus.libs.kyori.adventure.resource.ResourcePackStatus;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ResourcePackCallback {
    @NotNull
    public static ResourcePackCallback noOp() {
        return ResourcePackCallbacks.NO_OP;
    }

    @NotNull
    public static ResourcePackCallback onTerminal(@NotNull BiConsumer<UUID, Audience> biConsumer, @NotNull BiConsumer<UUID, Audience> biConsumer2) {
        return (uUID, resourcePackStatus, audience) -> {
            if (resourcePackStatus == ResourcePackStatus.SUCCESSFULLY_LOADED) {
                biConsumer.accept(uUID, audience);
            } else if (!resourcePackStatus.intermediate()) {
                biConsumer2.accept(uUID, audience);
            }
        };
    }

    public void packEventReceived(@NotNull UUID var1, @NotNull ResourcePackStatus var2, @NotNull Audience var3);
}

