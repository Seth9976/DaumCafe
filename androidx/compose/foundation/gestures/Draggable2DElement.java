package androidx.compose.foundation.gestures;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#BY\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0010\u0010\u001A\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001A\u0010\u001A\u001A\u00020\u00052\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001D\u001A\u00020\u001CH\u0016¢\u0006\u0004\b\u001D\u0010\u001EJ\u0013\u0010 \u001A\u00020\f*\u00020\u001FH\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/gestures/Draggable2DNode;", "Landroidx/compose/foundation/gestures/z;", "state", "", "enabled", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "startDragImmediately", "Lkotlin/Function1;", "LO/i;", "Lkotlin/L;", "onDragStarted", "Lg0/J;", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/z;ZLandroidx/compose/foundation/interaction/o;ZLU7/l;LU7/l;Z)V", "create", "()Landroidx/compose/foundation/gestures/Draggable2DNode;", "node", "update", "(Landroidx/compose/foundation/gestures/Draggable2DNode;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "Companion", "androidx/compose/foundation/gestures/y", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Draggable2DElement extends r0 {
    public static final int $stable;
    public static final y Companion;
    public final z c;
    public final boolean d;
    public final o e;
    public final boolean f;
    public final l g;
    public final l h;
    public final boolean i;
    public static final l j;

    static {
        Draggable2DElement.Companion = new y(null);
        Draggable2DElement.j = Draggable2DElement.Companion.CanDrag.1.INSTANCE;
    }

    public Draggable2DElement(z z0, boolean z1, o o0, boolean z2, l l0, l l1, boolean z3) {
        super();
        this.c = z0;
        this.d = z1;
        this.e = o0;
        this.f = z2;
        this.g = l0;
        this.h = l1;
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
        return new Draggable2DNode(this.c, Draggable2DElement.j, this.d, this.e, this.f, this.i, null, this.g, null, this.h, 320, null);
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
        if(Draggable2DElement.class != class0) {
            return false;
        }
        if(!A.areEqual(this.c, ((Draggable2DElement)object0).c)) {
            return false;
        }
        if(this.d != ((Draggable2DElement)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((Draggable2DElement)object0).e)) {
            return false;
        }
        if(this.f != ((Draggable2DElement)object0).f) {
            return false;
        }
        if(this.g != ((Draggable2DElement)object0).g) {
            return false;
        }
        return this.h == ((Draggable2DElement)object0).h ? this.i == ((Draggable2DElement)object0).i : false;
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
        return this.e == null ? Boolean.hashCode(this.i) + e.b(e.b(j0.f(v * 0x1F, 0x1F, this.f), 0x1F, this.g), 0x1F, this.h) : Boolean.hashCode(this.i) + e.b(e.b(j0.f((v + this.e.hashCode()) * 0x1F, 0x1F, this.f), 0x1F, this.g), 0x1F, this.h);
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
        Draggable2DNode.update$default(draggable2DNode0, this.c, Draggable2DElement.j, this.d, this.e, this.f, this.i, null, null, this.g, this.h, 0xC0, null);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((Draggable2DNode)v0));
    }
}

