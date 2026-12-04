package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;

class TextComponentImpl$BuilderImpl extends AbstractComponentBuilder<TextComponent, TextComponent$Builder> implements TextComponent$Builder {
   private String content = "";

   TextComponentImpl$BuilderImpl() {
   }

   TextComponentImpl$BuilderImpl(@NotNull TextComponent var1) {
      super(var1);
      this.content = var1.content();
   }

   @NotNull
   @Override
   public TextComponent$Builder content(@NotNull String var1) {
      this.content = Objects.requireNonNull(var1, "content");
      return this;
   }

   @NotNull
   @Override
   public String content() {
      return this.content;
   }

   @NotNull
   public TextComponent build() {
      return this.isEmpty() ? Component.empty() : TextComponentImpl.create(this.children, this.buildStyle(), this.content);
   }

   private boolean isEmpty() {
      return this.content.isEmpty() && this.children.isEmpty() && !this.hasStyle();
   }
}
