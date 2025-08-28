package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.ui.f;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0013\u0010\u000E\u001A\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Landroidx/compose/foundation/layout/VerticalAlignElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/n1;", "Landroidx/compose/ui/f;", "alignment", "<init>", "(Landroidx/compose/ui/f;)V", "create", "()Landroidx/compose/foundation/layout/n1;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/layout/n1;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/f;", "getAlignment", "()Landroidx/compose/ui/f;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class VerticalAlignElement extends r0 {
    public static final int $stable;
    public final f c;

    public VerticalAlignElement(f f0) {
        super();
        this.c = f0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public n1 create() {
        return new n1(this.c);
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
        VerticalAlignElement verticalAlignElement0 = object0 instanceof VerticalAlignElement ? ((VerticalAlignElement)object0) : null;
        return verticalAlignElement0 == null ? false : A.areEqual(this.c, verticalAlignElement0.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final f getAlignment() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("align");
        n00.setValue(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(n1 n10) {
        n10.setVertical(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((n1)v0));
    }
}

