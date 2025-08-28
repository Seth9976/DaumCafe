package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.l0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002BK\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u0012\b\u0010\n\u001A\u0004\u0018\u00010\b\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\r\u001A\u00020\b\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001D\u0010\u0016\u001A\u00020\u00152\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001D\u001A\u00020\b2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u0096\u0002¢\u0006\u0004\b\u001D\u0010\u001EJ\u0013\u0010 \u001A\u00020\u0015*\u00020\u001FH\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableElement;", "T", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/gestures/AnchoredDraggableNode;", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "startDragImmediately", "Landroidx/compose/foundation/l0;", "overscrollEffect", "<init>", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/o;ZLandroidx/compose/foundation/l0;)V", "create", "()Landroidx/compose/foundation/gestures/AnchoredDraggableNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/gestures/AnchoredDraggableNode;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class AnchoredDraggableElement extends r0 {
    public final AnchoredDraggableState c;
    public final Orientation d;
    public final boolean e;
    public final Boolean f;
    public final o g;
    public final boolean h;
    public final l0 i;

    public AnchoredDraggableElement(AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, Boolean boolean0, o o0, boolean z1, l0 l00) {
        super();
        this.c = anchoredDraggableState0;
        this.d = orientation0;
        this.e = z;
        this.f = boolean0;
        this.g = o0;
        this.h = z1;
        this.i = l00;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public AnchoredDraggableNode create() {
        return new AnchoredDraggableNode(this.c, this.d, this.e, this.f, this.g, this.i, this.h);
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
        if(!(object0 instanceof AnchoredDraggableElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((AnchoredDraggableElement)object0).c)) {
            return false;
        }
        if(this.d != ((AnchoredDraggableElement)object0).d) {
            return false;
        }
        if(this.e != ((AnchoredDraggableElement)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((AnchoredDraggableElement)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((AnchoredDraggableElement)object0).g)) {
            return false;
        }
        return this.h == ((AnchoredDraggableElement)object0).h ? A.areEqual(this.i, ((AnchoredDraggableElement)object0).i) : false;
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
        int v = 0;
        int v1 = j0.f(((j0.f((this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F, 0x1F, this.e) + (this.f == null ? 0 : this.f.hashCode())) * 0x1F + (this.g == null ? 0 : this.g.hashCode())) * 0x1F, 0x1F, this.h);
        l0 l00 = this.i;
        if(l00 != null) {
            v = l00.hashCode();
        }
        return v1 + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("anchoredDraggable");
        n00.getProperties().set("state", this.c);
        n00.getProperties().set("orientation", this.d);
        j0.k(this.e, n00.getProperties(), "enabled", n00).set("reverseDirection", this.f);
        n00.getProperties().set("interactionSource", this.g);
        j0.k(this.h, n00.getProperties(), "startDragImmediately", n00).set("overscrollEffect", this.i);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(AnchoredDraggableNode anchoredDraggableNode0) {
        anchoredDraggableNode0.update(this.c, this.d, this.e, this.f, this.g, this.i, this.h);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((AnchoredDraggableNode)v0));
    }
}

