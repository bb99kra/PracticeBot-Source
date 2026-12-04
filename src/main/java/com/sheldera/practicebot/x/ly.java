package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.entity.MobEntityController;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.entity.Slime;

public class ly extends MobEntityController {
   public ly() {
      super(lz.class, EntityTypes.bp);
   }

   public Slime getBukkitEntity() {
      return (Slime)super.getBukkitEntity();
   }
}
