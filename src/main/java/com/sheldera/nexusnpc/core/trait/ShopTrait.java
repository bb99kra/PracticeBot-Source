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
import org.bukkit.entity.Player;

@TraitName("shop")
public class ShopTrait extends Trait {
   @Persist
   public String rightClickShop;
   private jW shops;
   @Persist(
      nG = true
   )
   public final jj storage = new jj();

   public ShopTrait() {
      super($e$0);
   }

   public ShopTrait(jW var1) {
      this();
      this.shops = var1;
   }

   public ja getDefaultShop() {
      return this.shops.npcShops.computeIfAbsent(this.npc.iE().toString(), ja::new);
   }

   public ja getShop(String var1) {
      return this.shops.globalShops.computeIfAbsent(var1, ja::new);
   }

   @Override
   public void onRemove() {
      this.shops.a(this.getDefaultShop());
   }

   @TraitEventHandler
   public void onRightClick(NPCRightClickEvent var1) {
      if (this.rightClickShop != null && !this.rightClickShop.isEmpty()) {
         Player var2 = var1.kY();
         var1.y(true);
         String var3 = gw.SHOP_GLOBAL_VIEW_PERMISSION.asString();
         if (var3.isEmpty() || var2.hasPermission(var3)) {
            ja var4 = this.shops.globalShops.getOrDefault(this.rightClickShop, this.getDefaultShop());
            var4.a(this.storage, var2);
         }
      }
   }

   public void setDefaultShop(ja var1) {
      this.shops.npcShops.put(this.npc.iE().toString(), var1);
   }

   static {
      jO.a(jJ.class, $e$1, new jL());
      jO.a(jT.class, $e$2, new jV());
      jO.a(jM.class, $e$3, new jN());
      jO.a(jC.class, $e$4, new jE());
      jO.a(jH.class, $e$5, new jI());
      jO.a(jR.class, $e$6, new jS());
      jO.a(jF.class, $e$7, new jG());
   }
}
