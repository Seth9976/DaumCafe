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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001A\u00020\f*\u00020\u000BH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001A\u0010\u0019\u001A\u00020\b2\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001C\u001A\u00020\u001BH\u0016¢\u0006\u0004\b\u001C\u0010\u001D¨\u0006\u001E"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/SizeNode;", "Lg0/j;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(FFFFZLU7/l;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/layout/SizeNode;", "node", "update", "(Landroidx/compose/foundation/layout/SizeNode;)V", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class SizeElement extends r0 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final boolean g;
    public final l h;

    public SizeElement(float f, float f1, float f2, float f3, boolean z, l l0, int v, s s0) {
        this(((v & 1) == 0 ? f : j.Companion.getUnspecified-D9Ej5fM()), ((v & 2) == 0 ? f1 : j.Companion.getUnspecified-D9Ej5fM()), ((v & 4) == 0 ? f2 : j.Companion.getUnspecified-D9Ej5fM()), ((v & 8) == 0 ? f3 : j.Companion.getUnspecified-D9Ej5fM()), z, l0, null);
    }

    public SizeElement(float f, float f1, float f2, float f3, boolean z, l l0, s s0) {
        super();
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = f3;
        this.g = z;
        this.h = l0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public SizeNode create() {
        return new SizeNode(this.c, this.d, this.e, this.f, this.g, null);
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
        if(!(object0 instanceof SizeElement)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((SizeElement)object0).c)) {
            return false;
        }
        if(!j.equals-impl0(this.d, ((SizeElement)object0).d)) {
            return false;
        }
        if(!j.equals-impl0(this.e, ((SizeElement)object0).e)) {
            return false;
        }
        return j.equals-impl0(this.f, ((SizeElement)object0).f) ? this.g == ((SizeElement)object0).g : false;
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
        return Boolean.hashCode(this.g) + j0.b(this.f, j0.b(this.e, j0.b(this.d, j.hashCode-impl(this.c) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.h.invoke(n00);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(SizeNode sizeNode0) {
        sizeNode0.setMinWidth-0680j_4(this.c);
        sizeNode0.setMinHeight-0680j_4(this.d);
        sizeNode0.setMaxWidth-0680j_4(this.e);
        sizeNode0.setMaxHeight-0680j_4(this.f);
        sizeNode0.setEnforceIncoming(this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((SizeNode)v0));
    }
}

