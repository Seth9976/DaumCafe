package androidx.compose.foundation;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import g0.q;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008F\u0001\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\n\u001A\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001A\u00020\u000B\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u000F\u001A\u00020\b\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001A\u00020\r\u0012\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001B\u001A\u00020\t2\u0006\u0010\u001A\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\r2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DH\u0096\u0002¢\u0006\u0004\b\u001F\u0010 J\u000F\u0010\"\u001A\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001A\u00020\t*\u00020$H\u0016¢\u0006\u0004\b%\u0010&¨\u0006\'"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/MagnifierNode;", "Lkotlin/Function1;", "Lg0/e;", "LO/i;", "sourceCenter", "magnifierCenter", "Lg0/q;", "Lkotlin/L;", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Lg0/j;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/p0;", "platformMagnifierFactory", "<init>", "(LU7/l;LU7/l;LU7/l;FZJFFZLandroidx/compose/foundation/p0;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/MagnifierNode;", "node", "update", "(Landroidx/compose/foundation/MagnifierNode;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class MagnifierElement extends r0 {
    public static final int $stable;
    public final l c;
    public final l d;
    public final l e;
    public final float f;
    public final boolean g;
    public final long h;
    public final float i;
    public final float j;
    public final boolean k;
    public final p0 l;

    public MagnifierElement(l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00, int v1, s s0) {
        this(l0, ((v1 & 2) == 0 ? l1 : null), ((v1 & 4) == 0 ? l2 : null), ((v1 & 8) == 0 ? f : NaNf), ((v1 & 16) == 0 ? z : false), ((v1 & 0x20) == 0 ? v : q.Companion.getUnspecified-MYxV2XQ()), ((v1 & 0x40) == 0 ? f1 : j.Companion.getUnspecified-D9Ej5fM()), ((v1 & 0x80) == 0 ? f2 : j.Companion.getUnspecified-D9Ej5fM()), ((v1 & 0x100) == 0 ? z1 : true), p00, null);
    }

    public MagnifierElement(l l0, l l1, l l2, float f, boolean z, long v, float f1, float f2, boolean z1, p0 p00, s s0) {
        super();
        this.c = l0;
        this.d = l1;
        this.e = l2;
        this.f = f;
        this.g = z;
        this.h = v;
        this.i = f1;
        this.j = f2;
        this.k = z1;
        this.l = p00;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public MagnifierNode create() {
        return new MagnifierNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, null);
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
        if(!(object0 instanceof MagnifierElement)) {
            return false;
        }
        if(this.c != ((MagnifierElement)object0).c) {
            return false;
        }
        if(this.d != ((MagnifierElement)object0).d) {
            return false;
        }
        if(this.f != ((MagnifierElement)object0).f || this.g != ((MagnifierElement)object0).g) {
            return false;
        }
        if(!q.equals-impl0(this.h, ((MagnifierElement)object0).h)) {
            return false;
        }
        if(!j.equals-impl0(this.i, ((MagnifierElement)object0).i)) {
            return false;
        }
        if(!j.equals-impl0(this.j, ((MagnifierElement)object0).j)) {
            return false;
        }
        if(this.k != ((MagnifierElement)object0).k) {
            return false;
        }
        return this.e == ((MagnifierElement)object0).e ? A.areEqual(this.l, ((MagnifierElement)object0).l) : false;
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
        int v1 = j0.f(j0.b(this.j, j0.b(this.i, (q.hashCode-impl(this.h) + j0.f(e.a(this.f, (this.c.hashCode() * 0x1F + (this.d == null ? 0 : this.d.hashCode())) * 0x1F, 0x1F), 0x1F, this.g)) * 0x1F, 0x1F), 0x1F), 0x1F, this.k);
        l l0 = this.e;
        if(l0 != null) {
            v = l0.hashCode();
        }
        return this.l.hashCode() + (v1 + v) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("magnifier");
        n00.getProperties().set("sourceCenter", this.c);
        n00.getProperties().set("magnifierCenter", this.d);
        n00.getProperties().set("zoom", this.f);
        n00.getProperties().set("size", q.box-impl(this.h));
        w1 w10 = j0.j(this.i, n00.getProperties(), "cornerRadius", n00);
        j0.j(this.j, w10, "elevation", n00).set("clippingEnabled", Boolean.valueOf(this.k));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(MagnifierNode magnifierNode0) {
        magnifierNode0.update-5F03MCQ(this.c, this.d, this.f, this.g, this.h, this.i, this.j, this.k, this.e, this.l);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((MagnifierNode)v0));
    }
}

