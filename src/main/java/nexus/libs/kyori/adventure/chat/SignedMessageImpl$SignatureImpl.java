package nexus.libs.kyori.adventure.chat;

final class SignedMessageImpl$SignatureImpl implements SignedMessage$Signature {
   final byte[] signature;

   SignedMessageImpl$SignatureImpl(byte[] var1) {
      this.signature = var1;
   }

   @Override
   public byte[] bytes() {
      return this.signature;
   }
}
