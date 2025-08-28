package androidx.compose.runtime;

public final class i1 implements k1 {
    public final boolean a;
    public final Exception b;

    public i1(boolean z, Exception exception0) {
        super();
        this.a = z;
        this.b = exception0;
    }

    @Override  // androidx.compose.runtime.k1
    public Exception getCause() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.k1
    public boolean getRecoverable() {
        return this.a;
    }
}

