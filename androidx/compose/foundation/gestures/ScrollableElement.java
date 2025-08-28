package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.l0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0016\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\t2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DH\u0096\u0002\u00A2\u0006\u0004\b\u001F\u0010 J\u0013\u0010\"\u001A\u00020\u0017*\u00020!H\u0016\u00A2\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b(\u0010)\u001A\u0004\b*\u0010+R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b,\u0010-\u001A\u0004\b.\u0010/R\u0017\u0010\n\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b0\u00101\u001A\u0004\b2\u00103R\u0017\u0010\u000B\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b4\u00101\u001A\u0004\b5\u00103R\u0019\u0010\r\u001A\u0004\u0018\u00010\f8\u0006\u00A2\u0006\f\n\u0004\b6\u00107\u001A\u0004\b8\u00109R\u0019\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0006\u00A2\u0006\f\n\u0004\b:\u0010;\u001A\u0004\b<\u0010=R\u0019\u0010\u0011\u001A\u0004\u0018\u00010\u00108\u0006\u00A2\u0006\f\n\u0004\b>\u0010?\u001A\u0004\b@\u0010A\u00A8\u0006B"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/foundation/gestures/S;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/foundation/l0;", "overscrollEffect", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/E;", "flingBehavior", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "Landroidx/compose/foundation/gestures/g;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/S;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/l0;ZZLandroidx/compose/foundation/gestures/E;Landroidx/compose/foundation/interaction/o;Landroidx/compose/foundation/gestures/g;)V", "create", "()Landroidx/compose/foundation/gestures/ScrollableNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/gestures/ScrollableNode;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "c", "Landroidx/compose/foundation/gestures/S;", "getState", "()Landroidx/compose/foundation/gestures/S;", "d", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "e", "Landroidx/compose/foundation/l0;", "getOverscrollEffect", "()Landroidx/compose/foundation/l0;", "f", "Z", "getEnabled", "()Z", "g", "getReverseDirection", "h", "Landroidx/compose/foundation/gestures/E;", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/E;", "i", "Landroidx/compose/foundation/interaction/o;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/o;", "j", "Landroidx/compose/foundation/gestures/g;", "getBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/g;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ScrollableElement extends r0 {
    public final S c;
    public final Orientation d;
    public final l0 e;
    public final boolean f;
    public final boolean g;
    public final E h;
    public final o i;
    public final g j;

    public ScrollableElement(S s0, Orientation orientation0, l0 l00, boolean z, boolean z1, E e0, o o0, g g0) {
        super();
        this.c = s0;
        this.d = orientation0;
        this.e = l00;
        this.f = z;
        this.g = z1;
        this.h = e0;
        this.i = o0;
        this.j = g0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public ScrollableNode create() {
        return new ScrollableNode(this.c, this.e, this.h, this.d, this.f, this.g, this.i, this.j);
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
        if(!(object0 instanceof ScrollableElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((ScrollableElement)object0).c)) {
            return false;
        }
        if(this.d != ((ScrollableElement)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((ScrollableElement)object0).e)) {
            return false;
        }
        if(this.f != ((ScrollableElement)object0).f) {
            return false;
        }
        if(this.g != ((ScrollableElement)object0).g) {
            return false;
        }
        if(!A.areEqual(this.h, ((ScrollableElement)object0).h)) {
            return false;
        }
        return A.areEqual(this.i, ((ScrollableElement)object0).i) ? A.areEqual(this.j, ((ScrollableElement)object0).j) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final g getBringIntoViewSpec() {
        return this.j;
    }

    public final boolean getEnabled() {
        return this.f;
    }

    public final E getFlingBehavior() {
        return this.h;
    }

    public final o getInteractionSource() {
        return this.i;
    }

    public final Orientation getOrientation() {
        return this.d;
    }

    public final l0 getOverscrollEffect() {
        return this.e;
    }

    public final boolean getReverseDirection() {
        return this.g;
    }

    public final S getState() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.f(((this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F + (this.e == null ? 0 : this.e.hashCode())) * 0x1F, 0x1F, this.f), 0x1F, this.g);
        int v2 = this.h == null ? 0 : this.h.hashCode();
        int v3 = this.i == null ? 0 : this.i.hashCode();
        g g0 = this.j;
        if(g0 != null) {
            v = g0.hashCode();
        }
        return ((v1 + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("scrollable");
        n00.getProperties().set("orientation", this.d);
        n00.getProperties().set("state", this.c);
        n00.getProperties().set("overscrollEffect", this.e);
        w1 w10 = j0.k(this.f, n00.getProperties(), "enabled", n00);
        j0.k(this.g, w10, "reverseDirection", n00).set("flingBehavior", this.h);
        n00.getProperties().set("interactionSource", this.i);
        n00.getProperties().set("bringIntoViewSpec", this.j);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(ScrollableNode scrollableNode0) {
        scrollableNode0.update(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ScrollableNode)v0));
    }
}

