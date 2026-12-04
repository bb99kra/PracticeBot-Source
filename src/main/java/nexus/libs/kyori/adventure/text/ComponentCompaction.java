package nexus.libs.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

final class ComponentCompaction {
   @VisibleForTesting
   static final boolean SIMPLIFY_STYLE_FOR_BLANK_COMPONENTS = false;

   private ComponentCompaction() {
   }

   static Component compact(@NotNull Component var0, @Nullable Style var1) {
      List var2 = var0.children();
      Object var3 = var0.children(Collections.emptyList());
      if (var1 != null) {
         var3 = ((Component)var3).style(var0.style().unmerge(var1));
      }

      int var4 = var2.size();
      if (var4 == 0) {
         if (isBlank((Component)var3)) {
            var3 = ((Component)var3).style(simplifyStyleForBlank(((Component)var3).style(), var1));
         }

         return (Component)var3;
      } else {
         if (var4 == 1 && isText((Component)var3)) {
            TextComponent var5 = (TextComponent)var3;
            if (var5.content().isEmpty()) {
               Component var14 = (Component)var2.get(0);
               return var14.style(var14.style().merge(((Component)var3).style(), Style$Merge$Strategy.IF_ABSENT_ON_TARGET)).compact();
            }
         }

         Style var13 = ((Component)var3).style();
         if (var1 != null) {
            var13 = var13.merge(var1, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
         }

         ArrayList var6 = new ArrayList(var2.size());

         for (int var7 = 0; var7 < var2.size(); var7++) {
            Component var8 = (Component)var2.get(var7);
            var8 = compact(var8, var13);
            if (var8.children().isEmpty() && isText(var8)) {
               TextComponent var9 = (TextComponent)var8;
               if (var9.content().isEmpty()) {
                  continue;
               }
            }

            var6.add(var8);
         }

         if (isText((Component)var3)) {
            while (!var6.isEmpty()) {
               Component var15 = (Component)var6.get(0);
               Style var18 = var15.style().merge(var13, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
               if (!isText(var15) || !Objects.equals(var18, var13)) {
                  break;
               }

               var3 = joinText((TextComponent)var3, (TextComponent)var15);
               var6.remove(0);
               var6.addAll(0, var15.children());
            }
         }

         int var16 = 0;

         while (var16 + 1 < var6.size()) {
            Component var19 = (Component)var6.get(var16);
            Component var20 = (Component)var6.get(var16 + 1);
            if (var19.children().isEmpty() && isText(var19) && isText(var20)) {
               Style var10 = var19.style().merge(var13, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
               Style var11 = var20.style().merge(var13, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
               if (var10.equals(var11)) {
                  TextComponent var12 = joinText((TextComponent)var19, (TextComponent)var20);
                  var6.set(var16, var12);
                  var6.remove(var16 + 1);
                  continue;
               }
            }

            var16++;
         }

         if (var6.isEmpty() && isBlank((Component)var3)) {
            var3 = ((Component)var3).style(simplifyStyleForBlank(((Component)var3).style(), var1));
         }

         return ((Component)var3).children(var6);
      }
   }

   private static boolean isBlank(Component var0) {
      if (isText(var0)) {
         TextComponent var1 = (TextComponent)var0;
         String var2 = var1.content();

         for (int var3 = 0; var3 < var2.length(); var3++) {
            char var4 = var2.charAt(var3);
            if (var4 != ' ') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @NotNull
   private static Style simplifyStyleForBlank(@NotNull Style var0, @Nullable Style var1) {
      return var0;
   }

   private static TextComponent joinText(TextComponent var0, TextComponent var1) {
      return TextComponentImpl.create(var1.children(), var0.style(), var0.content() + var1.content());
   }

   private static boolean isText(Component var0) {
      return var0 instanceof TextComponent && !(var0 instanceof VirtualComponent);
   }
}
