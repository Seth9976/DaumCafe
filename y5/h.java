package Y5;

import V5.e;
import V5.g;
import W5.b;
import X5.a;
import java.util.HashMap;

public final class h implements b {
    public final HashMap a;
    public final HashMap b;
    public e c;
    public static final a d;

    static {
        h.d = new a(2);
    }

    public h() {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = h.d;
    }

    public i build() {
        return new i(new HashMap(this.a), new HashMap(this.b), this.c);
    }

    public h configureWith(W5.a a0) {
        a0.configure(this);
        return this;
    }

    @Override  // W5.b
    public b registerEncoder(Class class0, e e0) {
        return this.registerEncoder(class0, e0);
    }

    @Override  // W5.b
    public b registerEncoder(Class class0, g g0) {
        return this.registerEncoder(class0, g0);
    }

    public h registerEncoder(Class class0, e e0) {
        this.a.put(class0, e0);
        this.b.remove(class0);
        return this;
    }

    public h registerEncoder(Class class0, g g0) {
        this.b.put(class0, g0);
        this.a.remove(class0);
        return this;
    }

    public h registerFallbackEncoder(e e0) {
        this.c = e0;
        return this;
    }
}

