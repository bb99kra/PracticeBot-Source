package nexus.libs.kyori.adventure.text;

import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.util.Buildable;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface TextReplacementConfig extends Buildable<TextReplacementConfig, TextReplacementConfig$Builder>, Examinable {
   @NotNull
   static TextReplacementConfig$Builder builder() {
      return new TextReplacementConfigImpl$Builder();
   }

   @NotNull
   Pattern matchPattern();
}
