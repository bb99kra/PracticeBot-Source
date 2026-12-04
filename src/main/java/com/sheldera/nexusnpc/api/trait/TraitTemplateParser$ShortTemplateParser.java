/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser$TraitParserContext;
import java.util.function.BiFunction;

public interface TraitTemplateParser$ShortTemplateParser
extends BiFunction<TraitTemplateParser$TraitParserContext, CommandContext, Trait> {
}

