package coil.compose;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;

public final class i implements h {
    public final h b;

    public i(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(kotlinx.coroutines.flow.i i0, d d0) {
        AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2 asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$20 = new AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2(i0);
        Object object0 = this.b.collect(asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

