package net.daum.android.cafe.v5.data.base;

import androidx.datastore.preferences.core.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class b implements h {
    public final h b;
    public final c c;
    public final Object d;

    public b(h h0, c c0, Object object0) {
        this.b = h0;
        this.c = c0;
        this.d = object0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        BaseDataStore.getValueFlow..inlined.map.1.2 baseDataStore$getValueFlow$$inlined$map$1$20 = new BaseDataStore.getValueFlow..inlined.map.1.2(i0, this.c, this.d);
        Object object0 = this.b.collect(baseDataStore$getValueFlow$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

