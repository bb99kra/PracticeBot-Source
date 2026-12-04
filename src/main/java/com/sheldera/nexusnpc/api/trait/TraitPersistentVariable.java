package com.sheldera.nexusnpc.api.trait;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
public @interface TraitPersistentVariable {
   String nZ() default "";

   String oa() default "";

   String ob() default "";
}
