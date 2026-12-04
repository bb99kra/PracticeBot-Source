package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Iterator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.jetbrains.annotations.NotNull;

final class MiniMessageSerializer {
   private MiniMessageSerializer() {
   }

   @NotNull
   static String serialize(@NotNull Component var0, @NotNull SerializableResolver var1, boolean var2) {
      StringBuilder var3 = new StringBuilder();
      MiniMessageSerializer$Collector var4 = new MiniMessageSerializer$Collector(var1, var2, var3);
      var4.mark();
      visit(var0, var4, var1, true);
      if (var2) {
         var4.popAll();
      } else {
         var4.completeTag();
      }

      return var3.toString();
   }

   private static void visit(@NotNull Component var0, MiniMessageSerializer$Collector var1, SerializableResolver var2, boolean var3) {
      var2.handle(var0, var1);
      Component var4 = var1.flushClaims(var0);
      if (var4 == null) {
         var4 = var0;
      }

      Iterator var5 = var4.children().iterator();

      while (var5.hasNext()) {
         var1.mark();
         visit((Component)var5.next(), var1, var2, var3 && !var5.hasNext());
      }

      if (!var3) {
         var1.popToMark();
      }
   }
}
