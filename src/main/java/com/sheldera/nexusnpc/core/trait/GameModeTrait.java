/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.GameMode
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

@TraitName(value="gamemodetrait")
public class GameModeTrait
extends Trait {
    @Persist
    private GameMode mode;
    private static final /* synthetic */ String $e$0;

    public GameModeTrait() {
        super($e$0);
    }

    public GameMode getGameMode() {
        return this.mode;
    }

    @Override
    public void run() {
        if (this.npc.nv() && this.npc.jw() instanceof Player && this.mode != null) {
            ((Player)this.npc.jw()).setGameMode(this.mode);
        }
    }

    public void setGameMode(GameMode gameMode) {
        this.mode = gameMode;
    }

    static {
        $e$0 = nL.h("2qPE1egzpUXGsQ3KYQ==", 1399425426);
    }
}

