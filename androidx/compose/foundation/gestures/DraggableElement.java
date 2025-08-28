package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\'B\u008D\u0001\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\u000B\u001A\u00020\u0007\u0012(\u0010\u0012\u001A$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000F\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012(\u0010\u0014\u001A$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000F\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012\u0006\u0010\u0015\u001A\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001B\u001A\u00020\u00102\u0006\u0010\u001A\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001E\u001A\u00020\u00072\b\u0010\u001D\u001A\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010!\u001A\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001A\u00020\u0010*\u00020#H\u0016¢\u0006\u0004\b$\u0010%¨\u0006("}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/gestures/DraggableNode;", "Landroidx/compose/foundation/gestures/D;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "enabled", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/V;", "LO/i;", "Lkotlin/coroutines/d;", "Lkotlin/L;", "", "onDragStarted", "", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/D;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/interaction/o;ZLU7/q;LU7/q;Z)V", "create", "()Landroidx/compose/foundation/gestures/DraggableNode;", "node", "update", "(Landroidx/compose/foundation/gestures/DraggableNode;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "Companion", "androidx/compose/foundation/gestures/C", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class DraggableElement extends r0 {
    public static final int $stable;
    public static final C Companion;
    public final D c;
    public final Orientation d;
    public final boolean e;
    public final o f;
    public final boolean g;
    public final q h;
    public final q i;
    public final boolean j;
    public static final l k;

    static {
        DraggableElement.Companion = new C(null);
        DraggableElement.k = DraggableElement.Companion.CanDrag.1.INSTANCE;
    }

    public DraggableElement(D d0, Orientation orientation0, boolean z, o o0, boolean z1, q q0, q q1, boolean z2) {
        super();
        this.c = d0;
        this.d = orientation0;
        this.e = z;
        this.f = o0;
        this.g = z1;
        this.h = q0;
        this.i = q1;
        this.j = z2;
    }

    public static final l access$getCanDrag$cp() {
        return DraggableElement.k;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public DraggableNode create() {
        return new DraggableNode(this.c, DraggableElement.k, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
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
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(DraggableElement.class != class0) {
            return false;
        }
        if(!A.areEqual(this.c, ((DraggableElement)object0).c)) {
            return false;
        }
        if(this.d != ((DraggableElement)object0).d) {
            return false;
        }
        if(this.e != ((DraggableElement)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((DraggableElement)object0).f)) {
            return false;
        }
        if(this.g != ((DraggableElement)object0).g) {
            return false;
        }
        if(!A.areEqual(this.h, ((DraggableElement)object0).h)) {
            return false;
        }
        return A.areEqual(this.i, ((DraggableElement)object0).i) ? this.j == ((DraggableElement)object0).j : false;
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
        int v = j0.f((this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F, 0x1F, this.e);
        return this.f == null ? Boolean.hashCode(this.j) + (this.i.hashCode() + (this.h.hashCode() + j0.f(v * 0x1F, 0x1F, this.g)) * 0x1F) * 0x1F : Boolean.hashCode(this.j) + (this.i.hashCode() + (this.h.hashCode() + j0.f((v + this.f.hashCode()) * 0x1F, 0x1F, this.g)) * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("draggable");
        n00.getProperties().set("orientation", this.d);
        w1 w10 = j0.k(this.e, n00.getProperties(), "enabled", n00);
        j0.k(this.j, w10, "reverseDirection", n00).set("interactionSource", this.f);
        j0.k(this.g, n00.getProperties(), "startDragImmediately", n00).set("onDragStarted", this.h);
        n00.getProperties().set("onDragStopped", this.i);
        n00.getProperties().set("state", this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(DraggableNode draggableNode0) {
        draggableNode0.update(this.c, DraggableElement.k, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((DraggableNode)v0));
    }
}

