package androidx.compose.ui.draw;

import B.e;
import O.r;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.node.Q;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.node.s;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001A\u00020\u0014*\u00020\u0017H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\tH\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\u000BH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%JN\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\u000B2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010)\u001A\u00020(H\u00D6\u0001\u00A2\u0006\u0004\b)\u0010*J\u0010\u0010,\u001A\u00020+H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010-J\u001A\u00100\u001A\u00020\u00052\b\u0010/\u001A\u0004\u0018\u00010.H\u00D6\u0003\u00A2\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b2\u00103\u001A\u0004\b4\u0010\u001BR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b5\u00106\u001A\u0004\b7\u0010\u001DR\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010\u001FR\u0017\u0010\n\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b;\u0010<\u001A\u0004\b=\u0010!R\u0017\u0010\f\u001A\u00020\u000B8\u0006\u00A2\u0006\f\n\u0004\b>\u0010?\u001A\u0004\b@\u0010#R\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006\u00A2\u0006\f\n\u0004\bA\u0010B\u001A\u0004\bC\u0010%\u00A8\u0006D"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/g;", "alignment", "Landroidx/compose/ui/layout/B;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/d0;", "colorFilter", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/g;Landroidx/compose/ui/layout/B;FLandroidx/compose/ui/graphics/d0;)V", "create", "()Landroidx/compose/ui/draw/PainterNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/draw/PainterNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/ui/graphics/painter/Painter;", "component2", "()Z", "component3", "()Landroidx/compose/ui/g;", "component4", "()Landroidx/compose/ui/layout/B;", "component5", "()F", "component6", "()Landroidx/compose/ui/graphics/d0;", "copy", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/g;Landroidx/compose/ui/layout/B;FLandroidx/compose/ui/graphics/d0;)Landroidx/compose/ui/draw/PainterElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/graphics/painter/Painter;", "getPainter", "d", "Z", "getSizeToIntrinsics", "e", "Landroidx/compose/ui/g;", "getAlignment", "f", "Landroidx/compose/ui/layout/B;", "getContentScale", "g", "F", "getAlpha", "h", "Landroidx/compose/ui/graphics/d0;", "getColorFilter", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class PainterElement extends r0 {
    public final Painter c;
    public final boolean d;
    public final g e;
    public final B f;
    public final float g;
    public final d0 h;

    public PainterElement(Painter painter0, boolean z, g g0, B b0, float f, d0 d00) {
        super();
        this.c = painter0;
        this.d = z;
        this.e = g0;
        this.f = b0;
        this.g = f;
        this.h = d00;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final Painter component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    public final g component3() {
        return this.e;
    }

    public final B component4() {
        return this.f;
    }

    public final float component5() {
        return this.g;
    }

    public final d0 component6() {
        return this.h;
    }

    public final PainterElement copy(Painter painter0, boolean z, g g0, B b0, float f, d0 d00) {
        return new PainterElement(painter0, z, g0, b0, f, d00);
    }

    public static PainterElement copy$default(PainterElement painterElement0, Painter painter0, boolean z, g g0, B b0, float f, d0 d00, int v, Object object0) {
        if((v & 1) != 0) {
            painter0 = painterElement0.c;
        }
        if((v & 2) != 0) {
            z = painterElement0.d;
        }
        if((v & 4) != 0) {
            g0 = painterElement0.e;
        }
        if((v & 8) != 0) {
            b0 = painterElement0.f;
        }
        if((v & 16) != 0) {
            f = painterElement0.g;
        }
        if((v & 0x20) != 0) {
            d00 = painterElement0.h;
        }
        return painterElement0.copy(painter0, z, g0, b0, f, d00);
    }

    public PainterNode create() {
        return new PainterNode(this.c, this.d, this.e, this.f, this.g, this.h);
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
        if(!(object0 instanceof PainterElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((PainterElement)object0).c)) {
            return false;
        }
        if(this.d != ((PainterElement)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((PainterElement)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((PainterElement)object0).f)) {
            return false;
        }
        return Float.compare(this.g, ((PainterElement)object0).g) == 0 ? A.areEqual(this.h, ((PainterElement)object0).h) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final g getAlignment() {
        return this.e;
    }

    public final float getAlpha() {
        return this.g;
    }

    public final d0 getColorFilter() {
        return this.h;
    }

    public final B getContentScale() {
        return this.f;
    }

    public final Painter getPainter() {
        return this.c;
    }

    public final boolean getSizeToIntrinsics() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = e.a(this.g, (this.f.hashCode() + (this.e.hashCode() + j0.f(this.c.hashCode() * 0x1F, 0x1F, this.d)) * 0x1F) * 0x1F, 0x1F);
        return this.h == null ? v : v + this.h.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("paint");
        n00.getProperties().set("painter", this.c);
        j0.k(this.d, n00.getProperties(), "sizeToIntrinsics", n00).set("alignment", this.e);
        n00.getProperties().set("contentScale", this.f);
        n00.getProperties().set("alpha", this.g);
        n00.getProperties().set("colorFilter", this.h);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "PainterElement(painter=" + this.c + ", sizeToIntrinsics=" + this.d + ", alignment=" + this.e + ", contentScale=" + this.f + ", alpha=" + this.g + ", colorFilter=" + this.h + ')';
    }

    public void update(PainterNode painterNode0) {
        boolean z = painterNode0.getSizeToIntrinsics() != this.d || this.d && !r.equals-impl0(painterNode0.getPainter().getIntrinsicSize-NH-jbRc(), this.c.getIntrinsicSize-NH-jbRc());
        painterNode0.setPainter(this.c);
        painterNode0.setSizeToIntrinsics(this.d);
        painterNode0.setAlignment(this.e);
        painterNode0.setContentScale(this.f);
        painterNode0.setAlpha(this.g);
        painterNode0.setColorFilter(this.h);
        if(z) {
            Q.invalidateMeasurement(painterNode0);
        }
        s.invalidateDraw(painterNode0);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((PainterNode)v0));
    }
}

