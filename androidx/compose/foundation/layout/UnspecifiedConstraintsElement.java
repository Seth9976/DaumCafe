package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001B\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000F\u001A\u00020\u000B*\u00020\u000EH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001A\u0010\u0014\u001A\u00020\u00132\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0017\u001A\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001D\u0010\u0004\u001A\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001CR\u001D\u0010\u0005\u001A\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001D\u0010\u001A\u001A\u0004\b\u001E\u0010\u001C\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u001F"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "Lg0/j;", "minWidth", "minHeight", "<init>", "(FFLkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/layout/UnspecifiedConstraintsNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "F", "getMinWidth-D9Ej5fM", "()F", "d", "getMinHeight-D9Ej5fM", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class UnspecifiedConstraintsElement extends r0 {
    public final float c;
    public final float d;

    public UnspecifiedConstraintsElement(float f, float f1, int v, s s0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        this(f, f1, null);
    }

    public UnspecifiedConstraintsElement(float f, float f1, s s0) {
        super();
        this.c = f;
        this.d = f1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public UnspecifiedConstraintsNode create() {
        return new UnspecifiedConstraintsNode(this.c, this.d, null);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    // 去混淆评级： 低(30)
    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        return object0 instanceof UnspecifiedConstraintsElement ? j.equals-impl0(this.c, ((UnspecifiedConstraintsElement)object0).c) && j.equals-impl0(this.d, ((UnspecifiedConstraintsElement)object0).d) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final float getMinHeight-D9Ej5fM() {
        return this.d;
    }

    public final float getMinWidth-D9Ej5fM() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return j.hashCode-impl(this.d) + j.hashCode-impl(this.c) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("defaultMinSize");
        j0.j(this.c, n00.getProperties(), "minWidth", n00).set("minHeight", j.box-impl(this.d));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(UnspecifiedConstraintsNode unspecifiedConstraintsNode0) {
        unspecifiedConstraintsNode0.setMinWidth-0680j_4(this.c);
        unspecifiedConstraintsNode0.setMinHeight-0680j_4(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((UnspecifiedConstraintsNode)v0));
    }
}

