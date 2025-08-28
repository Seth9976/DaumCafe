package com.squareup.moshi;

import e7.f;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class h0 {
    public final List a;
    public final int b;
    public final ThreadLocal c;
    public final LinkedHashMap d;
    public static final ArrayList e;

    static {
        ArrayList arrayList0 = new ArrayList(5);
        h0.e = arrayList0;
        arrayList0.add(v0.FACTORY);
        arrayList0.add(u.FACTORY);
        arrayList0.add(b0.FACTORY);
        arrayList0.add(i.FACTORY);
        arrayList0.add(q.FACTORY);
    }

    public h0(e0 e00) {
        super();
        this.c = new ThreadLocal();
        this.d = new LinkedHashMap();
        ArrayList arrayList0 = new ArrayList(h0.e.size() + e00.a.size());
        arrayList0.addAll(e00.a);
        arrayList0.addAll(h0.e);
        this.a = Collections.unmodifiableList(arrayList0);
        this.b = e00.b;
    }

    public static d0 a(Type type0, Class class0, C c0) {
        if(type0 == null) {
            throw new IllegalArgumentException("type == null");
        }
        if(class0 == null) {
            throw new IllegalArgumentException("annotation == null");
        }
        if(c0 == null) {
            throw new IllegalArgumentException("jsonAdapter == null");
        }
        if(!class0.isAnnotationPresent(E.class)) {
            throw new IllegalArgumentException(class0 + " does not have @JsonQualifier");
        }
        if(class0.getDeclaredMethods().length > 0) {
            throw new IllegalArgumentException("Use JsonAdapter.Factory for annotations with elements");
        }
        return new d0(type0, class0, c0);
    }

    public C adapter(Class class0) {
        return this.adapter(class0, f.NO_ANNOTATIONS);
    }

    public C adapter(Type type0) {
        return this.adapter(type0, f.NO_ANNOTATIONS);
    }

    public C adapter(Type type0, Class class0) {
        if(class0 == null) {
            throw new NullPointerException("annotationType == null");
        }
        return this.adapter(type0, Collections.singleton(y0.a(class0)));
    }

    public C adapter(Type type0, Set set0) {
        return this.adapter(type0, set0, null);
    }

    public C adapter(Type type0, Set set0, String s) {
        C c3;
        C c1;
        C c0;
        if(type0 == null) {
            throw new NullPointerException("type == null");
        }
        if(set0 == null) {
            throw new NullPointerException("annotations == null");
        }
        Type type1 = f.removeSubtypeWildcard(f.canonicalize(type0));
        Type type2 = set0.isEmpty() ? type1 : Arrays.asList(new Object[]{type1, set0});
        LinkedHashMap linkedHashMap0 = this.d;
        __monitor_enter(linkedHashMap0);
        try {
            c0 = (C)this.d.get(type2);
        }
        catch(Throwable throwable0) {
            __monitor_exit(linkedHashMap0);
            throw throwable0;
        }
        if(c0 != null) {
            __monitor_exit(linkedHashMap0);
            return c0;
        }
        __monitor_exit(linkedHashMap0);
        g0 g00 = (g0)this.c.get();
        if(g00 == null) {
            g00 = new g0(this);
            this.c.set(g00);
        }
        ArrayList arrayList0 = g00.a;
        int v = arrayList0.size();
        for(int v1 = 0; true; ++v1) {
            ArrayDeque arrayDeque0 = g00.b;
            if(v1 >= v) {
                f0 f00 = new f0(type1, s, type2);
                arrayList0.add(f00);
                arrayDeque0.add(f00);
                c1 = null;
                break;
            }
            c1 = (f0)arrayList0.get(v1);
            if(c1.c.equals(type2)) {
                arrayDeque0.add(c1);
                C c2 = c1.d;
                if(c2 == null) {
                    break;
                }
                c1 = c2;
                break;
            }
        }
        if(c1 != null) {
            g00.b(false);
            return c1;
        }
        try {
            try {
                int v2 = this.a.size();
                for(int v3 = 0; true; ++v3) {
                    if(v3 >= v2) {
                        throw new IllegalArgumentException("No JsonAdapter for " + f.typeAnnotatedWithAnnotations(type1, set0));
                    }
                    c3 = ((B)this.a.get(v3)).create(type1, set0, this);
                    if(c3 != null) {
                        break;
                    }
                }
                ((f0)g00.b.getLast()).d = c3;
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw g00.a(illegalArgumentException0);
            }
        }
        catch(Throwable throwable1) {
            g00.b(false);
            throw throwable1;
        }
        g00.b(true);
        return c3;
    }

    public C adapter(Type type0, Class[] arr_class) {
        if(arr_class.length == 1) {
            return this.adapter(type0, arr_class[0]);
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet(arr_class.length);
        for(int v = 0; v < arr_class.length; ++v) {
            linkedHashSet0.add(y0.a(arr_class[v]));
        }
        return this.adapter(type0, Collections.unmodifiableSet(linkedHashSet0));
    }

    public e0 newBuilder() {
        int v1;
        List list0;
        e0 e00 = new e0();
        for(int v = 0; true; ++v) {
            list0 = this.a;
            v1 = this.b;
            if(v >= v1) {
                break;
            }
            e00.add(((B)list0.get(v)));
        }
        int v2 = list0.size();
        int v3 = h0.e.size();
        while(v1 < v2 - v3) {
            e00.addLast(((B)list0.get(v1)));
            ++v1;
        }
        return e00;
    }

    public C nextAdapter(B b0, Type type0, Set set0) {
        if(set0 == null) {
            throw new NullPointerException("annotations == null");
        }
        Type type1 = f.removeSubtypeWildcard(f.canonicalize(type0));
        List list0 = this.a;
        int v = list0.indexOf(b0);
        if(v == -1) {
            throw new IllegalArgumentException("Unable to skip past unknown factory " + b0);
        }
        int v1 = v + 1;
        int v2 = list0.size();
        while(v1 < v2) {
            C c0 = ((B)list0.get(v1)).create(type1, set0, this);
            if(c0 != null) {
                return c0;
            }
            ++v1;
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + f.typeAnnotatedWithAnnotations(type1, set0));
    }
}

