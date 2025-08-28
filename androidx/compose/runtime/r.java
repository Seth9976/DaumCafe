package androidx.compose.runtime;

public final class r implements W {
    public final s a;

    public r(s s0) {
        super();
        this.a = s0;
    }

    @Override  // androidx.compose.runtime.W
    public void done(V v0) {
        s.access$setChildrenComposing$p(this.a, s.access$getChildrenComposing$p(this.a) - 1);
    }

    @Override  // androidx.compose.runtime.W
    public void start(V v0) {
        s.access$setChildrenComposing$p(this.a, s.access$getChildrenComposing$p(this.a) + 1);
    }
}

