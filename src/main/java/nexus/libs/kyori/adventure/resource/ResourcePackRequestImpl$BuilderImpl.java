/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.resource;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.resource.ResourcePackCallback;
import nexus.libs.kyori.adventure.resource.ResourcePackInfo;
import nexus.libs.kyori.adventure.resource.ResourcePackInfoLike;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest;
import nexus.libs.kyori.adventure.resource.ResourcePackRequest$Builder;
import nexus.libs.kyori.adventure.resource.ResourcePackRequestImpl;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.MonkeyBars;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ResourcePackRequestImpl$BuilderImpl
implements ResourcePackRequest$Builder {
    private List<ResourcePackInfo> packs;
    private ResourcePackCallback cb;
    private boolean replace;
    private boolean required;
    @Nullable
    private Component prompt;

    ResourcePackRequestImpl$BuilderImpl() {
        this.packs = Collections.emptyList();
        this.cb = ResourcePackCallback.noOp();
        this.replace = false;
    }

    ResourcePackRequestImpl$BuilderImpl(@NotNull ResourcePackRequest resourcePackRequest) {
        this.packs = resourcePackRequest.packs();
        this.cb = resourcePackRequest.callback();
        this.replace = resourcePackRequest.replace();
        this.required = resourcePackRequest.required();
        this.prompt = resourcePackRequest.prompt();
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder packs(@NotNull ResourcePackInfoLike resourcePackInfoLike, ResourcePackInfoLike ... resourcePackInfoLikeArray) {
        this.packs = MonkeyBars.nonEmptyArrayToList(ResourcePackInfoLike::asResourcePackInfo, resourcePackInfoLike, resourcePackInfoLikeArray);
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder packs(@NotNull Iterable<? extends ResourcePackInfoLike> iterable) {
        this.packs = MonkeyBars.toUnmodifiableList(ResourcePackInfoLike::asResourcePackInfo, iterable);
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder callback(@NotNull ResourcePackCallback resourcePackCallback) {
        this.cb = Objects.requireNonNull(resourcePackCallback, "cb");
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder replace(boolean bl2) {
        this.replace = bl2;
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder required(boolean bl2) {
        this.required = bl2;
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest$Builder prompt(@Nullable Component component) {
        this.prompt = component;
        return this;
    }

    @Override
    @NotNull
    public ResourcePackRequest build() {
        return new ResourcePackRequestImpl(this.packs, this.cb, this.replace, this.required, this.prompt);
    }
}

