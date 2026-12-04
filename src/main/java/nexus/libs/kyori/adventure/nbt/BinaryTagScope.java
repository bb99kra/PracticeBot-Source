package nexus.libs.kyori.adventure.nbt;

interface BinaryTagScope extends AutoCloseable {
   @Override
   void close();
}
