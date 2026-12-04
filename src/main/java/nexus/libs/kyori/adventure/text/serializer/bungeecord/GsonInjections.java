package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.Excluder;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;

final class GsonInjections {
   private GsonInjections() {
   }

   public static Field field(@NotNull Class<?> var0, @NotNull String var1) {
      Field var2 = var0.getDeclaredField(var1);
      var2.setAccessible(true);
      return var2;
   }

   public static boolean injectGson(@NotNull Gson var0, @NotNull Consumer<GsonBuilder> var1) {
      try {
         Field var2 = field(Gson.class, "factories");
         Field var3 = field(GsonBuilder.class, "factories");
         Field var4 = field(GsonBuilder.class, "hierarchyFactories");
         GsonBuilder var5 = new GsonBuilder();
         var1.accept(var5);
         List var6 = (List)var2.get(var0);
         ArrayList var7 = new ArrayList();
         var7.addAll((List)var3.get(var5));
         Collections.reverse(var7);
         var7.addAll((List)var4.get(var5));
         ArrayList var8 = new ArrayList(var6);
         int var9 = findExcluderIndex(var8);
         Collections.reverse(var7);

         for (TypeAdapterFactory var11 : var7) {
            var8.add(var9, var11);
         }

         var2.set(var0, var8);
         return true;
      } catch (IllegalAccessException | NoSuchFieldException var12) {
         return false;
      }
   }

   private static int findExcluderIndex(@NotNull List<TypeAdapterFactory> var0) {
      int var1 = 0;

      for (int var2 = var0.size(); var1 < var2; var1++) {
         TypeAdapterFactory var3 = (TypeAdapterFactory)var0.get(var1);
         if (var3 instanceof Excluder) {
            return var1 + 1;
         }
      }

      return 0;
   }
}
