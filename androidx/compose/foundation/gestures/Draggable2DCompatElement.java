package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0085\u0001\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012(\u0010\u0010\u001A$\b\u0001\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000F0\n\u0012(\u0010\u0012\u001A$\b\u0001\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000F0\n\u0012\u0006\u0010\u0013\u001A\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001A\u00020\u000E2\u0006\u0010\u0018\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001C\u001A\u00020\u00052\b\u0010\u001B\u001A\u0004\u0018\u00010\u000FH\u0096\u0002¢\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001F\u001A\u00020\u001EH\u0016¢\u0006\u0004\b\u001F\u0010 J\u0013\u0010\"\u001A\u00020\u000E*\u00020!H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DCompatElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/gestures/Draggable2DNode;", "Landroidx/compose/foundation/gestures/z;", "state", "", "enabled", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lkotlinx/coroutines/V;", "LO/i;", "Lkotlin/coroutines/d;", "Lkotlin/L;", "", "onDragStarted", "Lg0/J;", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/z;ZLandroidx/compose/foundation/interaction/o;ZLU7/q;LU7/q;Z)V", "create", "()Landroidx/compose/foundation/gestures/Draggable2DNode;", "node", "update", "(Landroidx/compose/foundation/gestures/Draggable2DNode;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "Companion", "androidx/compose/foundation/gestures/x", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Draggable2DCompatElement extends r0 {
    public static final int $stable;
    public static final x Companion;
    public final z c;
    public final boolean d;
    public final o e;
    public final boolean f;
    public final q g;
    public final q h;
    public final boolean i;
    public static final l j;

    static {
        Draggable2DCompatElement.Companion = new x(null);
        Draggable2DCompatElement.j = Draggable2DCompatElement.Companion.CanDrag.1.INSTANCE;
    }

    public Draggable2DCompatElement(z z0, boolean z1, o o0, boolean z2, q q0, q q1, boolean z3) {
        super();
        this.c = z0;
        this.d = z1;
        this.e = o0;
        this.f = z2;
        this.g = q0;
        this.h = q1;
        this.i = z3;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public Draggable2DNode create() {
        return new Draggable2DNode(this.c, Draggable2DCompatElement.j, this.d, this.e, this.f, this.i, this.g, null, this.h, null, 640, null);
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
        if(Draggable2DCompatElement.class != class0) {
            return false;
        }
        if(!A.areEqual(this.c, ((Draggable2DCompatElement)object0).c)) {
            return false;
        }
        if(this.d != ((Draggable2DCompatElement)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((Draggable2DCompatElement)object0).e)) {
            return false;
        }
        if(this.f != ((Draggable2DCompatElement)object0).f) {
            return false;
        }
        if(this.g != ((Draggable2DCompatElement)object0).g) {
            return false;
        }
        return this.h == ((Draggable2DCompatElement)object0).h ? this.i == ((Draggable2DCompatElement)object0).i : false;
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
        int v = j0.f(this.c.hashCode() * 0x1F, 0x1F, this.d);
        return this.e == null ? Boolean.hashCode(this.i) + (this.h.hashCode() + (this.g.hashCode() + j0.f(v * 0x1F, 0x1F, this.f)) * 0x1F) * 0x1F : Boolean.hashCode(this.i) + (this.h.hashCode() + (this.g.hashCode() + j0.f((v + this.e.hashCode()) * 0x1F, 0x1F, this.f)) * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("draggable2D");
        j0.k(this.d, n00.getProperties(), "enabled", n00).set("interactionSource", this.e);
        j0.k(this.f, n00.getProperties(), "startDragImmediately", n00).set("onDragStarted", this.g);
        n00.getProperties().set("onDragStopped", this.h);
        j0.k(this.i, n00.getProperties(), "reverseDirection", n00).set("state", this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(Draggable2DNode draggable2DNode0) {
        Draggable2DNode.update$default(draggable2DNode0, this.c, Draggable2DCompatElement.j, this.d, this.e, this.f, this.i, this.g, this.h, null, null, 0x300, null);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((Draggable2DNode)v0));
    }
}

