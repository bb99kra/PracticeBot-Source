package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import org.jetbrains.annotations.NotNull;

public interface DataComponentValue$TagSerializable extends DataComponentValue {
   @NotNull
   BinaryTagHolder asBinaryTag();
}
