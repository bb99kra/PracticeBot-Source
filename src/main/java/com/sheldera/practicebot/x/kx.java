package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persistable;
import org.bukkit.command.CommandSender;

public interface kx extends Persistable {
   kw a(CommandSender var1, CommandContext var2);

   boolean iH();

   void onRemove();

   void bx(NPC var1);

   void q(boolean var1);
}
