package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Arrays;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.ParsingException;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.ClaimConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SequentialTagResolver implements SerializableResolver, TagResolver {
   final TagResolver[] resolvers;

   SequentialTagResolver(@NotNull TagResolver[] var1) {
      this.resolvers = var1;
   }

   @Nullable
   @Override
   public Tag resolve(@NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      ParsingException var4 = null;

      for (TagResolver var8 : this.resolvers) {
         try {
            if (var8.has(var1)) {
               Tag var9 = var8.resolve(var1, var2, var3);
               if (var9 != null) {
                  return var9;
               }
            }
         } catch (ParsingException var11) {
            var2.reset();
            if (var4 == null) {
               var4 = var11;
            } else {
               var4.addSuppressed(var11);
            }
         } catch (Exception var12) {
            var2.reset();
            ParsingException var10 = var3.newException("Exception thrown while parsing <" + var1 + ">", var12, var2);
            if (var4 == null) {
               var4 = var10;
            } else {
               var4.addSuppressed(var10);
            }
         }
      }

      if (var4 != null) {
         throw var4;
      } else {
         return null;
      }
   }

   @Override
   public boolean has(@NotNull String var1) {
      for (TagResolver var5 : this.resolvers) {
         if (var5.has(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void handle(@NotNull Component var1, @NotNull ClaimConsumer var2) {
      for (TagResolver var6 : this.resolvers) {
         if (var6 instanceof SerializableResolver) {
            ((SerializableResolver)var6).handle(var1, var2);
         }
      }
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SequentialTagResolver)) {
         return false;
      } else {
         SequentialTagResolver var2 = (SequentialTagResolver)var1;
         return Arrays.equals((Object[])this.resolvers, (Object[])var2.resolvers);
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode((Object[])this.resolvers);
   }
}
