package androidx.compose.runtime;

public final class p implements s1 {
    public final q b;

    public p(q q0) {
        super();
        this.b = q0;
    }

    public final q getRef() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.s1
    public void onAbandoned() {
        this.b.dispose();
    }

    @Override  // androidx.compose.runtime.s1
    public void onForgotten() {
        this.b.dispose();
    }

    @Override  // androidx.compose.runtime.s1
    public void onRemembered() {
    }
}

