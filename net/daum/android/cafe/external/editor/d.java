package net.daum.android.cafe.external.editor;

import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class d implements h {
    public final h b;

    public d(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, kotlin.coroutines.d d0) {
        KPhotoEditor.special..inlined.map.1.2 kPhotoEditor$special$$inlined$map$1$20 = new KPhotoEditor.special..inlined.map.1.2(i0);
        Object object0 = this.b.collect(kPhotoEditor$special$$inlined$map$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

