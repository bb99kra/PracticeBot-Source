package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.TypeAdapter;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;

final class ClickEventActionSerializer {
   static final TypeAdapter<ClickEvent$Action> INSTANCE = IndexedSerializer.lenient("click action", ClickEvent$Action.NAMES);

   private ClickEventActionSerializer() {
   }
}
