/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.nL;
import java.util.EnumSet;

@TraitName(value="skinlayers")
public class SkinLayers
extends Trait {
    @Persist(value="cape")
    private boolean cape = true;
    @Persist(value="hat")
    private boolean hat = true;
    @Persist(value="jacket")
    private boolean jacket = true;
    @Persist(value="left-pants")
    private boolean leftPants = true;
    @Persist(value="left-sleeve")
    private boolean leftSleeve = true;
    @Persist(value="right-pants")
    private boolean rightPants = true;
    @Persist(value="right-sleeve")
    private boolean rightSleeve = true;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;

    public SkinLayers() {
        super($e$0);
    }

    public SkinLayers hide() {
        this.cape = false;
        this.hat = false;
        this.jacket = false;
        this.leftSleeve = false;
        this.rightSleeve = false;
        this.leftPants = false;
        this.rightPants = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideCape() {
        this.cape = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideHat() {
        this.hat = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideJacket() {
        this.jacket = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideLeftPants() {
        this.leftPants = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideLeftSleeve() {
        this.leftSleeve = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hidePants() {
        this.leftPants = false;
        this.rightPants = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideRightPants() {
        this.rightPants = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideRightSleeve() {
        this.rightSleeve = false;
        this.setFlags();
        return this;
    }

    public SkinLayers hideSleeves() {
        this.leftSleeve = false;
        this.rightSleeve = false;
        this.setFlags();
        return this;
    }

    public boolean isVisible(jo jo2) {
        switch (jo2.ordinal()) {
            case 0: {
                return this.cape;
            }
            case 2: {
                return this.jacket;
            }
            case 4: {
                return this.leftSleeve;
            }
            case 6: {
                return this.rightSleeve;
            }
            case 3: {
                return this.leftPants;
            }
            case 5: {
                return this.rightPants;
            }
            case 1: {
                return this.hat;
            }
        }
        return false;
    }

    @Override
    public void onAttach() {
        this.setFlags();
    }

    @Override
    public void onSpawn() {
        this.setFlags();
    }

    private void setFlags() {
        if (!(this.npc.jw() instanceof hZ)) {
            return;
        }
        hZ hZ2 = (hZ)this.npc.jw();
        EnumSet<jo> enumSet = EnumSet.noneOf(jo.class);
        for (jo jo2 : jo.values()) {
            if (!this.isVisible(jo2)) continue;
            enumSet.add(jo2);
        }
        hZ2.d(enumSet);
    }

    public SkinLayers setVisible(jo jo2, boolean bl2) {
        switch (jo2.ordinal()) {
            case 0: {
                this.cape = bl2;
                break;
            }
            case 2: {
                this.jacket = bl2;
                break;
            }
            case 4: {
                this.leftSleeve = bl2;
                break;
            }
            case 6: {
                this.rightSleeve = bl2;
                break;
            }
            case 3: {
                this.leftPants = bl2;
                break;
            }
            case 5: {
                this.rightPants = bl2;
                break;
            }
            case 1: {
                this.hat = bl2;
            }
        }
        this.setFlags();
        return this;
    }

    public SkinLayers show() {
        this.cape = true;
        this.hat = true;
        this.jacket = true;
        this.leftSleeve = true;
        this.rightSleeve = true;
        this.leftPants = true;
        this.rightPants = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showCape() {
        this.cape = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showHat() {
        this.hat = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showJacket() {
        this.jacket = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showLeftPants() {
        this.leftPants = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showLeftSleeve() {
        this.leftSleeve = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showPants() {
        this.leftPants = true;
        this.rightPants = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showRightPants() {
        this.rightPants = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showRightSleeve() {
        this.rightSleeve = true;
        this.setFlags();
        return this;
    }

    public SkinLayers showSleeves() {
        this.leftSleeve = true;
        this.rightSleeve = true;
        this.setFlags();
        return this;
    }

    public String toString() {
        return $e$1 + this.cape + $e$2 + this.hat + $e$3 + this.jacket + $e$4 + this.leftSleeve + $e$5 + this.rightSleeve + $e$6 + this.leftPants + $e$7 + this.rightPants + $e$8;
    }

    static {
        $e$0 = nL.h("NAVI0nWz8Hvo+A==", 227433553);
        $e$1 = nL.h("BFvEM1iAq+mqzeStDjuLBg==", -821182407);
        $e$2 = nL.h("kbZlrdlm", 1818672032);
        $e$3 = nL.h("QyM0foaaDPo7", 238371379);
        $e$4 = nL.h("LgY+KttMgQz4/PdlwQ==", 1879735313);
        $e$5 = nL.h("bw6brST59He5t7MIj28=", -831413348);
        $e$6 = nL.h("6By/KJ4Ce4hp1wjs", 1272873386);
        $e$7 = nL.h("N9f7d5AcKKIUYdjMBQ==", -1899016031);
        $e$8 = nL.h("kg==", 1401665851);
    }
}

