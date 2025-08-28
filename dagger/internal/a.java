package dagger.internal;

public final class a implements e, h7.a {
    public volatile e a;
    public volatile Object b;
    public static final Object c;

    static {
        a.c = new Object();
    }

    public a(e e0) {
        super();
        this.b = a.c;
        this.a = e0;
    }

    @Override  // dagger.internal.e, h7.a
    public Object get() {
        Object object0 = this.b;
        Object object1 = a.c;
        if(object0 == object1) {
            __monitor_enter(this);
            try {
                object0 = this.b;
                if(object0 == object1) {
                    object0 = this.a.get();
                    Object object2 = this.b;
                    if(object2 != object1 && object2 != object0) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + object2 + " & " + object0 + ". This is likely due to a circular dependency.");
                    }
                    this.b = object0;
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

    public static h7.a lazy(I7.a a0) {
        return a.lazy(g.asDaggerProvider(a0));
    }

    public static h7.a lazy(e e0) {
        return e0 instanceof h7.a ? ((h7.a)e0) : new a(((e)d.checkNotNull(e0)));
    }

    @Deprecated
    public static I7.a provider(I7.a a0) {
        return a.provider(g.asDaggerProvider(a0));
    }

    public static e provider(e e0) {
        d.checkNotNull(e0);
        return e0 instanceof a ? e0 : new a(e0);
    }
}

