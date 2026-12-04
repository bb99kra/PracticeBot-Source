/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Registry
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;

@TraitName(value="scaledhealthtrait")
public class ScaledMaxHealthTrait
extends Trait {
    @Persist
    private Double maxHealth;
    private static int MAX_VALUE;
    private static boolean SUPPORTS_ATTRIBUTES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public ScaledMaxHealthTrait() {
        super($e$0);
    }

    public Double getMaxHealth() {
        return this.maxHealth;
    }

    @TraitEventHandler(nO=@EventHandler(priority=EventPriority.LOWEST, ignoreCancelled=true))
    public void onDamage(NPCDamageEvent nPCDamageEvent) {
        if (this.maxHealth == null || this.npc.jw() instanceof LivingEntity) {
            return;
        }
        nPCDamageEvent.setCancelled(true);
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        livingEntity.setHealth(new BigDecimal(livingEntity.getHealth() - Math.min(this.maxHealth, (double)MAX_VALUE) / nPCDamageEvent.lj()).setScale(0, RoundingMode.HALF_DOWN).doubleValue());
    }

    @Override
    public void onSpawn() {
        if (this.maxHealth != null && this.npc.jw() instanceof LivingEntity) {
            if (SUPPORTS_ATTRIBUTES) {
                ((LivingEntity)this.npc.jw()).getAttribute((Attribute)SpigotUtil.a(Registry.ATTRIBUTE, $e$1, $e$2)).setBaseValue(Math.min((double)MAX_VALUE, this.maxHealth));
            } else {
                ((LivingEntity)this.npc.jw()).setMaxHealth(this.maxHealth.doubleValue());
            }
        }
    }

    public void setMaxHealth(Double d2) {
        this.maxHealth = d2;
    }

    static {
        $e$0 = nL.h("W/35q1VYmWpKgCyT1yx9Jdo=", -663590585);
        $e$1 = nL.h("PmcnXCBH6waZlOVfbm4HIwUV", 450471916);
        $e$2 = nL.h("/YtsY39ciXb/Rw==", -1641275632);
        $e$3 = nL.h("6/FdbWw2GE2w1U6Xk6eoFDXtsoFmHWozVPDT/ps+", -1190603636);
        MAX_VALUE = 2048;
        SUPPORTS_ATTRIBUTES = true;
        try {
            Class.forName($e$3);
        }
        catch (ClassNotFoundException classNotFoundException) {
            SUPPORTS_ATTRIBUTES = false;
        }
    }
}

