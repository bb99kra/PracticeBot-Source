/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.resource;

import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.resource.ResourcePackCallback;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.resource.ResourcePackRequestLike;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ResourcePackRequest$Builder
extends AbstractBuilder<ResourcePackRequest>,
ResourcePackRequestLike {
    @Contract(value="_, _ -> this")
    @NotNull
    public ResourcePackRequest$Builder packs(@NotNull ResourcePackInfoLike var1, ResourcePackInfoLike ... var2);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackRequest$Builder packs(@NotNull Iterable<? extends ResourcePackInfoLike> var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackRequest$Builder callback(@NotNull ResourcePackCallback var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackRequest$Builder replace(boolean var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackRequest$Builder required(boolean var1);

    @Contract(value="_ -> this")
    @NotNull
    public ResourcePackRequest$Builder prompt(@Nullable Component var1);

    @Override
    @NotNull
    default public ResourcePackRequest asResourcePackRequest() {
        return (ResourcePackRequest)this.build();
    }
}

