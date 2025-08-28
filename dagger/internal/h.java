package dagger.internal;

import I7.a;

public final class h implements e {
    public volatile e a;
    public volatile Object b;
    public static final Object c;

    static {
        h.c = new Object();
    }

    @Override  // dagger.internal.e
    public Object get() {
        Object object0 = this.b;
        if(object0 == h.c) {
            e e0 = this.a;
            if(e0 == null) {
                return this.b;
            }
            object0 = e0.get();
            this.b = object0;
            this.a = null;
        }
        return object0;
    }

    public static a provider(a a0) {
        return h.provider(g.asDaggerProvider(a0));
    }

    public static e provider(e e0) {
        if(!(e0 instanceof h) && !(e0 instanceof dagger.internal.a)) {
            e e1 = (e)d.checkNotNull(e0);
            e e2 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
            e2.b = h.c;
            e2.a = e1;
            return e2;
        }
        return e0;
    }
}

