package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map.Entry;

public final class f {
    public final HashMap a;
    public final HashMap b;
    public static final f c;

    static {
        f.c = new f();
    }

    public f() {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
    }

    public final d a(Class class0, Method[] arr_method) {
        int v2;
        Class class1 = class0.getSuperclass();
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = this.a;
        if(class1 != null) {
            d d0 = (d)hashMap1.get(class1);
            if(d0 == null) {
                d0 = this.a(class1, null);
            }
            hashMap0.putAll(d0.b);
        }
        Class[] arr_class = class0.getInterfaces();
        for(int v = 0; v < arr_class.length; ++v) {
            Class class2 = arr_class[v];
            d d1 = (d)hashMap1.get(class2);
            if(d1 == null) {
                d1 = this.a(class2, null);
            }
            for(Object object0: d1.b.entrySet()) {
                f.b(hashMap0, ((e)((Map.Entry)object0).getKey()), ((Lifecycle.Event)((Map.Entry)object0).getValue()), class0);
            }
        }
        if(arr_method == null) {
            arr_method = class0.getDeclaredMethods();
        }
        boolean z = false;
        for(int v1 = 0; v1 < arr_method.length; ++v1) {
            Method method0 = arr_method[v1];
            Z z1 = (Z)method0.getAnnotation(Z.class);
            if(z1 != null) {
                Class[] arr_class1 = method0.getParameterTypes();
                if(arr_class1.length > 0) {
                    if(!F.class.isAssignableFrom(arr_class1[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    v2 = 1;
                }
                else {
                    v2 = 0;
                }
                Lifecycle.Event lifecycle$Event0 = z1.value();
                if(arr_class1.length > 1) {
                    if(!Lifecycle.Event.class.isAssignableFrom(arr_class1[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if(lifecycle$Event0 != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    v2 = 2;
                }
                if(arr_class1.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                f.b(hashMap0, new e(v2, method0), lifecycle$Event0, class0);
                z = true;
            }
        }
        d d2 = new d(hashMap0);
        hashMap1.put(class0, d2);
        this.b.put(class0, Boolean.valueOf(z));
        return d2;
    }

    public static void b(HashMap hashMap0, e e0, Lifecycle.Event lifecycle$Event0, Class class0) {
        Lifecycle.Event lifecycle$Event1 = (Lifecycle.Event)hashMap0.get(e0);
        if(lifecycle$Event1 != null && lifecycle$Event0 != lifecycle$Event1) {
            throw new IllegalArgumentException("Method " + e0.b.getName() + " in " + class0.getName() + " already declared with different @OnLifecycleEvent value: previous value " + lifecycle$Event1 + ", new value " + lifecycle$Event0);
        }
        if(lifecycle$Event1 == null) {
            hashMap0.put(e0, lifecycle$Event0);
        }
    }
}

