package androidx.compose.runtime;

public final class n1 extends W1 {
    public final W1 a;
    public final int b;

    public n1(W1 w10, int v) {
        super(null);
        this.a = w10;
        this.b = v;
    }

    @Override  // androidx.compose.runtime.W1
    public Object getIdentity(x1 x10) {
        return new Y1(this.a.getIdentity(x10), this.b);
    }

    public final int getIndex() {
        return this.b;
    }

    public final W1 getParent() {
        return this.a;
    }
}

