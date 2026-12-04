package com.sheldera.nexusnpc.api.trait;

public interface TraitTemplateParser {
   TraitTemplateParser$ShortTemplateParser oc();

   TraitTemplateParser$TemplateParser od();

   static TraitTemplateParser y(Class<? extends Trait> var0) {
      return new TraitTemplateParser$1(var0);
   }
}
