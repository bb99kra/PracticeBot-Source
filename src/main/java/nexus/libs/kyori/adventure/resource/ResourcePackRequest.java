/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.resource;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.resource.ResourcePackCallback;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest$Builder;
import nexus.libs.kyori.adventure.resource.ResourcePackRequestImpl$BuilderImpl;
import nexus.libs.kyori.adventure.resource.ResourcePackRequestLike;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ResourcePackRequest
extends ResourcePackRequestLike,
Examinable {
    @NotNull
    public static ResourcePackRequest addingRequest(@NotNull ResourcePackInfoLike resourcePackInfoLike, ResourcePackInfoLike ... resourcePackInfoLikeArray) {
        return (ResourcePackRequest)ResourcePackRequest.resourcePackRequest().packs(resourcePackInfoLike, resourcePackInfoLikeArray).replace(false).build();
    }

    @NotNull
    public static ResourcePackRequest$Builder resourcePackRequest() {
        return new ResourcePackRequestImpl$BuilderImpl();
    }

    @NotNull
    public static ResourcePackRequest$Builder resourcePackRequest(@NotNull ResourcePackRequest resourcePackRequest) {
        return new ResourcePackRequestImpl$BuilderImpl(Objects.requireNonNull(resourcePackRequest, "existing"));
    }

    @NotNull
    public List<ResourcePackInfo> packs();

    @NotNull
    public ResourcePackRequest packs(@NotNull Iterable<? extends ResourcePackInfoLike> var1);

    @NotNull
    public ResourcePackCallback callback();

    @NotNull
    public ResourcePackRequest callback(@NotNull ResourcePackCallback var1);

    public boolean replace();

    @NotNull
    public ResourcePackRequest replace(boolean var1);

    public boolean required();

    @Nullable
    public Component prompt();

    @Override
    @NotNull
    default public ResourcePackRequest asResourcePackRequest() {
        return this;
    }
}

