/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.TextDisplay
 *  org.bukkit.entity.TextDisplay$TextAlignment
 */
package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Color;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TextDisplay;

@TraitName(value="textdisplaytrait")
public class TextDisplayTrait
extends Trait
implements Cloneable {
    @Persist
    private TextDisplay.TextAlignment alignment;
    @Persist
    private Color bgcolor;
    @Persist
    private Integer lineWidth;
    @Persist
    private Boolean seeThrough;
    @Persist
    private Boolean shadowed;
    @Persist
    private String text;
    private static final /* synthetic */ String $e$0;

    public TextDisplayTrait() {
        super($e$0);
    }

    public TextDisplayTrait clone() {
        TextDisplayTrait textDisplayTrait = new TextDisplayTrait();
        textDisplayTrait.alignment = this.alignment;
        textDisplayTrait.bgcolor = this.bgcolor;
        textDisplayTrait.lineWidth = this.lineWidth;
        textDisplayTrait.shadowed = this.shadowed;
        textDisplayTrait.seeThrough = this.seeThrough;
        textDisplayTrait.text = this.text;
        return textDisplayTrait;
    }

    public TextDisplay.TextAlignment getAlignment() {
        return this.alignment;
    }

    public Color getBackgroundColor() {
        return this.bgcolor;
    }

    public Integer getLineWidth() {
        return this.lineWidth;
    }

    public String getText() {
        return this.text;
    }

    public Boolean isSeeThrough() {
        return this.seeThrough;
    }

    public Boolean isShadowed() {
        return this.shadowed;
    }

    @Override
    public void onSpawn() {
        if (!(this.npc.getCosmeticEntity() instanceof TextDisplay)) {
            return;
        }
        TextDisplay textDisplay = (TextDisplay)this.npc.jw();
        if (this.text != null) {
            lc.setTextDisplayComponent((Entity)textDisplay, Messaging.G(this.text));
        }
        if (this.shadowed != null) {
            textDisplay.setShadowed(this.shadowed.booleanValue());
        }
        if (this.seeThrough != null) {
            textDisplay.setSeeThrough(this.seeThrough.booleanValue());
        }
        if (this.lineWidth != null) {
            textDisplay.setLineWidth(this.lineWidth.intValue());
        }
        if (this.alignment != null) {
            textDisplay.setAlignment(this.alignment);
        }
        if (this.bgcolor != null) {
            textDisplay.setBackgroundColor(this.bgcolor);
        }
    }

    public void setAlignment(TextDisplay.TextAlignment textAlignment) {
        this.alignment = textAlignment;
    }

    public void setBackgroundColor(Color color) {
        this.bgcolor = color;
    }

    public void setLineWidth(Integer n2) {
        this.lineWidth = n2;
    }

    public void setSeeThrough(Boolean bl2) {
        this.seeThrough = bl2;
    }

    public void setShadowed(Boolean bl2) {
        this.shadowed = bl2;
    }

    public void setText(String string) {
        this.text = string;
    }

    @Command(km={"npc"}, kv="textdisplay --shadowed [true|false] --seethrough [true|false] --line_width [width] --text [text]", kn="", ks={"textdisplay"}, kr=1, kq=1, fO="nexusnpc.npc.textdisplay")
    @Requirements(kQ=true, kP=true, kM={EntityType.TEXT_DISPLAY})
    public static void display(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Flag(kL={"shadowed"}) Boolean bl2, @Flag(kL={"seethrough"}) Boolean bl3, @Flag(kL={"line_width"}) Integer n2, @Flag(kL={"text"}) String string, @Flag(kL={"bgcolor"}) Color color, @Flag(kL={"alignment"}) TextDisplay.TextAlignment textAlignment) {
        TextDisplayTrait textDisplayTrait = nPC.l(TextDisplayTrait.class);
        String string2 = "";
        if (bl2 != null) {
            textDisplayTrait.setShadowed(bl2);
        }
        if (bl3 != null) {
            textDisplayTrait.setSeeThrough(bl3);
        }
        if (n2 != null) {
            textDisplayTrait.setLineWidth(n2);
        }
        if (textAlignment != null) {
            textDisplayTrait.setAlignment(textAlignment);
        }
        if (color != null) {
            textDisplayTrait.setBackgroundColor(color);
        }
        if (string != null) {
            textDisplayTrait.setText(string);
        }
        if (nPC.nv()) {
            textDisplayTrait.onSpawn();
        }
        if (!string2.isEmpty()) {
            Messaging.a(commandSender, string2.trim());
        }
    }

    static {
        $e$0 = nL.h("FqCTMDt82S/93d7xGNw9Yw==", 1653357985);
    }
}

