package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonNull;
import nexus.libs.kyori.adventure.text.event.DataComponentValue$Removed;

final class GsonDataComponentValueImpl$RemovedGsonComponentValueImpl extends GsonDataComponentValueImpl implements DataComponentValue$Removed {
   static final GsonDataComponentValueImpl$RemovedGsonComponentValueImpl INSTANCE = new GsonDataComponentValueImpl$RemovedGsonComponentValueImpl();

   private GsonDataComponentValueImpl$RemovedGsonComponentValueImpl() {
      super(JsonNull.INSTANCE);
   }
}
