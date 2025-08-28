package me.saket.telephoto.zoomable;

import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import me.saket.telephoto.zoomable.internal.ZoomableSavedState;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Lme/saket/telephoto/zoomable/ZoomableState;", "it", "Lme/saket/telephoto/zoomable/internal/ZoomableSavedState;", "invoke", "(Landroidx/compose/runtime/saveable/l;Lme/saket/telephoto/zoomable/ZoomableState;)Lme/saket/telephoto/zoomable/internal/ZoomableSavedState;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ZoomableState.Companion.Saver.1 extends Lambda implements p {
    public static final ZoomableState.Companion.Saver.1 INSTANCE;

    static {
        ZoomableState.Companion.Saver.1.INSTANCE = new ZoomableState.Companion.Saver.1();
    }

    public ZoomableState.Companion.Saver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((ZoomableState)object1));
    }

    public final ZoomableSavedState invoke(l l0, ZoomableState zoomableState0) {
        A.checkNotNullParameter(l0, "$this$Saver");
        A.checkNotNullParameter(zoomableState0, "it");
        return me.saket.telephoto.zoomable.internal.l.ZoomableSavedState(zoomableState0.getRawTransformation$zoomable_release());
    }
}

