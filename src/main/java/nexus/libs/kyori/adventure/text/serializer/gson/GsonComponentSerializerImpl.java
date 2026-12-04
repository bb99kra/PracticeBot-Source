package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Services;
import nexus.libs.kyori.option.OptionState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class GsonComponentSerializerImpl implements GsonComponentSerializer {
   private static final Optional<GsonComponentSerializer$Provider> SERVICE = Services.service(GsonComponentSerializer$Provider.class);
   static final Consumer<GsonComponentSerializer$Builder> BUILDER = SERVICE.map(GsonComponentSerializer$Provider::builder).orElseGet(() -> var0 -> {});
   private final Gson serializer;
   private final UnaryOperator<GsonBuilder> populator;
   private final nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer legacyHoverSerializer;
   private final OptionState flags;

   GsonComponentSerializerImpl(OptionState var1, nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer var2) {
      this.flags = var1;
      this.legacyHoverSerializer = var2;
      this.populator = var2x -> {
         var2x.registerTypeAdapterFactory(new SerializerFactory(var1, var2));
         return var2x;
      };
      this.serializer = this.populator.apply(new GsonBuilder().disableHtmlEscaping()).create();
   }

   @NotNull
   @Override
   public Gson serializer() {
      return this.serializer;
   }

   @NotNull
   @Override
   public UnaryOperator<GsonBuilder> populator() {
      return this.populator;
   }

   @NotNull
   public Component deserialize(@NotNull String var1) {
      return (Component)this.serializer().fromJson(var1, Component.class);
   }

   @Nullable
   public Component deserializeOr(@Nullable String var1, @Nullable Component var2) {
      if (var1 == null) {
         return var2;
      } else {
         Component var3 = (Component)this.serializer().fromJson(var1, Component.class);
         return var3 == null ? var2 : var3;
      }
   }

   @NotNull
   public String serialize(@NotNull Component var1) {
      return this.serializer().toJson(var1);
   }

   @NotNull
   @Override
   public Component deserializeFromTree(@NotNull JsonElement var1) {
      return (Component)this.serializer().fromJson(var1, Component.class);
   }

   @NotNull
   @Override
   public JsonElement serializeToTree(@NotNull Component var1) {
      return this.serializer().toJsonTree(var1);
   }

   @NotNull
   public GsonComponentSerializer$Builder toBuilder() {
      return new GsonComponentSerializerImpl$BuilderImpl(this);
   }
}
