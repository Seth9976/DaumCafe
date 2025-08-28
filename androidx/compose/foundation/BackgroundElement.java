package androidx.compose.foundation;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000B¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001A\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u0096\u0002¢\u0006\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/i;", "Landroidx/compose/ui/graphics/b0;", "color", "Landroidx/compose/ui/graphics/P;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/w1;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(JLandroidx/compose/ui/graphics/P;FLandroidx/compose/ui/graphics/w1;LU7/l;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/i;", "node", "update", "(Landroidx/compose/foundation/i;)V", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class BackgroundElement extends r0 {
    public final long c;
    public final P d;
    public final float e;
    public final w1 f;
    public final l g;

    public BackgroundElement(long v, P p0, float f, w1 w10, l l0, int v1, s s0) {
        this(((v1 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU()), ((v1 & 2) == 0 ? p0 : null), f, w10, l0, null);
    }

    public BackgroundElement(long v, P p0, float f, w1 w10, l l0, s s0) {
        super();
        this.c = v;
        this.d = p0;
        this.e = f;
        this.f = w10;
        this.g = l0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public i create() {
        return new i(this.c, this.d, this.e, this.f, null);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    // 去混淆评级： 低(30)
    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        BackgroundElement backgroundElement0 = object0 instanceof BackgroundElement ? ((BackgroundElement)object0) : null;
        return backgroundElement0 == null ? false : b0.equals-impl0(this.c, backgroundElement0.c) && A.areEqual(this.d, backgroundElement0.d) && this.e == backgroundElement0.e && A.areEqual(this.f, backgroundElement0.f);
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
        int v = b0.hashCode-impl(this.c);
        return this.d == null ? this.f.hashCode() + e.a(this.e, v * 961, 0x1F) : this.f.hashCode() + e.a(this.e, (v * 0x1F + this.d.hashCode()) * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.g.invoke(n00);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(i i0) {
        i0.setColor-8_81llA(this.c);
        i0.setBrush(this.d);
        i0.setAlpha(this.e);
        i0.setShape(this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((i)v0));
    }
}

