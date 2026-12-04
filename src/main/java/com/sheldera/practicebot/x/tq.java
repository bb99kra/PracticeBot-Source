/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.NamespacedKey
 *  org.bukkit.entity.Entity
 */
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
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.tt;
import com.sheldera.practicebot.x.ud;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;

final class tq
implements PracticeBotHandle {
    private final tt djP;
    private final UUID djQ;

    tq(tt tt2, UUID uUID) {
        this.djP = Objects.requireNonNull(tt2, "service");
        this.djQ = Objects.requireNonNull(uUID, "npcUuid");
    }

    @Override
    public UUID getNpcUuid() {
        this.djP.Ni();
        return this.djQ;
    }

    @Override
    public Optional<UUID> getEntityUuid() {
        this.djP.Ni();
        ud ud2 = this.Ne();
        Entity entity = ud2.nv() ? ud2.jw() : null;
        return entity == null ? Optional.empty() : Optional.of(entity.getUniqueId());
    }

    @Override
    public boolean isActive() {
        this.djP.Nk();
        this.djP.Ni();
        try {
            this.djP.az(this.djQ);
            return true;
        }
        catch (RuntimeException runtimeException) {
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
    public void setTarget(UUID uUID) {
        this.djP.Nk();
        this.djP.Ni();
        ud ud2 = this.Ne();
        if (uUID == null) {
            throw new IllegalArgumentException("targetEntityUuid cannot be null. Use clearTarget() instead.");
        }
        UUID uUID2 = this.djP.bb(uUID);
        if (this.getEntityUuid().filter(uUID2::equals).isPresent()) {
            throw new IllegalArgumentException("A PracticeBot cannot target itself.");
        }
        boolean bl2 = this.djP.Nf().BE().a(ud2, uUID2, PracticeBotTargetChangeCause.API);
        if (!bl2) {
            throw new IllegalStateException("PracticeBot rejected the target update.");
        }
    }

    @Override
    public void clearTarget() {
        this.djP.Nk();
        this.djP.Ni();
        ud ud2 = this.Ne();
        this.djP.Nf().BE().a(ud2, null, PracticeBotTargetChangeCause.API);
    }

    @Override
    public CompletableFuture<PracticeBotInventorySnapshot> getInventorySnapshotAsync() {
        return this.djP.aw(this.djQ);
    }

    @Override
    public CompletableFuture<Boolean> teleportAsync(Location location) {
        return this.djP.a(this.djQ, location);
    }

    @Override
    public CompletableFuture<PracticeBotInventorySnapshot> updateInventoryAsync(PracticeBotInventoryUpdateRequest practiceBotInventoryUpdateRequest) {
        return this.djP.a(this.djQ, practiceBotInventoryUpdateRequest);
    }

    @Override
    public CompletableFuture<PracticeBotInventorySnapshot> resetInventoryAsync() {
        return this.djP.ax(this.djQ);
    }

    @Override
    public PracticeBotHandle updateCpvpSettings(CpvpSettingsUpdateRequest cpvpSettingsUpdateRequest) {
        this.djP.Ni();
        return this.djP.updateCpvpSettings(this.djQ, cpvpSettingsUpdateRequest);
    }

    @Override
    public MaceSettingsSnapshot getMaceSettings() {
        this.djP.Ni();
        return this.djP.getMaceSettings(this.djQ);
    }

    @Override
    public PracticeBotHandle updateMaceSettings(MaceSettingsUpdateRequest maceSettingsUpdateRequest) {
        this.djP.Ni();
        return this.djP.updateMaceSettings(this.djQ, maceSettingsUpdateRequest);
    }

    @Override
    public UhcSettingsSnapshot getUhcSettings() {
        this.djP.Ni();
        return this.djP.getUhcSettings(this.djQ);
    }

    @Override
    public PracticeBotHandle updateUhcSettings(UhcSettingsUpdateRequest uhcSettingsUpdateRequest) {
        this.djP.Ni();
        return this.djP.updateUhcSettings(this.djQ, uhcSettingsUpdateRequest);
    }

    @Override
    public void setMetadata(NamespacedKey namespacedKey, PracticeBotMetadataType practiceBotMetadataType, Object object) {
        this.djP.Nk();
        this.djP.Ni();
        Objects.requireNonNull(namespacedKey, "key");
        Objects.requireNonNull(practiceBotMetadataType, "type");
        Objects.requireNonNull(object, "value");
        this.djP.a(this.djQ, namespacedKey, practiceBotMetadataType, object);
    }

    @Override
    public Optional<PracticeBotMetadataValue> getMetadata(NamespacedKey namespacedKey) {
        this.djP.Ni();
        Objects.requireNonNull(namespacedKey, "key");
        return Optional.ofNullable(this.djP.a(this.djQ, namespacedKey));
    }

    @Override
    public Map<NamespacedKey, PracticeBotMetadataValue> getMetadataSnapshot() {
        this.djP.Ni();
        return this.djP.ay(this.djQ);
    }

    @Override
    public boolean hasMetadata(NamespacedKey namespacedKey) {
        this.djP.Ni();
        Objects.requireNonNull(namespacedKey, "key");
        return this.djP.a(this.djQ, namespacedKey) != null;
    }

    @Override
    public void removeMetadata(NamespacedKey namespacedKey) {
        this.djP.Nk();
        this.djP.Ni();
        Objects.requireNonNull(namespacedKey, "key");
        this.djP.b(this.djQ, namespacedKey);
    }

    private ud Ne() {
        this.djP.Ni();
        return this.djP.az(this.djQ);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof tq)) {
            return false;
        }
        tq tq2 = (tq)object;
        return this.djQ.equals(tq2.djQ);
    }

    public int hashCode() {
        return this.djQ.hashCode();
    }

    public String toString() {
        return "ApiPracticeBotHandle{npcUuid=" + String.valueOf(this.djQ) + "}";
    }
}

