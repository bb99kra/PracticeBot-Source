package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public interface jP {
   boolean f(HumanEntity var1);

   InventoryMenuPage a(jO var1, Consumer<jO> var2);

   ItemStack a(jO var1);

   boolean b(jO var1);
}
