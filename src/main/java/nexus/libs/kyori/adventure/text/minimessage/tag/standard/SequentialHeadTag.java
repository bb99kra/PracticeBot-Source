package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.UUID;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.Nullable;

final class SequentialHeadTag {
   private static final String HEAD = "head";
   private static final Pattern UUIDv4_PATTERN = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ABCD][0-9a-f]{3}-[0-9a-f]{12}", 2);
   static final TagResolver RESOLVER = SerializableResolver.claimingComponent("head", SequentialHeadTag::create, SequentialHeadTag::claimComponent);

   private SequentialHeadTag() {
   }

   static Tag create(ArgumentQueue var0, Context var1) {
      if (!var0.hasNext()) {
         return Tag.selfClosingInserting((Component)Component.object(ObjectContents.playerHead().build()));
      } else {
         Tag$Argument var2 = var0.pop();
         String var3 = var2.value();
         TriState var4;
         if (!var0.hasNext()) {
            var4 = argumentToTriState(var2);
            if (var4 != TriState.NOT_SET) {
               return Tag.selfClosingInserting((Component)Component.object(ObjectContents.playerHead().hat(var4.toBooleanOrElse(true)).build()));
            }
         } else {
            var4 = argumentToTriState(var0.pop());
         }

         if (var0.hasNext()) {
            throw var1.newException("Too many arguments present", var0);
         } else if (UUIDv4_PATTERN.matcher(var3).matches()) {
            return Tag.selfClosingInserting(
               (Component)Component.object(ObjectContents.playerHead().id(UUID.fromString(var3)).hat(var4.toBooleanOrElse(true)).build())
            );
         } else {
            return var3.contains("/") && Key.parseable(var3)
               ? Tag.selfClosingInserting(
                  (Component)Component.object(ObjectContents.playerHead().texture(Key.key(var3)).hat(var4.toBooleanOrElse(true)).build())
               )
               : Tag.selfClosingInserting((Component)Component.object(ObjectContents.playerHead().name(var3).hat(var4.toBooleanOrElse(true)).build()));
         }
      }
   }

   @Nullable
   static Emitable claimComponent(Component var0) {
      if (!(var0 instanceof ObjectComponent)) {
         return null;
      } else {
         ObjectContents var1 = ((ObjectComponent)var0).contents();
         if (!(var1 instanceof PlayerHeadObjectContents)) {
            return null;
         } else {
            PlayerHeadObjectContents var2 = (PlayerHeadObjectContents)var1;
            SequentialHeadTag$PresentType var3 = null;
            if (var2.name() != null) {
               var3 = SequentialHeadTag$PresentType.NAME;
            }

            if (var2.id() != null) {
               if (var3 != null) {
                  return null;
               }

               var3 = SequentialHeadTag$PresentType.ID;
            }

            if (var2.texture() != null) {
               if (var3 != null) {
                  return null;
               }

               var3 = SequentialHeadTag$PresentType.TEXTURE;
            }

            if (var3 == null) {
               return var1x -> {
                  var1x.tag("head");
                  if (!var2.hat()) {
                     var1x.argument(Boolean.toString(var2.hat()));
                  }
               };
            } else {
               SequentialHeadTag$PresentType var4 = var3;
               return var2x -> {
                  var2x.tag("head");
                  String var3x = var4.map(var2);
                  var2x.argument(var3x);
                  if (!var2.hat()) {
                     var2x.argument(Boolean.toString(var2.hat()));
                  }
               };
            }
         }
      }
   }

   private static TriState argumentToTriState(Tag$Argument var0) {
      if (var0.isTrue()) {
         return TriState.TRUE;
      } else {
         return var0.isFalse() ? TriState.FALSE : TriState.NOT_SET;
      }
   }
}
