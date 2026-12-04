package nexus.libs.kyori.adventure.text.serializer.gson;

import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.Nullable;

final class TextColorWrapper {
   @Nullable
   final TextColor color;
   @Nullable
   final TextDecoration decoration;
   final boolean reset;

   TextColorWrapper(@Nullable TextColor var1, @Nullable TextDecoration var2, boolean var3) {
      this.color = var1;
      this.decoration = var2;
      this.reset = var3;
   }
}
