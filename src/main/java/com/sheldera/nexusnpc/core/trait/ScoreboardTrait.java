/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.scoreboard.Team
 */
package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.LocationLookup$PerPlayerMetadata;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.jp;
import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jr;
import com.sheldera.practicebot.x.js;
import com.sheldera.practicebot.x.jt;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

@TraitName(value="scoreboardtrait")
public class ScoreboardTrait
extends Trait {
    private static final String ENTITY_TAG = nL.h("gP/8kpOaldoSJuxaMVH+", -1725871670);
    private static final String LEGACY_ENTITY_TAG = nL.h("zH0B0o/3bUIS", 747201507);
    private boolean changed;
    @Persist
    private ChatColor color;
    private String lastName;
    private final LocationLookup$PerPlayerMetadata<Boolean> metadata;
    private ChatColor previousGlowingColor;
    private final jp scoreboard;
    @Persist
    private Set<String> tags = Sets.newHashSet((Object[])new String[]{$e$1});
    private static boolean SUPPORT_COLLIDABLE_SETOPTION;
    private static boolean SUPPORT_GLOWING_COLOR;
    private static boolean SUPPORT_TAGS;
    private static boolean SUPPORT_TEAM_SETOPTION;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;

    public ScoreboardTrait() {
        this(((gh)NexusCoreAPI.im()).pc().rl());
    }

    public ScoreboardTrait(jp jp2) {
        super($e$0);
        this.metadata = NexusCoreAPI.ii().a($e$2, (locationLookup$PerPlayerMetadata, playerJoinEvent) -> {
            for (NPC nPC : Iterables.concat(NexusCoreAPI.ik())) {
                jq jq2;
                ScoreboardTrait scoreboardTrait = nPC.n(ScoreboardTrait.class);
                if (scoreboardTrait == null || (jq2 = scoreboardTrait.getTeam()) == null || locationLookup$PerPlayerMetadata.b(playerJoinEvent.getPlayer().getUniqueId(), jq2.jx())) continue;
                jq2.a(playerJoinEvent.getPlayer(), jt.ADD_OR_MODIFY);
                locationLookup$PerPlayerMetadata.a(playerJoinEvent.getPlayer().getUniqueId(), jq2.jx(), true);
            }
        });
        this.scoreboard = Objects.requireNonNull(jp2, $e$2);
    }

    private void clearClientTeams(jq jq2) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!this.metadata.c(player.getUniqueId(), jq2.jx())) continue;
            jq2.a(player, jt.REMOVE);
        }
    }

    public void createTeam(String string) {
        String string2 = lp.s(this.npc.iE());
        this.npc.mU().b(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, string2);
        jq jq2 = this.scoreboard.aV(string2);
        if (jq2 == null) {
            jq2 = this.scoreboard.aX(string2);
        }
        if (!jq2.aZ(string)) {
            this.clearClientTeams(jq2);
        }
        jq2.aY(string);
    }

    public ChatColor getColor() {
        return this.color;
    }

    public Set<String> getTags() {
        this.normalizeEntityTag();
        return this.tags;
    }

    private jq getTeam() {
        String string = this.npc.mU().a(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
        if (string.isEmpty()) {
            return null;
        }
        return this.scoreboard.aV(string);
    }

    @Override
    public void load(DataKey dataKey) {
        if (this.color != null && this.color.isFormat()) {
            this.color = null;
        }
        this.normalizeEntityTag();
    }

    private void normalizeEntityTag() {
        if (this.tags == null) {
            this.tags = Sets.newHashSet((Object[])new String[]{$e$1});
            return;
        }
        if (this.tags.remove($e$3)) {
            this.tags.add($e$1);
        }
    }

    @Override
    public void onDespawn(DespawnReason despawnReason) {
        this.previousGlowingColor = null;
        String string = this.lastName;
        String string2 = this.npc.mU().a(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME, "");
        if (string2.isEmpty()) {
            return;
        }
        jq jq2 = this.scoreboard.aV(string2);
        this.npc.mU().c(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME);
        if (jq2 == null || string == null || !jq2.aZ(string)) {
            try {
                if (jq2 != null && jq2.getSize() == 0) {
                    this.clearClientTeams(jq2);
                    this.scoreboard.aW(string2);
                }
            }
            catch (IllegalStateException illegalStateException) {
                // empty catch block
            }
            return;
        }
        Runnable runnable = () -> {
            if (this.npc.nv()) {
                return;
            }
            try {
                jq2.getSize();
            }
            catch (IllegalStateException illegalStateException) {
                return;
            }
            if (jq2.getSize() <= 1) {
                this.clearClientTeams(jq2);
                this.scoreboard.aW(string2);
            } else {
                jq2.bA(string);
            }
        };
        if (despawnReason == DespawnReason.REMOVAL || despawnReason == DespawnReason.RELOAD) {
            runnable.run();
        } else {
            NexusCoreAPI.in().a(this.npc.jw(), runnable, despawnReason == DespawnReason.DEATH && this.npc.jw() instanceof LivingEntity ? 20L : 2L);
        }
    }

    @Override
    public void onRemove() {
        this.onDespawn(DespawnReason.REMOVAL);
    }

    @Override
    public void onSpawn() {
        this.changed = true;
        this.normalizeEntityTag();
        if (SUPPORT_TAGS) {
            this.npc.jw().getScoreboardTags().clear();
            this.npc.jw().getScoreboardTags().addAll(this.tags);
        }
    }

    public void setColor(ChatColor chatColor) {
        if (chatColor.isFormat()) {
            throw new IllegalArgumentException();
        }
        if (this.color == chatColor) {
            return;
        }
        this.color = chatColor;
        this.previousGlowingColor = null;
        this.changed = true;
    }

    public void setTags(Set<String> set) {
        this.tags = set;
    }

    public void update() {
        Object object;
        this.normalizeEntityTag();
        if (SUPPORT_TAGS && !this.npc.jw().getScoreboardTags().equals(this.tags)) {
            this.tags = Sets.newHashSet((Iterable)this.npc.jw().getScoreboardTags());
        }
        String string = ((Object)this.npc.mU().a(NPC$Metadata.NAMEPLATE_VISIBLE, true)).toString();
        boolean bl2 = !this.npc.ne() && (string.equals($e$4) || string.equals($e$5));
        jq jq2 = this.getTeam();
        if (jq2 == null) {
            return;
        }
        if (!gw.USE_SCOREBOARD_TEAMS.asBoolean()) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                this.metadata.c(player.getUniqueId(), jq2.jx());
                jq2.a(player, jt.REMOVE);
            }
            this.scoreboard.aW(jq2.jx());
            this.npc.mU().c(NPC$Metadata.SCOREBOARD_FAKE_TEAM_NAME);
            return;
        }
        if (this.npc.nv()) {
            String string2 = this.lastName = this.npc.jw() instanceof Player && this.npc.jw().getName() != null ? this.npc.jw().getName() : this.npc.iE().toString();
        }
        if (SUPPORT_TEAM_SETOPTION) {
            Object object2 = object = bl2 ? js.ALWAYS_SHOW : js.NEVER_SHOW;
            if (object != jq2.rj()) {
                this.changed = true;
            }
            jq2.a((js)object);
        }
        if (SUPPORT_COLLIDABLE_SETOPTION) {
            Object object3 = object = this.npc.mU().a(NPC$Metadata.COLLIDABLE, !this.npc.nt()) != false ? jr.ALWAYS : jr.NEVER;
            if (object != jq2.rh()) {
                this.changed = true;
            }
            jq2.a((jr)object);
        }
        if (this.color != null && SUPPORT_GLOWING_COLOR && (jq2.getColor() == null || this.previousGlowingColor == null || this.color != this.previousGlowingColor)) {
            jq2.setColor(this.color);
            this.previousGlowingColor = this.color;
            this.changed = true;
        }
        if (!this.changed) {
            return;
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.hasMetadata($e$6)) continue;
            if (this.metadata.b(player.getUniqueId(), jq2.jx())) {
                jq2.a(player, jt.UPDATE);
                continue;
            }
            jq2.a(player, jt.ADD_OR_MODIFY);
            this.metadata.a(player.getUniqueId(), jq2.jx(), true);
        }
        jq2.refresh();
        this.changed = false;
    }

    static {
        $e$0 = nL.h("01+Xyrc41i2qDvh1SBfR", -251497123);
        $e$1 = nL.h("gAQJNAx5f1/k6gKuX7RS", 1084400310);
        $e$2 = nL.h("5W554YQ5qqMLtg==", -794458702);
        $e$3 = nL.h("l+Z9XrJ21N8+", 512693822);
        $e$4 = nL.h("Tt7ujA==", 977693452);
        $e$5 = nL.h("sdqSD1s=", 2119744159);
        $e$6 = nL.h("Q5C3", -883939581);
        $e$7 = nL.h("EqUPWS5+0rbzkLqNDU/uH+I=", -1921475095);
        $e$8 = nL.h("XdQiOx6PjPs=", 460484810);
        SUPPORT_COLLIDABLE_SETOPTION = true;
        SUPPORT_GLOWING_COLOR = false;
        SUPPORT_TAGS = false;
        SUPPORT_TEAM_SETOPTION = true;
        try {
            Entity.class.getDeclaredMethod($e$7, new Class[0]);
            SUPPORT_TAGS = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
        try {
            Team.class.getDeclaredMethod($e$8, new Class[0]);
            SUPPORT_GLOWING_COLOR = true;
        }
        catch (NoSuchMethodException | SecurityException exception) {
            // empty catch block
        }
    }
}

