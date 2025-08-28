package net.daum.android.cafe.activity.popular.read;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class a implements h {
    public final h b;
    public final String c;

    public a(h h0, String s) {
        this.b = h0;
        this.c = s;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        ReadState.commentRead..inlined.map.1.2 readState$commentRead$$inlined$map$1$20 = new ReadState.commentRead..inlined.map.1.2(i0, this.c);
        Object object0 = this.b.collect(readState$commentRead$$inlined$map$1$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

