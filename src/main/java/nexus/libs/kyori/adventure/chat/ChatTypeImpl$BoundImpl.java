package nexus.libs.kyori.adventure.chat;

import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ChatTypeImpl$BoundImpl implements ChatType$Bound {
   private final ChatType chatType;
   private final Component name;
   @Nullable
   private final Component target;

   ChatTypeImpl$BoundImpl(ChatType var1, Component var2, @Nullable Component var3) {
      this.chatType = var1;
      this.name = var2;
      this.target = var3;
   }

   @NotNull
   @Override
   public ChatType type() {
      return this.chatType;
   }

   @NotNull
   @Override
   public Component name() {
      return this.name;
   }

   @Nullable
   @Override
   public Component target() {
      return this.target;
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
