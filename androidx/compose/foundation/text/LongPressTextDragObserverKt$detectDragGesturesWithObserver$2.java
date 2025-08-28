package androidx.compose.foundation.text;

import O.i;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LongPressTextDragObserverKt.detectDragGesturesWithObserver.2 extends Lambda implements l {
    final P $observer;

    public LongPressTextDragObserverKt.detectDragGesturesWithObserver.2(P p0) {
        this.$observer = p0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-k-4lQ0M(long v) {
        this.$observer.onStart-k-4lQ0M(v);
    }
}

