package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public interface Navigator {
   void cancelNavigation();

   void a(CancelReason var1);

   boolean c(Location var1);

   boolean a(Location var1, NavigatorParameters var2);

   NavigatorParameters iI();

   EntityTarget iJ();

   NavigatorParameters iK();

   NPC getNPC();

   PathStrategy iL();

   Location getTargetAsLocation();

   TargetType getTargetType();

   boolean isNavigating();

   boolean iH();

   void q(boolean var1);

   void a(Entity var1, boolean var2);

   void d(Location var1);

   void b(Entity var1, boolean var2);

   void a(Function<NavigatorParameters, PathStrategy> var1);

   void a(Iterable<Vector> var1);

   void setTarget(Location var1);
}
