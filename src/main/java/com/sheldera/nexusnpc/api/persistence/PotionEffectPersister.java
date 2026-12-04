/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.persistence.Persister;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Bukkit;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PotionEffectPersister
implements Persister<PotionEffect> {
    private static final /* synthetic */ String aHD;
    private static final /* synthetic */ String aHE;
    private static final /* synthetic */ String aHF;
    private static final /* synthetic */ String aHG;
    private static final /* synthetic */ String aHH;
    private static final /* synthetic */ String aHI;

    public PotionEffect n(DataKey dataKey) {
        if (!dataKey.op()) {
            return null;
        }
        return new PotionEffect((PotionEffectType)Bukkit.getRegistry(PotionEffectType.class).get(SpigotUtil.U(dataKey.getString(aHD))), dataKey.getInt(aHE), dataKey.getInt(aHF), dataKey.getBoolean(aHG), dataKey.getBoolean(aHH), dataKey.getBoolean(aHI));
    }

    @Override
    public void a(PotionEffect potionEffect, DataKey dataKey) {
        String string = potionEffect.getType().getKey() != null ? potionEffect.getType().getKey().toString() : null;
        dataKey.setString(aHD, string);
        dataKey.setInt(aHF, potionEffect.getAmplifier());
        dataKey.setInt(aHE, potionEffect.getDuration());
        dataKey.setBoolean(aHH, potionEffect.hasParticles());
        dataKey.setBoolean(aHG, potionEffect.isAmbient());
        dataKey.setBoolean(aHI, potionEffect.hasIcon());
    }

    @Override
    public /* synthetic */ Object f(DataKey dataKey) {
        return this.n(dataKey);
    }

    static {
        aHD = nL.h("vhm0ng==", -2112135189);
        aHE = nL.h("btNLJ9kIcNU=", 163428641);
        aHF = nL.h("zdd0tkAMH+B9", 564974689);
        aHG = nL.h("ab9QTBB2Bw==", -1283683690);
        aHH = nL.h("hbbzL8UPjk+s", -133088957);
        aHI = nL.h("O7uceA==", 1227479733);
    }
}

