/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.bukkit.NamespacedKey
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gG;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.nL;
import java.util.Collection;
import java.util.stream.Collectors;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;

@Requirements(kQ=true, kP=true)
public class gF {
    private final TemplateRegistry bee;
    private static final /* synthetic */ String bef;
    private static final /* synthetic */ String beg;
    private static final /* synthetic */ String beh;
    private static final /* synthetic */ String bei;
    private static final /* synthetic */ String bej;
    private static final /* synthetic */ String bek;
    private static final /* synthetic */ String bel;
    private static final /* synthetic */ String bem;
    private static final /* synthetic */ String ben;
    private static final /* synthetic */ String beo;

    public gF(gh gh2) {
        this.bee = gh2.io();
    }

    @Command(km={"template", "tpl"}, kv="apply (template namespace:)[template name]", kn="", ks={"apply"}, kr=2, fO="nexusnpc.templates.apply")
    public void k(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, kj=gG.class) String string) {
        Template template2 = null;
        if (string.contains(bef)) {
            template2 = this.bee.a(SpigotUtil.U(string));
        } else {
            Collection<Template> collection = this.bee.t1(string);
            if (collection.isEmpty()) {
                throw new CommandException(beg);
            }
            if (collection.size() > 1) {
                throw new CommandException(beh, string, Joiner.on((String)bei).join((Iterable)collection.stream().map(template -> template.nC()).collect(Collectors.toList())));
            }
            template2 = collection.iterator().next();
        }
        if (template2 == null) {
            throw new CommandException(beg);
        }
        template2.al(nPC);
        Messaging.b(commandSender, bej, template2.nC().getKey(), nPC.jx());
    }

    @Command(km={"template", "tpl"}, kv="generate (template namespace:)[name]", kn="", ks={"generate"}, kr=2, kq=2, fO="nexusnpc.templates.generate")
    public void l(CommandContext commandContext, CommandSender commandSender, NPC nPC, @Arg(value=1, kj=gG.class) String string) {
        NamespacedKey namespacedKey = SpigotUtil.q(string, bek);
        if (this.bee.a(namespacedKey) != null) {
            throw new CommandException(bel);
        }
        this.bee.a(namespacedKey, nPC);
        Messaging.b(commandSender, bem, nPC.jx());
    }

    @Command(km={"template", "tpl"}, kv="list", kn="", ks={"list"}, kr=1, kq=1, fO="nexusnpc.templates.list")
    @Requirements
    public void ah(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        Messaging.b(commandSender, ben, new Object[0]);
        for (Template template : this.bee.nD()) {
            Messaging.a(commandSender, beo + template.nC());
        }
    }

    static {
        bef = nL.h("4A==", -1147071501);
        beg = nL.h("PBHColCU0PfIrrTd8IyPBovX04UGNJIFkLlmDuCGtq9DUA==", 1979961695);
        beh = nL.h("RFbuVAa3GAKzI1aYYAsnLQ4wtUcYhxX1U68e9ZHV7YobLrWfH3YGKHlyXF8G9HjqgSnc9oxT", 603038209);
        bei = nL.h("IKg=", -1171441610);
        bej = nL.h("Ye7UVovJI2kSvoDgc6fmoLSPVRwUtjHvEWkwbUw8HmLusw==", -174703161);
        bek = nL.h("WIAR1wdPXfoQ", 1239501107);
        bel = nL.h("iBzoI8jbCwRlXjAziWhJcQEp+tCm+BZGG/Hr4CKXqKWERy8=", 357143379);
        bem = nL.h("1XwdSl4vhukmDm06XvT/nP5t0MxWUSDeSYvE+5+neBl8y9F80bpTxfCKWBa5", 352227002);
        ben = nL.h("Q/ZOuM0qlNRE151SkaOvrPTI0W7Eg0e1ICOHDQpDRRIOI81TWy4=", -535160683);
        beo = nL.h("ifyOib8Bg2sW", 1093027634);
    }
}

