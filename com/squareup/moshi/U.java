package com.squareup.moshi;

import java.util.Collection;

public abstract class u extends C {
    public static final B FACTORY;
    public final C a;

    static {
        u.FACTORY = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public u(C c0) {
        super();
        this.a = c0;
    }

    public abstract Collection b();

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public Collection fromJson(H h0) {
        Collection collection0 = this.b();
        h0.beginArray();
        while(h0.hasNext()) {
            collection0.add(this.a.fromJson(h0));
        }
        h0.endArray();
        return collection0;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Collection)object0));
    }

    public void toJson(Q q0, Collection collection0) {
        q0.beginArray();
        for(Object object0: collection0) {
            this.a.toJson(q0, object0);
        }
        q0.endArray();
    }

    @Override
    public String toString() {
        return this.a + ".collection()";
    }
}

