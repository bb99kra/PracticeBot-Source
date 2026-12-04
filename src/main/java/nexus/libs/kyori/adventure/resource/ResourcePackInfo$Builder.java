/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.resource;

import java.net.URI;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ResourcePackInfo$Builder
extends AbstractBuilder<ResourcePackInfo>,
ResourcePackInfoLike {
    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackInfo$Builder id(@NotNull UUID var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackInfo$Builder uri(@NotNull URI var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackInfo$Builder hash(@NotNull String var1);

    @Override
    @NotNull
    public ResourcePackInfo build();

    @NotNull
    default public CompletableFuture<ResourcePackInfo> computeHashAndBuild() {
        return this.computeHashAndBuild(ForkJoinPool.commonPool());
    }

    @NotNull
    public CompletableFuture<ResourcePackInfo> computeHashAndBuild(@NotNull Executor var1);

    @Override
    @NotNull
    default public ResourcePackInfo asResourcePackInfo() {
        return this.build();
    }
}

