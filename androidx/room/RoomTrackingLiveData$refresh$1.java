package androidx.room;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", i = {0, 0}, l = {82}, m = "refresh", n = {"this", "computed"}, s = {"L$0", "I$0"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class RoomTrackingLiveData.refresh.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;

    public RoomTrackingLiveData.refresh.1(o0 o00, kotlin.coroutines.d d0) {
        o0.this = o00;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return o0.access$refresh(o0.this, this);
    }
}

