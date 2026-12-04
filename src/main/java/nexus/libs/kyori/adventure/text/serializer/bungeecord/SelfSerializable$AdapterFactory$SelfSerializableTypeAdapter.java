package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

class SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter<T> extends TypeAdapter<T> {
   private final TypeToken<T> type;

   SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter(TypeToken<T> var1) {
      this.type = var1;
   }

   public void write(JsonWriter var1, T var2) {
      ((SelfSerializable)var2).write(var1);
   }

   public T read(JsonReader var1) {
      throw new UnsupportedOperationException("Cannot load values of type " + this.type.getType().getTypeName());
   }
}
