package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001A\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0013\u0010\u000E\u001A\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u001E\u0010\u0011\u001A\u00020\u00102\f\b\u0002\u0010\u0004\u001A\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001A\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001A\u0010\u001C\u001A\u00020\u001B2\b\u0010\u001A\u001A\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001C\u0010\u001D¨\u0006\u001E"}, d2 = {"androidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/lazy/layout/y;", "Landroidx/compose/foundation/lazy/layout/D;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/D;)V", "create", "()Landroidx/compose/foundation/lazy/layout/y;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/lazy/layout/y;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "copy", "(Landroidx/compose/foundation/lazy/layout/D;)Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutItemAnimator.DisplayingDisappearingItemsElement extends r0 {
    public final D c;

    public LazyLayoutItemAnimator.DisplayingDisappearingItemsElement(D d0) {
        super();
        this.c = d0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final LazyLayoutItemAnimator.DisplayingDisappearingItemsElement copy(D d0) {
        return new LazyLayoutItemAnimator.DisplayingDisappearingItemsElement(d0);
    }

    public static LazyLayoutItemAnimator.DisplayingDisappearingItemsElement copy$default(LazyLayoutItemAnimator.DisplayingDisappearingItemsElement lazyLayoutItemAnimator$DisplayingDisappearingItemsElement0, D d0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = lazyLayoutItemAnimator$DisplayingDisappearingItemsElement0.c;
        }
        return lazyLayoutItemAnimator$DisplayingDisappearingItemsElement0.copy(d0);
    }

    public y create() {
        return new y(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof LazyLayoutItemAnimator.DisplayingDisappearingItemsElement ? A.areEqual(this.c, ((LazyLayoutItemAnimator.DisplayingDisappearingItemsElement)object0).c) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("DisplayingDisappearingItemsElement");
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.c + ')';
    }

    public void update(y y0) {
        y0.setAnimator(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((y)v0));
    }
}

