package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import org.jetbrains.annotations.Nullable;

final class SpriteTag {
   private static final String SPRITE = "sprite";
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("sprite", SpriteTag::create, SpriteTag::claimComponent);

   private SpriteTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      String var2 = var0.popOr("An atlas id and or a sprite id is required to produce a sprite object component").value();
      String var3 = var0.hasNext() ? var0.pop().value() : null;
      return var3 == null
         ? Tag.selfClosingInserting((Component)Component.object(ObjectContents.sprite(Key.key(var2))))
         : Tag.selfClosingInserting((Component)Component.object(ObjectContents.sprite(Key.key(var2), Key.key(var3))));
   }

   @Nullable
   static Emitable claimComponent(Component var0) {
      if (!(var0 instanceof ObjectComponent)) {
         return null;
      } else {
         ObjectContents var1 = ((ObjectComponent)var0).contents();
         if (!(var1 instanceof SpriteObjectContents)) {
            return null;
         } else {
            SpriteObjectContents var2 = (SpriteObjectContents)var1;
            Key var3 = var2.atlas();
            Key var4 = var2.sprite();
            return var3 == SpriteObjectContents.DEFAULT_ATLAS
               ? var1x -> var1x.tag("sprite").argument(var4.asString())
               : var2x -> var2x.tag("sprite").argument(var3.asString()).argument(var4.asString());
         }
      }
   }
}
