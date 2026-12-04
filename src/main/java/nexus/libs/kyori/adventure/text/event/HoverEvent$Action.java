package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Index;
import org.jetbrains.annotations.NotNull;

public final class HoverEvent$Action<V> {
   public static final HoverEvent$Action<Component> SHOW_TEXT = new HoverEvent$Action<>("show_text", Component.class, true, new HoverEvent$Action$1());
   public static final HoverEvent$Action<HoverEvent$ShowItem> SHOW_ITEM = new HoverEvent$Action<>(
      "show_item", HoverEvent$ShowItem.class, true, new HoverEvent$Action$2()
   );
   public static final HoverEvent$Action<HoverEvent$ShowEntity> SHOW_ENTITY = new HoverEvent$Action<>(
      "show_entity", HoverEvent$ShowEntity.class, true, new HoverEvent$Action$3()
   );
   @Deprecated
   public static final HoverEvent$Action<String> SHOW_ACHIEVEMENT = new HoverEvent$Action<>("show_achievement", String.class, true, new HoverEvent$Action$4());
   public static final Index<String, HoverEvent$Action<?>> NAMES = Index.create(var0 -> var0.name, SHOW_TEXT, SHOW_ITEM, SHOW_ENTITY, SHOW_ACHIEVEMENT);
   private final String name;
   private final Class<V> type;
   private final boolean readable;
   private final HoverEvent$Action$Renderer<V> renderer;

   HoverEvent$Action(String var1, Class<V> var2, boolean var3, HoverEvent$Action$Renderer<V> var4) {
      this.name = var1;
      this.type = var2;
      this.readable = var3;
      this.renderer = var4;
   }

   @NotNull
   public Class<V> type() {
      return this.type;
   }

   public boolean readable() {
      return this.readable;
   }

   @NotNull
   @Override
   public String toString() {
      return this.name;
   }
}
