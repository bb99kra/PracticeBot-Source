package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.versioned.DisplayTrait;
import com.sheldera.nexusnpc.core.trait.versioned.TextDisplayTrait;
import org.bukkit.Registry;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.TextDisplay;
import org.bukkit.entity.Display.Billboard;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.Transformation;
import org.joml.Vector3d;

public class iP extends iN {
   @Persist(
      value = "",
      nG = true
   )
   DisplayTrait dt = new DisplayTrait();
   @Persist(
      value = "",
      nG = true
   )
   TextDisplayTrait tdt = new TextDisplayTrait();

   public iP() {
      this.dt.setBillboard(Billboard.CENTER);
      this.dt.setInterpolationDelay(0);
      this.dt.setInterpolationDuration(0);
      this.tdt.setSeeThrough(true);
   }

   @Override
   public iI qr() {
      iP var1 = new iP();
      var1.dt = this.dt.clone();
      var1.tdt = this.tdt.clone();
      return var1;
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      NPC var4 = this.qy().a(EntityType.TEXT_DISPLAY, "");
      var4.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, false);
      var4.mU().b(NPC$Metadata.TEXT_DISPLAY_COMPONENT, Messaging.G(var2));
      var4.a(this.dt.clone());
      var4.a(this.tdt.clone());
      return var4;
   }

   @Override
   protected void bv(NPC var1) {
      this.dt = var1.l(DisplayTrait.class).clone();
      this.tdt = var1.l(TextDisplayTrait.class).clone();
   }

   @Override
   public void a(NPC var1, Vector3d var2) {
      TextDisplay var3 = (TextDisplay)this.boT.jw();
      if (SpigotUtil.oE()[1] >= 21 && var1.jw() instanceof LivingEntity) {
         AttributeInstance var4 = ((LivingEntity)var1.jw()).getAttribute(SpigotUtil.a(Registry.ATTRIBUTE, bpa, bpb));
         Float var5 = var4 == null ? null : (float)var4.getValue();
         if (var4 != null && var3.getTransformation().getScale().distance(var5, var5, var5) > 0.01) {
            Transformation var6 = var3.getTransformation();
            var6.getScale().set(var4.getValue());
            var3.setTransformation(var6);
         }
      }

      SpigotUtil.b(this.boT.jw(), var1.jw().getLocation().clone().add(var2.x, var2.y + lc.p(var1.jw()) + 0.2F, var2.z), TeleportCause.PLUGIN);
   }

   @Override
   public void k(NPC var1, String var2) {
      this.text = var2;
      if (this.boT != null) {
         this.boT.mU().b(NPC$Metadata.TEXT_DISPLAY_COMPONENT, Messaging.G(Placeholders.a(this.text, null, var1)));
      }
   }
}
