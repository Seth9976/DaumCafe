package kotlinx.collections.immutable.implementations.immutableList;

public final class g extends a {
    public final Object d;

    public g(Object object0, int v) {
        super(v, 1);
        this.d = object0;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        this.checkHasNext$kotlinx_collections_immutable();
        this.setIndex(this.getIndex() + 1);
        return this.d;
    }

    @Override
    public Object previous() {
        this.checkHasPrevious$kotlinx_collections_immutable();
        this.setIndex(this.getIndex() - 1);
        return this.d;
    }
}

