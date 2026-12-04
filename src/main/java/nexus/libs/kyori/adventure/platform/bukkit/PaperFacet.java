package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.Nullable;

class PaperFacet<V extends CommandSender> extends FacetBase<V> {
   private static final boolean SUPPORTED = Knob.isEnabled("paper", true);
   static final Class<?> NATIVE_COMPONENT_CLASS = MinecraftReflection.findClass(String.join(".", "net", "kyori", "adventure", "text", "Component"));
   private static final MethodHandle PAPER_ADVENTURE_AS_VANILLA = findAsVanillaMethod();
   private static final Class<?> NATIVE_GSON_COMPONENT_SERIALIZER_CLASS = MinecraftReflection.findClass(
      String.join(".", "net", "kyori", "adventure", "text", "serializer", "gson", "GsonComponentSerializer")
   );
   private static final Class<?> NATIVE_GSON_COMPONENT_SERIALIZER_IMPL_CLASS = MinecraftReflection.findClass(
      String.join(".", "net", "kyori", "adventure", "text", "serializer", "gson", "GsonComponentSerializerImpl")
   );
   private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_GSON_GETTER = MinecraftReflection.findStaticMethod(
      NATIVE_GSON_COMPONENT_SERIALIZER_CLASS, "gson", NATIVE_GSON_COMPONENT_SERIALIZER_CLASS
   );
   private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD = findNativeDeserializeMethod();

   @Nullable
   private static MethodHandle findAsVanillaMethod() {
      try {
         Class var0 = MinecraftReflection.findClass("io.papermc.paper.adventure.PaperAdventure");
         Method var1 = var0.getDeclaredMethod("asVanilla", NATIVE_COMPONENT_CLASS);
         return MinecraftReflection.lookup().unreflect(var1);
      } catch (IllegalAccessException | NullPointerException | NoSuchMethodException var2) {
         return null;
      }
   }

   @Nullable
   private static MethodHandle findNativeDeserializeMethod() {
      try {
         Method var0 = NATIVE_GSON_COMPONENT_SERIALIZER_IMPL_CLASS.getDeclaredMethod("deserialize", String.class);
         var0.setAccessible(true);
         return MinecraftReflection.lookup().unreflect(var0);
      } catch (IllegalAccessException | NullPointerException | NoSuchMethodException var1) {
         return null;
      }
   }

   protected PaperFacet(@Nullable Class<? extends V> var1) {
      super(var1);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }
}
