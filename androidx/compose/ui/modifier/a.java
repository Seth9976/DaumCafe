package androidx.compose.ui.modifier;

public final class a extends f {
    public static final int $stable = 8;
    public i a;

    public a(i i0) {
        super(null);
        this.a = i0;
    }

    @Override  // androidx.compose.ui.modifier.f
    public boolean contains$ui_release(c c0) {
        return c0 == this.a.getKey();
    }

    @Override  // androidx.compose.ui.modifier.f
    public Object get$ui_release(c c0) {
        if(c0 != this.a.getKey()) {
            W.a.throwIllegalStateException("Check failed.");
        }
        return this.a.getValue();
    }

    public final i getElement() {
        return this.a;
    }

    @Override  // androidx.compose.ui.modifier.f
    public void set$ui_release(c c0, Object object0) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    public final void setElement(i i0) {
        this.a = i0;
    }
}

