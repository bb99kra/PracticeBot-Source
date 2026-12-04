package com.sheldera.practicebot.api.bot;

import com.sheldera.practicebot.api.cpvp.CpvpSettingsUpdateRequest;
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
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;

public interface PracticeBotHandle {
   UUID getNpcUuid();

   Optional<UUID> getEntityUuid();

   default CompletableFuture<Boolean> teleportAsync(Location var1) {
      return CompletableFuture.failedFuture(new UnsupportedOperationException("Teleportation is not supported by this handle implementation."));
   }

   boolean isActive();

   PracticeBotStateSnapshot getStateSnapshot();

   Optional<PracticeBotTargetSnapshot> getCurrentTarget();

   Optional<BotTemplateView> getCurrentTemplate();

   void despawn();

   void setTarget(UUID var1);

   void clearTarget();

   default CompletableFuture<PracticeBotInventorySnapshot> getInventorySnapshotAsync() {
      return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory access is not supported by this handle implementation."));
   }

   default CompletableFuture<PracticeBotInventorySnapshot> updateInventoryAsync(PracticeBotInventoryUpdateRequest var1) {
      return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory updates are not supported by this handle implementation."));
   }

   default CompletableFuture<PracticeBotInventorySnapshot> resetInventoryAsync() {
      return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory reset is not supported by this handle implementation."));
   }

   PracticeBotHandle updateCpvpSettings(CpvpSettingsUpdateRequest var1);

   MaceSettingsSnapshot getMaceSettings();

   PracticeBotHandle updateMaceSettings(MaceSettingsUpdateRequest var1);

   default UhcSettingsSnapshot getUhcSettings() {
      throw new UnsupportedOperationException("UHC settings are not supported by this handle implementation.");
   }

   default PracticeBotHandle updateUhcSettings(UhcSettingsUpdateRequest var1) {
      throw new UnsupportedOperationException("UHC settings are not supported by this handle implementation.");
   }

   void setMetadata(NamespacedKey var1, PracticeBotMetadataType var2, Object var3);

   Optional<PracticeBotMetadataValue> getMetadata(NamespacedKey var1);

   Map<NamespacedKey, PracticeBotMetadataValue> getMetadataSnapshot();

   boolean hasMetadata(NamespacedKey var1);

   void removeMetadata(NamespacedKey var1);
}
