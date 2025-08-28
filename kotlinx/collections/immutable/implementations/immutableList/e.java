package kotlinx.collections.immutable.implementations.immutableList;

import Z7.B;
import kotlin.jvm.internal.A;

public final class e extends a {
    public final Object[] d;
    public final j e;

    public e(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_object, "root");
        A.checkNotNullParameter(arr_object1, "tail");
        super(v, v1);
        this.d = arr_object1;
        int v3 = v1 - 1 & 0xFFFFFFE0;
        this.e = new j(arr_object, B.coerceAtMost(v, v3), v3, v2);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        this.checkHasNext$kotlinx_collections_immutable();
        j j0 = this.e;
        if(j0.hasNext()) {
            this.setIndex(this.getIndex() + 1);
            return j0.next();
        }
        int v = this.getIndex();
        this.setIndex(v + 1);
        return this.d[v - j0.getSize()];
    }

    @Override
    public Object previous() {
        this.checkHasPrevious$kotlinx_collections_immutable();
        j j0 = this.e;
        if(this.getIndex() > j0.getSize()) {
            this.setIndex(this.getIndex() - 1);
            return this.d[this.getIndex() - j0.getSize()];
        }
        this.setIndex(this.getIndex() - 1);
        return j0.previous();
    }
}

