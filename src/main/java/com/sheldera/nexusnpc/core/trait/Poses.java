package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Paginator;
import com.sheldera.practicebot.x.lm;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

@TraitName("poses")
public class Poses extends Trait {
   @Persist
   private String defaultPose;
   private final Map<String, lm> poses = new HashMap<>();

   public Poses() {
      super($e$0);
   }

   public boolean addPose(String var1, Location var2) {
      return this.addPose(var1, var2, false);
   }

   public boolean addPose(String var1, Location var2, boolean var3) {
      var1 = var1.toLowerCase();
      lm var4 = new lm(var1, var2.getPitch(), var2.getYaw());
      if (this.poses.containsKey(var1)) {
         return false;
      } else {
         this.poses.put(var1, var4);
         if (var3) {
            this.defaultPose = var1;
         }

         return true;
      }
   }

   private void assumePose(float var1, float var2) {
      if (!this.npc.nv()) {
         this.npc.a(this.npc.nr(), SpawnReason.COMMAND);
      }

      this.npc.l(RotationTrait.class).getPhysicalSession().a(var1, var2);
   }

   public void assumePose(Location var1) {
      this.assumePose(var1.getYaw(), var1.getPitch());
   }

   public void assumePose(String var1) {
      if (var1 != null) {
         lm var2 = this.poses.get(var1.toLowerCase());
         this.assumePose(var2.sV(), var2.qA());
      }
   }

   public void describe(CommandSender var1, int var2) {
      Paginator var3 = new Paginator().S($e$1).ae(var1 instanceof ConsoleCommandSender);
      var3.addLine($e$2);
      int var4 = 0;

      for (lm var6 : this.poses.values()) {
         String var7 = $e$3 + var4 + $e$4 + var6.jx() + $e$5 + var6.qA() + $e$6 + var6.sV();
         var3.addLine(var7);
         var4++;
      }

      if (!var3.sendPage(var1, var2)) {
         throw new CommandException($e$7, var2);
      }
   }

   public lm getPose(String var1) {
      return var1 == null ? null : this.poses.get(var1.toLowerCase());
   }

   public boolean hasPose(String var1) {
      return var1 == null ? false : this.poses.containsKey(var1.toLowerCase());
   }

   @Override
   public void load(DataKey var1) {
      this.poses.clear();

      for (DataKey var3 : var1.z1($e$8).ok()) {
         try {
            String[] var4 = var3.getString("").split($e$9);
            this.poses.put(var4[0].toLowerCase(), new lm(var4[0], Float.parseFloat(var4[1]), Float.parseFloat(var4[2])));
         } catch (NumberFormatException var5) {
            Messaging.a($e$a, var3.name(), var5.getMessage());
         }
      }
   }

   public boolean removePose(String var1) {
      return var1 == null ? false : this.poses.remove(var1.toLowerCase()) != null;
   }

   @Override
   public void run() {
      if (this.hasPose(this.defaultPose) && !this.npc.jn().isNavigating()) {
         if (this.npc.o(LookClose.class)) {
            LookClose var1 = this.npc.l(LookClose.class);
            if (var1.isEnabled() && var1.canSeeTarget()) {
               return;
            }
         }

         this.assumePose(this.defaultPose);
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.B($e$8);
      int var2 = 0;

      for (lm var4 : this.poses.values()) {
         var1.setString($e$b + var2, var4.sB());
         var2++;
      }
   }

   public void setDefaultPose(String var1) {
      this.defaultPose = var1;
   }
}
