package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.iE;
import com.sheldera.practicebot.x.iF;
import com.sheldera.practicebot.x.iG;
import com.sheldera.practicebot.x.iH;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iJ;
import com.sheldera.practicebot.x.iK;
import com.sheldera.practicebot.x.iP;
import com.sheldera.practicebot.x.iQ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.joml.Vector3d;

@TraitName("hologramtrait")
public class HologramTrait extends Trait {
   private double baseHeight;
   private boolean customisedDefaultRenderer;
   private iI defaultRenderer;
   private double lastEntityBbHeight = 0.0;
   private Location lastLoc;
   private boolean lastNameplateVisible;
   @Persist
   private double lineHeight = -1.0;
   private final List<iH> lines = new ArrayList<>();
   private iH nameLine;
   public final NPCRegistry registry = NexusCoreAPI.ip();
   private int t;
   @Persist
   public int viewRange = -1;
   public static final Pattern ITEM_MATCHER = Pattern.compile(HologramTrait.$e$15);
   private static boolean SUPPORTS_DISPLAY = true;

   public HologramTrait() {
      super($e$0);
      if (gw.DEFAULT_HOLOGRAM_RENDERER_SETTINGS.asSection() != null) {
         this.defaultRenderer = this.createHologramRenderer();
         MemoryDataKey var1 = new MemoryDataKey();
         var1.b($e$1, gw.DEFAULT_HOLOGRAM_RENDERER_SETTINGS.asSection().getValues(true));
         PersistenceLoader.b(this.defaultRenderer, var1.z1($e$1));
      }
   }

   public void addLine(String var1) {
      this.lines.add(new iH(this, var1, true, -1, this.createHologramRenderer()));
      this.onDespawn();
   }

   public void addLine(String var1, iI var2) {
      this.lines.add(new iH(this, var1, var2));
      this.onDespawn();
   }

   public void addTemporaryLine(String var1, int var2) {
      this.lines.add(new iH(this, var1, false, var2, this.createHologramRenderer()));
      this.onDespawn();
   }

   public void addTemporaryLine(String var1, int var2, iI var3) {
      this.lines.add(new iH(this, var1, false, var2, var3));
      this.onDespawn();
   }

   public void clear() {
      for (iH var2 : this.lines) {
         var2.qs();
      }

      this.lines.clear();
   }

   private iI createHologramRenderer() {
      iI var1 = this.createRenderer(gw.DEFAULT_HOLOGRAM_RENDERER.asString());
      if (iJ.boK.getRegisteredListeners().length > 0) {
         iJ var2 = new iJ(this.npc, var1, false);
         Bukkit.getPluginManager().callEvent(var2);
         var1 = var2.qv();
      }

      return var1;
   }

   private iI createNameRenderer() {
      String var1 = SpigotUtil.oE()[1] >= 20 ? $e$2 : $e$3;
      iI var2 = this.createRenderer(var1);
      if (iJ.boK.getRegisteredListeners().length > 0) {
         iJ var3 = new iJ(this.npc, var2, true);
         Bukkit.getPluginManager().callEvent(var3);
         var2 = var3.qv();
      }

      return var2;
   }

   private iI createRenderer(String var1) {
      if (!SUPPORTS_DISPLAY) {
         var1 = SpigotUtil.oE()[1] <= 8 ? $e$3 : $e$4;
      } else if (SpigotUtil.oF() && $e$5.equalsIgnoreCase(var1)) {
         var1 = $e$6;
      }

      if (this.defaultRenderer != null) {
         return this.defaultRenderer.qr();
      } else {
         switch (var1) {
            case $e$4:
               return new iE();
            case $e$2:
               return new iG();
            case $e$5:
               return new iP();
            case $e$6:
               return new iQ();
            case $e$7:
               return new iK();
            default:
               return new iF();
         }
      }
   }

