package me.saket.telephoto.zoomable;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import me.saket.telephoto.zoomable.internal.ZoomableSavedState;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lme/saket/telephoto/zoomable/ZoomableState;", "it", "Lme/saket/telephoto/zoomable/internal/ZoomableSavedState;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ZoomableState.Companion.Saver.2 extends Lambda implements l {
    public static final ZoomableState.Companion.Saver.2 INSTANCE;

    static {
        ZoomableState.Companion.Saver.2.INSTANCE = new ZoomableState.Companion.Saver.2();
    }

    public ZoomableState.Companion.Saver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((ZoomableSavedState)object0));
    }

    public final ZoomableState invoke(ZoomableSavedState zoomableSavedState0) {
        A.checkNotNullParameter(zoomableSavedState0, "it");
        return new ZoomableState(zoomableSavedState0.gestureTransformation(), false, 2, null);
    }
}

