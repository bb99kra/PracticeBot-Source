package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

public class SelfSerializable$AdapterFactory implements TypeAdapterFactory {
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      return !SelfSerializable.class.isAssignableFrom(var2.getRawType()) ? null : new SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter<>(var2);
   }

   static {
      SelfSerializable$AdapterFactory$SelfSerializableTypeAdapter.class.getName();
   }
}
