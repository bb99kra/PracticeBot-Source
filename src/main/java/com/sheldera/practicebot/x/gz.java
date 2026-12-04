/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.exception.NPCLoadException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import java.util.WeakHashMap;
import org.bukkit.command.CommandSender;

@Requirements
public class gz {
    private final gh aUm;
    private final Map<CommandSender, Long> aUn = new WeakHashMap<CommandSender, Long>();
    private static final /* synthetic */ String aUo;
    private static final /* synthetic */ String aUp;
    private static final /* synthetic */ String aUq;
    private static final /* synthetic */ String aUr;
    private static final /* synthetic */ String aUs;
    private static final /* synthetic */ String aUt;
    private static final /* synthetic */ String aUu;
    private static final /* synthetic */ String aUv;
    private static final /* synthetic */ String aUw;
    private static final /* synthetic */ String aUxx;

    public gz(gh gh2) {
        this.aUm = gh2;
    }

    @Command(km={"nexusnpc"}, kn="", kq=0, fO="nexusnpc.admin")
    public void b(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Messaging.a(commandSender, lo.ak(aUo + this.aUm.getDescription().getVersion()));
        Messaging.a(commandSender, aUp);
        Messaging.a(commandSender, aUq);
        Messaging.a(commandSender, aUr);
    }

    @Command(km={"nexusnpc"}, kv="reload", kn="", ks={"reload", "load"}, kr=1, kq=1, fO="nexusnpc.admin")
    public void c(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Long l2;
        if (gw.WARN_ON_RELOAD.asBoolean() && ((l2 = this.aUn.get(commandSender)) == null || System.currentTimeMillis() > l2)) {
            Messaging.a(commandSender, aUs, new Object[0]);
            this.aUn.put(commandSender, System.currentTimeMillis() + 5000L);
            return;
        }
        Messaging.b(commandSender, aUt, new Object[0]);
        try {
            this.aUm.hs();
            Messaging.b(commandSender, aUu, new Object[0]);
        }
        catch (NPCLoadException nPCLoadException) {
            nPCLoadException.printStackTrace();
            throw new CommandException(aUv);
        }
    }

    @Command(km={"nexusnpc"}, kv="save", kn="", ks={"save"}, kr=1, kq=1, fO="nexusnpc.admin")
    public void d(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Messaging.b(commandSender, aUw, new Object[0]);
        this.aUm.pn();
        Messaging.b(commandSender, aUxx, new Object[0]);
    }

    static {
        aUo = nL.h("ihKn854YNWZgBx/9huAhOCZCURxT8pjYTQtZD6sG8zVCHsGlsNqncL68EsuFhUWYBhciLXc=", 1106355615);
        aUp = nL.h("hxcZlfuT91eIIfS/Hj5GPTni1NqPqi7ibFc8zeeNuGbf6LxYS/a86V8hZ7rWteNoFVjRjB4=", -1948747738);
        aUq = nL.h("WMy5iFYw0440A1+EyPY48Cb9bYPniFEQ3FQJAZjcIeFPHVQ8bnRNhIoG3SUNEnQEvSsLfmkintCyZ/Uz/zxv", -544929098);
        aUr = nL.h("sSFY+PWLyXEFxam9iTnD7Xw5L1AcfNOkr0oJE8sStZ2PuNVJymbe6SJrvtOhgv+0YA==", -1434570453);
        aUs = nL.h("VweylC2B5z2X+77qLeY1opNXMKJUO6L6/ifckwpFj2gR2u7JYA==", 890830124);
        aUt = nL.h("CcffxZ1cLAMFyvXWlVk+O4Y51xLg9H7McUFZHblNB3E=", -836090334);
        aUu = nL.h("Qol+f3c7zBbJEbGVhfBo6LLzdUjF23x2XZSeEbq+cA==", -978621768);
        aUv = nL.h("lmvUf4DXFom/2AMtUrZrZ41JznWzv1nYNEh76UzhVibQ2hDp5uA=", -710016392);
        aUw = nL.h("lbedg3W3Ba3llkfP0Mi7x28APrs+J3fBrVRyg8c=", -1051122206);
        aUxx = nL.h("BktBg8YFUKvJhPqviK8/0c+FxPKH5L47gqtgGQ==", 341849554);
    }
}

