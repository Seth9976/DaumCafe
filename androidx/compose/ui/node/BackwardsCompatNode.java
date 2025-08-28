package androidx.compose.ui.node;

import androidx.compose.runtime.collection.e;
import androidx.compose.ui.draw.d;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.focus.B;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.focus.o;
import androidx.compose.ui.focus.u;
import androidx.compose.ui.input.pointer.G;
import androidx.compose.ui.input.pointer.I;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.layout.A0;
import androidx.compose.ui.layout.I0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.modifier.a;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.modifier.i;
import androidx.compose.ui.modifier.j;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.p;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import com.google.common.base.z;
import java.util.HashSet;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class BackwardsCompatNode extends v implements d, B, f, u, g, j, F, K, Y0, Z0, c1, f1, r, t {
    public static final int $stable = 8;
    public androidx.compose.ui.u o;
    public a p;
    public HashSet q;
    public N r;

    public BackwardsCompatNode(androidx.compose.ui.u u0) {
        super();
        this.setKindSet$ui_release(H0.calculateNodeKindSetFrom(u0));
        this.o = u0;
        this.q = new HashSet();
    }

    public static final N access$getLastOnPlacedCoordinates$p(BackwardsCompatNode backwardsCompatNode0) {
        return backwardsCompatNode0.r;
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        androidx.compose.ui.u u0 = this.o;
        W.a.throwIllegalStateException("applyFocusProperties called on wrong node");
        z.y(u0);
        new o(focusProperties0);
        throw null;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        androidx.compose.ui.semantics.o o0 = ((p)u0).getSemanticsConfiguration();
        A.checkNotNull(w0, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((androidx.compose.ui.semantics.o)w0).collapsePeer$ui_release(o0);
    }

    public final void b(boolean z) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("initializeModifier called on unattached node");
        }
        androidx.compose.ui.u u0 = this.o;
        if((0x20 & this.getKindSet$ui_release()) != 0) {
            if(u0 instanceof androidx.compose.ui.modifier.d) {
                this.sideEffect(new BackwardsCompatNode.initializeModifier.2(this));
            }
            if(u0 instanceof i) {
                a a0 = this.p;
                if(a0 == null || !a0.contains$ui_release(((i)u0).getKey())) {
                    this.p = new a(((i)u0));
                    if(c.access$isChainUpdate(this)) {
                        ((AndroidComposeView)k.requireOwner(this)).getModifierLocalManager().insertedProvider(this, ((i)u0).getKey());
                    }
                }
                else {
                    a0.setElement(((i)u0));
                    ((AndroidComposeView)k.requireOwner(this)).getModifierLocalManager().updatedProvider(this, ((i)u0).getKey());
                }
            }
        }
        if((4 & this.getKindSet$ui_release()) != 0 && !z) {
            Q.invalidateLayer(this);
        }
        if((2 & this.getKindSet$ui_release()) != 0) {
            if(c.access$isChainUpdate(this)) {
                NodeCoordinator nodeCoordinator0 = this.getCoordinator$ui_release();
                A.checkNotNull(nodeCoordinator0);
                ((O)nodeCoordinator0).setLayoutModifierNode$ui_release(this);
                nodeCoordinator0.onLayoutModifierNodeChanged();
            }
            if(!z) {
                Q.invalidateLayer(this);
                k.requireLayoutNode(this).invalidateMeasurements$ui_release();
            }
        }
        if(u0 instanceof Q0) {
            ((Q0)u0).onRemeasurementAvailable(k.requireLayoutNode(this));
        }
        if((0x100 & this.getKindSet$ui_release()) != 0 && u0 instanceof A0 && c.access$isChainUpdate(this)) {
            k.requireLayoutNode(this).invalidateMeasurements$ui_release();
        }
        if((16 & this.getKindSet$ui_release()) != 0 && u0 instanceof G) {
            ((I)(((G)u0))).getPointerInputFilter().setLayoutCoordinates$ui_release(this.getCoordinator$ui_release());
        }
        if((8 & this.getKindSet$ui_release()) != 0) {
            ((AndroidComposeView)k.requireOwner(this)).onSemanticsChange();
        }
    }

    public final void c() {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("unInitializeModifier called on unattached node");
        }
        androidx.compose.ui.u u0 = this.o;
        if((0x20 & this.getKindSet$ui_release()) != 0) {
            if(u0 instanceof i) {
                ((AndroidComposeView)k.requireOwner(this)).getModifierLocalManager().removedProvider(this, ((i)u0).getKey());
            }
            if(u0 instanceof androidx.compose.ui.modifier.d) {
                ((androidx.compose.ui.modifier.d)u0).onModifierLocalsUpdated(c.access$getDetachedModifierLocalReadScope$p());
            }
        }
        if((8 & this.getKindSet$ui_release()) != 0) {
            ((AndroidComposeView)k.requireOwner(this)).onSemanticsChange();
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(androidx.compose.ui.graphics.drawscope.f f0) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((h)u0).draw(f0);
    }

    @Override  // androidx.compose.ui.modifier.g, androidx.compose.ui.modifier.j
    public Object getCurrent(androidx.compose.ui.modifier.c c0) {
        this.q.add(c0);
        if(!this.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = this.getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(this);
        while(layoutNode0 != null) {
            if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x20) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x20) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof g) {
                                if(((g)v1).getProvidedValues().contains$ui_release(c0)) {
                                    return ((g)v1).getProvidedValues().get$ui_release(c0);
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x20) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x20) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_32;
                                }
                                continue;
                            }
                        label_32:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
        return c0.getDefaultFactory$ui_release().invoke();
    }

    @Override  // androidx.compose.ui.draw.d
    public g0.e getDensity() {
        return k.requireLayoutNode(this).getDensity();
    }

    public final androidx.compose.ui.u getElement() {
        return this.o;
    }

    @Override  // androidx.compose.ui.draw.d
    public LayoutDirection getLayoutDirection() {
        return k.requireLayoutNode(this).getLayoutDirection();
    }

    @Override  // androidx.compose.ui.modifier.g
    public androidx.compose.ui.modifier.f getProvidedValues() {
        return this.p == null ? androidx.compose.ui.modifier.h.modifierLocalMapOf() : this.p;
    }

    public final HashSet getReadValues() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    @Override  // androidx.compose.ui.draw.d
    public long getSize-NH-jbRc() {
        return g0.B.toSize-ozmzZPI(k.requireCoordinator-64DMado(this, 0x80).getSize-YbymL2g());
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((I)(((G)u0))).getPointerInputFilter().getInterceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.isAttached();
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((U)u0).maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((U)u0).maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((U)u0).measure-3p2s80s(q00, m00, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((U)u0).minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((U)u0).minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.Z0
    public Object modifyParentData(g0.e e0, Object object0) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((I0)u0).modifyParentData(e0, object0);
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.b(true);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((I)(((G)u0))).getPointerInputFilter().onCancel();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.c();
    }

    public final void onDrawCacheReadsChanged$ui_release() {
        s.invalidateDraw(this);
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        androidx.compose.ui.u u0 = this.o;
        W.a.throwIllegalStateException("onFocusEvent called on wrong node");
        z.y(u0);
        throw null;
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((A0)u0).onGloballyPositioned(n0);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        s.invalidateDraw(this);
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        this.r = n0;
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((I)(((G)u0))).getPointerInputFilter().onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(androidx.compose.ui.modifier.c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public final void setElement(androidx.compose.ui.u u0) {
        if(this.isAttached()) {
            this.c();
        }
        this.o = u0;
        this.setKindSet$ui_release(H0.calculateNodeKindSetFrom(u0));
        if(this.isAttached()) {
            this.b(false);
        }
    }

    public final void setReadValues(HashSet hashSet0) {
        this.q = hashSet0;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        androidx.compose.ui.u u0 = this.o;
        A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((I)(((G)u0))).getPointerInputFilter().getShareWithSiblings();
    }

    @Override
    public String toString() {
        return this.o.toString();
    }

    public final void updateModifierLocalConsumer() {
        if(this.isAttached()) {
            this.q.clear();
            ((AndroidComposeView)k.requireOwner(this)).getSnapshotObserver().observeReads$ui_release(this, c.access$getUpdateModifierLocalConsumer$p(), new U7.a() {
                {
                    BackwardsCompatNode.this = backwardsCompatNode0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    androidx.compose.ui.u u0 = BackwardsCompatNode.this.getElement();
                    A.checkNotNull(u0, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                    ((androidx.compose.ui.modifier.d)u0).onModifierLocalsUpdated(BackwardsCompatNode.this);
                }
            });
        }
    }
}

