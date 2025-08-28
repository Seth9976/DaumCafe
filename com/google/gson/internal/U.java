package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter.FilterResult;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import t6.d;
import u6.a;

public final class u {
    public final Map a;
    public final boolean b;
    public final List c;

    public u(Map map0, boolean z, List list0) {
        super();
        this.a = map0;
        this.b = z;
        this.c = list0;
    }

    public static String a(Class class0) {
        int v = class0.getModifiers();
        if(Modifier.isInterface(v)) {
            return "Interfaces can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + class0.getName();
        }
        return Modifier.isAbstract(v) ? "Abstract classes can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + class0.getName() : null;
    }

    public F get(a a0) {
        Constructor constructor0;
        F f1;
        F f0 = null;
        Type type0 = a0.getType();
        Class class0 = a0.getRawType();
        if(this.a.get(type0) != null || this.a.get(class0) != null) {
            throw new ClassCastException();
        }
        if(EnumSet.class.isAssignableFrom(class0)) {
            f1 = new p(type0);
        }
        else if(class0 == EnumMap.class) {
            f1 = new q(type0);
        }
        else {
            f1 = null;
        }
        if(f1 != null) {
            return f1;
        }
        ReflectionAccessFilter.FilterResult reflectionAccessFilter$FilterResult0 = L.getFilterResult(this.c, class0);
        F f2 = null;
        if(!Modifier.isAbstract(class0.getModifiers())) {
            try {
                constructor0 = class0.getDeclaredConstructor(null);
            }
            catch(NoSuchMethodException unused_ex) {
                goto label_29;
            }
            ReflectionAccessFilter.FilterResult reflectionAccessFilter$FilterResult1 = ReflectionAccessFilter.FilterResult.ALLOW;
            if(reflectionAccessFilter$FilterResult0 != reflectionAccessFilter$FilterResult1 && (!L.canAccess(constructor0, null) || reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.BLOCK_ALL && !Modifier.isPublic(constructor0.getModifiers()))) {
                f2 = new r("Unable to invoke no-args constructor of " + class0 + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            }
            else if(reflectionAccessFilter$FilterResult0 == reflectionAccessFilter$FilterResult1) {
                String s = d.tryMakeAccessible(constructor0);
                f2 = s == null ? new t(constructor0) : new s(s);
            }
            else {
                f2 = new t(constructor0);
            }
        }
    label_29:
        if(f2 != null) {
            return f2;
        }
        if(!Collection.class.isAssignableFrom(class0)) {
            if(Map.class.isAssignableFrom(class0)) {
                if(ConcurrentNavigableMap.class.isAssignableFrom(class0)) {
                    f0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
                else if(ConcurrentMap.class.isAssignableFrom(class0)) {
                    f0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
                else if(SortedMap.class.isAssignableFrom(class0)) {
                    f0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
                else if(type0 instanceof ParameterizedType) {
                    Class class1 = a.get(((ParameterizedType)type0).getActualTypeArguments()[0]).getRawType();
                    f0 = String.class.isAssignableFrom(class1) ? new k() : new j();  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
                }
                else {
                    f0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
            }
        }
        else if(SortedSet.class.isAssignableFrom(class0)) {
            f0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else if(Set.class.isAssignableFrom(class0)) {
            f0 = new com.google.gson.internal.d();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else if(Queue.class.isAssignableFrom(class0)) {
            f0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else {
            f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        if(f0 != null) {
            return f0;
        }
        String s1 = u.a(class0);
        if(s1 != null) {
            return new n(s1);
        }
        if(reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.ALLOW) {
            return this.b ? new l(class0) : new m("Unable to create instance of " + class0 + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
        }
        return new o("Unable to create instance of " + class0 + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

