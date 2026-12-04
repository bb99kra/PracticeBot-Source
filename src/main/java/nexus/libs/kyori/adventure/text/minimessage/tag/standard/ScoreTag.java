package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class ScoreTag {
   public static final String SCORE = "score";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("score", ScoreTag::create, ScoreTag::emit);

   private ScoreTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("A scoreboard member name is required").value();
      String var3 = var0.popOr("An objective name is required").value();
      return Tag.inserting((Component)Component.score(var2, var3));
   }

   @Nullable
   static Emitable emit(Component var0) {
      if (!(var0 instanceof ScoreComponent)) {
         return null;
      } else {
         ScoreComponent var1 = (ScoreComponent)var0;
         return var1x -> var1x.tag("score").argument(var1.name()).argument(var1.objective());
      }
   }
}
