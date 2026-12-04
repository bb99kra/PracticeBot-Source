package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.stream.JsonWriter;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

class BungeeComponentSerializer$AdapterComponent extends BaseComponent implements SelfSerializable {
   private final Component component;
   private volatile String legacy;

   BungeeComponentSerializer$AdapterComponent(BungeeComponentSerializer var1, Component var2) {
      this.this$0 = var1;
      this.component = var2;
   }

   public String toLegacyText() {
      if (this.legacy == null) {
         this.legacy = BungeeComponentSerializer.access$100(this.this$0).serialize(this.component);
      }

      return this.legacy;
   }

   @NotNull
   public BaseComponent duplicate() {
      return this;
   }

   @Override
   public void write(JsonWriter var1) {
      BungeeComponentSerializer.access$200(this.this$0).serializer().getAdapter(Component.class).write(var1, this.component);
   }
}
