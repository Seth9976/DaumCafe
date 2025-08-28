package kotlinx.collections.immutable.implementations.immutableMap;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public abstract class e implements a, Iterator {
    public final v[] b;
    public int c;
    public boolean d;

    public e(u u0, v[] arr_v) {
        A.checkNotNullParameter(u0, "node");
        A.checkNotNullParameter(arr_v, "path");
        super();
        this.b = arr_v;
        this.d = true;
        arr_v[0].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.entryCount$kotlinx_collections_immutable() * 2);
        this.c = 0;
        this.a();
    }

    public final void a() {
        v[] arr_v = this.b;
        if(arr_v[this.c].hasNextKey()) {
            return;
        }
        for(int v = this.c; -1 < v; --v) {
            int v1 = this.b(v);
            if(v1 == -1 && arr_v[v].hasNextNode()) {
                arr_v[v].moveToNextNode();
                v1 = this.b(v);
            }
            if(v1 != -1) {
                this.c = v1;
                return;
            }
            if(v > 0) {
                arr_v[v - 1].moveToNextNode();
            }
            arr_v[v].reset(u.Companion.getEMPTY$kotlinx_collections_immutable().getBuffer$kotlinx_collections_immutable(), 0);
        }
        this.d = false;
    }

    public final int b(int v) {
        v[] arr_v = this.b;
        if(arr_v[v].hasNextKey()) {
            return v;
        }
        if(arr_v[v].hasNextNode()) {
            u u0 = arr_v[v].currentNode();
            if(v == 6) {
                arr_v[7].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.getBuffer$kotlinx_collections_immutable().length);
                return this.b(7);
            }
            arr_v[v + 1].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.entryCount$kotlinx_collections_immutable() * 2);
            return this.b(v + 1);
        }
        return -1;
    }

    @Override
    public boolean hasNext() {
        return this.d;
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.b[this.c].next();
        this.a();
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

