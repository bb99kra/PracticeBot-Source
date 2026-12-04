package com.sheldera.practicebot.x;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.bot.PracticeBotStateSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.api.inventory.PracticeBotInventorySnapshot;
import com.sheldera.practicebot.api.inventory.PracticeBotInventoryUpdateRequest;
import com.sheldera.practicebot.api.mace.MaceSettingsSnapshot;
import com.sheldera.practicebot.api.mace.MaceSettingsUpdateRequest;
import com.sheldera.practicebot.api.metadata.PracticeBotMetadataType;
import com.sheldera.practicebot.api.metadata.PracticeBotMetadataValue;
import com.sheldera.practicebot.api.template.BotTemplateView;
import com.sheldera.practicebot.api.uhc.UhcSettingsSnapshot;
import com.sheldera.practicebot.api.uhc.UhcSettingsUpdateRequest;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;

final class tq implements PracticeBotHandle {
   private final tt djP;
   private final UUID djQ;

   tq(tt var1, UUID var2) {
      this.djP = Objects.requireNonNull(var1, "service");
      this.djQ = Objects.requireNonNull(var2, "npcUuid");
   }

   @Override
   public UUID getNpcUuid() {
      this.djP.Ni();
      return this.djQ;
   }

   @Override
   public Optional<UUID> getEntityUuid() {
      this.djP.Ni();
      ud var1 = this.Ne();
      Entity var2 = var1.nv() ? var1.jw() : null;
      return var2 == null ? Optional.empty() : Optional.of(var2.getUniqueId());
   }

   @Override
   public boolean isActive() {
      this.djP.Nk();
      this.djP.Ni();

      try {
         this.djP.az(this.djQ);
         return true;
      } catch (RuntimeException var2) {
         return false;
      }
   }

   @Override
   public PracticeBotStateSnapshot getStateSnapshot() {
      this.djP.Ni();
      return this.djP.at(this.Ne());
   }

   @Override
   public Optional<PracticeBotTargetSnapshot> getCurrentTarget() {
      this.djP.Ni();
      return this.getStateSnapshot().targetOptional();
   }

   @Override
   public Optional<BotTemplateView> getCurrentTemplate() {
      this.djP.Ni();
      return this.getStateSnapshot().templateKeyOptional().flatMap(this.djP::getTemplate);
   }

   @Override
   public void despawn() {
      this.djP.Nk();
      this.djP.Ni();
      this.djP.Nf().BE().c(this.djQ, oi.MANUAL);
   }

   @Override
   public void setTarget(UUID var1) {
      this.djP.Nk();
      this.djP.Ni();
      ud var2 = this.Ne();
      if (var1 == null) {
         throw new IllegalArgumentException("targetEntityUuid cannot be null. Use clearTarget() instead.");
      } else {
         UUID var3 = this.djP.bb(var1);
         if (this.getEntityUuid().filter(var3::equals).isPresent()) {
            throw new IllegalArgumentException("A PracticeBot cannot target itself.");
         } else {
            boolean var4 = this.djP.Nf().BE().a(var2, var3, PracticeBotTargetChangeCause.API);
            if (!var4) {
               throw new IllegalStateException("PracticeBot rejected the target update.");
            }
         }
      }
   }

   @Override
   public void clearTarget() {
      this.djP.Nk();
      this.djP.Ni();
      ud var1 = this.Ne();
      this.djP.Nf().BE().a(var1, null, PracticeBotTargetChangeCause.API);
   }

   @Override
   public CompletableFuture<PracticeBotInventorySnapshot> getInventorySnapshotAsync() {
      return this.djP.aw(this.djQ);
   }

   @Override
   public CompletableFuture<Boolean> teleportAsync(Location var1) {
      return this.djP.a(this.djQ, var1);
   }

   @Override
   public CompletableFuture<PracticeBotInventorySnapshot> updateInventoryAsync(PracticeBotInventoryUpdateRequest var1) {
      return this.djP.a(this.djQ, var1);
   }

   @Override
   public CompletableFuture<PracticeBotInventorySnapshot> resetInventoryAsync() {
      return this.djP.ax(this.djQ);
   }

   @Override
   public PracticeBotHandle updateCpvpSettings(CpvpSettingsUpdateRequest var1) {
      this.djP.Ni();
      return this.djP.updateCpvpSettings(this.djQ, var1);
   }

   @Override
   public MaceSettingsSnapshot getMaceSettings() {
      this.djP.Ni();
      return this.djP.getMaceSettings(this.djQ);
   }

   @Override
   public PracticeBotHandle updateMaceSettings(MaceSettingsUpdateRequest var1) {
      this.djP.Ni();
      return this.djP.updateMaceSettings(this.djQ, var1);
   }

   @Override
   public UhcSettingsSnapshot getUhcSettings() {
      this.djP.Ni();
      return this.djP.getUhcSettings(this.djQ);
   }

   @Override
   public PracticeBotHandle updateUhcSettings(UhcSettingsUpdateRequest var1) {
      this.djP.Ni();
      return this.djP.updateUhcSettings(this.djQ, var1);
   }

   @Override
   public void setMetadata(NamespacedKey var1, PracticeBotMetadataType var2, Object var3) {
      this.djP.Nk();
      this.djP.Ni();
      Objects.requireNonNull(var1, "key");
      Objects.requireNonNull(var2, "type");
      Objects.requireNonNull(var3, "value");
      this.djP.a(this.djQ, var1, var2, var3);
   }

   @Override
   public Optional<PracticeBotMetadataValue> getMetadata(NamespacedKey var1) {
      this.djP.Ni();
      Objects.requireNonNull(var1, "key");
      return Optional.ofNullable(this.djP.a(this.djQ, var1));
   }

   @Override
   public Map<NamespacedKey, PracticeBotMetadataValue> getMetadataSnapshot() {
      this.djP.Ni();
      return this.djP.ay(this.djQ);
   }

   @Override
   public boolean hasMetadata(NamespacedKey var1) {
      this.djP.Ni();
      Objects.requireNonNull(var1, "key");
      return this.djP.a(this.djQ, var1) != null;
   }

   @Override
   public void removeMetadata(NamespacedKey var1) {
      this.djP.Nk();
      this.djP.Ni();
      Objects.requireNonNull(var1, "key");
      this.djP.b(this.djQ, var1);
   }

   private ud Ne() {
      this.djP.Ni();
      return this.djP.az(this.djQ);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof tq var2 ? this.djQ.equals(var2.djQ) : false;
      }
   }

   @Override
   public int hashCode() {
      return this.djQ.hashCode();
   }

   @Override
   public String toString() {
      return "ApiPracticeBotHandle{npcUuid=" + this.djQ + "}";
   }
}
