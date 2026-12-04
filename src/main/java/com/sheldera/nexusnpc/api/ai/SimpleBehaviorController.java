package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.Selector;

public class SimpleBehaviorController implements BehaviorController {
   private boolean apk;
   private boolean apl;
   private final Selector apm = Selector.a().jM();

   @Override
   public void a(Behavior var1) {
      this.apm.a(var1);
   }

   @Override
   public void clear() {
      this.apm.reset();
      this.apm.jG().clear();
      this.apk = false;
   }

   @Override
   public boolean iH() {
      return this.apl;
   }

   @Override
   public void b(Behavior var1) {
      this.apm.b(var1);
   }

   @Override
   public void run() {
      if (!this.apl && (this.apk || this.apm.shouldExecute())) {
         this.apk = true;
         switch (this.apm.run()) {
            case FAILURE:
            case SUCCESS:
               this.apm.reset();
               this.apk = false;
         }
      }
   }

   @Override
   public void q(boolean var1) {
      this.apl = var1;
   }
}
