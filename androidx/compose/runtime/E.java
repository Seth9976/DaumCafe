package androidx.compose.runtime;

public final class e extends W1 {
    public final int a;

    public e(int v) {
        super(null);
        this.a = v;
    }

    public final int getGroup() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.W1
    public Object getIdentity(x1 x10) {
        return x10.anchor(this.a);
    }
}

