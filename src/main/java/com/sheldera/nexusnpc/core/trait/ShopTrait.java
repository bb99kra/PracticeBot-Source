/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.jC;
import com.sheldera.practicebot.x.jE;
import com.sheldera.practicebot.x.jF;
import com.sheldera.practicebot.x.jG;
import com.sheldera.practicebot.x.jH;
import com.sheldera.practicebot.x.jI;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jL;
import com.sheldera.practicebot.x.jM;
import com.sheldera.practicebot.x.jN;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jR;
import com.sheldera.practicebot.x.jS;
import com.sheldera.practicebot.x.jT;
import com.sheldera.practicebot.x.jV;
import com.sheldera.practicebot.x.jW;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Player;

@TraitName(value="shop")
public class ShopTrait
extends Trait {
    @Persist
    public String rightClickShop;
    private jW shops;
    @Persist(nG=true)
    public final jj storage = new jj();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public ShopTrait() {
        super($e$0);
    }

    public ShopTrait(jW jW2) {
        this();
        this.shops = jW2;
    }

    public ja getDefaultShop() {
        return this.shops.npcShops.computeIfAbsent(this.npc.iE().toString(), ja::new);
    }

    public ja getShop(String string) {
        return this.shops.globalShops.computeIfAbsent(string, ja::new);
    }

    @Override
    public void onRemove() {
        this.shops.a(this.getDefaultShop());
    }

    @TraitEventHandler
    public void onRightClick(NPCRightClickEvent nPCRightClickEvent) {
        if (this.rightClickShop == null || this.rightClickShop.isEmpty()) {
            return;
        }
        Player player = nPCRightClickEvent.kY();
        nPCRightClickEvent.y(true);
        String string = gw.SHOP_GLOBAL_VIEW_PERMISSION.asString();
        if (!string.isEmpty() && !player.hasPermission(string)) {
            return;
        }
        ja ja2 = this.shops.globalShops.getOrDefault(this.rightClickShop, this.getDefaultShop());
        ja2.a(this.storage, player);
    }

    public void setDefaultShop(ja ja2) {
        this.shops.npcShops.put(this.npc.iE().toString(), ja2);
    }

    static {
        $e$0 = nL.h("7fqgQA==", 1849802411);
        $e$1 = nL.h("nIx8h08=", -1106465022);
        $e$2 = nL.h("QJb12KJBnA4IaGU=", -117606733);
        $e$3 = nL.h("EcrIkLM=", 1973568865);
        $e$4 = nL.h("2OsdeWJ11w==", 2050308531);
        $e$5 = nL.h("hjJ4M8B4H/dcJQ==", 1176789682);
        $e$6 = nL.h("djs8ZMA1rBrP", 306440455);
        $e$7 = nL.h("zJEg0RqGJpSv", 1040622683);
        jO.a(jJ.class, $e$1, new jL());
        jO.a(jT.class, $e$2, new jV());
        jO.a(jM.class, $e$3, new jN());
        jO.a(jC.class, $e$4, new jE());
        jO.a(jH.class, $e$5, new jI());
        jO.a(jR.class, $e$6, new jS());
        jO.a(jF.class, $e$7, new jG());
    }
}

