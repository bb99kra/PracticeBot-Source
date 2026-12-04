/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TraitParserContext;
import com.sheldera.nexusnpc.api.util.DataKey;
import java.util.function.BiFunction;

public interface TraitTemplateParser$TemplateParser
extends BiFunction<TraitTemplateParser$TraitParserContext, DataKey, Trait> {
}

