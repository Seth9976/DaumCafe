package com.squareup.moshi;

import e7.f;
import java.lang.reflect.InvocationTargetException;
import java.util.TreeMap;

public final class q extends C {
    public static final B FACTORY;
    public final n a;
    public final p[] b;
    public final G c;

    static {
        q.FACTORY = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public q(n n0, TreeMap treeMap0) {
        super();
        this.a = n0;
        this.b = (p[])treeMap0.values().toArray(new p[treeMap0.size()]);
        this.c = G.of(((String[])treeMap0.keySet().toArray(new String[treeMap0.size()])));
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        Object object0;
        try {
            object0 = this.a.newInstance();
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException(instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw f.rethrowCause(invocationTargetException0);
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
        try {
            h0.beginObject();
            while(h0.hasNext()) {
                int v = h0.selectName(this.c);
                if(v == -1) {
                    h0.skipName();
                    h0.skipValue();
                }
                else {
                    p p0 = this.b[v];
                    Object object1 = p0.c.fromJson(h0);
                    p0.b.set(object0, object1);
                }
            }
            h0.endObject();
            return object0;
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        try {
            q0.beginObject();
            p[] arr_p = this.b;
            for(int v = 0; v < arr_p.length; ++v) {
                p p0 = arr_p[v];
                q0.name(p0.a);
                Object object1 = p0.b.get(object0);
                p0.c.toJson(q0, object1);
            }
            q0.endObject();
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "JsonAdapter(" + this.a + ")";
    }
}

