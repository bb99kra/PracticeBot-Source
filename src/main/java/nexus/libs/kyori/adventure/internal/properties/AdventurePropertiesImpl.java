package nexus.libs.kyori.adventure.internal.properties;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

final class AdventurePropertiesImpl {
   private static final String FILESYSTEM_DIRECTORY_NAME = "config";
   private static final String FILESYSTEM_FILE_NAME = "adventure.properties";
   private static final Properties PROPERTIES = new Properties();

   private static void print(Throwable var0) {
      var0.printStackTrace();
   }

   private AdventurePropertiesImpl() {
   }

   @VisibleForTesting
   @NotNull
   static String systemPropertyName(String var0) {
      return String.join(".", "net", "kyori", "adventure", var0);
   }

   static <T> AdventureProperties$Property<T> property(@NotNull String var0, @NotNull Function<String, T> var1, @Nullable T var2, boolean var3) {
      return new AdventurePropertiesImpl$PropertyImpl<>(var0, var1, (T)var2, var3);
   }

   static {
      Path var0 = Optional.ofNullable(System.getProperty(systemPropertyName("config")))
         .map(var0x -> Paths.get(var0x))
         .orElseGet(() -> Paths.get("config", "adventure.properties"));
      if (Files.isRegularFile(var0)) {
         try {
            InputStream var1 = Files.newInputStream(var0);

            try {
               PROPERTIES.load(var1);
            } catch (Throwable var5) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var6) {
            print(var6);
         }
      }
   }
}
