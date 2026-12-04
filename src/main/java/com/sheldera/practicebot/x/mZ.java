package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.entity.MobEntityController;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.entity.Slime;

public class mZ extends MobEntityController {
   public mZ() {
      super(na.class, EntityTypes.SLIME);
   }

   public Slime getBukkitEntity() {
      return (Slime)super.getBukkitEntity();
   }
}
