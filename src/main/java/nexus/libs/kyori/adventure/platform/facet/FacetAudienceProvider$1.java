/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.ForwardingAudience;
import nexus.libs.kyori.adventure.platform.facet.FacetAudience;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider;
import nexus.libs.kyori.adventure.pointer.Pointers;
import org.jetbrains.annotations.NotNull;

class FacetAudienceProvider$1
implements ForwardingAudience {
    final /* synthetic */ FacetAudienceProvider this$0;

    FacetAudienceProvider$1(FacetAudienceProvider facetAudienceProvider) {
        this.this$0 = facetAudienceProvider;
    }

    @Override
    @NotNull
    public Iterable<? extends Audience> audiences() {
        return FacetAudienceProvider.access$000(this.this$0);
    }

    @Override
    @NotNull
    public Pointers pointers() {
        if (FacetAudienceProvider.access$000(this.this$0).size() == 1) {
            return ((FacetAudience)FacetAudienceProvider.access$000(this.this$0).iterator().next()).pointers();
        }
        return Pointers.empty();
    }
}

