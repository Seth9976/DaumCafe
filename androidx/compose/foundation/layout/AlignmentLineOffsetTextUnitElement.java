package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.E;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0016\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001A\u0010\u0016\u001A\u00020\u00152\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001A\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001B\u001A\u00020\n2\u0006\u0010\u001A\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u001B\u0010\u001CR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 R\u001D\u0010\u0006\u001A\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010$R\u001D\u0010\u0007\u001A\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\"\u001A\u0004\b&\u0010$R#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineOffsetTextUnitElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/c;", "Landroidx/compose/ui/layout/b;", "alignmentLine", "Lg0/E;", "before", "after", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(Landroidx/compose/ui/layout/b;JJLU7/l;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/layout/c;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "node", "update", "(Landroidx/compose/foundation/layout/c;)V", "c", "Landroidx/compose/ui/layout/b;", "getAlignmentLine", "()Landroidx/compose/ui/layout/b;", "d", "J", "getBefore-XSAIIZE", "()J", "e", "getAfter-XSAIIZE", "f", "LU7/l;", "getInspectorInfo", "()LU7/l;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class AlignmentLineOffsetTextUnitElement extends r0 {
    public final b c;
    public final long d;
    public final long e;
    public final l f;

    public AlignmentLineOffsetTextUnitElement(b b0, long v, long v1, l l0, s s0) {
        super();
        this.c = b0;
        this.d = v;
        this.e = v1;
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

    public c create() {
        return new c(this.c, this.d, this.e, null);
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
        AlignmentLineOffsetTextUnitElement alignmentLineOffsetTextUnitElement0 = object0 instanceof AlignmentLineOffsetTextUnitElement ? ((AlignmentLineOffsetTextUnitElement)object0) : null;
        return alignmentLineOffsetTextUnitElement0 == null ? false : A.areEqual(this.c, alignmentLineOffsetTextUnitElement0.c) && E.equals-impl0(this.d, alignmentLineOffsetTextUnitElement0.d) && E.equals-impl0(this.e, alignmentLineOffsetTextUnitElement0.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final long getAfter-XSAIIZE() {
        return this.e;
    }

    public final b getAlignmentLine() {
        return this.c;
    }

    public final long getBefore-XSAIIZE() {
        return this.d;
    }

    public final l getInspectorInfo() {
        return this.f;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return E.hashCode-impl(this.e) + (E.hashCode-impl(this.d) + this.c.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.f.invoke(n00);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(c c0) {
        c0.setAlignmentLine(this.c);
        c0.setBefore--R2X_6o(this.d);
        c0.setAfter--R2X_6o(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((c)v0));
    }
}

