package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import org.bukkit.Color;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TextDisplay;
import org.bukkit.entity.TextDisplay.TextAlignment;

@TraitName("textdisplaytrait")
public class TextDisplayTrait extends Trait implements Cloneable {
   @Persist
   private TextAlignment alignment;
   @Persist
   private Color bgcolor;
   @Persist
   private Integer lineWidth;
   @Persist
   private Boolean seeThrough;
   @Persist
   private Boolean shadowed;
   @Persist
   private String text;

   public TextDisplayTrait() {
      super($e$0);
   }

   public TextDisplayTrait clone() {
      TextDisplayTrait var1 = new TextDisplayTrait();
      var1.alignment = this.alignment;
      var1.bgcolor = this.bgcolor;
      var1.lineWidth = this.lineWidth;
      var1.shadowed = this.shadowed;
      var1.seeThrough = this.seeThrough;
      var1.text = this.text;
      return var1;
   }

   public TextAlignment getAlignment() {
      return this.alignment;
   }

   public Color getBackgroundColor() {
      return this.bgcolor;
   }

   public Integer getLineWidth() {
      return this.lineWidth;
   }

   public String getText() {
      return this.text;
   }

   public Boolean isSeeThrough() {
      return this.seeThrough;
   }

   public Boolean isShadowed() {
      return this.shadowed;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof TextDisplay) {
         TextDisplay var1 = (TextDisplay)this.npc.jw();
         if (this.text != null) {
            lc.setTextDisplayComponent(var1, Messaging.G(this.text));
         }

         if (this.shadowed != null) {
            var1.setShadowed(this.shadowed);
         }

         if (this.seeThrough != null) {
            var1.setSeeThrough(this.seeThrough);
         }

         if (this.lineWidth != null) {
            var1.setLineWidth(this.lineWidth);
         }

         if (this.alignment != null) {
            var1.setAlignment(this.alignment);
         }

         if (this.bgcolor != null) {
            var1.setBackgroundColor(this.bgcolor);
         }
      }
   }

   public void setAlignment(TextAlignment var1) {
      this.alignment = var1;
   }

   public void setBackgroundColor(Color var1) {
      this.bgcolor = var1;
   }

   public void setLineWidth(Integer var1) {
      this.lineWidth = var1;
   }

   public void setSeeThrough(Boolean var1) {
      this.seeThrough = var1;
   }

   public void setShadowed(Boolean var1) {
      this.shadowed = var1;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   @Command(
      km = {"npc"},
      kv = "textdisplay --shadowed [true|false] --seethrough [true|false] --line_width [width] --text [text]",
      kn = "",
      ks = {"textdisplay"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.textdisplay"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.TEXT_DISPLAY}
   )
   public static void display(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"shadowed"}) Boolean var3,
      @Flag(kL = {"seethrough"}) Boolean var4,
      @Flag(kL = {"line_width"}) Integer var5,
      @Flag(kL = {"text"}) String var6,
      @Flag(kL = {"bgcolor"}) Color var7,
      @Flag(kL = {"alignment"}) TextAlignment var8
   ) {
      TextDisplayTrait var9 = var2.l(TextDisplayTrait.class);
      String var10 = "";
      if (var3 != null) {
         var9.setShadowed(var3);
      }

      if (var4 != null) {
         var9.setSeeThrough(var4);
      }

      if (var5 != null) {
         var9.setLineWidth(var5);
      }

      if (var8 != null) {
         var9.setAlignment(var8);
      }

      if (var7 != null) {
         var9.setBackgroundColor(var7);
      }

      if (var6 != null) {
         var9.setText(var6);
      }

      if (var2.nv()) {
         var9.onSpawn();
      }

      if (!var10.isEmpty()) {
         Messaging.a(var1, var10.trim());
      }
   }
}
