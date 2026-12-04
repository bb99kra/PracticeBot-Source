package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.util.function.UnaryOperator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;

public interface GsonComponentSerializer extends JSONComponentSerializer, Buildable<GsonComponentSerializer, GsonComponentSerializer$Builder> {
   @NotNull
   static GsonComponentSerializer gson() {
      return GsonComponentSerializerImpl$Instances.INSTANCE;
   }

   @NotNull
   static GsonComponentSerializer colorDownsamplingGson() {
      return GsonComponentSerializerImpl$Instances.LEGACY_INSTANCE;
   }

   static GsonComponentSerializer$Builder builder() {
      return new GsonComponentSerializerImpl$BuilderImpl();
   }

   @NotNull
   Gson serializer();

   @NotNull
   UnaryOperator<GsonBuilder> populator();

   @NotNull
   Component deserializeFromTree(@NotNull JsonElement var1);

   @NotNull
   JsonElement serializeToTree(@NotNull Component var1);
}
