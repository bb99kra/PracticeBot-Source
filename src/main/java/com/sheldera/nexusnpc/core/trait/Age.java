package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Tadpole;
import org.bukkit.entity.Zombie;

@TraitName("age")
public class Age extends Trait {
   @Persist
   private int age = 0;
   private Ageable ageable;
   @Persist
   private boolean locked = true;

   public Age() {
      super($e$0);
   }

   public void describe(CommandSender var1) {
      Messaging.b(var1, $e$1, this.npc.jx(), this.age, this.locked);
   }

   public int getAge() {
      return this.age;
   }

   private boolean isAgeable() {
      return this.ageable != null;
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof Ageable) {
         Ageable var1 = (Ageable)this.npc.jw();
         var1.setAge(this.age);
         var1.setAgeLock(this.locked);
         this.ageable = var1;
      } else {
         if (this.npc.jw() instanceof Zombie) {
            ((Zombie)this.npc.jw()).setBaby(this.age < 0);
         } else if (this.npc.nv() && this.npc.jw().getType().name().equals($e$2)) {
            ((Tadpole)this.npc.jw()).setAge(this.age);
         }

         this.ageable = null;
      }
   }

   @Override
   public void run() {
      if (!this.locked && this.isAgeable()) {
         this.age = this.ageable.getAge();
      }
   }

   public void setAge(int var1) {
      this.age = var1;
      this.onSpawn();
   }

   public void setLocked(boolean var1) {
      this.locked = var1;
      if (this.isAgeable()) {
         this.ageable.setAgeLock(var1);
      }
   }

   public boolean toggle() {
      this.locked = !this.locked;
      if (this.isAgeable()) {
         this.ageable.setAgeLock(this.locked);
      }

      return this.locked;
   }

   @Override
   public String toString() {
      return $e$3 + this.age + $e$4 + this.locked + $e$5;
   }
}