   private double getHeight(int var1) {
      double var2 = this.lastNameplateVisible ? 0.0 : -this.getLineHeight();

      for (int var4 = 0; var4 <= var1; var4++) {
         iH var5 = this.lines.get(var4);
         var2 += var5.boE + this.getLineHeight();
         if (var4 != var1) {
            var2 += var5.boF;
         }
      }

      return var2;
   }

   @Deprecated
   public Collection<Entity> getHologramEntities() {
      return this.lines.stream().flatMap(var0 -> var0.boH.qt().stream()).collect(Collectors.toList());
   }

   public Collection<iI> getHologramRenderers() {
      return this.lines.stream().map(var0 -> var0.boH).collect(Collectors.toList());
   }

   public double getLineHeight() {
      return this.lineHeight == -1.0 ? gw.DEFAULT_NPC_HOLOGRAM_LINE_HEIGHT.asDouble() : this.lineHeight;
   }

   public List<String> getLines() {
      return Lists.transform(this.lines, var0 -> var0.text);
   }

   @Deprecated
   public Entity getNameEntity() {
      return this.nameLine != null && this.nameLine.boH.qt().size() != 0 ? this.nameLine.boH.qt().iterator().next() : null;
   }

   public iI getNameRenderer() {
      return this.nameLine == null ? null : this.nameLine.boH;
   }

   public iI getTemplateRenderer() {
      this.customisedDefaultRenderer = true;
      return this.defaultRenderer == null ? (this.defaultRenderer = new iP()) : this.defaultRenderer;
   }

   public int getViewRange() {
      return this.viewRange;
   }

   public void insertLine(int var1, String var2) {
      this.lines.add(var1, new iH(this, var2, true, -1, this.createHologramRenderer()));
      this.onDespawn();
   }

   private boolean isVisible(Entity var1) {
      return !(var1 instanceof LivingEntity var2 && (!var2.isVisibleByDefault() || var2.getPotionEffect(PotionEffectType.INVISIBILITY) != null));
   }

   @Override
   public void load(DataKey var1) {
      this.clear();
      if (!var1.getString($e$8, "").isEmpty()) {
         this.customisedDefaultRenderer = true;
         this.defaultRenderer = null;
         this.defaultRenderer = PersistenceLoader.b(this.createRenderer(var1.getString($e$8)), var1.z1($e$9));
      }

      for (DataKey var3 : var1.z1($e$a).ok()) {
         iH var4 = new iH(this, var3.A($e$b) ? var3.getString($e$b) : var3.getString(""), true, -1, this.createHologramRenderer());
         var4.boF = var3.A($e$c) ? var3.getDouble($e$c) : 0.0;
         var4.boE = var3.A($e$d) ? var3.getDouble($e$d) : 0.0;
         if (var3.A($e$1)) {
            PersistenceLoader.b(var4.boH, var3.z1($e$1));
         }

         this.lines.add(var4);
      }
   }

   @Override
   public void onDespawn() {
      for (iH var2 : this.lines) {
         var2.qs();
      }

      if (this.nameLine != null) {
         this.nameLine.qs();
         this.nameLine = null;
      }
   }

   @Override
   public void onRemove() {
      this.onDespawn();
   }

   public boolean onSeenByPlayer(Player var1) {
      return !this.npc.nv() ? false : this.isVisible(this.npc.jw()) && var1.canSee(this.npc.jw());
   }

