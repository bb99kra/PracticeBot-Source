package com.sheldera.nexusnpc.api.persistence;

import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.util.DataKey;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class ComponentPersister implements Persister<Component> {
   public Component h(DataKey var1) {
      String var2 = var1.getString("");
      return GsonComponentSerializer.gson().deserialize(new String(BaseEncoding.base64().decode(var2)));
   }

   public void a(Component var1, DataKey var2) {
      String var3 = GsonComponentSerializer.gson().serialize(var1);
      var2.setString("", BaseEncoding.base64().encode(var3.getBytes()));
   }
}
