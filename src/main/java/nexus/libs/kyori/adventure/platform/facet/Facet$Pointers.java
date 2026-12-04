package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.pointer.Pointers$Builder;

public interface Facet$Pointers<V> extends Facet<V> {
   void contributePointers(V var1, Pointers$Builder var2);
}
