package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.dialog.DialogLike;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload$Dialog extends ClickEvent$Payload {
   @NotNull
   DialogLike dialog();
}
