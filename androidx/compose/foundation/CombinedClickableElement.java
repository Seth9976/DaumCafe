package androidx.compose.foundation;

import B.e;
import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\t\u0012\u000E\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\r\u0012\u000E\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001A\u00020\u000E2\u0006\u0010\u0017\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001B\u001A\u00020\u000E*\u00020\u001AH\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\u00072\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DH\u0096\u0002¢\u0006\u0004\b\u001F\u0010 J\u000F\u0010\"\u001A\u00020!H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "Landroidx/compose/foundation/Y;", "indicationNodeFactory", "", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/l;", "role", "Lkotlin/Function0;", "Lkotlin/L;", "onClick", "onLongClickLabel", "onLongClick", "onDoubleClick", "<init>", "(Landroidx/compose/foundation/interaction/o;Landroidx/compose/foundation/Y;ZLjava/lang/String;Landroidx/compose/ui/semantics/l;LU7/a;Ljava/lang/String;LU7/a;LU7/a;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/CombinedClickableNodeImpl;", "node", "update", "(Landroidx/compose/foundation/CombinedClickableNodeImpl;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class CombinedClickableElement extends r0 {
    public final o c;
    public final Y d;
    public final boolean e;
    public final String f;
    public final l g;
    public final a h;
    public final String i;
    public final a j;
    public final a k;

    public CombinedClickableElement(o o0, Y y0, boolean z, String s, l l0, a a0, String s1, a a1, a a2, s s2) {
        super();
        this.c = o0;
        this.d = y0;
        this.e = z;
        this.f = s;
        this.g = l0;
        this.h = a0;
        this.i = s1;
        this.j = a1;
        this.k = a2;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(U7.l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(U7.l l0) {
        return super.any(l0);
    }

    public CombinedClickableNodeImpl create() {
        return new CombinedClickableNodeImpl(this.h, this.i, this.j, this.k, this.c, this.d, this.e, this.f, this.g, null);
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
        if(CombinedClickableElement.class != class0) {
            return false;
        }
        if(!A.areEqual(this.c, ((CombinedClickableElement)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((CombinedClickableElement)object0).d)) {
            return false;
        }
        if(this.e != ((CombinedClickableElement)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((CombinedClickableElement)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((CombinedClickableElement)object0).g)) {
            return false;
        }
        if(this.h != ((CombinedClickableElement)object0).h) {
            return false;
        }
        if(!A.areEqual(this.i, ((CombinedClickableElement)object0).i)) {
            return false;
        }
        return this.j == ((CombinedClickableElement)object0).j ? this.k == ((CombinedClickableElement)object0).k : false;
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
        int v1 = e.c(this.h, ((j0.f(((this.c == null ? 0 : this.c.hashCode()) * 0x1F + (this.d == null ? 0 : this.d.hashCode())) * 0x1F, 0x1F, this.e) + (this.f == null ? 0 : this.f.hashCode())) * 0x1F + (this.g == null ? 0 : l.hashCode-impl(this.g.unbox-impl()))) * 0x1F, 0x1F);
        int v2 = this.i == null ? 0 : this.i.hashCode();
        int v3 = this.j == null ? 0 : this.j.hashCode();
        a a0 = this.k;
        if(a0 != null) {
            v = a0.hashCode();
        }
        return ((v1 + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("combinedClickable");
        n00.getProperties().set("indicationNodeFactory", this.d);
        n00.getProperties().set("interactionSource", this.c);
        j0.k(this.e, n00.getProperties(), "enabled", n00).set("onClickLabel", this.f);
        n00.getProperties().set("role", this.g);
        n00.getProperties().set("onClick", this.h);
        n00.getProperties().set("onDoubleClick", this.k);
        n00.getProperties().set("onLongClick", this.j);
        n00.getProperties().set("onLongClickLabel", this.i);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(CombinedClickableNodeImpl combinedClickableNodeImpl0) {
        combinedClickableNodeImpl0.update-nSzSaCc(this.h, this.i, this.j, this.k, this.c, this.d, this.e, this.f, this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((CombinedClickableNodeImpl)v0));
    }
}

