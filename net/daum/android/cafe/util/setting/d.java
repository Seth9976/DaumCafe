package net.daum.android.cafe.util.setting;

import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class d implements h {
    public final h b;
    public final DataStoreAdapterImpl c;

    public d(h h0, DataStoreAdapterImpl dataStoreAdapterImpl0) {
        this.b = h0;
        this.c = dataStoreAdapterImpl0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, kotlin.coroutines.d d0) {
        DataStoreAdapterImpl.getAll..inlined.map.1.2 dataStoreAdapterImpl$getAll$$inlined$map$1$20 = new DataStoreAdapterImpl.getAll..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(dataStoreAdapterImpl$getAll$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

