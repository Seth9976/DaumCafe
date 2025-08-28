package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public abstract class p {
    public static final Map a;
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(16);
        Class class0 = Boolean.TYPE;
        linkedHashMap0.put(class0, Boolean.class);
        linkedHashMap1.put(Boolean.class, class0);
        Class class1 = Byte.TYPE;
        linkedHashMap0.put(class1, Byte.class);
        linkedHashMap1.put(Byte.class, class1);
        Class class2 = Character.TYPE;
        linkedHashMap0.put(class2, Character.class);
        linkedHashMap1.put(Character.class, class2);
        Class class3 = Double.TYPE;
        linkedHashMap0.put(class3, Double.class);
        linkedHashMap1.put(Double.class, class3);
        Class class4 = Float.TYPE;
        linkedHashMap0.put(class4, Float.class);
        linkedHashMap1.put(Float.class, class4);
        Class class5 = Integer.TYPE;
        linkedHashMap0.put(class5, Integer.class);
        linkedHashMap1.put(Integer.class, class5);
        Class class6 = Long.TYPE;
        linkedHashMap0.put(class6, Long.class);
        linkedHashMap1.put(Long.class, class6);
        Class class7 = Short.TYPE;
        linkedHashMap0.put(class7, Short.class);
        linkedHashMap1.put(Short.class, class7);
        Class class8 = Void.TYPE;
        linkedHashMap0.put(class8, Void.class);
        linkedHashMap1.put(Void.class, class8);
        p.a = Collections.unmodifiableMap(linkedHashMap0);
        p.b = Collections.unmodifiableMap(linkedHashMap1);
    }

    public static Set allPrimitiveTypes() {
        return p.a.keySet();
    }

    public static Set allWrapperTypes() {
        return p.b.keySet();
    }

    public static boolean isWrapperType(Class class0) {
        Object object0 = j0.checkNotNull(class0);
        return p.b.containsKey(object0);
    }

    public static Class unwrap(Class class0) {
        j0.checkNotNull(class0);
        Class class1 = (Class)p.b.get(class0);
        return class1 == null ? class0 : class1;
    }

    public static Class wrap(Class class0) {
        j0.checkNotNull(class0);
        Class class1 = (Class)p.a.get(class0);
        return class1 == null ? class0 : class1;
    }
}

