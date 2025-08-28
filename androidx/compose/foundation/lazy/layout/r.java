package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.layout.q;
import androidx.compose.ui.modifier.i;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class r implements androidx.compose.ui.layout.r, i {
    public static final int $stable;
    public static final o Companion;
    public final t b;
    public final m c;
    public final boolean d;
    public final LayoutDirection e;
    public final Orientation f;
    public static final n g;

    static {
        r.Companion = new o(null);
        r.g = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public r(t t0, m m0, boolean z, LayoutDirection layoutDirection0, Orientation orientation0) {
        super();
        this.b = t0;
        this.c = m0;
        this.d = z;
        this.e = layoutDirection0;
        this.f = orientation0;
    }

    public final boolean a(l l0, int v) {
        boolean z;
        p p0 = q.Companion;
        Orientation orientation0 = this.f;
        boolean z1 = false;
        if((q.equals-impl0(v, p0.getAbove-hoxUOeE()) ? true : q.equals-impl0(v, p0.getBelow-hoxUOeE()))) {
            z1 = true;
            if(orientation0 != Orientation.Horizontal) {
                goto label_10;
            }
        }
        else if((q.equals-impl0(v, p0.getLeft-hoxUOeE()) ? true : q.equals-impl0(v, p0.getRight-hoxUOeE()))) {
            z1 = true;
            if(orientation0 != Orientation.Vertical) {
                goto label_10;
            }
        }
        boolean z2 = false;
        if(z1) {
            z2 = true;
            z = true;
        }
        else if((q.equals-impl0(v, p0.getBefore-hoxUOeE()) ? true : q.equals-impl0(v, p0.getAfter-hoxUOeE()))) {
            z2 = true;
        label_10:
            z = false;
        }
        if(z2) {
            if(z) {
                return false;
            }
            return this.b(v) ? l0.getEnd() < this.b.getItemCount() - 1 : l0.getStart() > 0;
        }
        s.access$unsupportedDirection();
        throw new KotlinNothingValueException();
    }

    public static final boolean access$hasMoreContent-FR3nfPY(r r0, l l0, int v) {
        return r0.a(l0, v);
    }

    @Override  // androidx.compose.ui.modifier.i
    public boolean all(U7.l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.modifier.i
    public boolean any(U7.l l0) {
        return super.any(l0);
    }

    public final boolean b(int v) {
        p p0 = q.Companion;
        if(!q.equals-impl0(v, p0.getBefore-hoxUOeE())) {
            if(q.equals-impl0(v, p0.getAfter-hoxUOeE())) {
                return true;
            }
            boolean z = this.d;
            if(!q.equals-impl0(v, p0.getAbove-hoxUOeE())) {
                if(q.equals-impl0(v, p0.getBelow-hoxUOeE())) {
                    return !z;
                }
                LayoutDirection layoutDirection0 = this.e;
                if(q.equals-impl0(v, p0.getLeft-hoxUOeE())) {
                    switch(androidx.compose.foundation.lazy.layout.p.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                        case 1: {
                            break;
                        }
                        case 2: {
                            return !z;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                else {
                    if(!q.equals-impl0(v, p0.getRight-hoxUOeE())) {
                        s.access$unsupportedDirection();
                        throw new KotlinNothingValueException();
                    }
                    switch(androidx.compose.foundation.lazy.layout.p.$EnumSwitchMapping$0[layoutDirection0.ordinal()]) {
                        case 1: {
                            return !z;
                        }
                        case 2: {
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
            }
            return z;
        }
        return false;
    }

    @Override  // androidx.compose.ui.modifier.i
    public Object foldIn(Object object0, U7.p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.modifier.i
    public Object foldOut(Object object0, U7.p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.modifier.i
    public androidx.compose.ui.modifier.l getKey() {
        return androidx.compose.ui.layout.s.getModifierLocalBeyondBoundsLayout();
    }

    public androidx.compose.ui.layout.r getValue() [...] // Inlined contents

    @Override  // androidx.compose.ui.modifier.i
    public Object getValue() {
        return this;
    }

    @Override  // androidx.compose.ui.layout.r
    public Object layout-o7g1Pn8(int v, U7.l l0) {
        t t0 = this.b;
        if(t0.getItemCount() > 0 && t0.getHasVisibleItems()) {
            int v1 = this.b(v) ? t0.getLastPlacedIndex() : t0.getFirstPlacedIndex();
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            m m0 = this.c;
            ref$ObjectRef0.element = m0.addInterval(v1, v1);
            Object object0;
            for(object0 = null; object0 == null && this.a(((l)ref$ObjectRef0.element), v); object0 = l0.invoke(new androidx.compose.foundation.lazy.layout.q(this, ref$ObjectRef0, v))) {
                l l1 = (l)ref$ObjectRef0.element;
                int v2 = l1.getStart();
                int v3 = l1.getEnd();
                if(this.b(v)) {
                    ++v3;
                }
                else {
                    --v2;
                }
                l l2 = m0.addInterval(v2, v3);
                m0.removeInterval(((l)ref$ObjectRef0.element));
                ref$ObjectRef0.element = l2;
                t0.remeasure();
            }
            m0.removeInterval(((l)ref$ObjectRef0.element));
            t0.remeasure();
            return object0;
        }
        return l0.invoke(r.g);
    }

    @Override  // androidx.compose.ui.modifier.i
    public w then(w w0) {
        return super.then(w0);
    }
}

