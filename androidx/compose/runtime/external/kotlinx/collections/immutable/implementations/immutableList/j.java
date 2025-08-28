package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class j extends a {
    public static final int $stable = 8;
    public int d;
    public Object[] e;
    public boolean f;

    public j(Object[] arr_object, int v, int v1, int v2) {
        super(v, v1);
        this.d = v2;
        Object[] arr_object1 = new Object[v2];
        this.e = arr_object1;
        int v3 = v == v1 ? 1 : 0;
        this.f = v3;
        arr_object1[0] = arr_object;
        this.b(v - v3, 1);
    }

    public final Object a() {
        Object object0 = this.e[this.d - 1];
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[])object0)[this.getIndex() & 0x1F];
    }

    public final void b(int v, int v1) {
        int v2 = (this.d - v1) * 5;
        while(v1 < this.d) {
            Object[] arr_object = this.e;
            Object object0 = arr_object[v1 - 1];
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object[v1] = ((Object[])object0)[v >> v2 & 0x1F];
            v2 -= 5;
            ++v1;
        }
    }

    public final void c(int v) {
        int v1;
        for(v1 = 0; (this.getIndex() >> v1 & 0x1F) == v; v1 += 5) {
        }
        if(v1 > 0) {
            this.b(this.getIndex(), this.d - 1 - v1 / 5 + 1);
        }
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.a();
        this.setIndex(this.getIndex() + 1);
        if(this.getIndex() == this.getSize()) {
            this.f = true;
            return object0;
        }
        this.c(0);
        return object0;
    }

    @Override
    public Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.setIndex(this.getIndex() - 1);
        if(this.f) {
            this.f = false;
            return this.a();
        }
        this.c(0x1F);
        return this.a();
    }

    public final void reset$runtime_release(Object[] arr_object, int v, int v1, int v2) {
        this.setIndex(v);
        this.setSize(v1);
        this.d = v2;
        if(this.e.length < v2) {
            this.e = new Object[v2];
        }
        int v3 = 0;
        this.e[0] = arr_object;
        if(v == v1) {
            v3 = 1;
        }
        this.f = v3;
        this.b(v - v3, 1);
    }
}

