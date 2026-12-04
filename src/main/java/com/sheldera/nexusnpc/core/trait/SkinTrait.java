/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.io.BaseEncoding
 *  org.bukkit.ChatColor
 *  org.bukkit.NamespacedKey
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.base.Charsets;
import com.google.common.io.BaseEncoding;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.ib;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ln;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

@TraitName(value="skintrait")
public class SkinTrait
extends Trait {
    @Persist
    private NamespacedKey body;
    @Persist
    private NamespacedKey cape;
    @Persist
    private NamespacedKey elytra;
    @Persist
    private boolean fetchDefaultSkin = gw.NPC_SKIN_FETCH_DEFAULT.asBoolean();
    private String filledPlaceholder;
    @Persist
    private ib modelType = ib.WIDE;
    @Persist
    private String signature;
    @Persist
    private String skinName;
    @Persist
    private String textureRaw;
    private int timer;
    @Persist
    private boolean updateSkins = gw.NPC_SKIN_USE_LATEST.asBoolean();
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public SkinTrait() {
        super($e$0);
    }

    public void applyTextureInternal(String string, String string2) {
        this.textureRaw = string2;
        this.signature = string;
    }

    private boolean checkPlaceholder() {
        if (this.body != null || this.skinName == null) {
            return false;
        }
        String string = ChatColor.stripColor((String)Placeholders.a(this.skinName, null, this.npc).toLowerCase());
        if (!string.equalsIgnoreCase(this.skinName) && !string.equalsIgnoreCase(this.filledPlaceholder)) {
            this.filledPlaceholder = string;
            Messaging.d($e$1, string, $e$2, this.skinName);
            return true;
        }
        return false;
    }

    public void clearTexture() {
        this.textureRaw = null;
        this.signature = null;
        this.skinName = null;
        this.body = null;
        this.cape = null;
        this.elytra = null;
        this.modelType = ib.WIDE;
    }

    public boolean fetchDefaultSkin() {
        return this.fetchDefaultSkin;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getSkinName() {
        return this.filledPlaceholder != null && this.skinName != null ? this.filledPlaceholder : (this.skinName == null ? this.skinName : this.skinName.toLowerCase());
    }

    public String getTexture() {
        return this.textureRaw;
    }

    private void onSkinChange(boolean bl2) {
        if (!(this.npc.getCosmeticEntity() instanceof hZ)) {
            return;
        }
        ((hZ)this.npc.getCosmeticEntity()).getSkinTracker().ah(bl2);
    }

    @Override
    public void onSpawn() {
        if (this.npc.getCosmeticEntity() instanceof hZ && this.body != null) {
            ((hZ)this.npc.getCosmeticEntity()).setSkinPatch(this.modelType, this.body, this.cape, this.elytra);
        }
    }

    @Override
    public void run() {
        if (this.timer-- > 0) {
            return;
        }
        this.timer = gw.PLACEHOLDER_SKIN_UPDATE_FREQUENCY.asTicks();
        if (this.checkPlaceholder()) {
            this.onSkinChange(true);
        }
    }

    public void setFetchDefaultSkin(boolean bl2) {
        this.fetchDefaultSkin = bl2;
    }

    public void setShouldUpdateSkins(boolean bl2) {
        this.updateSkins = bl2;
    }

    public void setSkinName(String string) {
        this.setSkinName(string, false);
    }

    public void setSkinName(String string, boolean bl2) {
        Objects.requireNonNull(string);
        this.setSkinNameInternal(string);
        this.onSkinChange(bl2);
    }

    private void setSkinNameInternal(String string) {
        this.skinName = ChatColor.stripColor((String)string);
    }

    public void setSkinPatch(ib ib2, NamespacedKey namespacedKey, NamespacedKey namespacedKey2, NamespacedKey namespacedKey3) {
        this.body = namespacedKey;
        this.cape = namespacedKey2;
        this.elytra = namespacedKey3;
        this.modelType = ib2;
        this.onSpawn();
    }

    public void setSkinPersistent(Player player) {
        ln ln2 = ln.aw(lc.getProfile(player));
        this.setSkinPersistent(ln2.bMz, ln2.bMA, ln2.bMB);
    }

    public void setSkinPersistent(String string, String string2, String string3) {
        Objects.requireNonNull(string);
        Objects.requireNonNull(string2);
        Objects.requireNonNull(string3);
        this.setSkinNameInternal(string);
        String string4 = new String(BaseEncoding.base64().decode((CharSequence)string3), Charsets.UTF_8);
        if (!string4.contains($e$3)) {
            throw new IllegalArgumentException($e$4);
        }
        this.signature = string2;
        this.textureRaw = string3;
        this.updateSkins = false;
        this.npc.mU().f($e$5, string.toLowerCase());
        this.onSkinChange(false);
    }

    public boolean shouldUpdateSkins() {
        return this.updateSkins;
    }

    static {
        $e$0 = nL.h("0yMGkDWlm2FU", -535799365);
        $e$1 = nL.h("L5tKbpri0EItYpIwnLeXpXz325Zua8M=", -311342329);
        $e$2 = nL.h("yI6gBA==", 2118590058);
        $e$3 = nL.h("IhbTseuKU7c=", 672120804);
        $e$4 = nL.h("JovwbaLdS050pu2TQNXFlSs+lhk=", 1776729974);
        $e$5 = nL.h("vScYxTt+o6h/rLCTxP4ATmSdQzOZ", 1711656788);
    }
}

