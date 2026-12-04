package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.trait.TraitInfo;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.uc;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.ue;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uh;
import com.sheldera.practicebot.x.un;
import com.sheldera.practicebot.x.uo;
import com.sheldera.practicebot.x.up;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public final class NexusNpcBackend implements uh {
   private static volatile NexusNpcBackend instance;
   private final ConcurrentHashMap<UUID, ud> wrappers = new ConcurrentHashMap<>();
   private final MojangSkinResolver skinResolver = new MojangSkinResolver();

   public NexusNpcBackend() {
      instance = this;
   }

   static NexusNpcBackend instance() {
      NexusNpcBackend var0 = instance;
      if (var0 == null) {
         throw new IllegalStateException("Nexus backend has not been created");
      } else {
         return var0;
      }
   }

   @Override
   public String id() {
      return "embedded";
   }

   @Override
   public String pluginName() {
      return "Embedded NPC Engine";
   }

   @Override
   public boolean isReady() {
      return NexusCoreAPI.ir();
   }

   @Override
   public void initialize(PracticeBotPlugin var1) {
      try {
         NexusCoreAPI.iq().b(TraitInfo.x(NexusBotTrait.class).x0("practicebot"));
      } catch (IllegalArgumentException var4) {
         String var3 = var4.getMessage();
         if (var3 == null || !var3.toLowerCase().contains("already")) {
            throw var4;
         }
      }

      Bukkit.getPluginManager().registerEvents(new NexusNpcEventBridge(var1, this), var1);
   }

   @Override
   public List<ud> allNpcs() {
      ArrayList var1 = new ArrayList();

      for (NPC var3 : NexusCoreAPI.il()) {
         var1.add(this.wrap(var3));
      }

      return var1;
   }

   @Override
   public ud createNpc(EntityType var1, String var2) {
      return this.wrap(NexusCoreAPI.il().a(var1, var2));
   }

   @Override
   public ud createNpc(EntityType var1, UUID var2, int var3, String var4) {
      return this.wrap(NexusCoreAPI.il().a(var1, var2, var3, var4));
   }

   @Override
   public ud getById(int var1) {
      return this.wrapNullable(NexusCoreAPI.il().N(var1));
   }

   @Override
   public ud getByUniqueId(UUID var1) {
      return this.wrapNullable(NexusCoreAPI.il().h(var1));
   }

   @Override
   public ud getByEntity(Entity var1) {
      return this.wrapNullable(NexusCoreAPI.il().e(var1));
   }

   @Override
   public boolean isNpc(Entity var1) {
      return var1 != null && NexusCoreAPI.il().f(var1);
   }

   @Override
   public void deregister(ud var1) {
      NPC var2 = this.handle(var1);
      NexusCoreAPI.il().aj(var2);
      this.wrappers.remove(var2.iE(), var1);
   }

   @Override
   public ud wrap(Object var1) {
      NPC var2 = (NPC)var1;
      return this.wrappers.compute(var2.iE(), (var2x, var3) -> (ud)(var3 != null && var3.NV() == var2 ? var3 : new ud(this, var2)));
   }

   private ud wrapNullable(Object var1) {
      return var1 == null ? null : this.wrap(var1);
   }

   private NPC handle(ud var1) {
      return (NPC)var1.NV();
   }

   @Override
   public Entity getEntity(ud var1) {
      return this.handle(var1).jw();
   }

   @Override
   public int getId(ud var1) {
      return this.handle(var1).mY();
   }

   @Override
   public String getName(ud var1) {
      return this.handle(var1).jx();
   }

   @Override
   public void setName(ud var1, String var2) {
      this.handle(var1).s0(var2);
   }

   @Override
   public UUID getUniqueId(ud var1) {
      return this.handle(var1).iE();
   }

   @Override
   public Location getStoredLocation(ud var1) {
      return this.handle(var1).nr();
   }

   @Override
   public boolean isSpawned(ud var1) {
      return this.handle(var1).nv();
   }

   @Override
   public boolean spawn(ud var1, Location var2, up var3, Consumer<Entity> var4) {
      return this.handle(var1).a(var2, SpawnReason.PLUGIN, var4);
   }

   @Override
   public void despawn(ud var1) {
      this.handle(var1).np();
   }

   @Override
   public void setProtected(ud var1, boolean var2) {
      this.handle(var1).ac(var2);
   }

   @Override
   public void useExternalNameplate(ud var1) {
      this.handle(var1).p(ScoreboardTrait.class);
   }

   @Override
   public void resetProviderRotation(ud var1) {
      NPC var2 = this.handle(var1);
      Navigator var3 = var2.jn();
      if (var3.iH()) {
         var3.q(false);
      }

      var3.cancelNavigation();
      RotationTrait var4 = var2.n(RotationTrait.class);
      Entity var5 = var2.jw();
      if (var4 != null && var5 != null) {
         var4.clearPacketSessions();
         var4.getPhysicalSession().clear();
      }
   }

   @Override
   public void applyPlayerRotation(Player var1, float var2, float var3) {
      var1.setRotation(var2, var3);
      lc.setHeadAndBodyYaw(var1, var2);
   }

   @Override
   public uf navigator(ud var1) {
      return new NexusNavigator(this.handle(var1));
   }

   @Override
   public boolean hasTrait(ud var1, Class<?> var2) {
      if (var2 == nM.class) {
         return this.handle(var1).o(NexusBotTrait.class);
      } else if (var2 == ub.class) {
         return this.handle(var1).o(FollowTrait.class);
      } else if (var2 == uc.class) {
         return this.handle(var1).o(LookClose.class);
      } else {
         return var2 == uo.class ? this.handle(var1).o(SkinTrait.class) : false;
      }
   }

   @Override
   public <T> T getTrait(ud var1, Class<T> var2, boolean var3) {
      Object var4;
      if (var2 == nM.class) {
         NexusBotTrait var5 = var3 ? this.handle(var1).l(NexusBotTrait.class) : this.handle(var1).n(NexusBotTrait.class);
         var4 = var5 == null ? null : var5.state();
      } else if (var2 == ub.class) {
         FollowTrait var6 = var3 ? this.handle(var1).l(FollowTrait.class) : this.handle(var1).n(FollowTrait.class);
         var4 = var6 == null ? null : new NexusFollowTrait(var6, this.handle(var1).jn());
      } else if (var2 == uc.class) {
         LookClose var7 = var3 ? this.handle(var1).l(LookClose.class) : this.handle(var1).n(LookClose.class);
         var4 = var7 == null ? null : new NexusLookClose(var7);
      } else if (var2 == uo.class) {
         SkinTrait var8 = var3 ? this.handle(var1).l(SkinTrait.class) : this.handle(var1).n(SkinTrait.class);
         var4 = var8 == null ? null : new NexusSkinTrait(var8);
      } else {
         var4 = null;
      }

      return (T)var2.cast(var4);
   }

   @Override
   public Object dataGet(ud var1, Object var2) {
      return var2 == ue.PLAYER_FOOD_TICK ? this.handle(var1).mU().a(NPC$Metadata.PLAYER_FOOD_TICK) : this.handle(var1).mU().l1(this.resolveMetadata(var2));
   }

   @Override
   public boolean dataHas(ud var1, Object var2) {
      return var2 == ue.PLAYER_FOOD_TICK ? this.handle(var1).mU().b(NPC$Metadata.PLAYER_FOOD_TICK) : this.handle(var1).mU().has(this.resolveMetadata(var2));
   }

   @Override
   public void dataSet(ud var1, Object var2, Object var3, boolean var4) {
      if (var2 == ue.PLAYER_FOOD_TICK) {
         if (var4) {
            this.handle(var1).mU().c(NPC$Metadata.PLAYER_FOOD_TICK, var3);
         } else {
            this.handle(var1).mU().b(NPC$Metadata.PLAYER_FOOD_TICK, var3);
         }
      } else {
         String var5 = this.resolveMetadata(var2);
         if (var4) {
            this.handle(var1).mU().f(var5, var3);
         } else {
            this.handle(var1).mU().a(var5, var3);
         }
      }
   }

   @Override
   public void dataRemove(ud var1, Object var2) {
      if (var2 == ue.PLAYER_FOOD_TICK) {
         this.handle(var1).mU().c(NPC$Metadata.PLAYER_FOOD_TICK);
      } else {
         this.handle(var1).mU().n0(this.resolveMetadata(var2));
      }
   }

   private String resolveMetadata(Object var1) {
      if (var1 instanceof ue var2) {
         return switch (var2) {
            case COLLIDABLE -> NPC$Metadata.COLLIDABLE.getKey();
            case FLUID_PUSHABLE -> NPC$Metadata.FLUID_PUSHABLE.getKey();
            case FORCE_PACKET_UPDATE -> NPC$Metadata.FORCE_PACKET_UPDATE.getKey();
            case KNOCKBACK -> NPC$Metadata.KNOCKBACK.getKey();
            case PLAYER_FOOD_TICK -> NPC$Metadata.PLAYER_FOOD_TICK.getKey();
            case REMOVE_FROM_PLAYERLIST -> NPC$Metadata.REMOVE_FROM_PLAYERLIST.getKey();
            case REMOVE_FROM_TABLIST -> NPC$Metadata.REMOVE_FROM_TABLIST.getKey();
            case SHOULD_SAVE -> NPC$Metadata.SHOULD_SAVE.getKey();
            case SWIM -> NPC$Metadata.SWIM.getKey();
         };
      } else {
         return String.valueOf(var1);
      }
   }

   @Override
   public CompletableFuture<un> fetchSkin(String var1) {
      return this.skinResolver.resolve(var1);
   }
}
