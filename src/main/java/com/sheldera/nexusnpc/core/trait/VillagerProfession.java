package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.exception.NPCLoadException;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerProfessionEnum;
import org.bukkit.entity.Villager;
import org.bukkit.entity.ZombieVillager;
import org.bukkit.entity.Villager.Profession;

@TraitName("profession")
public class VillagerProfession extends Trait {
   private Profession profession = Profession.FARMER;
   private static boolean SUPPORT_ZOMBIE_VILLAGER = false;

   public VillagerProfession() {
      super($e$0);
   }

   public Profession getProfession() {
      return this.profession;
   }

   @Override
   public void load(DataKey var1) {
      try {
         OldEnumCompat$VillagerProfessionEnum var2 = OldEnumCompat$VillagerProfessionEnum.P(var1.getString(""));
         this.profession = (Profession)var2.oy();
         if ($e$1.equals(var2.name())) {
            this.profession = Profession.FARMER;
         }
      } catch (IllegalArgumentException var3) {
         throw new NPCLoadException($e$2);
      }
   }

   @Override
   public void onSpawn() {
      if (this.npc.nv()) {
         if (this.npc.jw() instanceof Villager) {
            ((Villager)this.npc.jw()).setProfession(this.profession);
         } else {
            if (SUPPORT_ZOMBIE_VILLAGER && this.npc.jw() instanceof ZombieVillager) {
               ((ZombieVillager)this.npc.jw()).setVillagerProfession(this.profession);
            }
         }
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.setString("", new OldEnumCompat$VillagerProfessionEnum(this.profession).name());
   }

   public void setProfession(Profession var1) {
      if ($e$1.equals(new OldEnumCompat$VillagerProfessionEnum(var1).name())) {
         var1 = Profession.FARMER;
      }

      this.profession = var1;
      this.onSpawn();
   }

   @Override
   public String toString() {
      return $e$3 + this.profession + $e$4;
   }

   static {
      try {
         Class.forName($e$5).getMethod($e$6, Profession.class);
         SUPPORT_ZOMBIE_VILLAGER = true;
      } catch (Throwable var1) {
         var1.printStackTrace();
      }
   }
}
