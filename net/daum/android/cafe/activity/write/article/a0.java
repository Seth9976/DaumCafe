package net.daum.android.cafe.activity.write.article;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class a0 implements h {
    public final h b;

    public a0(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        WriteCafeSelectViewModel.requestCafeAndFavoriteTableList..inlined.filterIsInstance.1.2 writeCafeSelectViewModel$requestCafeAndFavoriteTableList$$inlined$filterIsInstance$1$20 = new WriteCafeSelectViewModel.requestCafeAndFavoriteTableList..inlined.filterIsInstance.1.2(i0);
        Object object0 = this.b.collect(writeCafeSelectViewModel$requestCafeAndFavoriteTableList$$inlined$filterIsInstance$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

