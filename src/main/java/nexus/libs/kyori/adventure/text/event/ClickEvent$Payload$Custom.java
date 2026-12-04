package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload$Custom extends Keyed, ClickEvent$Payload {
   @Deprecated
   @NotNull
   String data();

   @NotNull
   BinaryTagHolder nbt();
}
