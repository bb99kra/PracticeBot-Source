package nexus.libs.kyori.adventure.text.renderer;

import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractComponentRenderer<C> implements ComponentRenderer<C> {
   @NotNull
   @Override
   public Component render(@NotNull Component var1, @NotNull C var2) {
      if (var1 instanceof VirtualComponent) {
         var1 = this.renderVirtual((VirtualComponent)var1, (C)var2);
      }

      if (var1 instanceof TextComponent) {
         return this.renderText((TextComponent)var1, (C)var2);
      } else if (var1 instanceof TranslatableComponent) {
         return this.renderTranslatable((TranslatableComponent)var1, (C)var2);
      } else if (var1 instanceof KeybindComponent) {
         return this.renderKeybind((KeybindComponent)var1, (C)var2);
      } else if (var1 instanceof ScoreComponent) {
         return this.renderScore((ScoreComponent)var1, (C)var2);
      } else if (var1 instanceof SelectorComponent) {
         return this.renderSelector((SelectorComponent)var1, (C)var2);
      } else {
         if (var1 instanceof NBTComponent) {
            if (var1 instanceof BlockNBTComponent) {
               return this.renderBlockNbt((BlockNBTComponent)var1, (C)var2);
            }

            if (var1 instanceof EntityNBTComponent) {
               return this.renderEntityNbt((EntityNBTComponent)var1, (C)var2);
            }

            if (var1 instanceof StorageNBTComponent) {
               return this.renderStorageNbt((StorageNBTComponent)var1, (C)var2);
            }
         }

         return var1;
      }
   }

   @NotNull
   protected abstract Component renderBlockNbt(@NotNull BlockNBTComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderEntityNbt(@NotNull EntityNBTComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderStorageNbt(@NotNull StorageNBTComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderKeybind(@NotNull KeybindComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderScore(@NotNull ScoreComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderSelector(@NotNull SelectorComponent var1, @NotNull C var2);

   @NotNull
   protected abstract Component renderText(@NotNull TextComponent var1, @NotNull C var2);

   @NotNull
   protected Component renderVirtual(@NotNull VirtualComponent var1, @NotNull C var2) {
      return var1;
   }

   @NotNull
   protected abstract Component renderTranslatable(@NotNull TranslatableComponent var1, @NotNull C var2);
}
