package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;

final class VirtualComponentImpl$BuilderImpl<C> extends TextComponentImpl$BuilderImpl {
   private final Class<C> contextType;
   private final VirtualComponentRenderer<C> renderer;

   VirtualComponentImpl$BuilderImpl(VirtualComponentImpl<C> var1) {
      super(var1);
      this.contextType = var1.contextType();
      this.renderer = var1.renderer();
   }

   @NotNull
   @Override
   public TextComponent build() {
      return VirtualComponentImpl.createVirtual(this.contextType, this.renderer, this.children, this.buildStyle());
   }
}
