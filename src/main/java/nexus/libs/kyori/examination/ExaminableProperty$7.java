package nexus.libs.kyori.examination;

import org.jetbrains.annotations.NotNull;

class ExaminableProperty$7 extends ExaminableProperty {
   ExaminableProperty$7(String var1, char var2) {
      super(null);
      this.val$name = var1;
      this.val$value = var2;
   }

   @NotNull
   @Override
   public String name() {
      return this.val$name;
   }

   @NotNull
   @Override
   public <R> R examine(@NotNull Examiner<? extends R> var1) {
      return (R)var1.examine(this.val$value);
   }
}
