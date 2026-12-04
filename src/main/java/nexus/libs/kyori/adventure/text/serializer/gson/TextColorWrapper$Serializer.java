package nexus.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;

final class TextColorWrapper$Serializer extends TypeAdapter<TextColorWrapper> {
   static final TextColorWrapper$Serializer INSTANCE = new TextColorWrapper$Serializer();

   private TextColorWrapper$Serializer() {
   }

   public void write(JsonWriter var1, TextColorWrapper var2) {
      throw new JsonSyntaxException("Cannot write TextColorWrapper instances");
   }

   public TextColorWrapper read(JsonReader var1) {
      String var2 = var1.nextString();
      TextColor var3 = TextColorSerializer.fromString(var2);
      TextDecoration var4 = TextDecoration.NAMES.value(var2);
      boolean var5 = var4 == null && var2.equals("reset");
      if (var3 == null && var4 == null && !var5) {
         throw new JsonParseException("Don't know how to parse " + var2 + " at " + var1.getPath());
      } else {
         return new TextColorWrapper(var3, var4, var5);
      }
   }
}
