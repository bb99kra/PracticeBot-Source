package nexus.libs.kyori.adventure.nbt;

import java.io.DataOutput;
import org.jetbrains.annotations.NotNull;

interface BinaryTagType$Writer<T extends BinaryTag> {
   void write(@NotNull T var1, @NotNull DataOutput var2);
}
