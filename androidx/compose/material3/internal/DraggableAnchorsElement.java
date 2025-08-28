package androidx.compose.material3.internal;

import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002BI\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012*\u0010\u000B\u001A&\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00028\u00000\t0\u0006\u0012\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0010\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001D\u0010\u0014\u001A\u00020\u00132\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001C\u001A\u00020\u001BH\u0016¢\u0006\u0004\b\u001C\u0010\u001DJ\u0013\u0010\u001F\u001A\u00020\u0013*\u00020\u001EH\u0016¢\u0006\u0004\b\u001F\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsElement;", "T", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/material3/internal/DraggableAnchorsNode;", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "state", "Lkotlin/Function2;", "Lg0/A;", "Lg0/c;", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/v;", "anchors", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(Landroidx/compose/material3/internal/AnchoredDraggableState;LU7/p;Landroidx/compose/foundation/gestures/Orientation;)V", "create", "()Landroidx/compose/material3/internal/DraggableAnchorsNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/material3/internal/DraggableAnchorsNode;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class DraggableAnchorsElement extends r0 {
    public final AnchoredDraggableState c;
    public final p d;
    public final Orientation e;

    public DraggableAnchorsElement(AnchoredDraggableState anchoredDraggableState0, p p0, Orientation orientation0) {
        super();
        this.c = anchoredDraggableState0;
        this.d = p0;
        this.e = orientation0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public DraggableAnchorsNode create() {
        return new DraggableAnchorsNode(this.c, this.d, this.e);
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
        if(!(object0 instanceof DraggableAnchorsElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((DraggableAnchorsElement)object0).c)) {
            return false;
        }
        return this.d == ((DraggableAnchorsElement)object0).d ? this.e == ((DraggableAnchorsElement)object0).e : false;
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
        return this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        if(InspectableValueKt.isDebugInspectorInfoEnabled()) {
            new l() {
                {
                    DraggableAnchorsElement.this = draggableAnchorsElement0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N0 n00) {
                    n00.getProperties().set("state", DraggableAnchorsElement.this.c);
                    n00.getProperties().set("anchors", DraggableAnchorsElement.this.d);
                    n00.getProperties().set("orientation", DraggableAnchorsElement.this.e);
                }
            };
        }
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(DraggableAnchorsNode draggableAnchorsNode0) {
        draggableAnchorsNode0.setState(this.c);
        draggableAnchorsNode0.setAnchors(this.d);
        draggableAnchorsNode0.setOrientation(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((DraggableAnchorsNode)v0));
    }
}

