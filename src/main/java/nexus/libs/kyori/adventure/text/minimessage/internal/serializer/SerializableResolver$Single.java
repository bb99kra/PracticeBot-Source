package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SerializableResolver$Single extends SerializableResolver {
   @Override
   default void handle(@NotNull Component var1, @NotNull ClaimConsumer var2) {
      StyleClaim var3 = this.claimStyle();
      if (var3 != null && !var2.styleClaimed(var3.claimKey())) {
         Emitable var4 = var3.apply(var1.style());
         if (var4 != null) {
            var2.style(var3.claimKey(), var4);
         }
      }

      if (!var2.componentClaimed()) {
         Emitable var5 = this.claimComponent(var1);
         if (var5 != null) {
            var2.component(var5);
         }
      }
   }

   @Nullable
   default StyleClaim<?> claimStyle() {
      return null;
   }

   @Nullable
   default Emitable claimComponent(@NotNull Component var1) {
      return null;
   }
}
