package net.daum.android.cafe.extension;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.LongRef;
import kotlinx.coroutines.flow.i;

public final class v implements i {
    public final Ref.LongRef b;
    public final long c;
    public final i d;

    public v(Ref.LongRef ref$LongRef0, long v, i i0) {
        super();
        this.b = ref$LongRef0;
        this.c = v;
        this.d = i0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        long v = System.currentTimeMillis();
        Ref.LongRef ref$LongRef0 = this.b;
        if(v - ref$LongRef0.element > this.c) {
            ref$LongRef0.element = v;
            Object object1 = this.d.emit(object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

