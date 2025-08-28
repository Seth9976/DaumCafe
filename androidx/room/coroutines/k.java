package androidx.room.coroutines;

import U7.l;
import androidx.room.RoomDatabase;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class k implements h {
    public final h b;
    public final RoomDatabase c;
    public final boolean d;
    public final l e;

    public k(h h0, RoomDatabase roomDatabase0, boolean z, l l0) {
        this.b = h0;
        this.c = roomDatabase0;
        this.d = z;
        this.e = l0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FlowUtil.createFlow..inlined.map.1.2 flowUtil$createFlow$$inlined$map$1$20 = new FlowUtil.createFlow..inlined.map.1.2(i0, this.c, this.d, this.e);
        Object object0 = this.b.collect(flowUtil$createFlow$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

