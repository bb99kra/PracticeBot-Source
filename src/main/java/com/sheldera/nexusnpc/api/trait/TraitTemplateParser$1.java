package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;

class TraitTemplateParser$1 implements TraitTemplateParser {
   TraitTemplateParser$1(Class var1) {
      this.aIh = var1;
   }

   @Override
   public TraitTemplateParser$ShortTemplateParser oc() {
      return null;
   }

   @Override
   public TraitTemplateParser$TemplateParser od() {
      return (var1, var2) -> PersistenceLoader.a(var0, var2);
   }
}
