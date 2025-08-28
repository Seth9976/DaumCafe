package androidx.compose.foundation;

import U7.a;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u000E\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0007\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001A\u00020\n*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001D\u001A\u00020\u00032\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u0096\u0002¢\u0006\u0004\b\u001D\u0010\u001E¨\u0006\u001F"}, d2 = {"Landroidx/compose/foundation/ClickableSemanticsElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/ClickableSemanticsNode;", "", "enabled", "Landroidx/compose/ui/semantics/l;", "role", "", "onLongClickLabel", "Lkotlin/Function0;", "Lkotlin/L;", "onLongClick", "onClickLabel", "onClick", "<init>", "(ZLandroidx/compose/ui/semantics/l;Ljava/lang/String;LU7/a;Ljava/lang/String;LU7/a;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/ClickableSemanticsNode;", "node", "update", "(Landroidx/compose/foundation/ClickableSemanticsNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ClickableSemanticsElement extends r0 {
    public final boolean c;
    public final l d;
    public final String e;
    public final a f;
    public final String g;
    public final a h;

    public ClickableSemanticsElement(boolean z, l l0, String s, a a0, String s1, a a1, s s2) {
        super();
        this.c = z;
        this.d = l0;
        this.e = s;
        this.f = a0;
        this.g = s1;
        this.h = a1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(U7.l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(U7.l l0) {
        return super.any(l0);
    }

    public ClickableSemanticsNode create() {
        return new ClickableSemanticsNode(this.c, this.g, this.d, this.h, this.e, this.f, null);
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
        if(!(object0 instanceof ClickableSemanticsElement)) {
            return false;
        }
        if(this.c != ((ClickableSemanticsElement)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((ClickableSemanticsElement)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((ClickableSemanticsElement)object0).e)) {
            return false;
        }
        if(this.f != ((ClickableSemanticsElement)object0).f) {
            return false;
        }
        return A.areEqual(this.g, ((ClickableSemanticsElement)object0).g) ? this.h == ((ClickableSemanticsElement)object0).h : false;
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
        int v = Boolean.hashCode(this.c);
        int v1 = 0;
        int v2 = this.d == null ? 0 : this.d.hashCode();
        int v3 = this.e == null ? 0 : this.e.hashCode();
        int v4 = this.f == null ? 0 : this.f.hashCode();
        String s = this.g;
        if(s != null) {
            v1 = s.hashCode();
        }
        return this.h.hashCode() + ((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(ClickableSemanticsNode clickableSemanticsNode0) {
        clickableSemanticsNode0.update-UMe6uN4(this.c, this.g, this.d, this.h, this.e, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ClickableSemanticsNode)v0));
    }
}

