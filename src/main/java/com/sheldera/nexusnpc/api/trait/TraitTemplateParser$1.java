/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;

class TraitTemplateParser$1
implements TraitTemplateParser {
    final /* synthetic */ Class aIh;

    TraitTemplateParser$1(Class clazz) {
        this.aIh = clazz;
    }

    @Override
    public TraitTemplateParser$ShortTemplateParser oc() {
        return null;
    }

    @Override
    public TraitTemplateParser$TemplateParser od() {
        return (traitTemplateParser$TraitParserContext, dataKey) -> (Trait)PersistenceLoader.a(this.aIh, dataKey);
    }
}

