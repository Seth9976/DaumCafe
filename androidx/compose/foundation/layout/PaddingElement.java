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

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001F\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f0\n\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001A\u0010\u001A\u001A\u00020\b2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018H\u0096\u0002\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0013\u0010\u001C\u001A\u00020\f*\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DR(\u0010\u0004\u001A\u00020\u00038\u0006@\u0006X\u0086\u000E\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\b\u001E\u0010\u001F\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\u0005\u001A\u00020\u00038\u0006@\u0006X\u0086\u000E\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\b$\u0010\u001F\u001A\u0004\b%\u0010!\"\u0004\b&\u0010#R(\u0010\u0006\u001A\u00020\u00038\u0006@\u0006X\u0086\u000E\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\b\'\u0010\u001F\u001A\u0004\b(\u0010!\"\u0004\b)\u0010#R(\u0010\u0007\u001A\u00020\u00038\u0006@\u0006X\u0086\u000E\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\b*\u0010\u001F\u001A\u0004\b+\u0010!\"\u0004\b,\u0010#R\"\u0010\t\u001A\u00020\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b-\u0010.\u001A\u0004\b/\u00100\"\u0004\b1\u00102R#\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f0\n8\u0006\u00A2\u0006\f\n\u0004\b3\u00104\u001A\u0004\b5\u00106\u0082\u0002\u000B\n\u0005\b\u00A1\u001E0\u0001\n\u0002\b!\u00A8\u00067"}, d2 = {"Landroidx/compose/foundation/layout/PaddingElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/layout/PaddingNode;", "Lg0/j;", "start", "top", "end", "bottom", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "inspectorInfo", "<init>", "(FFFFZLU7/l;Lkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/layout/PaddingNode;", "node", "update", "(Landroidx/compose/foundation/layout/PaddingNode;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "c", "F", "getStart-D9Ej5fM", "()F", "setStart-0680j_4", "(F)V", "d", "getTop-D9Ej5fM", "setTop-0680j_4", "e", "getEnd-D9Ej5fM", "setEnd-0680j_4", "f", "getBottom-D9Ej5fM", "setBottom-0680j_4", "g", "Z", "getRtlAware", "()Z", "setRtlAware", "(Z)V", "h", "LU7/l;", "getInspectorInfo", "()LU7/l;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class PaddingElement extends r0 {
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final l h;

    public PaddingElement(float f, float f1, float f2, float f3, boolean z, l l0, int v, s s0) {
        this(((v & 1) == 0 ? f : 0.0f), ((v & 2) == 0 ? f1 : 0.0f), ((v & 4) == 0 ? f2 : 0.0f), ((v & 8) == 0 ? f3 : 0.0f), z, l0, null);
    }

    public PaddingElement(float f, float f1, float f2, float f3, boolean z, l l0, s s0) {
        super();
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = f3;
        this.g = z;
        this.h = l0;
        if(f < 0.0f && !j.equals-impl0(f, j.Companion.getUnspecified-D9Ej5fM()) || this.d < 0.0f && !j.equals-impl0(this.d, j.Companion.getUnspecified-D9Ej5fM()) || this.e < 0.0f && !j.equals-impl0(this.e, j.Companion.getUnspecified-D9Ej5fM()) || this.f < 0.0f && !j.equals-impl0(this.f, j.Companion.getUnspecified-D9Ej5fM())) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public PaddingNode create() {
        return new PaddingNode(this.c, this.d, this.e, this.f, this.g, null);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    // 去混淆评级： 低(35)
    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        PaddingElement paddingElement0 = object0 instanceof PaddingElement ? ((PaddingElement)object0) : null;
        return paddingElement0 == null ? false : j.equals-impl0(this.c, paddingElement0.c) && j.equals-impl0(this.d, paddingElement0.d) && j.equals-impl0(this.e, paddingElement0.e) && j.equals-impl0(this.f, paddingElement0.f) && this.g == paddingElement0.g;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final float getBottom-D9Ej5fM() {
        return this.f;
    }

    public final float getEnd-D9Ej5fM() {
        return this.e;
    }

    public final l getInspectorInfo() {
        return this.h;
    }

    public final boolean getRtlAware() {
        return this.g;
    }

    public final float getStart-D9Ej5fM() {
        return this.c;
    }

    public final float getTop-D9Ej5fM() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.g) + j0.b(this.f, j0.b(this.e, j0.b(this.d, j.hashCode-impl(this.c) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        this.h.invoke(n00);
    }

    public final void setBottom-0680j_4(float f) {
        this.f = f;
    }

    public final void setEnd-0680j_4(float f) {
        this.e = f;
    }

    public final void setRtlAware(boolean z) {
        this.g = z;
    }

    public final void setStart-0680j_4(float f) {
        this.c = f;
    }

    public final void setTop-0680j_4(float f) {
        this.d = f;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(PaddingNode paddingNode0) {
        paddingNode0.setStart-0680j_4(this.c);
        paddingNode0.setTop-0680j_4(this.d);
        paddingNode0.setEnd-0680j_4(this.e);
        paddingNode0.setBottom-0680j_4(this.f);
        paddingNode0.setRtlAware(this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((PaddingNode)v0));
    }
}

