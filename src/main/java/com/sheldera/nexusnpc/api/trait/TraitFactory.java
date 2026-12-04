package com.sheldera.nexusnpc.api.trait;

import java.util.Collection;

public interface TraitFactory {
   void a(TraitInfo var1);

   int w(Class<? extends Trait> var1);

   Collection<TraitInfo> nP();

   TraitTemplateParser v1(String var1);

   <T extends Trait> T m(Class<T> var1);

   <T extends Trait> T w0(String var1);

   Class<? extends Trait> w1(String var1);

   void b(TraitInfo var1);
}
