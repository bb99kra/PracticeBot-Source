package com.sheldera.practicebot.x;

import java.util.function.Consumer;
import org.bukkit.entity.Player;

public interface kV extends Runnable {
   void link(Player var1);

   void unlink(Player var1);

   void unlinkAll(Consumer<Player> var1);
}
