package androidx.concurrent.futures;

public final class k extends h {
    public final l i;

    public k(l l0) {
        super();
        this.i = l0;
    }

    @Override  // androidx.concurrent.futures.h
    public final String h() {
        i i0 = (i)this.i.b.get();
        return i0 == null ? "Completer object has been garbage collected, future will fail soon" : "tag=[" + i0.a + "]";
    }
}

