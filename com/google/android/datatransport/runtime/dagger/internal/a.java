package com.google.android.datatransport.runtime.dagger.internal;

public final class a implements I7.a, h3.a {
    public volatile I7.a a;
    public volatile Object b;
    public static final Object c;

    static {
        a.c = new Object();
    }

    public a(I7.a a0) {
        super();
        this.b = a.c;
        this.a = a0;
    }

    @Override  // I7.a, h3.a
    public Object get() {
        Object object0 = this.b;
        Object object1 = a.c;
        if(object0 == object1) {
            __monitor_enter(this);
            try {
                object0 = this.b;
                if(object0 == object1) {
                    object0 = this.a.get();
                    this.b = a.reentrantCheck(this.b, object0);
                    this.a = null;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return object0;
    }

    public static h3.a lazy(I7.a a0) {
        return a0 instanceof h3.a ? ((h3.a)a0) : new a(((I7.a)e.checkNotNull(a0)));
    }

    public static I7.a provider(I7.a a0) {
        e.checkNotNull(a0);
        return a0 instanceof a ? a0 : new a(a0);
    }

    public static Object reentrantCheck(Object object0, Object object1) {
        if(object0 != a.c && !(object0 instanceof d) && object0 != object1) {
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + object0 + " & " + object1 + ". This is likely due to a circular dependency.");
        }
        return object1;
    }
}

