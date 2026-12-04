package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface GsonDataComponentValue extends DataComponentValue {
   static GsonDataComponentValue gsonDataComponentValue(@NotNull JsonElement var0) {
      return (GsonDataComponentValue)(var0 instanceof JsonNull
         ? GsonDataComponentValueImpl$RemovedGsonComponentValueImpl.INSTANCE
         : new GsonDataComponentValueImpl(Objects.requireNonNull(var0, "data")));
   }

   @NotNull
   JsonElement element();
}
