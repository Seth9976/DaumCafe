package androidx.recyclerview.widget;

import java.util.concurrent.Executor;

public final class f {
    public final Executor a;
    public final Executor b;
    public final K c;

    public f(Executor executor0, Executor executor1, K k0) {
        super();
        this.a = executor0;
        this.b = executor1;
        this.c = k0;
    }

    public Executor getBackgroundThreadExecutor() {
        return this.b;
    }

    public K getDiffCallback() {
        return this.c;
    }

    public Executor getMainThreadExecutor() {
        return this.a;
    }
}

