package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import org.jetbrains.annotations.NotNull;

interface BinaryTagType$Reader<T extends BinaryTag> {
   @NotNull
   T read(@NotNull DataInput var1);
}
