/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.adventure.title;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.Title$Times;
import nexus.libs.kyori.adventure.title.TitlePart$1;
import nexus.libs.kyori.adventure.title.TitlePart$2;
import nexus.libs.kyori.adventure.title.TitlePart$3;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface TitlePart<T> {
    public static final TitlePart<Component> TITLE = new TitlePart$1();
    public static final TitlePart<Component> SUBTITLE = new TitlePart$2();
    public static final TitlePart<Title$Times> TIMES = new TitlePart$3();
}

