/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.text.minimessage.tag.ParserDirective$1;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ParserDirective
extends Tag {
    public static final Tag RESET = new ParserDirective$1();
}

