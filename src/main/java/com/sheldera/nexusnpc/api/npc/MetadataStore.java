package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.util.DataKey;

public interface MetadataStore {
   MetadataStore no();

   default <T> T a(NPC$Metadata var1) {
      return this.l1(var1.getKey());
   }

   default <T> T a(NPC$Metadata var1, T var2) {
      return this.b(var1.getKey(), (T)var2);
   }

   <T> T l1(String var1);

   <T> T b(String var1, T var2);

   default boolean b(NPC$Metadata var1) {
      return this.has(var1.getKey());
   }

   boolean has(String var1);

   void a(DataKey var1);

   default void c(NPC$Metadata var1) {
      this.n0(var1.getKey());
   }

   void n0(String var1);

   void b(DataKey var1);

   default void b(NPC$Metadata var1, Object var2) {
      this.a(var1.getKey(), var2);
   }

   void a(String var1, Object var2);

   default void c(NPC$Metadata var1, Object var2) {
      this.f(var1.getKey(), var2);
   }

   void f(String var1, Object var2);

   int size();

   default long hl() {
      return Long.MIN_VALUE;
   }
}
