/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Axolotl
 *  org.bukkit.entity.Axolotl$Variant
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Axolotl;
import org.bukkit.entity.EntityType;

@TraitName(value="axolotltrait")
public class AxolotlTrait
extends Trait {
    @Persist
    private boolean playingDead = false;
    @Persist
    private Axolotl.Variant variant = null;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public AxolotlTrait() {
        super($e$0);
    }

    public Axolotl.Variant getVariant() {
        return this.variant;
    }

    public boolean isPlayingDead() {
        return this.playingDead;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Axolotl) {
            Axolotl axolotl = (Axolotl)this.npc.getCosmeticEntity();
            if (this.variant != null) {
                axolotl.setVariant(this.variant);
            }
            axolotl.setPlayingDead(this.playingDead);
        }
    }

    public void setPlayingDead(boolean bl2) {
        this.playingDead = bl2;
    }

    public void setVariant(Axolotl.Variant variant) {
        this.variant = variant;
    }

    @Command(km={"npc"}, kv="axolotl (-d) (--variant variant)", kn="", ks={"axolotl"}, kr=1, kq=1, ko="d", fO="nexusnpc.npc.axolotl")
    @Requirements(kQ=true, kP=true, kM={EntityType.AXOLOTL})
    public static void axolotl(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"variant"}) Axolotl.Variant variant) {
        AxolotlTrait axolotlTrait = nPC.l(AxolotlTrait.class);
        String string = "";
        if (commandContext.bz($e$1)) {
            if (variant == null) {
                throw new CommandException($e$2, lp.h(Axolotl.Variant.values()));
            }
            axolotlTrait.setVariant(variant);
            string = string + ' ' + Messaging.c($e$3, commandContext.bv($e$1));
        }
        if (commandContext.a('d')) {
            axolotlTrait.setPlayingDead(!axolotlTrait.isPlayingDead());
            string = string + ' ' + (axolotlTrait.isPlayingDead() ? Messaging.c($e$4, nPC.jx()) : Messaging.c($e$5, nPC.jx()));
        }
        if (string.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.a(commandSender, string.trim());
    }

    static {
        $e$0 = nL.h("RLlMgIE/dkFMHr4B", -1061775881);
        $e$1 = nL.h("s2GyUmSAyw==", 1876785653);
        $e$2 = nL.h("qp7WMotFjgJusGqQI7cFsnvs2BU5CZbLVnfX42bvv19OeenH3XHTCSBikLyC", 461123827);
        $e$3 = nL.h("mObNt3PIwAb6GRDexh3w/igXoqUXRnHwke+omsazOVV2JIDy4yUyoQI=", -826449736);
        $e$4 = nL.h("X1bQDy1zuO35/6m5BhYiTMnbwjolqrxUa6pzHbnyOgixafSN2Yu2HURi", -225327652);
        $e$5 = nL.h("NjvJhdRFNeuM4HEBz7ekC4lRufEGKeflb5Y6Wx9B8YYRlmtuuPCTs/El6q3nFCm0Z74=", 685663833);
    }
}