   @Override
   public void onSpawn() {
      if (this.npc.nv()) {
         this.baseHeight = lc.p(this.npc.jw());
         this.lastNameplateVisible = Boolean.parseBoolean(this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true).toString());
      }
   }

   public void removeLine(int var1) {
      if (var1 >= 0 && var1 < this.lines.size()) {
         this.lines.remove(var1).qs();
      }
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.isVisible(this.npc.jw())) {
         boolean var1 = Boolean.parseBoolean(this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true).toString());
         if (this.npc.ne()) {
            if (this.nameLine != null && !var1) {
               this.nameLine.qs();
               this.nameLine = null;
            } else if (this.nameLine == null && var1) {
               this.nameLine = new iH(this, this.npc.nc(), this.createNameRenderer());
            }
         }

         Location var2 = this.npc.jw().getLocation();
         boolean var3 = gw.HOLOGRAM_ALWAYS_UPDATE_POSITION.asBoolean()
            || this.lastLoc == null
            || this.lastLoc.getWorld() != var2.getWorld()
            || this.lastNameplateVisible != var1
            || Math.abs(this.lastEntityBbHeight - lc.p(this.npc.jw())) >= 0.05
            || this.lastLoc.distance(var2) >= 0.001;
         boolean var4 = false;
         Vector3d var5 = new Vector3d(0.0, 0.0, 0.0);
         if (this.t++ >= gw.HOLOGRAM_UPDATE_RATE.asTicks() + lp.sW().nextInt(3)) {
            this.t = 0;
            var4 = true;
         }

         this.lastNameplateVisible = var1;
         if (var3) {
            this.lastLoc = var2.clone();
            this.lastEntityBbHeight = lc.p(this.npc.jw());
         }

         if (this.nameLine != null) {
            if (var4) {
               this.nameLine.setText(this.npc.nc());
            }

            if (var3 || this.nameLine.boH.qt().size() == 0) {
               this.nameLine.a(var5);
               this.nameLine.boH.qt().forEach(var1x -> lc.setSneaking(var1x, lc.isSneaking(this.npc.jw())));
            }
         }

         for (int var6 = 0; var6 < this.lines.size(); var6++) {
            iH var7 = this.lines.get(var6);
            if (var7.ticks > 0 && --var7.ticks == 0) {
               this.lines.remove(var6--).qs();
            } else {
               if (var3 || var7.boH.qt().size() == 0) {
                  var5.y = this.getHeight(var6);
                  var7.a(var5);
               }

               if (var4) {
                  var7.setText(var7.text);
               }
            }
         }
      } else {
         this.onDespawn();
      }
   }

   @Override
   public void save(DataKey var1) {
      var1.B($e$9);
      if (this.defaultRenderer != null && this.customisedDefaultRenderer) {
         var1.setString(
            $e$8, this.defaultRenderer instanceof iP ? $e$5 : (this.defaultRenderer instanceof iE ? $e$4 : (this.defaultRenderer instanceof iK ? $e$7 : ""))
         );
         PersistenceLoader.a(this.defaultRenderer, var1.z1($e$9));
      }

      var1.B($e$a);
      int var2 = 0;

      for (iH var4 : this.lines) {
         if (var4.boG) {
            PersistenceLoader.a(var4.boH, var1.z1($e$e + var2 + $e$f));
            var1.setString($e$e + var2 + $e$10, var4.text);
            var1.setDouble($e$e + var2 + $e$11, var4.boF);
            var1.setDouble($e$e + var2 + $e$12, var4.boE);
            var2++;
         }
      }
   }

   public void setLine(int var1, String var2) {
      if (var1 == this.lines.size()) {
         this.addLine(var2);
      } else {
         this.lines.get(var1).setText(var2);
      }
   }

   public void setLineHeight(double var1) {
      this.lineHeight = var1;
      this.onDespawn();
   }

   public void setMargin(int var1, String var2, double var3) {
      if (var2.equalsIgnoreCase($e$13)) {
         this.lines.get(var1).boF = var3;
      } else if (var2.equalsIgnoreCase($e$14)) {
         this.lines.get(var1).boE = var3;
      }

      this.onDespawn();
   }

   public void setViewRange(int var1) {
      this.viewRange = var1;
      this.onDespawn();
   }

   static {
      try {
         Class.forName($e$16);
      } catch (ClassNotFoundException var1) {
         SUPPORTS_DISPLAY = false;
      }
   }
}
