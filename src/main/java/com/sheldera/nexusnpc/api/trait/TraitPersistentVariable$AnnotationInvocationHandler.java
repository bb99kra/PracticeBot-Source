package com.sheldera.nexusnpc.api.trait;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

public class TraitPersistentVariable$AnnotationInvocationHandler implements InvocationHandler {
   private final Map<String, Object> aIc;

   public TraitPersistentVariable$AnnotationInvocationHandler(Map<String, Object> var1) {
      this.aIc = var1;
   }

   @Override
   public Object invoke(Object var1, Method var2, Object[] var3) {
      if (this.aIc.containsKey(var2.getName())) {
         return this.aIc.get(var2.getName());
      } else if (aId.equals(var2.getName())) {
         return aIe + var2.getDeclaringClass().getSimpleName() + this.aIc.toString();
      } else {
         throw new UnsupportedOperationException(aIf + var2.getName() + aIg);
      }
   }

   public static <T extends Annotation> T c(Class<T> var0, Map<String, Object> var1) {
      return (T)Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{var0}, new TraitPersistentVariable$AnnotationInvocationHandler(var1));
   }
}
