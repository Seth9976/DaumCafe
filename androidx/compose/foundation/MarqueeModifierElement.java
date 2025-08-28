package androidx.compose.foundation;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001A\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JO\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\u000BHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001FJ\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/MarqueeModifierNode;", "", "iterations", "Landroidx/compose/foundation/b0;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/f0;", "spacing", "Lg0/j;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/f0;FLkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/foundation/MarqueeModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/MarqueeModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy-lWfNwf4", "(IIIILandroidx/compose/foundation/f0;F)Landroidx/compose/foundation/MarqueeModifierElement;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class MarqueeModifierElement extends r0 {
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final f0 g;
    public final float h;

    public MarqueeModifierElement(int v, int v1, int v2, int v3, f0 f00, float f, s s0) {
        super();
        this.c = v;
        this.d = v1;
        this.e = v2;
        this.f = v3;
        this.g = f00;
        this.h = f;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final MarqueeModifierElement copy-lWfNwf4(int v, int v1, int v2, int v3, f0 f00, float f) {
        return new MarqueeModifierElement(v, v1, v2, v3, f00, f, null);
    }

    public static MarqueeModifierElement copy-lWfNwf4$default(MarqueeModifierElement marqueeModifierElement0, int v, int v1, int v2, int v3, f0 f00, float f, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = marqueeModifierElement0.c;
        }
        if((v4 & 2) != 0) {
            v1 = marqueeModifierElement0.d;
        }
        if((v4 & 4) != 0) {
            v2 = marqueeModifierElement0.e;
        }
        if((v4 & 8) != 0) {
            v3 = marqueeModifierElement0.f;
        }
        if((v4 & 16) != 0) {
            f00 = marqueeModifierElement0.g;
        }
        if((v4 & 0x20) != 0) {
            f = marqueeModifierElement0.h;
        }
        return marqueeModifierElement0.copy-lWfNwf4(v, v1, v2, v3, f00, f);
    }

    public MarqueeModifierNode create() {
        return new MarqueeModifierNode(this.c, this.d, this.e, this.f, this.g, this.h, null);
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
        if(!(object0 instanceof MarqueeModifierElement)) {
            return false;
        }
        if(this.c != ((MarqueeModifierElement)object0).c) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((MarqueeModifierElement)object0).d)) {
            return false;
        }
        if(this.e != ((MarqueeModifierElement)object0).e) {
            return false;
        }
        if(this.f != ((MarqueeModifierElement)object0).f) {
            return false;
        }
        return A.areEqual(this.g, ((MarqueeModifierElement)object0).g) ? j.equals-impl0(this.h, ((MarqueeModifierElement)object0).h) : false;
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
        return j.hashCode-impl(this.h) + (this.g.hashCode() + j0.c(this.f, j0.c(this.e, (b0.hashCode-impl(this.d) + this.c * 0x1F) * 0x1F, 0x1F), 0x1F)) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("basicMarquee");
        n00.getProperties().set("iterations", this.c);
        n00.getProperties().set("animationMode", b0.box-impl(this.d));
        n00.getProperties().set("delayMillis", this.e);
        n00.getProperties().set("initialDelayMillis", this.f);
        n00.getProperties().set("spacing", this.g);
        n00.getProperties().set("velocity", j.box-impl(this.h));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "MarqueeModifierElement(iterations=" + this.c + ", animationMode=" + b0.toString-impl(this.d) + ", delayMillis=" + this.e + ", initialDelayMillis=" + this.f + ", spacing=" + this.g + ", velocity=" + j.toString-impl(this.h) + ')';
    }

    public void update(MarqueeModifierNode marqueeModifierNode0) {
        marqueeModifierNode0.update-lWfNwf4(this.c, this.d, this.e, this.f, this.g, this.h);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((MarqueeModifierNode)v0));
    }
}

