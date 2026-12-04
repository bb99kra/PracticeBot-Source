/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.NamespacedKey
 */
package com.sheldera.practicebot.api.bot;

import com.sheldera.practicebot.api.bot.PracticeBotStateSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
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
    public UUID getNpcUuid();

    public Optional<UUID> getEntityUuid();

    default public CompletableFuture<Boolean> teleportAsync(Location location) {
        return CompletableFuture.failedFuture(new UnsupportedOperationException("Teleportation is not supported by this handle implementation."));
    }

    public boolean isActive();

    public PracticeBotStateSnapshot getStateSnapshot();

    public Optional<PracticeBotTargetSnapshot> getCurrentTarget();

    public Optional<BotTemplateView> getCurrentTemplate();

    public void despawn();

    public void setTarget(UUID var1);

    public void clearTarget();

    default public CompletableFuture<PracticeBotInventorySnapshot> getInventorySnapshotAsync() {
        return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory access is not supported by this handle implementation."));
    }

    default public CompletableFuture<PracticeBotInventorySnapshot> updateInventoryAsync(PracticeBotInventoryUpdateRequest practiceBotInventoryUpdateRequest) {
        return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory updates are not supported by this handle implementation."));
    }

    default public CompletableFuture<PracticeBotInventorySnapshot> resetInventoryAsync() {
        return CompletableFuture.failedFuture(new UnsupportedOperationException("Inventory reset is not supported by this handle implementation."));
    }

    public PracticeBotHandle updateCpvpSettings(CpvpSettingsUpdateRequest var1);

    public MaceSettingsSnapshot getMaceSettings();

    public PracticeBotHandle updateMaceSettings(MaceSettingsUpdateRequest var1);

    default public UhcSettingsSnapshot getUhcSettings() {
        throw new UnsupportedOperationException("UHC settings are not supported by this handle implementation.");
    }

    default public PracticeBotHandle updateUhcSettings(UhcSettingsUpdateRequest uhcSettingsUpdateRequest) {
        throw new UnsupportedOperationException("UHC settings are not supported by this handle implementation.");
    }

    public void setMetadata(NamespacedKey var1, PracticeBotMetadataType var2, Object var3);

    public Optional<PracticeBotMetadataValue> getMetadata(NamespacedKey var1);

    public Map<NamespacedKey, PracticeBotMetadataValue> getMetadataSnapshot();

    public boolean hasMetadata(NamespacedKey var1);

    public void removeMetadata(NamespacedKey var1);
}

