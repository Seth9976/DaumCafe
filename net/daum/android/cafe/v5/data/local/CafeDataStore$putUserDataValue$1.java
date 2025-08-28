package net.daum.android.cafe.v5.data.local;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.data.local.CafeDataStore", f = "CafeDataStore.kt", i = {0, 0, 1, 1}, l = {0x76, 0x77}, m = "putUserDataValue", n = {"key", "value", "key", "value"}, s = {"L$0", "L$1", "L$0", "L$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeDataStore.putUserDataValue.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public CafeDataStore.putUserDataValue.1(CafeDataStore cafeDataStore0, kotlin.coroutines.d d0) {
        CafeDataStore.this = cafeDataStore0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return CafeDataStore.access$putUserDataValue(CafeDataStore.this, null, null, this);
    }
}

