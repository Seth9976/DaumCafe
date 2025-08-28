package androidx.compose.runtime;

public final class m0 {
    public final RecomposeScopeImpl a;
    public final int b;
    public Object c;

    public m0(RecomposeScopeImpl recomposeScopeImpl0, int v, Object object0) {
        super();
        this.a = recomposeScopeImpl0;
        this.b = v;
        this.c = object0;
    }

    public final Object getInstances() {
        return this.c;
    }

    public final int getLocation() {
        return this.b;
    }

    public final RecomposeScopeImpl getScope() {
        return this.a;
    }

    public final boolean isInvalid() {
        return this.a.isInvalidFor(this.c);
    }

    public final void setInstances(Object object0) {
        this.c = object0;
    }
}

