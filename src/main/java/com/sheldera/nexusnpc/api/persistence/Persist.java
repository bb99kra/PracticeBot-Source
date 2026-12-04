package com.sheldera.nexusnpc.api.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collection;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
public @interface Persist {
   Class<?> nE() default Collection.class;

   Class<?> nF() default String.class;

   String namespace() default "";

   boolean nG() default false;

   boolean required() default false;

   String value() default "UNINITIALISED";

   Class<?> nH() default Object.class;
}
