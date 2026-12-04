/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;

@TraitName(value="attributetrait")
public class AttributeTrait
extends Trait {
    @Persist(nF=Attribute.class)
    private final Map<Attribute, Double> attributes = new HashMap<Attribute, Double>();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public AttributeTrait() {
        super($e$0);
    }

    public Double getAttributeValue(Attribute attribute) {
        return this.attributes.get(attribute);
    }

    public boolean hasAttribute(Attribute attribute) {
        return this.attributes.containsKey(attribute);
    }

    @Override
    public void load(DataKey dataKey) {
        if (!this.attributes.containsKey(null)) {
            return;
        }
        DataKey dataKey2 = dataKey.z1($e$1);
        for (DataKey dataKey3 : dataKey2.om()) {
            if (SpigotUtil.a(Attribute.class, dataKey3.name()) != null) continue;
            dataKey2.B(dataKey3.name());
        }
        this.attributes.remove(null);
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.jw() instanceof LivingEntity)) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        for (Map.Entry<Attribute, Double> entry : this.attributes.entrySet()) {
            Attribute attribute = entry.getKey();
            AttributeInstance attributeInstance = livingEntity.getAttribute(attribute);
            if (attributeInstance == null) continue;
            attributeInstance.setBaseValue(entry.getValue().doubleValue());
        }
    }

    public void resetToDefaultValue(Attribute attribute) {
        this.attributes.remove(attribute);
        if (!(this.npc.jw() instanceof LivingEntity)) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        AttributeInstance attributeInstance = livingEntity.getAttribute(attribute);
        attributeInstance.setBaseValue(attributeInstance.getDefaultValue());
    }

    public void setAttributeValue(Attribute attribute, double d2) {
        this.attributes.put(attribute, d2);
        this.onSpawn();
    }

    static {
        $e$0 = nL.h("XG+go5X+j8cPyGEvqxo=", -980065867);
        $e$1 = nL.h("e5X9zyWauApUoA==", -895609385);
    }
}

