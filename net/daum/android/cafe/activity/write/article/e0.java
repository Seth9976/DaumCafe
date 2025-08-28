package net.daum.android.cafe.activity.write.article;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class e0 implements h {
    public final h b;

    public e0(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        WriteCafeSelectViewModel.requestCafeAndFavoriteTableList..inlined.map.3.2 writeCafeSelectViewModel$requestCafeAndFavoriteTableList$$inlined$map$3$20 = new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList..inlined.map.3.2(i0);
        Object object0 = this.b.collect(writeCafeSelectViewModel$requestCafeAndFavoriteTableList$$inlined$map$3$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

