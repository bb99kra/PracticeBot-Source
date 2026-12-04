package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Registry;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.TextDisplay;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iQ extends iP {
   @Override
   public iI qr() {
      iQ var1 = new iQ();
      var1.dt = this.dt.clone();
      var1.tdt = this.tdt.clone();
      return var1;
   }

   @Override
   public void a(NPC var1, Vector3d var2) {
      TextDisplay var3 = (TextDisplay)this.boT.jw();
      if (SpigotUtil.oE()[1] >= 21 && var1.jw() instanceof LivingEntity) {
         AttributeInstance var4 = ((LivingEntity)var1.jw()).getAttribute(SpigotUtil.a(Registry.ATTRIBUTE, bpc, bpd));
         Float var5 = var4 == null ? null : (float)var4.getValue();
         if (var4 != null && var3.getTransformation().getScale().distance(var5, var5, var5) > 0.01) {
            Transformation var6 = var3.getTransformation();
            var6.getScale().set(var4.getValue());
            var3.setTransformation(var6);
         }
      }

      Transformation var7 = var3.getTransformation();
      var7.getTranslation().y = (float)var2.y + 0.2F;
      var3.setTransformation(var7);
      if (this.boT.jw().getVehicle() == null) {
         lc.mount(var1.jw(), this.boT.jw());
      }
   }
}
