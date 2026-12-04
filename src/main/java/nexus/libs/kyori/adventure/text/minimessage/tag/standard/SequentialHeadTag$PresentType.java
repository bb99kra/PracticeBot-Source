package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;

enum SequentialHeadTag$PresentType {
   NAME(PlayerHeadObjectContents::name),
   ID(var0 -> Objects.requireNonNull(var0.id()).toString()),
   TEXTURE(var0 -> Objects.requireNonNull(var0.texture()).asMinimalString());

   private final Function<PlayerHeadObjectContents, String> mappingFunction;

   private SequentialHeadTag$PresentType(Function<PlayerHeadObjectContents, String> var3) {
      this.mappingFunction = var3;
   }

   public String map(PlayerHeadObjectContents var1) {
      return this.mappingFunction.apply(var1);
   }
}
