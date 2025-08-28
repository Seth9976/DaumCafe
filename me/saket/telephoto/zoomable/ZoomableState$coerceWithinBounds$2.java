package me.saket.telephoto.zoomable;

import O.i;
import O.m;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import me.saket.telephoto.zoomable.internal.ContentPlacementKt;
import me.saket.telephoto.zoomable.internal.c;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LO/i;", "it", "invoke-MK-Hz9U", "(J)J", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ZoomableState.coerceWithinBounds.2 extends Lambda implements l {
    final b $proposedZoom;

    public ZoomableState.coerceWithinBounds.2(ZoomableState zoomableState0, b b0) {
        ZoomableState.this = zoomableState0;
        this.$proposedZoom = b0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return i.box-impl(this.invoke-MK-Hz9U(((i)object0).unbox-impl()));
    }

    public final long invoke-MK-Hz9U(long v) {
        return ContentPlacementKt.calculateTopLeftToOverlapWith-x_KDEd0(m.Rect-tz77jQw(v, c.times-TmRCtEA(ZoomableState.access$getUnscaledContentBounds(ZoomableState.this).getSize-NH-jbRc(), this.$proposedZoom)), ZoomableState.this.getContentLayoutSize-NH-jbRc$zoomable_release(), ZoomableState.this.getContentAlignment(), ZoomableState.this.getLayoutDirection$zoomable_release());
    }
}

