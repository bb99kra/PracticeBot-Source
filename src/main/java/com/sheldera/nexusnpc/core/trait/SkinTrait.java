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
import java.util.Objects;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

@TraitName("skintrait")
public class SkinTrait extends Trait {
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

   public SkinTrait() {
      super($e$0);
   }

   public void applyTextureInternal(String var1, String var2) {
      this.textureRaw = var2;
      this.signature = var1;
   }

   private boolean checkPlaceholder() {
      if (this.body == null && this.skinName != null) {
         String var1 = ChatColor.stripColor(Placeholders.a(this.skinName, null, this.npc).toLowerCase());
         if (!var1.equalsIgnoreCase(this.skinName) && !var1.equalsIgnoreCase(this.filledPlaceholder)) {
            this.filledPlaceholder = var1;
            Messaging.d($e$1, var1, $e$2, this.skinName);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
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
      return this.filledPlaceholder != null && this.skinName != null
         ? this.filledPlaceholder
         : (this.skinName == null ? this.skinName : this.skinName.toLowerCase());
   }

   public String getTexture() {
      return this.textureRaw;
   }

   private void onSkinChange(boolean var1) {
      if (this.npc.getCosmeticEntity() instanceof hZ) {
         ((hZ)this.npc.getCosmeticEntity()).getSkinTracker().ah(var1);
      }
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof hZ && this.body != null) {
         ((hZ)this.npc.getCosmeticEntity()).setSkinPatch(this.modelType, this.body, this.cape, this.elytra);
      }
   }

   @Override
   public void run() {
      if (this.timer-- <= 0) {
         this.timer = gw.PLACEHOLDER_SKIN_UPDATE_FREQUENCY.asTicks();
         if (this.checkPlaceholder()) {
            this.onSkinChange(true);
         }
      }
   }

   public void setFetchDefaultSkin(boolean var1) {
      this.fetchDefaultSkin = var1;
   }

   public void setShouldUpdateSkins(boolean var1) {
      this.updateSkins = var1;
   }

   public void setSkinName(String var1) {
      this.setSkinName(var1, false);
   }

   public void setSkinName(String var1, boolean var2) {
      Objects.requireNonNull(var1);
      this.setSkinNameInternal(var1);
      this.onSkinChange(var2);
   }

   private void setSkinNameInternal(String var1) {
      this.skinName = ChatColor.stripColor(var1);
   }

   public void setSkinPatch(ib var1, NamespacedKey var2, NamespacedKey var3, NamespacedKey var4) {
      this.body = var2;
      this.cape = var3;
      this.elytra = var4;
      this.modelType = var1;
      this.onSpawn();
   }

   public void setSkinPersistent(Player var1) {
      ln var2 = ln.aw(lc.getProfile(var1));
      this.setSkinPersistent(var2.bMz, var2.bMA, var2.bMB);
   }

   public void setSkinPersistent(String var1, String var2, String var3) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      Objects.requireNonNull(var3);
      this.setSkinNameInternal(var1);
      String var4 = new String(BaseEncoding.base64().decode(var3), Charsets.UTF_8);
      if (!var4.contains($e$3)) {
         throw new IllegalArgumentException($e$4);
      } else {
         this.signature = var2;
         this.textureRaw = var3;
         this.updateSkins = false;
         this.npc.mU().f($e$5, var1.toLowerCase());
         this.onSkinChange(false);
      }
   }

   public boolean shouldUpdateSkins() {
      return this.updateSkins;
   }
}
