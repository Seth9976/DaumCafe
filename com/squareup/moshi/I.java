package com.squareup.moshi;

import java.lang.reflect.Array;
import java.util.ArrayList;

public final class i extends C {
    public static final B FACTORY;
    public final Class a;
    public final C b;

    static {
        i.FACTORY = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i(Class class0, C c0) {
        super();
        this.a = class0;
        this.b = c0;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        ArrayList arrayList0 = new ArrayList();
        h0.beginArray();
        while(h0.hasNext()) {
            arrayList0.add(this.b.fromJson(h0));
        }
        h0.endArray();
        Object object0 = Array.newInstance(this.a, arrayList0.size());
        for(int v = 0; v < arrayList0.size(); ++v) {
            Array.set(object0, v, arrayList0.get(v));
        }
        return object0;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        q0.beginArray();
        int v = Array.getLength(object0);
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = Array.get(object0, v1);
            this.b.toJson(q0, object1);
        }
        q0.endArray();
    }

    @Override
    public String toString() {
        return this.b + ".array()";
    }
}

