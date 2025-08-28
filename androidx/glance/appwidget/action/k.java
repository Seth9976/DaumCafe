package androidx.glance.appwidget.action;

import a1.a;
import a1.f;

public final class k implements a {
    public static final int $stable;
    public static final j Companion;
    public final Class a;
    public final f b;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
    }

    public k(Class class0, f f0) {
        super();
        this.a = class0;
        this.b = f0;
    }

    public final Class getCallbackClass() {
        return this.a;
    }

    public final f getParameters() {
        return this.b;
    }
}

