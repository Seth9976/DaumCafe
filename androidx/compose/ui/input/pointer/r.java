package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.x;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class r extends v implements c1, h, k1 {
    public static final int $stable = 8;
    public final String o;
    public t p;
    public boolean q;
    public boolean r;

    public r(t t0, boolean z) {
        super();
        this.o = "androidx.compose.ui.input.pointer.PointerHoverIcon";
        this.p = t0;
        this.q = z;
    }

    public r(t t0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(t0, z);
    }

    public static final boolean access$getCursorInBoundsOfNode$p(r r0) {
        return r0.r;
    }

    public final void b() {
        t t0;
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        l1.traverseAncestors(this, new PointerHoverIconModifierNode.findOverridingAncestorNode.1(ref$ObjectRef0));
        r r0 = (r)ref$ObjectRef0.element;
        if(r0 == null) {
            t0 = this.p;
        }
        else {
            t0 = r0.p;
            if(t0 == null) {
                t0 = this.p;
            }
        }
        androidx.compose.ui.input.pointer.v v0 = (androidx.compose.ui.input.pointer.v)i.currentValueOf(this, CompositionLocalsKt.getLocalPointerIconService());
        if(v0 != null) {
            ((x)v0).setIcon(t0);
        }
    }

    public final void c() {
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ref$BooleanRef0.element = true;
        if(!this.q) {
            l1.traverseDescendants(this, new PointerHoverIconModifierNode.displayIconIfDescendantsDoNotHavePriority.1(ref$BooleanRef0));
        }
        if(ref$BooleanRef0.element) {
            this.b();
        }
    }

    public final void d() {
        L l0;
        if(this.r) {
            this.r = false;
            if(this.isAttached()) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                l1.traverseAncestors(this, new PointerHoverIconModifierNode.displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon.1(ref$ObjectRef0));
                r r0 = (r)ref$ObjectRef0.element;
                if(r0 == null) {
                    l0 = null;
                }
                else {
                    r0.b();
                    l0 = L.INSTANCE;
                }
                if(l0 == null) {
                    androidx.compose.ui.input.pointer.v v0 = (androidx.compose.ui.input.pointer.v)i.currentValueOf(this, CompositionLocalsKt.getLocalPointerIconService());
                    if(v0 != null) {
                        ((x)v0).setIcon(null);
                    }
                }
            }
        }
    }

    public final t getIcon() {
        return this.p;
    }

    public final boolean getOverrideDescendants() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return this.getTraverseKey();
    }

    public String getTraverseKey() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        this.d();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.d();
        super.onDetach();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(m m0, PointerEventPass pointerEventPass0, long v) {
        if(pointerEventPass0 == PointerEventPass.Main) {
            o o0 = p.Companion;
            if(p.equals-impl0(m0.getType-7fucELk(), o0.getEnter-7fucELk())) {
                this.r = true;
                this.c();
                return;
            }
            if(p.equals-impl0(m0.getType-7fucELk(), o0.getExit-7fucELk())) {
                this.d();
            }
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    public final void setIcon(t t0) {
        if(!A.areEqual(this.p, t0)) {
            this.p = t0;
            if(this.r) {
                this.c();
            }
        }
    }

    public final void setOverrideDescendants(boolean z) {
        if(this.q != z) {
            this.q = z;
            if(z) {
                if(this.r) {
                    this.b();
                }
            }
            else if(this.r) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                l1.traverseDescendants(this, new PointerHoverIconModifierNode.findDescendantNodeWithCursorInBounds.1(ref$ObjectRef0));
                r r0 = (r)ref$ObjectRef0.element;
                if(r0 == null) {
                    r0 = this;
                }
                r0.b();
            }
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }
}

