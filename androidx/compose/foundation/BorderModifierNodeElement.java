package androidx.compose.foundation;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0016\u001A\u00020\u0003HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001AJ1\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001F\u001A\u00020\u001EHÖ\u0001¢\u0006\u0004\b\u001F\u0010 J\u0010\u0010\"\u001A\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001A\u0010\'\u001A\u00020&2\b\u0010%\u001A\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b\'\u0010(R\u001D\u0010\u0004\u001A\u00020\u00038\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b)\u0010*\u001A\u0004\b+\u0010\u0015R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001A\u0004\b.\u0010\u0018R\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001A\u0004\b1\u0010\u001A\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u00062"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/q;", "Lg0/j;", "width", "Landroidx/compose/ui/graphics/P;", "brush", "Landroidx/compose/ui/graphics/w1;", "shape", "<init>", "(FLandroidx/compose/ui/graphics/P;Landroidx/compose/ui/graphics/w1;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/q;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/q;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1-D9Ej5fM", "()F", "component1", "component2", "()Landroidx/compose/ui/graphics/P;", "component3", "()Landroidx/compose/ui/graphics/w1;", "copy-8Feqmps", "(FLandroidx/compose/ui/graphics/P;Landroidx/compose/ui/graphics/w1;)Landroidx/compose/foundation/BorderModifierNodeElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "F", "getWidth-D9Ej5fM", "d", "Landroidx/compose/ui/graphics/P;", "getBrush", "e", "Landroidx/compose/ui/graphics/w1;", "getShape", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class BorderModifierNodeElement extends r0 {
    public static final int $stable;
    public final float c;
    public final P d;
    public final w1 e;

    public BorderModifierNodeElement(float f, P p0, w1 w10, s s0) {
        super();
        this.c = f;
        this.d = p0;
        this.e = w10;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final float component1-D9Ej5fM() {
        return this.c;
    }

    public final P component2() {
        return this.d;
    }

    public final w1 component3() {
        return this.e;
    }

    public final BorderModifierNodeElement copy-8Feqmps(float f, P p0, w1 w10) {
        return new BorderModifierNodeElement(f, p0, w10, null);
    }

    public static BorderModifierNodeElement copy-8Feqmps$default(BorderModifierNodeElement borderModifierNodeElement0, float f, P p0, w1 w10, int v, Object object0) {
        if((v & 1) != 0) {
            f = borderModifierNodeElement0.c;
        }
        if((v & 2) != 0) {
            p0 = borderModifierNodeElement0.d;
        }
        if((v & 4) != 0) {
            w10 = borderModifierNodeElement0.e;
        }
        return borderModifierNodeElement0.copy-8Feqmps(f, p0, w10);
    }

    public q create() {
        return new q(this.c, this.d, this.e, null);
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
        if(!(object0 instanceof BorderModifierNodeElement)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((BorderModifierNodeElement)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((BorderModifierNodeElement)object0).d) ? A.areEqual(this.e, ((BorderModifierNodeElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final P getBrush() {
        return this.d;
    }

    public final w1 getShape() {
        return this.e;
    }

    public final float getWidth-D9Ej5fM() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + j.hashCode-impl(this.c) * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("border");
        n00.getProperties().set("width", j.box-impl(this.c));
        P p0 = this.d;
        if(p0 instanceof x1) {
            n00.getProperties().set("color", b0.box-impl(((x1)p0).getValue-0d7_KjU()));
            n00.setValue(b0.box-impl(((x1)p0).getValue-0d7_KjU()));
        }
        else {
            n00.getProperties().set("brush", p0);
        }
        n00.getProperties().set("shape", this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BorderModifierNodeElement(width=");
        j0.w(this.c, ", brush=", stringBuilder0);
        stringBuilder0.append(this.d);
        stringBuilder0.append(", shape=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public void update(q q0) {
        q0.setWidth-0680j_4(this.c);
        q0.setBrush(this.d);
        q0.setShape(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((q)v0));
    }
}

