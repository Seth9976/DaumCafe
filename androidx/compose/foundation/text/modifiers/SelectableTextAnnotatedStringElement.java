package androidx.compose.foundation.text.modifiers;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u00AF\u0001\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\t\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001A\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001E\b\u0002\u0010\u0019\u001A\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000B\u0018\u00010\t\u0012\n\b\u0002\u0010\u001B\u001A\u0004\u0018\u00010\u001A\u0012\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001C\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010 \u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b \u0010!J\u0017\u0010#\u001A\u00020\u000B2\u0006\u0010\"\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b#\u0010$J\u001A\u0010\'\u001A\u00020\u000F2\b\u0010&\u001A\u0004\u0018\u00010%H\u0096\u0002\u00A2\u0006\u0004\b\'\u0010(J\u000F\u0010)\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b)\u0010*J\u0013\u0010,\u001A\u00020\u000B*\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J\u00C1\u0001\u00100\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\u0016\b\u0002\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\t2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0012\u001A\u00020\u00112\b\b\u0002\u0010\u0013\u001A\u00020\u00112\u0016\b\u0002\u0010\u0017\u001A\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00142\u001E\b\u0002\u0010\u0019\u001A\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000B\u0018\u00010\t2\n\b\u0002\u0010\u001B\u001A\u0004\u0018\u00010\u001A2\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00C6\u0001\u00F8\u0001\u0000\u00A2\u0006\u0004\b.\u0010/J\u0010\u00102\u001A\u000201H\u00D6\u0001\u00A2\u0006\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u00064"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/modifiers/i;", "Landroidx/compose/ui/text/i;", "text", "Landroidx/compose/ui/text/k0;", "style", "Landroidx/compose/ui/text/font/s;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/a0;", "Lkotlin/L;", "onTextLayout", "Landroidx/compose/ui/text/style/Q;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/g;", "Landroidx/compose/ui/text/E;", "placeholders", "LO/l;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "selectionController", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(Landroidx/compose/ui/text/i;Landroidx/compose/ui/text/k0;Landroidx/compose/ui/text/font/s;LU7/l;IZIILjava/util/List;LU7/l;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/i0;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/text/modifiers/i;", "node", "update", "(Landroidx/compose/foundation/text/modifiers/i;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy-VhcvRP8", "(Landroidx/compose/ui/text/i;Landroidx/compose/ui/text/k0;Landroidx/compose/ui/text/font/s;LU7/l;IZIILjava/util/List;LU7/l;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/i0;)Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "copy", "", "toString", "()Ljava/lang/String;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SelectableTextAnnotatedStringElement extends r0 {
    public static final int $stable;
    public final i c;
    public final k0 d;
    public final s e;
    public final l f;
    public final int g;
    public final boolean h;
    public final int i;
    public final int j;
    public final List k;
    public final l l;
    public final SelectionController m;
    public final i0 n;

    public SelectableTextAnnotatedStringElement(i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, int v3, kotlin.jvm.internal.s s1) {
        this(i0, k00, s0, ((v3 & 8) == 0 ? l0 : null), ((v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8()), ((v3 & 0x20) == 0 ? z : true), ((v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF), ((v3 & 0x80) == 0 ? v2 : 1), ((v3 & 0x100) == 0 ? list0 : null), ((v3 & 0x200) == 0 ? l1 : null), ((v3 & 0x400) == 0 ? selectionController0 : null), ((v3 & 0x800) == 0 ? i00 : null), null);
    }

    public SelectableTextAnnotatedStringElement(i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, kotlin.jvm.internal.s s1) {
        super();
        this.c = i0;
        this.d = k00;
        this.e = s0;
        this.f = l0;
        this.g = v;
        this.h = z;
        this.i = v1;
        this.j = v2;
        this.k = list0;
        this.l = l1;
        this.m = selectionController0;
        this.n = i00;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final SelectableTextAnnotatedStringElement copy-VhcvRP8(i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00) {
        return new SelectableTextAnnotatedStringElement(i0, k00, s0, l0, v, z, v1, v2, list0, l1, selectionController0, i00, null);
    }

    public static SelectableTextAnnotatedStringElement copy-VhcvRP8$default(SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement0, i i0, k0 k00, s s0, l l0, int v, boolean z, int v1, int v2, List list0, l l1, SelectionController selectionController0, i0 i00, int v3, Object object0) {
        i i1 = (v3 & 1) == 0 ? i0 : selectableTextAnnotatedStringElement0.c;
        k0 k01 = (v3 & 2) == 0 ? k00 : selectableTextAnnotatedStringElement0.d;
        s s1 = (v3 & 4) == 0 ? s0 : selectableTextAnnotatedStringElement0.e;
        l l2 = (v3 & 8) == 0 ? l0 : selectableTextAnnotatedStringElement0.f;
        int v4 = (v3 & 16) == 0 ? v : selectableTextAnnotatedStringElement0.g;
        boolean z1 = (v3 & 0x20) == 0 ? z : selectableTextAnnotatedStringElement0.h;
        int v5 = (v3 & 0x40) == 0 ? v1 : selectableTextAnnotatedStringElement0.i;
        int v6 = (v3 & 0x80) == 0 ? v2 : selectableTextAnnotatedStringElement0.j;
        List list1 = (v3 & 0x100) == 0 ? list0 : selectableTextAnnotatedStringElement0.k;
        l l3 = (v3 & 0x200) == 0 ? l1 : selectableTextAnnotatedStringElement0.l;
        SelectionController selectionController1 = (v3 & 0x400) == 0 ? selectionController0 : selectableTextAnnotatedStringElement0.m;
        return (v3 & 0x800) == 0 ? selectableTextAnnotatedStringElement0.copy-VhcvRP8(i1, k01, s1, l2, v4, z1, v5, v6, list1, l3, selectionController1, i00) : selectableTextAnnotatedStringElement0.copy-VhcvRP8(i1, k01, s1, l2, v4, z1, v5, v6, list1, l3, selectionController1, selectableTextAnnotatedStringElement0.n);
    }

    public androidx.compose.foundation.text.modifiers.i create() {
        return new androidx.compose.foundation.text.modifiers.i(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, null, 0x1000, null);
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
        if(!(object0 instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        if(!A.areEqual(this.n, ((SelectableTextAnnotatedStringElement)object0).n)) {
            return false;
        }
        if(!A.areEqual(this.c, ((SelectableTextAnnotatedStringElement)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((SelectableTextAnnotatedStringElement)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.k, ((SelectableTextAnnotatedStringElement)object0).k)) {
            return false;
        }
        if(!A.areEqual(this.e, ((SelectableTextAnnotatedStringElement)object0).e)) {
            return false;
        }
        if(this.f != ((SelectableTextAnnotatedStringElement)object0).f) {
            return false;
        }
        if(!Q.equals-impl0(this.g, ((SelectableTextAnnotatedStringElement)object0).g)) {
            return false;
        }
        if(this.h != ((SelectableTextAnnotatedStringElement)object0).h) {
            return false;
        }
        if(this.i != ((SelectableTextAnnotatedStringElement)object0).i) {
            return false;
        }
        if(this.j != ((SelectableTextAnnotatedStringElement)object0).j) {
            return false;
        }
        return this.l == ((SelectableTextAnnotatedStringElement)object0).l ? A.areEqual(this.m, ((SelectableTextAnnotatedStringElement)object0).m) : false;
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
        int v1 = ((j0.f((Q.hashCode-impl(this.g) + ((this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F) * 0x1F + (this.f == null ? 0 : this.f.hashCode())) * 0x1F) * 0x1F, 0x1F, this.h) + this.i) * 0x1F + this.j) * 0x1F;
        int v2 = this.k == null ? 0 : this.k.hashCode();
        int v3 = this.l == null ? 0 : this.l.hashCode();
        int v4 = this.m == null ? 0 : this.m.hashCode();
        i0 i00 = this.n;
        if(i00 != null) {
            v = i00.hashCode();
        }
        return (((v1 + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + this.c + ", style=" + this.d + ", fontFamilyResolver=" + this.e + ", onTextLayout=" + this.f + ", overflow=" + Q.toString-impl(this.g) + ", softWrap=" + this.h + ", maxLines=" + this.i + ", minLines=" + this.j + ", placeholders=" + this.k + ", onPlaceholderLayout=" + this.l + ", selectionController=" + this.m + ", color=" + this.n + ')';
    }

    public void update(androidx.compose.foundation.text.modifiers.i i0) {
        i0.update-L09Iy8E(this.c, this.d, this.k, this.j, this.i, this.h, this.e, this.g, this.f, this.l, this.m, this.n);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((androidx.compose.foundation.text.modifiers.i)v0));
    }
}

