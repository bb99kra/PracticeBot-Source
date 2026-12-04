/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

@TraitName(value="owner")
public class Owner
extends Trait {
    @Persist
    private UUID uuid;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public Owner() {
        super($e$0);
    }

    @Deprecated
    public String getOwner() {
        return this.uuid == null ? $e$1 : this.uuid.toString();
    }

    public UUID getOwnerId() {
        return this.uuid;
    }

    public boolean isOwnedBy(CommandSender commandSender) {
        if (commandSender == null) {
            return false;
        }
        if (this.uuid == null && commandSender instanceof ConsoleCommandSender) {
            return true;
        }
        return commandSender.hasPermission($e$2) || commandSender.hasPermission($e$3) || this.uuid != null && commandSender instanceof OfflinePlayer && ((OfflinePlayer)commandSender).getUniqueId().equals(this.uuid) || this.uuid != null && commandSender instanceof Player && ((Player)commandSender).getUniqueId().equals(this.uuid);
    }

    public boolean isOwnedBy(String string) {
        return this.uuid == null ? $e$1.equals(string) : this.uuid != null && this.uuid.toString().equalsIgnoreCase(string);
    }

    public boolean isOwnedBy(UUID uUID) {
        return this.uuid == null ? uUID == null : this.uuid.equals(uUID);
    }

    public void setOwner(CommandSender commandSender) {
        this.uuid = commandSender instanceof OfflinePlayer ? ((OfflinePlayer)commandSender).getUniqueId() : (commandSender instanceof Player ? ((Player)commandSender).getUniqueId() : null);
    }

    @Deprecated
    public void setOwner(String string) {
        this.setOwner(string, null);
    }

    @Deprecated
    public void setOwner(String string, UUID uUID) {
        this.uuid = uUID;
    }

    public void setOwner(UUID uUID) {
        this.uuid = uUID;
    }

    public String toString() {
        return $e$4 + this.uuid + $e$5;
    }

    static {
        $e$0 = nL.h("WEsewpw=", -1666659056);
        $e$1 = nL.h("3K8Lr+qP", 667376049);
        $e$2 = nL.h("/VSOC9b89zemB1wfnI7oreqc54Al", 1323983404);
        $e$3 = nL.h("rPKuCR4nJ5RzFQVzb/4=", -1183652257);
        $e$4 = nL.h("mBZv5AX/", -438762046);
        $e$5 = nL.h("lg==", 1765874109);
    }
}

