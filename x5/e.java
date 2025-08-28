package X5;

import V5.g;
import W5.b;
import java.util.Date;
import java.util.HashMap;

public final class e implements b {
    public final HashMap a;
    public final HashMap b;
    public V5.e c;
    public boolean d;
    public static final a e;
    public static final X5.b f;
    public static final X5.b g;
    public static final d h;

    static {
        e.e = new a(0);
        e.f = new X5.b(0);
        e.g = new X5.b(1);
        e.h = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public e() {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = e.e;
        this.d = false;
        this.registerEncoder(String.class, e.f);
        this.registerEncoder(Boolean.class, e.g);
        this.registerEncoder(Date.class, e.h);
    }

    public V5.a build() {
        return new c(this);
    }

    public e configureWith(W5.a a0) {
        a0.configure(this);
        return this;
    }

    public e ignoreNullValues(boolean z) {
        this.d = z;
        return this;
    }

    @Override  // W5.b
    public b registerEncoder(Class class0, V5.e e0) {
        return this.registerEncoder(class0, e0);
    }

    @Override  // W5.b
    public b registerEncoder(Class class0, g g0) {
        return this.registerEncoder(class0, g0);
    }

    public e registerEncoder(Class class0, V5.e e0) {
        this.a.put(class0, e0);
        this.b.remove(class0);
        return this;
    }

    public e registerEncoder(Class class0, g g0) {
        this.b.put(class0, g0);
        this.a.remove(class0);
        return this;
    }

    public e registerFallbackEncoder(V5.e e0) {
        this.c = e0;
        return this;
    }
}

