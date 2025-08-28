package androidx.compose.foundation.layout;

import B.e;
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

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0011\u001A\u00020\n2\u0006\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0015\u001A\u00020\u00062\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001B\u001A\u00020\u001AH\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0013\u0010\u001D\u001A\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u001D\u0010\u001ER\u001D\u0010\u0004\u001A\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u001D\u0010\u0005\u001A\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010 \u001A\u0004\b$\u0010\"R\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010(R#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001A\u0004\b+\u0010,\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/OffsetElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/OffsetNode;", "Lg0/j;", "x", "y", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(FFZLU7/l;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/layout/OffsetNode;", "node", "update", "(Landroidx/compose/foundation/layout/OffsetNode;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "c", "F", "getX-D9Ej5fM", "()F", "d", "getY-D9Ej5fM", "e", "Z", "getRtlAware", "()Z", "f", "LU7/l;", "getInspectorInfo", "()LU7/l;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class OffsetElement extends r0 {
    public final float c;
    public final float d;
    public final boolean e;
    public final l f;

    public OffsetElement(float f, float f1, boolean z, l l0, s s0) {
        super();
        this.c = f;
        this.d = f1;
        this.e = z;
        this.f = l0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public OffsetNode create() {
        return new OffsetNode(this.c, this.d, this.e, null);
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
        OffsetElement offsetElement0 = object0 instanceof OffsetElement ? ((OffsetElement)object0) : null;
        return offsetElement0 == null ? false : j.equals-impl0(this.c, offsetElement0.c) && j.equals-impl0(this.d, offsetElement0.d) && this.e == offsetElement0.e;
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
        return this.f;
    }

    public final boolean getRtlAware() {
        return this.e;
    }

    public final float getX-D9Ej5fM() {
        return this.c;
    }

    public final float getY-D9Ej5fM() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.b(this.d, j.hashCode-impl(this.c) * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.f.invoke(n00);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OffsetModifierElement(x=");
        j0.w(this.c, ", y=", stringBuilder0);
        j0.w(this.d, ", rtlAware=", stringBuilder0);
        return e.s(stringBuilder0, this.e, ')');
    }

    public void update(OffsetNode offsetNode0) {
        offsetNode0.setX-0680j_4(this.c);
        offsetNode0.setY-0680j_4(this.d);
        offsetNode0.setRtlAware(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((OffsetNode)v0));
    }
}

