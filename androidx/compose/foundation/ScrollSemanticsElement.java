package androidx.compose.foundation;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.E;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000F\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001A\u00020\u0010*\u00020\u0013H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001A\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u0019J\u0010\u0010\u001D\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u0019JD\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u0005H\u00C6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001A\u00020#H\u00D6\u0001\u00A2\u0006\u0004\b$\u0010%J\u001A\u0010(\u001A\u00020\u00052\b\u0010\'\u001A\u0004\u0018\u00010&H\u00D6\u0003\u00A2\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b*\u0010+\u001A\u0004\b,\u0010\u0017R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b-\u0010.\u001A\u0004\b/\u0010\u0019R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b0\u00101\u001A\u0004\b2\u0010\u001BR\u0017\u0010\t\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b3\u0010.\u001A\u0004\b\t\u0010\u0019R\u0017\u0010\n\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b4\u0010.\u001A\u0004\b\n\u0010\u0019\u00A8\u00065"}, d2 = {"Landroidx/compose/foundation/ScrollSemanticsElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/ScrollSemanticsModifierNode;", "Landroidx/compose/foundation/ScrollState;", "state", "", "reverseScrolling", "Landroidx/compose/foundation/gestures/E;", "flingBehavior", "isScrollable", "isVertical", "<init>", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/E;ZZ)V", "create", "()Landroidx/compose/foundation/ScrollSemanticsModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/ScrollSemanticsModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/foundation/ScrollState;", "component2", "()Z", "component3", "()Landroidx/compose/foundation/gestures/E;", "component4", "component5", "copy", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/E;ZZ)Landroidx/compose/foundation/ScrollSemanticsElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/foundation/ScrollState;", "getState", "d", "Z", "getReverseScrolling", "e", "Landroidx/compose/foundation/gestures/E;", "getFlingBehavior", "f", "g", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ScrollSemanticsElement extends r0 {
    public final ScrollState c;
    public final boolean d;
    public final E e;
    public final boolean f;
    public final boolean g;

    public ScrollSemanticsElement(ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2) {
        super();
        this.c = scrollState0;
        this.d = z;
        this.e = e0;
        this.f = z1;
        this.g = z2;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final ScrollState component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    public final E component3() {
        return this.e;
    }

    public final boolean component4() {
        return this.f;
    }

    public final boolean component5() {
        return this.g;
    }

    public final ScrollSemanticsElement copy(ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2) {
        return new ScrollSemanticsElement(scrollState0, z, e0, z1, z2);
    }

    public static ScrollSemanticsElement copy$default(ScrollSemanticsElement scrollSemanticsElement0, ScrollState scrollState0, boolean z, E e0, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            scrollState0 = scrollSemanticsElement0.c;
        }
        if((v & 2) != 0) {
            z = scrollSemanticsElement0.d;
        }
        if((v & 4) != 0) {
            e0 = scrollSemanticsElement0.e;
        }
        if((v & 8) != 0) {
            z1 = scrollSemanticsElement0.f;
        }
        if((v & 16) != 0) {
            z2 = scrollSemanticsElement0.g;
        }
        return scrollSemanticsElement0.copy(scrollState0, z, e0, z1, z2);
    }

    public ScrollSemanticsModifierNode create() {
        return new ScrollSemanticsModifierNode(this.c, this.d, this.e, this.f, this.g);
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
        if(!(object0 instanceof ScrollSemanticsElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((ScrollSemanticsElement)object0).c)) {
            return false;
        }
        if(this.d != ((ScrollSemanticsElement)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((ScrollSemanticsElement)object0).e)) {
            return false;
        }
        return this.f == ((ScrollSemanticsElement)object0).f ? this.g == ((ScrollSemanticsElement)object0).g : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final E getFlingBehavior() {
        return this.e;
    }

    public final boolean getReverseScrolling() {
        return this.d;
    }

    public final ScrollState getState() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = j0.f(this.c.hashCode() * 0x1F, 0x1F, this.d);
        return this.e == null ? Boolean.hashCode(this.g) + j0.f(v * 0x1F, 0x1F, this.f) : Boolean.hashCode(this.g) + j0.f((v + this.e.hashCode()) * 0x1F, 0x1F, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    public final boolean isScrollable() {
        return this.f;
    }

    public final boolean isVertical() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ScrollSemanticsElement(state=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", reverseScrolling=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", flingBehavior=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", isScrollable=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", isVertical=");
        return e.s(stringBuilder0, this.g, ')');
    }

    public void update(ScrollSemanticsModifierNode scrollSemanticsModifierNode0) {
        scrollSemanticsModifierNode0.setState(this.c);
        scrollSemanticsModifierNode0.setReverseScrolling(this.d);
        scrollSemanticsModifierNode0.setFlingBehavior(this.e);
        scrollSemanticsModifierNode0.setScrollable(this.f);
        scrollSemanticsModifierNode0.setVertical(this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ScrollSemanticsModifierNode)v0));
    }
}

