package androidx.compose.foundation.selection;

import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001A\u00020\r*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001A\u0010\u001B\u001A\u00020\u00032\b\u0010\u001A\u001A\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001E\u001A\u00020\u001DH\u0016¢\u0006\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"Landroidx/compose/foundation/selection/SelectableElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/selection/a;", "", "selected", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "Landroidx/compose/foundation/Y;", "indicationNodeFactory", "enabled", "Landroidx/compose/ui/semantics/l;", "role", "Lkotlin/Function0;", "Lkotlin/L;", "onClick", "<init>", "(ZLandroidx/compose/foundation/interaction/o;Landroidx/compose/foundation/Y;ZLandroidx/compose/ui/semantics/l;LU7/a;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/selection/a;", "node", "update", "(Landroidx/compose/foundation/selection/a;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class SelectableElement extends r0 {
    public final boolean c;
    public final o d;
    public final Y e;
    public final boolean f;
    public final l g;
    public final a h;

    public SelectableElement(boolean z, o o0, Y y0, boolean z1, l l0, a a0, s s0) {
        super();
        this.c = z;
        this.d = o0;
        this.e = y0;
        this.f = z1;
        this.g = l0;
        this.h = a0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(U7.l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(U7.l l0) {
        return super.any(l0);
    }

    public androidx.compose.foundation.selection.a create() {
        return new androidx.compose.foundation.selection.a(this.c, this.d, this.e, this.f, this.g, this.h, null);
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
        if(SelectableElement.class != class0) {
            return false;
        }
        if(this.c != ((SelectableElement)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((SelectableElement)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((SelectableElement)object0).e)) {
            return false;
        }
        if(this.f != ((SelectableElement)object0).f) {
            return false;
        }
        return A.areEqual(this.g, ((SelectableElement)object0).g) ? this.h == ((SelectableElement)object0).h : false;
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
        int v1 = j0.f(((Boolean.hashCode(this.c) * 0x1F + (this.d == null ? 0 : this.d.hashCode())) * 0x1F + (this.e == null ? 0 : this.e.hashCode())) * 0x1F, 0x1F, this.f);
        l l0 = this.g;
        if(l0 != null) {
            v = l.hashCode-impl(l0.unbox-impl());
        }
        return this.h.hashCode() + (v1 + v) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("selectable");
        j0.k(this.c, n00.getProperties(), "selected", n00).set("interactionSource", this.d);
        n00.getProperties().set("indicationNodeFactory", this.e);
        j0.k(this.f, n00.getProperties(), "enabled", n00).set("role", this.g);
        n00.getProperties().set("onClick", this.h);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(androidx.compose.foundation.selection.a a0) {
        a0.update-QzZPfjk(this.c, this.d, this.e, this.f, this.g, this.h);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((androidx.compose.foundation.selection.a)v0));
    }
}

