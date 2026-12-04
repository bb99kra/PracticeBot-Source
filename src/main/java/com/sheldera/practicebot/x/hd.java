/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.Directional
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.metadata.Metadatable
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.event.NPCSelectEvent;
import com.sheldera.nexusnpc.api.event.NexusGetSelectedNPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gR;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.Directional;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;

public class hd
implements NPCSelector,
Listener {
    private UUID bfT;
    private final Plugin bfU;
    private static final /* synthetic */ String bfV;
    private static final /* synthetic */ String bfW;
    private static final /* synthetic */ String bfX;
    private static final /* synthetic */ String bfY;
    private static final /* synthetic */ String bfZ;
    private static final /* synthetic */ String bga;

    public hd(Plugin plugin) {
        this.bfU = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
    }

    @Override
    public void k(CommandSender commandSender) {
        if (commandSender instanceof ConsoleCommandSender) {
            this.bfT = null;
        } else if (commandSender instanceof Metadatable) {
            this.b((Metadatable)commandSender);
        }
    }

    @Override
    public NPC l(CommandSender commandSender) {
        NexusGetSelectedNPCEvent nexusGetSelectedNPCEvent = new NexusGetSelectedNPCEvent(commandSender);
        Bukkit.getPluginManager().callEvent((Event)nexusGetSelectedNPCEvent);
        if (nexusGetSelectedNPCEvent.lK() != null) {
            return nexusGetSelectedNPCEvent.lK();
        }
        if (commandSender instanceof Player) {
            return this.a((Metadatable)((Player)commandSender));
        }
        if (commandSender instanceof BlockCommandSender) {
            return this.a((Metadatable)((BlockCommandSender)commandSender).getBlock());
        }
        if (commandSender instanceof ConsoleCommandSender) {
            if (this.bfT == null) {
                return null;
            }
            return NexusCoreAPI.il().o(this.bfT);
        }
        return null;
    }

    private NPC a(Metadatable metadatable) {
        List list = metadatable.getMetadata(bfV);
        if (list.size() == 0) {
            return null;
        }
        if (((MetadataValue)list.get(0)).value() == null) {
            metadatable.removeMetadata(bfV, this.bfU);
            return null;
        }
        return NexusCoreAPI.il().o((UUID)((MetadataValue)list.get(0)).value());
    }

    @EventHandler
    private void onNPCRemove(NPCRemoveEvent nPCRemoveEvent) {
        NPC nPC = nPCRemoveEvent.getNPC();
        List list = (List)nPC.mU().l1(bfW);
        if (list == null) {
            return;
        }
        for (String string : list) {
            if (string.equals(bfX)) {
                this.bfT = null;
                continue;
            }
            if (string.startsWith(bfY)) {
                String[] stringArray = string.substring(1).split(bfZ);
                World world = Bukkit.getWorld((String)stringArray[0]);
                if (world == null) continue;
                Block block = world.getBlockAt(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]));
                this.b((Metadatable)block);
                continue;
            }
            this.b((Metadatable)Bukkit.getPlayer((UUID)UUID.fromString(string)));
        }
        nPC.mU().n0(bfW);
    }

    @EventHandler
    private void onNPCRightClick(NPCRightClickEvent nPCRightClickEvent) {
        Player player = nPCRightClickEvent.kY();
        NPC nPC = nPCRightClickEvent.getNPC();
        List list = player.getMetadata(bfV);
        if ((list == null || list.size() == 0 || ((MetadataValue)list.get(0)).asInt() != nPC.mY()) && lp.e(player, gw.SELECTION_ITEM.asString()) && nPC.l(Owner.class).isOwnedBy((CommandSender)player)) {
            player.removeMetadata(bfV, this.bfU);
            this.d((CommandSender)player, nPC);
            if (!gw.SELECTION_MESSAGE.asString().isEmpty()) {
                Messaging.a((CommandSender)player, (Object)gw.SELECTION_MESSAGE.asString(), nPC);
            }
            nPCRightClickEvent.y(true);
        }
    }

    private void b(Metadatable metadatable) {
        if (metadatable != null) {
            metadatable.removeMetadata(bfV, this.bfU);
        }
    }

    @Override
    public void d(CommandSender commandSender, NPC nPC) {
        ArrayList<String> arrayList = (ArrayList<String>)nPC.mU().l1(bfW);
        if (arrayList == null) {
            arrayList = new ArrayList<String>();
            nPC.mU().a(bfW, arrayList);
        }
        if (commandSender instanceof Player) {
            Player player = (Player)commandSender;
            this.a(nPC, (Metadatable)player);
            arrayList.add(player.getUniqueId().toString());
            gR.s(player);
        } else if (commandSender instanceof BlockCommandSender) {
            Block block = ((BlockCommandSender)commandSender).getBlock();
            while (block != null) {
                this.a(nPC, (Metadatable)block);
                arrayList.add(this.f(block));
                if (block.getBlockData() instanceof Directional) {
                    if ((block = block.getRelative(((Directional)block.getBlockData()).getFacing())).getType().name().contains(bga)) continue;
                    block = null;
                    continue;
                }
                block = null;
            }
        } else if (commandSender instanceof ConsoleCommandSender) {
            this.bfT = nPC.iE();
            arrayList.add(bfX);
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCSelectEvent(nPC, commandSender));
    }

    private void a(NPC nPC, Metadatable metadatable) {
        if (metadatable.hasMetadata(bfV)) {
            metadatable.removeMetadata(bfV, this.bfU);
        }
        metadatable.setMetadata(bfV, (MetadataValue)new FixedMetadataValue(this.bfU, (Object)nPC.iE()));
    }

    private String f(Block block) {
        return '@' + block.getWorld().getName() + bfZ + Integer.toString(block.getX()) + bfZ + Integer.toString(block.getY()) + bfZ + Integer.toString(block.getZ());
    }

    static {
        bfV = nL.h("hJypBZbTwbw=", -58221418);
        bfW = nL.h("xRugf1q0KYK6", 1310418103);
        bfX = nL.h("tb8SWjBZ6Q==", 1377294364);
        bfY = nL.h("Dw==", -895192608);
        bfZ = nL.h("Jg==", 598163701);
        bga = nL.h("bdHEvGwIF9i6o3WGfw==", 575892107);
    }
}

