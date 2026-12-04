/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ObjectivePacketAdapter {
    @NotNull
    public String objectiveName();

    public void display(@NotNull Collection<Player> var1, @NotNull ObjectiveDisplaySlot var2);

    public void sendProperties(@NotNull Collection<Player> var1, @NotNull PropertiesPacketType var2, @NotNull Component var3, @NotNull ObjectiveRenderType var4, @Nullable ScoreFormat var5);

    public void remove(@NotNull Collection<Player> var1);

    public void sendScore(@NotNull Collection<Player> var1, @NotNull String var2, int var3, @Nullable Component var4, @Nullable ScoreFormat var5);

    public void removeScore(@NotNull Collection<Player> var1, @NotNull String var2);
}

