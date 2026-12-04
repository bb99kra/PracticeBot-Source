package nexus.libs.kyori.adventure.nbt;

public final class BinaryTagScope$NoOp implements BinaryTagScope {
   static final BinaryTagScope$NoOp INSTANCE = new BinaryTagScope$NoOp();

   private BinaryTagScope$NoOp() {
   }

   @Override
   public void close() {
   }
}
