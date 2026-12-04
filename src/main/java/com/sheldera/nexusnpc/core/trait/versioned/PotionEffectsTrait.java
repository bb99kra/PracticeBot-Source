/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

@TraitName(value="potioneffects")
public class PotionEffectsTrait
extends Trait {
    @Persist(nH=PotionEffect.class)
    private final Map<String, PotionEffect> persistent = new HashMap<String, PotionEffect>();
    private final List<PotionEffect> temporary = new ArrayList<PotionEffect>();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;

    public PotionEffectsTrait() {
        super($e$0);
    }

    public void addEffect(PotionEffect potionEffect) {
        this.temporary.add(potionEffect);
    }

    public void addPersistentEffect(String string, PotionEffect potionEffect) {
        this.persistent.put(string, potionEffect);
        if (this.npc.nv() && this.npc.jw().getType().isAlive()) {
            ((LivingEntity)this.npc.jw()).addPotionEffect(potionEffect);
        }
    }

    public Map<String, PotionEffect> getPersistentEffects() {
        return this.persistent;
    }

    @Override
    public void onSpawn() {
        if (!this.npc.jw().getType().isAlive()) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        for (PotionEffect potionEffect : this.persistent.values()) {
            livingEntity.addPotionEffect(potionEffect);
        }
    }

    public void removePersistentEffect(String string) {
        this.persistent.remove(string);
    }

    @Override
    public void run() {
        if (!this.npc.nv() || !this.npc.jw().getType().isAlive()) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)this.npc.jw();
        for (PotionEffect potionEffect : this.temporary) {
            livingEntity.addPotionEffect(potionEffect);
        }
        this.temporary.clear();
    }

    @Command(km={"npc"}, kv="potioneffect [add|remove|list] (--name [name] or -t for temporary) (--type [type]) (--duration [duration]) (--amplifier [amplifier]) (--icon [icon])", kn="", ks={"potioneffect"}, ko="it", kr=2, kq=2, fO="nexusnpc.npc.potioneffect")
    @Requirements(kQ=true, kP=true, kO=true)
    public static void potioneffect(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, ki={"add", "list", "remove"}) String string, @Flag(kL={"duration"}, kk="-1") Integer n2, @Flag(kL={"name"}) String string2, @Flag(kL={"amplifier"}, kk="1") Integer n3, @Flag(kL={"type"}) PotionEffectType potionEffectType, @Flag(kL={"icon"}, kk="false") Boolean bl2, @Flag(kL={"ambient"}, kk="false") Boolean bl3, @Flag(kL={"particles"}, kk="false") Boolean bl4) {
        PotionEffectsTrait potionEffectsTrait = nPC.l(PotionEffectsTrait.class);
        if (string.equals($e$1)) {
            if (potionEffectType == null) {
                throw new CommandUsageException();
            }
            if (string2 == null && !commandContext.a('t')) {
                throw new CommandUsageException();
            }
            if (commandContext.a('i')) {
                n2 = -1;
            }
            PotionEffect potionEffect = new PotionEffect(potionEffectType, n2.intValue(), n3.intValue(), bl3.booleanValue(), bl4.booleanValue(), bl2.booleanValue());
            if (commandContext.a('t')) {
                potionEffectsTrait.addEffect(potionEffect);
            } else {
                potionEffectsTrait.addPersistentEffect(string2, potionEffect);
            }
            Messaging.b(commandSender, $e$2, potionEffect);
        } else if (string.equals($e$3)) {
            StringBuilder stringBuilder = new StringBuilder();
            for (Map.Entry<String, PotionEffect> entry : potionEffectsTrait.getPersistentEffects().entrySet()) {
                stringBuilder.append($e$4 + entry.getKey() + $e$5 + entry.getValue());
            }
            Messaging.a(commandSender, stringBuilder.toString());
        } else {
            if (string2 == null) {
                throw new CommandUsageException();
            }
            potionEffectsTrait.removePersistentEffect(string2);
            Messaging.b(commandSender, $e$6, string2);
        }
    }

    static {
        $e$0 = nL.h("+sCfDoNpblKXueTH4w==", -1719848343);
        $e$1 = nL.h("6BN8", -1583804556);
        $e$2 = nL.h("F4XIV2H5sjQ8/tzh7L4vhsYzxCYrMz0g4IlPtAsM/JNSw/RkjHRT6DEeuyEoeZpd", 1162458954);
        $e$3 = nL.h("AGlbOw==", -1245637356);
        $e$4 = nL.h("y+I4bnu0", -878575821);
        $e$5 = nL.h("qH8=", 466228471);
        $e$6 = nL.h("z/QbiGlqZA1Q8ubJYDxy5XOuIC4PtVUUdNJCgqQKHEW9Qb0oxSAIUwhHWoWhGcr5ugw=", 2040478008);
    }
}

