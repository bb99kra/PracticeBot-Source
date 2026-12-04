package nexus.libs.kyori.adventure.chat;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ChatType extends Keyed, Examinable {
   ChatType CHAT = new ChatTypeImpl(Key.key("chat"));
   ChatType SAY_COMMAND = new ChatTypeImpl(Key.key("say_command"));
   ChatType MSG_COMMAND_INCOMING = new ChatTypeImpl(Key.key("msg_command_incoming"));
   ChatType MSG_COMMAND_OUTGOING = new ChatTypeImpl(Key.key("msg_command_outgoing"));
   ChatType TEAM_MSG_COMMAND_INCOMING = new ChatTypeImpl(Key.key("team_msg_command_incoming"));
   ChatType TEAM_MSG_COMMAND_OUTGOING = new ChatTypeImpl(Key.key("team_msg_command_outgoing"));
   ChatType EMOTE_COMMAND = new ChatTypeImpl(Key.key("emote_command"));

   @NotNull
   static ChatType chatType(@NotNull Keyed var0) {
      return (ChatType)(var0 instanceof ChatType ? (ChatType)var0 : new ChatTypeImpl(Objects.requireNonNull(var0, "key").key()));
   }

   @Contract(
      value = "_ -> new",
      pure = true
   )
   default ChatType$Bound bind(@NotNull ComponentLike var1) {
      return this.bind(var1, null);
   }

   @Contract(
      value = "_, _ -> new",
      pure = true
   )
   default ChatType$Bound bind(@NotNull ComponentLike var1, @Nullable ComponentLike var2) {
      return new ChatTypeImpl$BoundImpl(this, Objects.requireNonNull(var1.asComponent(), "name"), ComponentLike.unbox(var2));
   }

   @NotNull
   @Override
   default Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("key", this.key()));
   }

   @NotNull
   @Override
   Key key();
}
