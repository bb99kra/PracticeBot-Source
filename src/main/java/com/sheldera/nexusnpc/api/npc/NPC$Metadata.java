/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.reflect.TypeToken
 */
package com.sheldera.nexusnpc.api.npc;

import com.google.common.reflect.TypeToken;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata$1;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata$2;
import com.sheldera.practicebot.x.nL;
import nexus.libs.kyori.adventure.text.Component;

public final class NPC$Metadata
extends Enum<NPC$Metadata> {
    public static final /* enum */ NPC$Metadata ACTIVATION_RANGE;
    public static final /* enum */ NPC$Metadata AGGRESSIVE;
    public static final /* enum */ NPC$Metadata ALWAYS_USE_NAME_HOLOGRAM;
    public static final /* enum */ NPC$Metadata AMBIENT_SOUND;
    public static final /* enum */ NPC$Metadata BOUNDING_BOX_FUNCTION;
    public static final /* enum */ NPC$Metadata COLLIDABLE;
    public static final /* enum */ NPC$Metadata DAMAGE_OTHERS;
    public static final /* enum */ NPC$Metadata DEATH_SOUND;
    public static final /* enum */ NPC$Metadata DEFAULT_PROTECTED;
    public static final /* enum */ NPC$Metadata DISABLE_DEFAULT_STUCK_ACTION;
    public static final /* enum */ NPC$Metadata DROPS_ITEMS;
    public static final /* enum */ NPC$Metadata FLUID_PUSHABLE;
    public static final /* enum */ NPC$Metadata FLYABLE;
    public static final /* enum */ NPC$Metadata FORCE_PACKET_UPDATE;
    public static final /* enum */ NPC$Metadata GLOWING;
    public static final /* enum */ NPC$Metadata HOLOGRAM_RENDERER;
    public static final /* enum */ NPC$Metadata HURT_SOUND;
    public static final /* enum */ NPC$Metadata ITEM_AMOUNT;
    public static final /* enum */ NPC$Metadata ITEM_DATA;
    public static final /* enum */ NPC$Metadata ITEM_ID;
    public static final /* enum */ NPC$Metadata JUMP_POWER_SUPPLIER;
    public static final /* enum */ NPC$Metadata KEEP_CHUNK_LOADED;
    public static final /* enum */ NPC$Metadata KNOCKBACK;
    public static final /* enum */ NPC$Metadata LEASH_PROTECTED;
    public static final /* enum */ NPC$Metadata MINECART_OFFSET;
    public static final /* enum */ NPC$Metadata NAMEPLATE_VISIBLE;
    public static final /* enum */ NPC$Metadata NPC_SPAWNING_IN_PROGRESS;
    public static final /* enum */ NPC$Metadata PACKET_UPDATE_DELAY;
    public static final /* enum */ NPC$Metadata PATHFINDER_OPEN_DOORS;
    public static final /* enum */ NPC$Metadata PICKUP_ITEMS;
    public static final /* enum */ NPC$Metadata PLAYER_FOOD_TICK;
    public static final /* enum */ NPC$Metadata REMOVE_FROM_PLAYERLIST;
    public static final /* enum */ NPC$Metadata REMOVE_FROM_TABLIST;
    public static final /* enum */ NPC$Metadata RESET_PITCH_ON_TICK;
    public static final /* enum */ NPC$Metadata RESET_YAW_ON_SPAWN;
    public static final /* enum */ NPC$Metadata RESPAWN_DELAY;
    public static final /* enum */ NPC$Metadata SCOREBOARD_FAKE_TEAM_NAME;
    public static final /* enum */ NPC$Metadata SHOULD_SAVE;
    public static final /* enum */ NPC$Metadata SILENT;
    public static final /* enum */ NPC$Metadata SPAWN_NODAMAGE_TICKS;
    public static final /* enum */ NPC$Metadata SWIM;
    public static final /* enum */ NPC$Metadata TEXT_DISPLAY_COMPONENT;
    public static final /* enum */ NPC$Metadata TRACKING_RANGE;
    public static final /* enum */ NPC$Metadata USE_MINECRAFT_AI;
    public static final /* enum */ NPC$Metadata USING_HELD_ITEM;
    public static final /* enum */ NPC$Metadata USING_OFFHAND_ITEM;
    public static final /* enum */ NPC$Metadata VILLAGER_BLOCK_TRADES;
    public static final /* enum */ NPC$Metadata WATER_SPEED_MODIFIER;
    private final String key;
    private final boolean strict;
    private final TypeToken<?> type;
    private static final /* synthetic */ NPC$Metadata[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;
    private static final /* synthetic */ String $e$d;
    private static final /* synthetic */ String $e$e;
    private static final /* synthetic */ String $e$f;
    private static final /* synthetic */ String $e$10;
    private static final /* synthetic */ String $e$11;
    private static final /* synthetic */ String $e$12;
    private static final /* synthetic */ String $e$13;
    private static final /* synthetic */ String $e$14;
    private static final /* synthetic */ String $e$15;
    private static final /* synthetic */ String $e$16;
    private static final /* synthetic */ String $e$17;
    private static final /* synthetic */ String $e$18;
    private static final /* synthetic */ String $e$19;
    private static final /* synthetic */ String $e$1a;
    private static final /* synthetic */ String $e$1b;
    private static final /* synthetic */ String $e$1c;
    private static final /* synthetic */ String $e$1d;
    private static final /* synthetic */ String $e$1e;
    private static final /* synthetic */ String $e$1f;
    private static final /* synthetic */ String $e$20;
    private static final /* synthetic */ String $e$21;
    private static final /* synthetic */ String $e$22;
    private static final /* synthetic */ String $e$23;
    private static final /* synthetic */ String $e$24;
    private static final /* synthetic */ String $e$25;
    private static final /* synthetic */ String $e$26;
    private static final /* synthetic */ String $e$27;
    private static final /* synthetic */ String $e$28;
    private static final /* synthetic */ String $e$29;
    private static final /* synthetic */ String $e$2a;
    private static final /* synthetic */ String $e$2b;
    private static final /* synthetic */ String $e$2c;
    private static final /* synthetic */ String $e$2d;
    private static final /* synthetic */ String $e$2e;
    private static final /* synthetic */ String $e$2f;
    private static final /* synthetic */ String $e$30;
    private static final /* synthetic */ String $e$31;
    private static final /* synthetic */ String $e$32;
    private static final /* synthetic */ String $e$33;
    private static final /* synthetic */ String $e$34;
    private static final /* synthetic */ String $e$35;
    private static final /* synthetic */ String $e$36;
    private static final /* synthetic */ String $e$37;
    private static final /* synthetic */ String $e$38;
    private static final /* synthetic */ String $e$39;
    private static final /* synthetic */ String $e$3a;
    private static final /* synthetic */ String $e$3b;
    private static final /* synthetic */ String $e$3c;
    private static final /* synthetic */ String $e$3d;
    private static final /* synthetic */ String $e$3e;
    private static final /* synthetic */ String $e$3f;
    private static final /* synthetic */ String $e$40;
    private static final /* synthetic */ String $e$41;
    private static final /* synthetic */ String $e$42;
    private static final /* synthetic */ String $e$43;
    private static final /* synthetic */ String $e$44;
    private static final /* synthetic */ String $e$45;
    private static final /* synthetic */ String $e$46;
    private static final /* synthetic */ String $e$47;
    private static final /* synthetic */ String $e$48;
    private static final /* synthetic */ String $e$49;
    private static final /* synthetic */ String $e$4a;
    private static final /* synthetic */ String $e$4b;
    private static final /* synthetic */ String $e$4c;
    private static final /* synthetic */ String $e$4d;
    private static final /* synthetic */ String $e$4e;
    private static final /* synthetic */ String $e$4f;
    private static final /* synthetic */ String $e$50;
    private static final /* synthetic */ String $e$51;
    private static final /* synthetic */ String $e$52;
    private static final /* synthetic */ String $e$53;
    private static final /* synthetic */ String $e$54;
    private static final /* synthetic */ String $e$55;
    private static final /* synthetic */ String $e$56;
    private static final /* synthetic */ String $e$57;
    private static final /* synthetic */ String $e$58;
    private static final /* synthetic */ String $e$59;
    private static final /* synthetic */ String $e$5a;
    private static final /* synthetic */ String $e$5b;
    private static final /* synthetic */ String $e$5c;
    private static final /* synthetic */ String $e$5d;
    private static final /* synthetic */ String $e$5e;
    private static final /* synthetic */ String $e$5f;

    public static NPC$Metadata[] values() {
        return (NPC$Metadata[])$VALUES.clone();
    }

    public static NPC$Metadata valueOf(String string) {
        return Enum.valueOf(NPC$Metadata.class, string);
    }

    private NPC$Metadata(String string2, Class<?> clazz) {
        this(string2, TypeToken.of(clazz), true);
    }

    private NPC$Metadata(String string2, TypeToken<?> typeToken) {
        this(string2, typeToken, true);
    }

    private NPC$Metadata(String string2, TypeToken<?> typeToken, boolean bl2) {
        this.key = string2;
        this.type = typeToken;
        this.strict = bl2;
    }

    public boolean accepts(Class<? extends Object> clazz) {
        return !this.strict || this.type.isSupertypeOf(clazz);
    }

    public String getKey() {
        return this.key;
    }

    public TypeToken<?> getType() {
        return this.type;
    }

    public static NPC$Metadata byKey(String string) {
        for (NPC$Metadata nPC$Metadata : NPC$Metadata.values()) {
            if (!nPC$Metadata.key.equals(string)) continue;
            return nPC$Metadata;
        }
        return null;
    }

    public static NPC$Metadata byName(String string) {
        try {
            return NPC$Metadata.valueOf(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    private static /* synthetic */ NPC$Metadata[] $values() {
        return new NPC$Metadata[]{ACTIVATION_RANGE, AGGRESSIVE, ALWAYS_USE_NAME_HOLOGRAM, AMBIENT_SOUND, BOUNDING_BOX_FUNCTION, COLLIDABLE, DAMAGE_OTHERS, DEATH_SOUND, DEFAULT_PROTECTED, DISABLE_DEFAULT_STUCK_ACTION, DROPS_ITEMS, FLUID_PUSHABLE, FLYABLE, FORCE_PACKET_UPDATE, GLOWING, HOLOGRAM_RENDERER, HURT_SOUND, ITEM_AMOUNT, ITEM_DATA, ITEM_ID, JUMP_POWER_SUPPLIER, KEEP_CHUNK_LOADED, KNOCKBACK, LEASH_PROTECTED, MINECART_OFFSET, NAMEPLATE_VISIBLE, NPC_SPAWNING_IN_PROGRESS, PACKET_UPDATE_DELAY, PATHFINDER_OPEN_DOORS, PICKUP_ITEMS, PLAYER_FOOD_TICK, REMOVE_FROM_PLAYERLIST, REMOVE_FROM_TABLIST, RESET_PITCH_ON_TICK, RESET_YAW_ON_SPAWN, RESPAWN_DELAY, SCOREBOARD_FAKE_TEAM_NAME, SHOULD_SAVE, SILENT, SPAWN_NODAMAGE_TICKS, SWIM, TEXT_DISPLAY_COMPONENT, TRACKING_RANGE, USE_MINECRAFT_AI, USING_HELD_ITEM, USING_OFFHAND_ITEM, VILLAGER_BLOCK_TRADES, WATER_SPEED_MODIFIER};
    }

    static {
        $e$0 = nL.h("GsycTe9S/IOur1hhGQvKeQ==", 869728472);
        $e$1 = nL.h("JYnzGirl0FzCnzSf4DDAYQ==", 2093768902);
        $e$2 = nL.h("JjA/WX9lgpIMjw==", -42733260);
        $e$3 = nL.h("0nkQaOJq0Ing9H9YstxsyM0=", -1309315869);
        $e$4 = nL.h("6li0M8xEAdzSd0/g1UEOaPkVJGgdAIyj", 1547375040);
        $e$5 = nL.h("NQOuw2toYS/20VArknlEJuC7kMHlQfGt", 258784811);
        $e$6 = nL.h("W/bds/MGCidmYb9bKQ==", -1927391882);
        $e$7 = nL.h("uVnczgrtY6Ge+J2ReQ==", 2101598444);
        $e$8 = nL.h("ZfhmaAk/6SHNDY9S0UCBlgOSHRCM", -674576356);
        $e$9 = nL.h("wf58dmcpot6Ojz/XrX+Lpd0/tYqJ", -979681671);
        $e$a = nL.h("iNyrXAMzFTQHgw==", 464706697);
        $e$b = nL.h("wgPiO/WFEhDHHA==", 1456909843);
        $e$c = nL.h("QpBuQ3YkUMlZx83R5A==", 1256528948);
        $e$d = nL.h("79jpUCHGRwD2oFNhsg==", -162030706);
        $e$e = nL.h("flegUhHMFR2ubcQ=", -597604900);
        $e$f = nL.h("UydNjWDnTPAw4OI=", -1837281417);
        $e$10 = nL.h("WeIg6NoyKVq7BY7dh5K+VAc=", 605163867);
        $e$11 = nL.h("3o9mN3OaExV7", -2133654295);
        $e$12 = nL.h("netK6ii7/fnUI+0u7GIcpQyizHRQySKNrN2+RA==", 1901522444);
        $e$13 = nL.h("OFE/XhURM6wiXN2jMuK3ec14+UWaDVlu3lL2Dg==", -1641132955);
        $e$14 = nL.h("XqJYObl2Gfq4EPs=", -979867171);
        $e$15 = nL.h("RvkYP1yGRvTSuZQ=", 118169719);
        $e$16 = nL.h("xf+zFdIe5M75wpiz+dQ=", 1093680032);
        $e$17 = nL.h("BTp9RIDgkJmuEy5CB/I=", -1033419759);
        $e$18 = nL.h("WF24w/JWew==", -573163197);
        $e$19 = nL.h("BTE4ympJhg==", 959763313);
        $e$1a = nL.h("N/3lBGyRSI2r6HnHu62+SvUlIA==", 1989283296);
        $e$1b = nL.h("l2k9bFSkzYAAD7pDHiYjenZgGA==", -908862853);
        $e$1c = nL.h("SUrWynD+FQ==", -1534027830);
        $e$1d = nL.h("B9nNrN5R3w==", -546455141);
        $e$1e = nL.h("6Jo9GiqAiasEn/HvUcAubVc=", 60349992);
        $e$1f = nL.h("9bbKb9/FB+kSMnmHLx1DMSc=", 1074445701);
        $e$20 = nL.h("y3S+WSEKBgFYSw==", -1164021916);
        $e$21 = nL.h("2EaN4M4Q7/DYAw==", 1141779692);
        $e$22 = nL.h("fVpcQ3oavbtwFpw=", -1038344382);
        $e$23 = nL.h("sUrQgaQ+wYMSt9ljNI4kfg==", -915561080);
        $e$24 = nL.h("U7WxxwuD1LsL", -268172483);
        $e$25 = nL.h("OAvYRYycMLPGCNNCzjk=", 1966230021);
        $e$26 = nL.h("JLsjPG6LhQ==", -1656259490);
        $e$27 = nL.h("LNZaSwCD/QsqHytP", 1985817556);
        $e$28 = nL.h("qqmNrT40sRpbA4HxDTBIKzCNyA==", -1007117490);
        $e$29 = nL.h("/jsAXQlwXlsUbvLfc0AsA/nkmQ==", 80409472);
        $e$2a = nL.h("6bPOLjBhw+s009sR78oV0MA=", 1158843434);
        $e$2b = nL.h("DBZsgisF1p7qzZXkdJ0zHQk=", 222697824);
        $e$2c = nL.h("EuEckPYT/9TG", 478304001);
        $e$2d = nL.h("EGVUTEQRIiDB", 21177866);
        $e$2e = nL.h("AwKv/WOSXaghAYYAnBKK", 2001991669);
        $e$2f = nL.h("By7iuDSibBWijhHoVCx2", -613268640);
        $e$30 = nL.h("kPxkAvSjYddGoVa73BX/", -1518911447);
        $e$31 = nL.h("Jjgnlc/tMLUCHcZs+rTLM4ol6EA=", 2133139124);
        $e$32 = nL.h("NeEPB2u4l+VkEJfh2tz1Hwo=", -831778139);
        $e$33 = nL.h("tqOWwLK4RaVWPkj4TW2xg3M=", 1676351722);
        $e$34 = nL.h("LO4f653PJyc9n9gCUSZW9rK97WlHvuAN", -1604601200);
        $e$35 = nL.h("Rohwd7o7gOHrJ0gVlaxSYcfeNgHL+ofjSWVyCkuo", 1480089040);
        $e$36 = nL.h("dg36agVsafsjLHYW4h/L3Y1nEg==", -875588906);
        $e$37 = nL.h("O4rmMnYt/jndAz0BXUu1DyKmnQ==", -350163159);
        $e$38 = nL.h("re/yMCdApEwOZNjY6tPJLCIZW4jy", 174975780);
        $e$39 = nL.h("OR7AjDalGlMUaRHlb2W+SK6LwyDg", -1812142968);
        $e$3a = nL.h("IQVh/1UEBp6ZZLsG", 1094976073);
        $e$3b = nL.h("uynnpL8ZnpiSijSh", 1628880639);
        $e$3c = nL.h("y3ojf7rctPBkc2gki714xg==", 1339078679);
        $e$3d = nL.h("c4jmpfyCrcV8ZNE55VcQGA==", 816091347);
        $e$3e = nL.h("JYrGVgrNpQRsk3tbilz+9ZL0Mq7rhA==", -1353523621);
        $e$3f = nL.h("klFazp60pljeqqPtuK0ZM6ARzPU=", -1162849698);
        $e$40 = nL.h("2bfu7OZqa9TyseWbYn2qYlmlMw==", 1218822299);
        $e$41 = nL.h("xXYXLsx2LJ/BOP7LoAN53Ek=", -22706131);
        $e$42 = nL.h("92G62vqOd5IXhDfnWfRHUmpPrA==", -352161998);
        $e$43 = nL.h("5ffcmH7+AvwNuz7YChR07d+SPA==", 1437306593);
        $e$44 = nL.h("pV9uXUDvLxeREhoYOcVlQjI3", -638040579);
        $e$45 = nL.h("heBUSzmp7bwnkVa0gHeK84N1", -573226967);
        $e$46 = nL.h("TB6QTjHEU/SXguOcSA==", 1460524524);
        $e$47 = nL.h("X/wxIEUA3byGEEylIQ==", -6020936);
        $e$48 = nL.h("90YECgRDEaxjUXRfpKLPIKN4FNNqI114sA==", 1882243379);
        $e$49 = nL.h("RIPNyTeCI2rS3PvyqID9twVP/gDJgzd5nA==", -1236565059);
        $e$4a = nL.h("FyihLQk4HDpCdwQ=", 1297715267);
        $e$4b = nL.h("tnrcbMNpG0j3Zh8=", -203123813);
        $e$4c = nL.h("FjtEFyil", 88113394);
        $e$4d = nL.h("ExGoC9R6AXV3sTSVKw==", -1713521989);
        $e$4e = nL.h("HFnIR88VmPcLfSX5WWFWVo9zuIc=", 983252868);
        $e$4f = nL.h("CHpLL1pLFuxN6VXcVMVRChGNmtk=", 2012774026);
        $e$50 = nL.h("39A4WQ==", -1702929223);
        $e$51 = nL.h("C3u+OA==", 1522751917);
        $e$52 = nL.h("fOJ9woARpDVU23iumBaNXMClBQMZ8g==", -811522898);
        $e$53 = nL.h("4QoU2X+zL4M70ozYSE5CLasDYpsiYA==", -1524987302);
        $e$54 = nL.h("Kel1kskYuNk73likrfY=", 2054860161);
        $e$55 = nL.h("UmDGjpyniSo7U9dgUPsKHx0=", 373170052);
        $e$56 = nL.h("fvzdzupn04E4L/P1rAWetw==", 1934704102);
        $e$57 = nL.h("Of5ZzDcH6qJ/zS+k", -456251923);
        $e$58 = nL.h("jw6ejxAlHvhLmHVVMG8p", -1880506298);
        $e$59 = nL.h("FQBFJUKvBMT5GMJH23BZ", -52432526);
        $e$5a = nL.h("ZnPr1E1AE+4u9TW8BeaPjxpr", -1360454496);
        $e$5b = nL.h("NytxuuVDlA+4XKm9S+y0vhBw", -1807444504);
        $e$5c = nL.h("jjGkFUnS80vIe3UWR5wsBqfnjdxf", -2959066);
        $e$5d = nL.h("4xFJtJnYyzRggXC93dyR", -104013262);
        $e$5e = nL.h("k5KYw1STTN86JZz37cYZgYtHTIg=", -341708821);
        $e$5f = nL.h("JKsevyox2KnuR3GyEbKKI1/plJQ=", 545481613);
        ACTIVATION_RANGE = new NPC$Metadata($e$1, Integer.class);
        AGGRESSIVE = new NPC$Metadata($e$3, Boolean.class);
        ALWAYS_USE_NAME_HOLOGRAM = new NPC$Metadata($e$5, Boolean.class);
        AMBIENT_SOUND = new NPC$Metadata($e$7, String.class);
        BOUNDING_BOX_FUNCTION = new NPC$Metadata($e$9, new NPC$Metadata$1(), false);
        COLLIDABLE = new NPC$Metadata($e$b, Boolean.class);
        DAMAGE_OTHERS = new NPC$Metadata($e$d, Boolean.class);
        DEATH_SOUND = new NPC$Metadata($e$f, String.class);
        DEFAULT_PROTECTED = new NPC$Metadata($e$11, Boolean.class);
        DISABLE_DEFAULT_STUCK_ACTION = new NPC$Metadata($e$13, Boolean.class);
        DROPS_ITEMS = new NPC$Metadata($e$15, Boolean.class);
        FLUID_PUSHABLE = new NPC$Metadata($e$17, Boolean.class);
        FLYABLE = new NPC$Metadata($e$19, Boolean.class);
        FORCE_PACKET_UPDATE = new NPC$Metadata($e$1b, Boolean.class);
        GLOWING = new NPC$Metadata($e$1d, Boolean.class);
        HOLOGRAM_RENDERER = new NPC$Metadata($e$1f, TypeToken.of(Object.class), false);
        HURT_SOUND = new NPC$Metadata($e$21, String.class);
        ITEM_AMOUNT = new NPC$Metadata($e$23, Integer.class);
        ITEM_DATA = new NPC$Metadata($e$25, Byte.class);
        ITEM_ID = new NPC$Metadata($e$27, String.class);
        JUMP_POWER_SUPPLIER = new NPC$Metadata($e$29, new NPC$Metadata$2(), false);
        KEEP_CHUNK_LOADED = new NPC$Metadata($e$2b, Boolean.class);
        KNOCKBACK = new NPC$Metadata($e$2d, Boolean.class);
        LEASH_PROTECTED = new NPC$Metadata($e$2f, Boolean.class);
        MINECART_OFFSET = new NPC$Metadata($e$31, Integer.class);
        NAMEPLATE_VISIBLE = new NPC$Metadata($e$33, TypeToken.of(Boolean.class), false);
        NPC_SPAWNING_IN_PROGRESS = new NPC$Metadata($e$35, Boolean.class);
        PACKET_UPDATE_DELAY = new NPC$Metadata($e$37, Integer.class);
        PATHFINDER_OPEN_DOORS = new NPC$Metadata($e$39, Boolean.class);
        PICKUP_ITEMS = new NPC$Metadata($e$3b, Boolean.class);
        PLAYER_FOOD_TICK = new NPC$Metadata($e$3d, Boolean.class);
        REMOVE_FROM_PLAYERLIST = new NPC$Metadata($e$3f, Boolean.class);
        REMOVE_FROM_TABLIST = new NPC$Metadata($e$41, Boolean.class);
        RESET_PITCH_ON_TICK = new NPC$Metadata($e$43, Boolean.class);
        RESET_YAW_ON_SPAWN = new NPC$Metadata($e$45, Boolean.class);
        RESPAWN_DELAY = new NPC$Metadata($e$47, Integer.class);
        SCOREBOARD_FAKE_TEAM_NAME = new NPC$Metadata($e$49, String.class);
        SHOULD_SAVE = new NPC$Metadata($e$4b, Boolean.class);
        SILENT = new NPC$Metadata($e$4d, Boolean.class);
        SPAWN_NODAMAGE_TICKS = new NPC$Metadata($e$4f, Integer.class);
        SWIM = new NPC$Metadata($e$51, Boolean.class);
        TEXT_DISPLAY_COMPONENT = new NPC$Metadata($e$53, TypeToken.of(Component.class), false);
        TRACKING_RANGE = new NPC$Metadata($e$55, Integer.class);
        USE_MINECRAFT_AI = new NPC$Metadata($e$57, Boolean.class);
        USING_HELD_ITEM = new NPC$Metadata($e$59, Boolean.class);
        USING_OFFHAND_ITEM = new NPC$Metadata($e$5b, Boolean.class);
        VILLAGER_BLOCK_TRADES = new NPC$Metadata($e$5d, Boolean.class);
        WATER_SPEED_MODIFIER = new NPC$Metadata($e$5f, Float.class);
        $VALUES = NPC$Metadata.$values();
    }
}

