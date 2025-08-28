package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

public final class g extends a {
    public static final int $stable;
    public final Object d;

    public g(Object object0, int v) {
        super(v, 1);
        this.d = object0;
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        this.checkHasNext$runtime_release();
        this.setIndex(this.getIndex() + 1);
        return this.d;
    }

    @Override
    public Object previous() {
        this.checkHasPrevious$runtime_release();
        this.setIndex(this.getIndex() - 1);
        return this.d;
    }
}

