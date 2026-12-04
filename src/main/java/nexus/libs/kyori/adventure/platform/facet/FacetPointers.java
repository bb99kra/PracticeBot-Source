/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.pointer.Pointer;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class FacetPointers {
    private static final String NAMESPACE = "adventure_platform";
    public static final Pointer<String> SERVER = Pointer.pointer(String.class, Key.key("adventure_platform", "server"));
    public static final Pointer<Key> WORLD = Pointer.pointer(Key.class, Key.key("adventure_platform", "world"));
    public static final Pointer<FacetPointers$Type> TYPE = Pointer.pointer(FacetPointers$Type.class, Key.key("adventure_platform", "type"));

    private FacetPointers() {
    }
}

