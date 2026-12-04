package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.text.Text;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import org.bukkit.entity.Player;

@Requirements(
   kQ = true,
   kP = true
)
public class gA {
   @Command(
      km = {"npc"},
      kv = "copier",
      kn = "",
      ks = {"copier"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.edit.copier"
   )
   public void a(CommandContext var1, Player var2, NPC var3) {
      gR.b(var2, new gQ(var2, var3));
   }

   @Command(
      km = {"npc"},
      kv = "equip",
      kn = "",
      ks = {"equip"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.edit.equip"
   )
   public void b(CommandContext var1, Player var2, NPC var3) {
      if (!var3.nv()) {
         throw new CommandException(aUy);
      } else {
         gR.b(var2, new gT(var2, var3));
      }
   }

   @Command(
      km = {"npc"},
      kv = "path",
      kn = "",
      ks = {"path"},
      kr = 1,
      ko = "*",
      fO = "nexusnpc.npc.edit.path"
   )
   @Requirements(
      kQ = true,
      kP = true
   )
   public void c(CommandContext var1, Player var2, NPC var3) {
      gR var4 = var3.l(Waypoints.class).getEditor(var2, var1);
      if (var4 != null) {
         if (var2.isConversing() && var1.ky() > 1) {
            var2.acceptConversationInput(var1.E(1));
         } else {
            gR.b(var2, var4);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "text",
      kn = "",
      ks = {"text"},
      kr = 1,
      fO = "nexusnpc.npc.edit.text"
   )
   public void d(CommandContext var1, Player var2, NPC var3) {
      if (var2.isConversing() && gR.r(var2) && var1.ky() > 1) {
         var2.acceptConversationInput(var1.E(1));
      } else {
         gR.b(var2, var3.l(Text.class).getEditor(var2));
      }
   }
}
