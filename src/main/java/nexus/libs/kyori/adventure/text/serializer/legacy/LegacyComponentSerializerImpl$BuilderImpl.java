package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl$BuilderImpl implements LegacyComponentSerializer$Builder {
   private char character = 167;
   private char hexCharacter = '#';
   private TextReplacementConfig urlReplacementConfig = null;
   private boolean hexColours = false;
   private boolean useTerriblyStupidHexFormat = false;
   private ComponentFlattener flattener = ComponentFlattener.basic();
   private CharacterAndFormatSet formats = CharacterAndFormatSet.DEFAULT;

   LegacyComponentSerializerImpl$BuilderImpl() {
      LegacyComponentSerializerImpl.BUILDER.accept(this);
   }

   LegacyComponentSerializerImpl$BuilderImpl(@NotNull LegacyComponentSerializerImpl var1) {
      this();
      this.character = LegacyComponentSerializerImpl.access$400(var1);
      this.hexCharacter = LegacyComponentSerializerImpl.access$800(var1);
      this.urlReplacementConfig = LegacyComponentSerializerImpl.access$900(var1);
      this.hexColours = LegacyComponentSerializerImpl.access$1000(var1);
      this.useTerriblyStupidHexFormat = LegacyComponentSerializerImpl.access$1100(var1);
      this.flattener = LegacyComponentSerializerImpl.access$1200(var1);
      this.formats = LegacyComponentSerializerImpl.access$1300(var1);
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder character(char var1) {
      this.character = var1;
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder hexCharacter(char var1) {
      this.hexCharacter = var1;
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder extractUrls() {
      return this.extractUrls(LegacyComponentSerializerImpl.DEFAULT_URL_PATTERN, null);
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1) {
      return this.extractUrls(var1, null);
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder extractUrls(@Nullable Style var1) {
      return this.extractUrls(LegacyComponentSerializerImpl.DEFAULT_URL_PATTERN, var1);
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1, @Nullable Style var2) {
      Objects.requireNonNull(var1, "pattern");
      this.urlReplacementConfig = TextReplacementConfig.builder().match(var1).replacement(var1x -> {
         String var2x = var1x.content();
         if (!LegacyComponentSerializerImpl.URL_SCHEME_PATTERN.matcher(var2x).find()) {
            var2x = "http://" + var2x;
         }

         try {
            new URI(var2x);
            return (var2 == null ? var1x : var1x.style(var2)).clickEvent(ClickEvent.openUrl(var2x));
         } catch (URISyntaxException var4) {
            return var1x;
         }
      }).build();
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder hexColors() {
      this.hexColours = true;
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder useUnusualXRepeatedCharacterHexFormat() {
      this.useTerriblyStupidHexFormat = true;
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder flattener(@NotNull ComponentFlattener var1) {
      this.flattener = Objects.requireNonNull(var1, "flattener");
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer$Builder formats(@NotNull List<CharacterAndFormat> var1) {
      this.formats = CharacterAndFormatSet.of(var1);
      return this;
   }

   @NotNull
   @Override
   public LegacyComponentSerializer build() {
      return new LegacyComponentSerializerImpl(
         this.character, this.hexCharacter, this.urlReplacementConfig, this.hexColours, this.useTerriblyStupidHexFormat, this.flattener, this.formats
      );
   }
}
