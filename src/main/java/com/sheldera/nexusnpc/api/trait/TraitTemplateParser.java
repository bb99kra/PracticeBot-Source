/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$1;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$ShortTemplateParser;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TemplateParser;

public interface TraitTemplateParser {
    public TraitTemplateParser$ShortTemplateParser oc();

    public TraitTemplateParser$TemplateParser od();

    public static TraitTemplateParser y(Class<? extends Trait> clazz) {
        return new TraitTemplateParser$1(clazz);
    }
}

