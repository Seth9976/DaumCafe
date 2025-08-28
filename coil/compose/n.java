package coil.compose;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class n implements h {
    public final h b;

    public n(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        ConstraintsSizeResolver.size..inlined.mapNotNull.1.2 constraintsSizeResolver$size$$inlined$mapNotNull$1$20 = new ConstraintsSizeResolver.size..inlined.mapNotNull.1.2(i0);
        Object object0 = this.b.collect(constraintsSizeResolver$size$$inlined$mapNotNull$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

