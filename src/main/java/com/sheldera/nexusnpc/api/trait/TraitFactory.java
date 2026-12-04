/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import java.util.Collection;

public interface TraitFactory {
    public void a(TraitInfo var1);

    public int w(Class<? extends Trait> var1);

    public Collection<TraitInfo> nP();

    public TraitTemplateParser v1(String var1);

    public <T extends Trait> T m(Class<T> var1);

    public <T extends Trait> T w0(String var1);

    public Class<? extends Trait> w1(String var1);

    public void b(TraitInfo var1);
}

