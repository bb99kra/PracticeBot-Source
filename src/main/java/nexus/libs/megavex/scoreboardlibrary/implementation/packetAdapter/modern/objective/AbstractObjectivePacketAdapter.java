/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.objective;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectiveConstants;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractObjectivePacketAdapter
implements ObjectivePacketAdapter {
    protected final PacketAdapterProviderImpl provider;
    protected final String objectiveName;
    private Object removePacket;

    public AbstractObjectivePacketAdapter(@NotNull PacketAdapterProviderImpl packetAdapterProviderImpl, @NotNull String string) {
        this.provider = packetAdapterProviderImpl;
        this.objectiveName = string;
    }

    @Override
    @NotNull
    public String objectiveName() {
        return this.objectiveName;
    }

    @Override
    public void display(@NotNull Collection<Player> collection, @NotNull ObjectiveDisplaySlot objectiveDisplaySlot) {
        this.provider.packetSender().sendPacket(collection, this.createDisplayPacket(objectiveDisplaySlot));
    }

    @Override
    public void remove(@NotNull Collection<Player> collection) {
        if (this.removePacket == null) {
            this.removePacket = PacketAccessors.OBJECTIVE_PACKET_CONSTRUCTOR.invoke();
            PacketAccessors.OBJECTIVE_NAME_FIELD.set(this.removePacket, this.objectiveName);
            PacketAccessors.OBJECTIVE_MODE_FIELD.set(this.removePacket, 1);
        }
        this.provider.packetSender().sendPacket(collection, this.removePacket);
    }

    @Override
    public void removeScore(@NotNull Collection<Player> collection, @NotNull String string) {
        Object obj = PacketAccessors.IS_1_20_3_OR_ABOVE ? Objects.requireNonNull(PacketAccessors.RESET_SCORE_CONSTRUCTOR).invoke(string, this.objectiveName) : Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(PacketAccessors.SCORE_1_20_2_METHOD_REMOVE, this.objectiveName, string, 0);
        this.provider.packetSender().sendPacket(collection, obj);
    }

    @NotNull
    protected Object createDisplayPacket(@NotNull ObjectiveDisplaySlot objectiveDisplaySlot) {
        Object obj;
        if (PacketAccessors.IS_1_20_2_OR_ABOVE) {
            obj = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR).invoke(PacketAccessors.DISPLAY_SLOT_VALUES.get(ObjectiveConstants.displaySlotIndex(objectiveDisplaySlot)), null);
        } else if (PacketAccessors.IS_1_17_OR_ABOVE) {
            obj = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR).invoke(ObjectiveConstants.displaySlotIndex(objectiveDisplaySlot), null);
        } else {
            assert (PacketAccessors.DISPLAY_SLOT != null);
            obj = Objects.requireNonNull(PacketAccessors.DISPLAY_CONSTRUCTOR).invoke(new Object[0]);
            PacketAccessors.DISPLAY_SLOT.set(obj, ObjectiveConstants.displaySlotIndex(objectiveDisplaySlot));
        }
        PacketAccessors.DISPLAY_OBJECTIVE_NAME.set(obj, this.objectiveName);
        return obj;
    }

    @NotNull
    protected Object createScorePacket(@NotNull String string, int n2, @Nullable Object object, @Nullable Object object2) {
        if (PacketAccessors.IS_1_20_5_OR_ABOVE) {
            return Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(string, this.objectiveName, n2, Optional.ofNullable(object), Optional.ofNullable(object2));
        }
        if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
            return Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(string, this.objectiveName, n2, object, object2);
        }
        return Objects.requireNonNull(PacketAccessors.SCORE_CONSTRUCTOR).invoke(PacketAccessors.SCORE_1_20_2_METHOD_CHANGE, this.objectiveName, string, n2);
    }

    @NotNull
    protected Object createObjectivePacket(@NotNull PropertiesPacketType propertiesPacketType, @NotNull Object object, @NotNull ObjectiveRenderType objectiveRenderType, @Nullable Object optional) {
        Optional<Object> optional2;
        Object obj = PacketAccessors.OBJECTIVE_PACKET_CONSTRUCTOR.invoke();
        PacketAccessors.OBJECTIVE_MODE_FIELD.set(obj, ObjectiveConstants.mode(propertiesPacketType));
        PacketAccessors.OBJECTIVE_NAME_FIELD.set(obj, this.objectiveName);
        PacketAccessors.OBJECTIVE_VALUE_FIELD.set(obj, object);
        if (PacketAccessors.IS_1_20_3_OR_ABOVE) {
            assert (PacketAccessors.OBJECTIVE_NUMBER_FORMAT_FIELD != null);
            optional2 = PacketAccessors.IS_1_20_5_OR_ABOVE ? Optional.ofNullable(optional) : optional;
            PacketAccessors.OBJECTIVE_NUMBER_FORMAT_FIELD.set(obj, optional2);
        }
        switch (objectiveRenderType) {
            case INTEGER: {
                optional2 = PacketAccessors.RENDER_TYPE_INTEGER;
                break;
            }
            case HEARTS: {
                optional2 = PacketAccessors.RENDER_TYPE_HEARTS;
                break;
            }
            default: {
                throw new IllegalStateException("unknown render type " + (Object)((Object)objectiveRenderType));
            }
        }
        PacketAccessors.OBJECTIVE_RENDER_TYPE_FIELD.set(obj, optional2);
        return obj;
    }
}

