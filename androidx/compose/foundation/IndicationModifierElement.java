package androidx.compose.foundation;

import U7.l;
import U7.p;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001A\u00020\f*\u00020\u000BH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0010\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001A"}, d2 = {"Landroidx/compose/foundation/IndicationModifierElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/X;", "Landroidx/compose/foundation/interaction/m;", "interactionSource", "Landroidx/compose/foundation/Y;", "indication", "<init>", "(Landroidx/compose/foundation/interaction/m;Landroidx/compose/foundation/Y;)V", "create", "()Landroidx/compose/foundation/X;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "node", "update", "(Landroidx/compose/foundation/X;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class IndicationModifierElement extends r0 {
    public final m c;
    public final Y d;

    public IndicationModifierElement(m m0, Y y0) {
        super();
        this.c = m0;
        this.d = y0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public X create() {
        return new X(this.d.create(this.c));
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
        if(!(object0 instanceof IndicationModifierElement)) {
            return false;
        }
        return A.areEqual(this.c, ((IndicationModifierElement)object0).c) ? A.areEqual(this.d, ((IndicationModifierElement)object0).d) : false;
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
        return this.d.hashCode() + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("indication");
        n00.getProperties().set("interactionSource", this.c);
        n00.getProperties().set("indication", this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(X x0) {
        x0.update(this.d.create(this.c));
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((X)v0));
    }
}

