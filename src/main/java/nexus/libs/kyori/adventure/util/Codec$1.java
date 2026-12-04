package nexus.libs.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;

class Codec$1 implements Codec<D, E, DX, EX> {
   Codec$1(Codec$Decoder var1, Codec$Encoder var2) {
      this.val$decoder = var1;
      this.val$encoder = var2;
   }

   @NotNull
   @Override
   public D decode(@NotNull E var1) throws DX {
      return (D)this.val$decoder.decode(var1);
   }

   @NotNull
   @Override
   public E encode(@NotNull D var1) throws EX {
      return (E)this.val$encoder.encode(var1);
   }
}
