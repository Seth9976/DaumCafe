package androidx.room;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class y implements h {
    public final h b;
    public final String[] c;

    public y(h h0, String[] arr_s) {
        this.b = h0;
        this.c = arr_s;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2 multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$20 = new MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2(i0, this.c);
        Object object0 = this.b.collect(multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

