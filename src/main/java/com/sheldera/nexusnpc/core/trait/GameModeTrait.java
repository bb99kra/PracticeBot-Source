package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

@TraitName("gamemodetrait")
public class GameModeTrait extends Trait {
   @Persist
   private GameMode mode;

   public GameModeTrait() {
      super($e$0);
   }

   public GameMode getGameMode() {
      return this.mode;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.jw() instanceof Player && this.mode != null) {
         ((Player)this.npc.jw()).setGameMode(this.mode);
      }
   }

   public void setGameMode(GameMode var1) {
      this.mode = var1;
   }
}
