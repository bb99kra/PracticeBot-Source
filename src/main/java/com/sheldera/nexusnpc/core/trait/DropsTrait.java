package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.event.NPCDeathEvent;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iB;
import com.sheldera.practicebot.x.iC;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bukkit.entity.Player;

@TraitName("dropstrait")
public class DropsTrait extends Trait {
   @Persist(
      nG = true
   )
   public List<iC> drops = new ArrayList<>();

   public DropsTrait() {
      super($e$0);
   }

   public void displayEditor(Player var1) {
      InventoryMenu.c(new iB(this)).c(var1);
   }

   @TraitEventHandler
   public void onNPCDeath(NPCDeathEvent var1) {
      Random var2 = lp.sW();

      for (iC var4 : this.drops) {
         if (var2.nextDouble() < var4.chance) {
            var1.lm().add(var4.drop.clone());
         }
      }
   }
}
