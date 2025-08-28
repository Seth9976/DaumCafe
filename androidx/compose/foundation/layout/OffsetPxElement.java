package androidx.compose.foundation.layout;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000F\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0011\u001A\u00020\n2\u0006\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0015\u001A\u00020\u00072\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001B\u001A\u00020\u001AH\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0013\u0010\u001D\u001A\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u001D\u0010\u001ER#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001A\u0004\b%\u0010&R#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00038\u0006¢\u0006\f\n\u0004\b\'\u0010 \u001A\u0004\b(\u0010\"¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/OffsetPxElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/OffsetPxNode;", "Lkotlin/Function1;", "Lg0/e;", "Lg0/u;", "offset", "", "rtlAware", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(LU7/l;ZLU7/l;)V", "create", "()Landroidx/compose/foundation/layout/OffsetPxNode;", "node", "update", "(Landroidx/compose/foundation/layout/OffsetPxNode;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "c", "LU7/l;", "getOffset", "()LU7/l;", "d", "Z", "getRtlAware", "()Z", "e", "getInspectorInfo", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class OffsetPxElement extends r0 {
    public final l c;
    public final boolean d;
    public final l e;

    public OffsetPxElement(l l0, boolean z, l l1) {
        super();
        this.c = l0;
        this.d = z;
        this.e = l1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public OffsetPxNode create() {
        return new OffsetPxNode(this.c, this.d);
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
        OffsetPxElement offsetPxElement0 = object0 instanceof OffsetPxElement ? ((OffsetPxElement)object0) : null;
        return offsetPxElement0 == null ? false : this.c == offsetPxElement0.c && this.d == offsetPxElement0.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final l getInspectorInfo() {
        return this.e;
    }

    public final l getOffset() {
        return this.c;
    }

    public final boolean getRtlAware() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.d) + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.e.invoke(n00);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OffsetPxModifier(offset=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", rtlAware=");
        return e.s(stringBuilder0, this.d, ')');
    }

    public void update(OffsetPxNode offsetPxNode0) {
        offsetPxNode0.setOffset(this.c);
        offsetPxNode0.setRtlAware(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((OffsetPxNode)v0));
    }
}

