/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.npc.nexus.NexusNpcBackend;
import com.sheldera.practicebot.npc.nexus.NexusTraitData;
import com.sheldera.practicebot.x.nM;

@TraitName(value="practicebot")
public final class NexusBotTrait
extends Trait {
    private final nM state = new nM();

    public NexusBotTrait() {
        super("practicebot");
    }

    nM state() {
        return this.state;
    }

    @Override
    public void onAttach() {
        this.state.a(NexusNpcBackend.instance().wrap(this.npc));
        this.state.onAttach();
    }

    @Override
    public void onSpawn() {
        this.state.onSpawn();
    }

    @Override
    public void onDespawn() {
        this.state.onDespawn();
    }

    @Override
    public void onRemove() {
        this.state.onRemove();
    }

    @Override
    public void load(DataKey dataKey) {
        this.state.a(new NexusTraitData(dataKey));
    }

    @Override
    public void save(DataKey dataKey) {
        this.state.b(new NexusTraitData(dataKey));
    }
}

