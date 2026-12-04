package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

public class oa implements NMSHelper {
   public oa(PracticeBotPlugin var1) {
   }

   @Override
   public OfflinePlayer a(BlockCommandSender var1) {
      return null;
   }

   @Override
   public String a(SkullMeta var1) {
      return null;
   }

   @Override
   public SpigotUtil$InventoryViewAPI a(Player var1, Inventory var2, String var3) {
      throw new UnsupportedOperationException(csW);
   }

   @Override
   public void a(String var1, SkullMeta var2) {
   }

   @Override
   public void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3) {
      throw new UnsupportedOperationException(csW);
   }
}
