package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.audience.ForwardingAudience;
import nexus.libs.kyori.adventure.pointer.Pointers;
import org.jetbrains.annotations.NotNull;

class FacetAudienceProvider$1 implements ForwardingAudience {
   FacetAudienceProvider$1(FacetAudienceProvider var1) {
      this.this$0 = var1;
   }

   @NotNull
   @Override
   public Iterable<? extends Audience> audiences() {
      return FacetAudienceProvider.access$000(this.this$0);
   }

   @NotNull
   @Override
   public Pointers pointers() {
      return FacetAudienceProvider.access$000(this.this$0).size() == 1
         ? ((FacetAudience)FacetAudienceProvider.access$000(this.this$0).iterator().next()).pointers()
         : Pointers.empty();
   }
}
