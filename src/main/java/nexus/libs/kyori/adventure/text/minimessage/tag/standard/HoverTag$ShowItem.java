package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.HashMap;
import java.util.Map.Entry;
import nexus.libs.kyori.adventure.key.InvalidKeyException;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.DataComponentValue$TagSerializable;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowItem implements HoverTag$ActionHandler<HoverEvent$ShowItem> {
   private static final HoverTag$ShowItem INSTANCE = new HoverTag$ShowItem();

   private HoverTag$ShowItem() {
   }

   public HoverEvent$ShowItem parse(@NotNull ArgumentQueue var1, @NotNull Context var2) {
      try {
         Key var3 = Key.key(var1.popOr("Show item hover needs at least an item ID").value());
         int var4 = var1.hasNext() ? var1.pop().asInt().orElseThrow(() -> var2.newException("The count argument was not a valid integer")) : 1;
         if (!var1.hasNext()) {
            return HoverEvent$ShowItem.showItem(var3, var4);
         } else {
            String var5 = var1.peek().value();
            if (var5.startsWith("{")) {
               var1.pop();
               return legacyShowItem(var3, var4, var5);
            } else {
               HashMap var6 = new HashMap();

               while (var1.hasNext()) {
                  Key var7 = Key.key(var1.pop().value());
                  String var8 = var1.popOr("a value was expected for key " + var7).value();
                  var6.put(var7, BinaryTagHolder.binaryTagHolder(var8));
               }

               return HoverEvent$ShowItem.showItem(var3, var4, var6);
            }
         }
      } catch (NumberFormatException | InvalidKeyException var9) {
         throw var2.newException("Exception parsing show_item hover", var9, var1);
      }
   }

   private static HoverEvent$ShowItem legacyShowItem(Key var0, int var1, String var2) {
      return HoverEvent$ShowItem.showItem(var0, var1, BinaryTagHolder.binaryTagHolder(var2));
   }

   public void emit(HoverEvent$ShowItem var1, TokenEmitter var2) {
      var2.argument(HoverTag.compactAsString(var1.item()));
      if (var1.count() != 1 || hasLegacy(var1) || !var1.dataComponents().isEmpty()) {
         var2.argument(Integer.toString(var1.count()));
         if (hasLegacy(var1)) {
            emitLegacyHover(var1, var2);
         } else {
            for (Entry var4 : var1.dataComponentsAs(DataComponentValue$TagSerializable.class).entrySet()) {
               var2.argument(((Key)var4.getKey()).asMinimalString());
               var2.argument(((DataComponentValue$TagSerializable)var4.getValue()).asBinaryTag().string());
            }
         }
      }
   }

   static boolean hasLegacy(HoverEvent$ShowItem var0) {
      return var0.nbt() != null;
   }

   static void emitLegacyHover(HoverEvent$ShowItem var0, TokenEmitter var1) {
      if (var0.nbt() != null) {
         var1.argument(var0.nbt().string());
      }
   }
}
