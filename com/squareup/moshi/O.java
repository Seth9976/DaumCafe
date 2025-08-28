package com.squareup.moshi;

import e7.f;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public final class o implements B {
    public static void a(Type type0, Class class0) {
        Class class1 = y0.getRawType(type0);
        if(class0.isAssignableFrom(class1)) {
            throw new IllegalArgumentException("No JsonAdapter for " + type0 + ", you should probably use " + class0.getSimpleName() + " instead of " + class1.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
        }
    }

    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        if(!(type0 instanceof Class) && !(type0 instanceof ParameterizedType)) {
            return null;
        }
        Class class0 = y0.getRawType(type0);
        if(class0.isInterface() || class0.isEnum() || !set0.isEmpty()) {
            return null;
        }
        if(f.isPlatformType(class0)) {
            o.a(type0, List.class);
            o.a(type0, Set.class);
            o.a(type0, Map.class);
            o.a(type0, Collection.class);
            throw new IllegalArgumentException((type0 instanceof ParameterizedType ? "Platform " + class0 + " in " + type0 : "Platform " + class0) + " requires explicit JsonAdapter to be registered");
        }
        if(class0.isAnonymousClass()) {
            throw new IllegalArgumentException("Cannot serialize anonymous class " + class0.getName());
        }
        if(class0.isLocalClass()) {
            throw new IllegalArgumentException("Cannot serialize local class " + class0.getName());
        }
        if(class0.getEnclosingClass() != null && !Modifier.isStatic(class0.getModifiers())) {
            throw new IllegalArgumentException("Cannot serialize non-static nested class " + class0.getName());
        }
        if(Modifier.isAbstract(class0.getModifiers())) {
            throw new IllegalArgumentException("Cannot serialize abstract class " + class0.getName());
        }
        if(f.isKotlin(class0)) {
            throw new IllegalArgumentException("Cannot serialize Kotlin type " + class0.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
        }
        n n0 = n.get(class0);
        TreeMap treeMap0 = new TreeMap();
        while(type0 != Object.class) {
            Class class1 = y0.getRawType(type0);
            boolean z = f.isPlatformType(class1);
            Field[] arr_field = class1.getDeclaredFields();
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                int v1 = field0.getModifiers();
                if(!Modifier.isStatic(v1) && !Modifier.isTransient(v1) && (Modifier.isPublic(v1) || Modifier.isProtected(v1) || !z)) {
                    Type type1 = f.resolve(type0, class1, field0.getGenericType());
                    Set set1 = f.jsonAnnotations(field0);
                    String s = field0.getName();
                    C c0 = h00.adapter(type1, set1, s);
                    field0.setAccessible(true);
                    w w0 = (w)field0.getAnnotation(w.class);
                    if(w0 != null) {
                        s = w0.name();
                    }
                    p p0 = (p)treeMap0.put(s, new p(s, field0, c0));
                    if(p0 != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + p0.b + "\n    " + field0);
                    }
                }
            }
            Class class2 = y0.getRawType(type0);
            type0 = f.resolve(type0, class2, class2.getGenericSuperclass());
        }
        return new q(n0, treeMap0).nullSafe();
    }
}

