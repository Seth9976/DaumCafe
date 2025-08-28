package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.foundation.lazy.layout.T;
import g0.c;
import java.util.List;

public abstract class w implements T {
    public static final int $stable;
    public final n a;
    public final P b;
    public final int c;

    public w(n n0, P p0, int v) {
        super();
        this.a = n0;
        this.b = p0;
        this.c = v;
    }

    public abstract v createItem-O3s9Psw(int arg1, Object arg2, Object arg3, int arg4, int arg5, List arg6, long arg7, int arg8, int arg9);

    public v getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.getAndMeasure-m8Kt_7k(v, v3, v1, v2, this.c);
    }

    @Override  // androidx.compose.foundation.lazy.layout.T
    public S getAndMeasure--hBUhpc(int v, int v1, int v2, long v3) {
        return this.getAndMeasure--hBUhpc(v, v1, v2, v3);
    }

    public final v getAndMeasure-m8Kt_7k(int v, long v1, int v2, int v3, int v4) {
        Object object0 = ((LazyGridItemProviderImpl)this.a).getKey(v);
        Object object1 = ((LazyGridItemProviderImpl)this.a).getContentType(v);
        List list0 = ((Q)this.b).measure-0kLqBqw(v, v1);
        if(c.getHasFixedWidth-impl(v1)) {
            return this.createItem-O3s9Psw(v, object0, object1, c.getMinWidth-impl(v1), v4, list0, v1, v2, v3);
        }
        if(!c.getHasFixedHeight-impl(v1)) {
            throw new IllegalArgumentException("does not have fixed height");
        }
        return this.createItem-O3s9Psw(v, object0, object1, c.getMinHeight-impl(v1), v4, list0, v1, v2, v3);
    }

    public final N getKeyIndexMap() {
        return ((LazyGridItemProviderImpl)this.a).getKeyIndexMap();
    }
}

