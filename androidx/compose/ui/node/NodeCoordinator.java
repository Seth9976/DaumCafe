package androidx.compose.ui.node;

import O.f;
import O.g;
import O.i;
import O.j;
import O.r;
import O.s;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.layout.i0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import g0.B;
import g0.e;
import g0.o;
import g0.u;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public abstract class NodeCoordinator extends j0 implements N, m0, Y0 {
    public static final int $stable = 0;
    public LinkedHashMap A;
    public long B;
    public float C;
    public static final D0 Companion = null;
    public f D;
    public E E;
    public static final String ExpectAttachedLayoutCoordinates = "LayoutCoordinate operations are only valid when isAttached is true";
    public final p F;
    public final a G;
    public boolean H;
    public U0 I;
    public GraphicsLayer J;
    public static final l K = null;
    public static final l L = null;
    public static final q1 M = null;
    public static final E N = null;
    public static final float[] O = null;
    public static final B0 P = null;
    public static final C0 Q = null;
    public static final String UnmeasuredError = "Asking for measurement result of unmeasured layout modifier";
    public final LayoutNode o;
    public boolean p;
    public boolean q;
    public NodeCoordinator r;
    public NodeCoordinator s;
    public boolean t;
    public boolean u;
    public l v;
    public e w;
    public LayoutDirection x;
    public float y;
    public o0 z;

    static {
        NodeCoordinator.Companion = new D0(null);
        NodeCoordinator.K = NodeCoordinator.Companion.onCommitAffectingLayerParams.1.INSTANCE;
        NodeCoordinator.L = NodeCoordinator.Companion.onCommitAffectingLayer.1.INSTANCE;
        NodeCoordinator.M = new q1();
        NodeCoordinator.N = new E();
        NodeCoordinator.O = I0.constructor-impl$default(null, 1, null);
        NodeCoordinator.P = new B0();  // 初始化器: Ljava/lang/Object;-><init>()V
        NodeCoordinator.Q = new C0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public NodeCoordinator(LayoutNode layoutNode0) {
        super();
        this.o = layoutNode0;
        this.w = this.getLayoutNode().getDensity();
        this.x = this.getLayoutNode().getLayoutDirection();
        this.y = 0.8f;
        this.B = u.Companion.getZero-nOcc-ac();
        this.F = new p() {
            {
                NodeCoordinator.this = nodeCoordinator0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((T)object0), ((GraphicsLayer)object1));
                return L.INSTANCE;
            }

            public final void invoke(T t0, GraphicsLayer graphicsLayer0) {
                if(NodeCoordinator.this.getLayoutNode().isPlaced()) {
                    OwnerSnapshotObserver ownerSnapshotObserver0 = NodeCoordinator.access$getSnapshotObserver(NodeCoordinator.this);
                    androidx.compose.ui.node.NodeCoordinator.drawBlock.1.1 nodeCoordinator$drawBlock$1$10 = new a(t0, graphicsLayer0) {
                        final T $canvas;
                        final GraphicsLayer $parentLayer;

                        {
                            NodeCoordinator.this = nodeCoordinator0;
                            this.$canvas = t0;
                            this.$parentLayer = graphicsLayer0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            NodeCoordinator.access$drawContainedDrawModifiers(NodeCoordinator.this, this.$canvas, this.$parentLayer);
                        }
                    };
                    ownerSnapshotObserver0.observeReads$ui_release(NodeCoordinator.this, NodeCoordinator.access$getOnCommitAffectingLayer$cp(), nodeCoordinator$drawBlock$1$10);
                    NodeCoordinator.access$setLastLayerDrawingWasSkipped$p(NodeCoordinator.this, false);
                    return;
                }
                NodeCoordinator.access$setLastLayerDrawingWasSkipped$p(NodeCoordinator.this, true);
            }
        };
        this.G = new a() {
            {
                NodeCoordinator.this = nodeCoordinator0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                NodeCoordinator nodeCoordinator0 = NodeCoordinator.this.getWrappedBy$ui_release();
                if(nodeCoordinator0 != null) {
                    nodeCoordinator0.invalidateLayer();
                }
            }
        };
    }

    public static final void access$drawContainedDrawModifiers(NodeCoordinator nodeCoordinator0, T t0, GraphicsLayer graphicsLayer0) {
        nodeCoordinator0.getClass();
        v v0 = nodeCoordinator0.head-H91voCI(4);
        if(v0 == null) {
            nodeCoordinator0.performDraw(t0, graphicsLayer0);
            return;
        }
        nodeCoordinator0.getLayoutNode().getMDrawScope$ui_release().draw-eZhPAX0$ui_release(t0, B.toSize-ozmzZPI(nodeCoordinator0.getSize-YbymL2g()), nodeCoordinator0, v0, graphicsLayer0);
    }

    public static final l access$getOnCommitAffectingLayer$cp() {
        return NodeCoordinator.L;
    }

    public static final OwnerSnapshotObserver access$getSnapshotObserver(NodeCoordinator nodeCoordinator0) {
        return ((AndroidComposeView)a0.requireOwner(nodeCoordinator0.getLayoutNode())).getSnapshotObserver();
    }

    public static final void access$hit-1hIXUjU(NodeCoordinator nodeCoordinator0, v v0, E0 e00, long v1, w w0, boolean z, boolean z1) {
        if(v0 == null) {
            nodeCoordinator0.hitTestChild-YqVAtuI(e00, v1, w0, z, z1);
            return;
        }
        nodeCoordinator0.getClass();
        w0.hit(v0, z1, new NodeCoordinator.hit.1(nodeCoordinator0, v0, e00, v1, w0, z, z1));
    }

    public static final void access$hitNear-JHbHoSQ(NodeCoordinator nodeCoordinator0, v v0, E0 e00, long v1, w w0, boolean z, boolean z1, float f) {
        if(v0 == null) {
            nodeCoordinator0.hitTestChild-YqVAtuI(e00, v1, w0, z, z1);
            return;
        }
        nodeCoordinator0.getClass();
        w0.hitInMinimumTouchTarget(v0, f, z1, new NodeCoordinator.hitNear.1(nodeCoordinator0, v0, e00, v1, w0, z, z1, f));
    }

    public static final void access$setLastLayerDrawingWasSkipped$p(NodeCoordinator nodeCoordinator0, boolean z) {
        nodeCoordinator0.H = z;
    }

    @Override  // androidx.compose.ui.layout.N0
    public void c(long v, float f, l l0) {
        if(this.p) {
            k0 k00 = this.getLookaheadDelegate();
            A.checkNotNull(k00);
            this.p(k00.getPosition-nOcc-ac(), f, l0, null);
            return;
        }
        this.p(v, f, l0, null);
    }

    @Override  // androidx.compose.ui.layout.N0
    public void d(long v, float f, GraphicsLayer graphicsLayer0) {
        if(this.p) {
            k0 k00 = this.getLookaheadDelegate();
            A.checkNotNull(k00);
            this.p(k00.getPosition-nOcc-ac(), f, null, graphicsLayer0);
            return;
        }
        this.p(v, f, null, graphicsLayer0);
    }

    public final void draw(T t0, GraphicsLayer graphicsLayer0) {
        U0 u00 = this.I;
        if(u00 != null) {
            u00.drawLayer(t0, graphicsLayer0);
            return;
        }
        float f = (float)u.getX-impl(this.getPosition-nOcc-ac());
        float f1 = (float)u.getY-impl(this.getPosition-nOcc-ac());
        t0.translate(f, f1);
        v v0 = this.head-H91voCI(4);
        if(v0 == null) {
            this.performDraw(t0, graphicsLayer0);
        }
        else {
            this.getLayoutNode().getMDrawScope$ui_release().draw-eZhPAX0$ui_release(t0, B.toSize-ozmzZPI(this.getSize-YbymL2g()), this, v0, graphicsLayer0);
        }
        t0.translate(-f, -f1);
    }

    public abstract void ensureLookaheadDelegateCreated();

    public final NodeCoordinator findCommonAncestor$ui_release(NodeCoordinator nodeCoordinator0) {
        LayoutNode layoutNode0 = nodeCoordinator0.getLayoutNode();
        LayoutNode layoutNode1 = this.getLayoutNode();
        if(layoutNode0 == layoutNode1) {
            v v0 = nodeCoordinator0.getTail();
            v v1 = this.getTail();
            if(!v1.getNode().isAttached()) {
                W.a.throwIllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for(v v2 = v1.getNode().getParent$ui_release(); v2 != null; v2 = v2.getParent$ui_release()) {
                if((v2.getKindSet$ui_release() & 2) != 0 && v2 == v0) {
                    return nodeCoordinator0;
                }
            }
            return this;
        }
        while(layoutNode0.getDepth$ui_release() > layoutNode1.getDepth$ui_release()) {
            layoutNode0 = layoutNode0.getParent$ui_release();
            A.checkNotNull(layoutNode0);
        }
        while(layoutNode1.getDepth$ui_release() > layoutNode0.getDepth$ui_release()) {
            layoutNode1 = layoutNode1.getParent$ui_release();
            A.checkNotNull(layoutNode1);
        }
        while(layoutNode0 != layoutNode1) {
            layoutNode0 = layoutNode0.getParent$ui_release();
            layoutNode1 = layoutNode1.getParent$ui_release();
            if(layoutNode0 == null || layoutNode1 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
            if(false) {
                break;
            }
        }
        if(layoutNode1 == this.getLayoutNode()) {
            return this;
        }
        return layoutNode0 == nodeCoordinator0.getLayoutNode() ? nodeCoordinator0 : layoutNode0.getInnerCoordinator$ui_release();
    }

    public long fromParentPosition-8S9VItk(long v, boolean z) {
        if(z || !this.isPlacedUnderMotionFrameOfReference()) {
            v = g0.v.minus-Nv-tHpc(v, this.getPosition-nOcc-ac());
        }
        return this.I == null ? v : this.I.mapOffset-8S9VItk(v, true);
    }

    public static long fromParentPosition-8S9VItk$default(NodeCoordinator nodeCoordinator0, long v, boolean z, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if((v1 & 2) != 0) {
            z = true;
        }
        return nodeCoordinator0.fromParentPosition-8S9VItk(v, z);
    }

    @Override  // androidx.compose.ui.node.j0
    public androidx.compose.ui.node.a getAlignmentLinesOwner() {
        return this.getLayoutNode().getLayoutDelegate$ui_release().getAlignmentLinesOwner$ui_release();
    }

    @Override  // androidx.compose.ui.node.j0
    public j0 getChild() {
        return this.r;
    }

    @Override  // androidx.compose.ui.node.j0
    public N getCoordinates() [...] // Inlined contents

    @Override  // androidx.compose.ui.node.j0
    public float getDensity() {
        return this.getLayoutNode().getDensity().getDensity();
    }

    @Override  // androidx.compose.ui.node.j0
    public float getFontScale() {
        return this.getLayoutNode().getDensity().getFontScale();
    }

    public final boolean getForceMeasureWithLookaheadConstraints$ui_release() {
        return this.q;
    }

    public final boolean getForcePlaceWithLookaheadOffset$ui_release() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.j0
    public boolean getHasMeasureResult() {
        return this.z != null;
    }

    @Override  // androidx.compose.ui.layout.N
    public boolean getIntroducesMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference();
    }

    public final boolean getLastLayerDrawingWasSkipped$ui_release() {
        return this.H;
    }

    public final long getLastMeasurementConstraints-msEJaDk$ui_release() {
        return this.e;
    }

    public final U0 getLayer() {
        return this.I;
    }

    @Override  // androidx.compose.ui.node.j0
    public LayoutDirection getLayoutDirection() {
        return this.getLayoutNode().getLayoutDirection();
    }

    @Override  // androidx.compose.ui.node.j0
    public LayoutNode getLayoutNode() {
        return this.o;
    }

    public abstract k0 getLookaheadDelegate();

    @Override  // androidx.compose.ui.node.j0
    public o0 getMeasureResult$ui_release() {
        o0 o00 = this.z;
        if(o00 == null) {
            throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
        }
        return o00;
    }

    public final long getMinimumTouchTargetSize-NH-jbRc() {
        return this.w.toSize-XkaWNTQ(this.getLayoutNode().getViewConfiguration().getMinimumTouchTargetSize-MYxV2XQ());
    }

    @Override  // androidx.compose.ui.node.j0
    public j0 getParent() {
        return this.s;
    }

    @Override  // androidx.compose.ui.layout.N
    public final N getParentCoordinates() {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        this.onCoordinatesUsed$ui_release();
        return this.s;
    }

    @Override  // androidx.compose.ui.node.j0, androidx.compose.ui.layout.m0
    public Object getParentData() {
        if(this.getLayoutNode().getNodes$ui_release().has-H91voCI$ui_release(0x40)) {
            this.getTail();
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            v v0 = this.getLayoutNode().getNodes$ui_release().getTail$ui_release();
            while(v0 != null) {
                if((0x40 & v0.getKindSet$ui_release()) != 0) {
                    androidx.compose.runtime.collection.e e0 = null;
                    v v1 = v0;
                    while(v1 != null) {
                        if(v1 instanceof Z0) {
                            ref$ObjectRef0.element = ((Z0)v1).modifyParentData(this.getLayoutNode().getDensity(), ref$ObjectRef0.element);
                        }
                        else if((v1.getKindSet$ui_release() & 0x40) != 0 && v1 instanceof m) {
                            v v2 = ((m)v1).getDelegate$ui_release();
                            int v3 = 0;
                            while(v2 != null) {
                                if((v2.getKindSet$ui_release() & 0x40) != 0) {
                                    ++v3;
                                    if(v3 == 1) {
                                        v1 = v2;
                                    }
                                    else {
                                        if(e0 == null) {
                                            e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                                goto label_30;
                            }
                            continue;
                        }
                    label_30:
                        v1 = k.access$pop(e0);
                    }
                }
                v0 = v0.getParent$ui_release();
            }
            return ref$ObjectRef0.element;
        }
        return null;
    }

    @Override  // androidx.compose.ui.layout.N
    public final N getParentLayoutCoordinates() {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        this.onCoordinatesUsed$ui_release();
        return this.getLayoutNode().getOuterCoordinator$ui_release().s;
    }

    @Override  // androidx.compose.ui.node.j0
    public long getPosition-nOcc-ac() {
        return this.B;
    }

    @Override  // androidx.compose.ui.layout.N
    public Set getProvidedAlignmentLines() {
        Set set0 = null;
        while(this != null) {
            Map map0 = this.z == null ? null : this.z.getAlignmentLines();
            if(map0 != null && !map0.isEmpty() == 1) {
                if(set0 == null) {
                    set0 = new LinkedHashSet();
                }
                set0.addAll(map0.keySet());
            }
            this = this.r;
        }
        return set0 == null ? T0.emptySet() : set0;
    }

    @Override  // androidx.compose.ui.layout.N
    public final long getSize-YbymL2g() {
        return this.d;
    }

    public abstract v getTail();

    public final NodeCoordinator getWrapped$ui_release() {
        return this.r;
    }

    public final NodeCoordinator getWrappedBy$ui_release() {
        return this.s;
    }

    public final float getZIndex() {
        return this.C;
    }

    public final v head-H91voCI(int v) {
        v v2;
        v v1 = this.getTail();
        if(H0.getIncludeSelfInTraversal-H91voCI(v)) {
            v2 = this.o(true);
        label_7:
            while(v2 != null && (v2.getAggregateChildKindSet$ui_release() & v) != 0) {
                if((v2.getKindSet$ui_release() & v) != 0) {
                    return v2;
                }
                if(v2 == v1) {
                    break;
                }
                v2 = v2.getChild$ui_release();
            }
        }
        else {
            v1 = v1.getParent$ui_release();
            if(v1 != null) {
                v2 = this.o(false);
                goto label_7;
            }
        }
        return null;
    }

    public final void hitTest-YqVAtuI(E0 e00, long v, w w0, boolean z, boolean z1) {
        v v1 = this.head-H91voCI(e00.entityType-OLwlOKw());
        if(this.I == null || !this.u || this.I.isInLayer-k-4lQ0M(v)) {
            if(v1 == null) {
                this.hitTestChild-YqVAtuI(e00, v, w0, z, z1);
                return;
            }
            float f1 = i.getX-impl(v);
            float f2 = i.getY-impl(v);
            if(f1 >= 0.0f && f2 >= 0.0f && f1 < ((float)this.getMeasuredWidth()) && f2 < ((float)this.getMeasuredHeight())) {
                w0.hit(v1, z1, new NodeCoordinator.hit.1(this, v1, e00, v, w0, z, z1));
                return;
            }
            float f3 = z ? this.n(v, this.getMinimumTouchTargetSize-NH-jbRc()) : Infinityf;
            if(!Float.isInfinite(f3) && !Float.isNaN(f3) && w0.isHitInMinimumTouchTargetBetter(f3, z1)) {
                w0.hitInMinimumTouchTarget(v1, f3, z1, new NodeCoordinator.hitNear.1(this, v1, e00, v, w0, z, z1, f3));
                return;
            }
            this.q(v1, e00, v, w0, z, z1, f3);
        }
        else if(z) {
            float f = this.n(v, this.getMinimumTouchTargetSize-NH-jbRc());
            if(!Float.isInfinite(f) && !Float.isNaN(f) && w0.isHitInMinimumTouchTargetBetter(f, false)) {
                if(v1 == null) {
                    this.hitTestChild-YqVAtuI(e00, v, w0, true, false);
                    return;
                }
                w0.hitInMinimumTouchTarget(v1, f, false, new NodeCoordinator.hitNear.1(this, v1, e00, v, w0, true, false, f));
            }
        }
    }

    public void hitTestChild-YqVAtuI(E0 e00, long v, w w0, boolean z, boolean z1) {
        NodeCoordinator nodeCoordinator0 = this.r;
        if(nodeCoordinator0 != null) {
            nodeCoordinator0.hitTest-YqVAtuI(e00, NodeCoordinator.fromParentPosition-8S9VItk$default(nodeCoordinator0, v, false, 2, null), w0, z, z1);
        }
    }

    public void invalidateLayer() {
        U0 u00 = this.I;
        if(u00 != null) {
            u00.invalidate();
            return;
        }
        NodeCoordinator nodeCoordinator0 = this.s;
        if(nodeCoordinator0 != null) {
            nodeCoordinator0.invalidateLayer();
        }
    }

    @Override  // androidx.compose.ui.layout.N
    public boolean isAttached() {
        return this.getTail().isAttached();
    }

    public final boolean isTransparent() {
        if(this.I != null && this.y <= 0.0f) {
            return true;
        }
        return this.s == null ? false : this.s.isTransparent();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.I != null && !this.t && this.getLayoutNode().isAttached();
    }

    public final void k(NodeCoordinator nodeCoordinator0, f f0, boolean z) {
        if(nodeCoordinator0 == this) {
            return;
        }
        NodeCoordinator nodeCoordinator1 = this.s;
        if(nodeCoordinator1 != null) {
            nodeCoordinator1.k(nodeCoordinator0, f0, z);
        }
        float f1 = (float)u.getX-impl(this.getPosition-nOcc-ac());
        f0.setLeft(f0.getLeft() - f1);
        f0.setRight(f0.getRight() - f1);
        float f2 = (float)u.getY-impl(this.getPosition-nOcc-ac());
        f0.setTop(f0.getTop() - f2);
        f0.setBottom(f0.getBottom() - f2);
        U0 u00 = this.I;
        if(u00 != null) {
            u00.mapBounds(f0, true);
            if(this.u && z) {
                f0.intersect(0.0f, 0.0f, ((float)g0.A.getWidth-impl(this.getSize-YbymL2g())), ((float)g0.A.getHeight-impl(this.getSize-YbymL2g())));
            }
        }
    }

    public final long l(NodeCoordinator nodeCoordinator0, long v, boolean z) {
        if(nodeCoordinator0 == this) {
            return v;
        }
        NodeCoordinator nodeCoordinator1 = this.s;
        return nodeCoordinator1 == null || A.areEqual(nodeCoordinator0, nodeCoordinator1) ? this.fromParentPosition-8S9VItk(v, z) : this.fromParentPosition-8S9VItk(nodeCoordinator1.l(nodeCoordinator0, v, z), z);
    }

    @Override  // androidx.compose.ui.node.j0
    public o0 layout(int v, int v1, Map map0, l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.N
    public O.l localBoundingBoxOf(N n0, boolean z) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if(!n0.isAttached()) {
            W.a.throwIllegalStateException(("LayoutCoordinates " + n0 + " is not attached!"));
        }
        NodeCoordinator nodeCoordinator0 = NodeCoordinator.r(n0);
        nodeCoordinator0.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinator1 = this.findCommonAncestor$ui_release(nodeCoordinator0);
        f f0 = this.D;
        if(f0 == null) {
            f0 = new f(0.0f, 0.0f, 0.0f, 0.0f);
            this.D = f0;
        }
        f0.setLeft(0.0f);
        f0.setTop(0.0f);
        f0.setRight(((float)g0.A.getWidth-impl(n0.getSize-YbymL2g())));
        f0.setBottom(((float)g0.A.getHeight-impl(n0.getSize-YbymL2g())));
        while(nodeCoordinator0 != nodeCoordinator1) {
            NodeCoordinator.rectInParent$ui_release$default(nodeCoordinator0, f0, z, false, 4, null);
            if(f0.isEmpty()) {
                return O.l.Companion.getZero();
            }
            nodeCoordinator0 = nodeCoordinator0.s;
            A.checkNotNull(nodeCoordinator0);
        }
        this.k(nodeCoordinator1, f0, z);
        return g.toRect(f0);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localPositionOf-R5De75A(N n0, long v) {
        return this.localPositionOf-S_NoaFU(n0, v, true);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localPositionOf-S_NoaFU(N n0, long v, boolean z) {
        if(n0 instanceof i0) {
            ((i0)n0).getCoordinator().onCoordinatesUsed$ui_release();
            return i.unaryMinus-F1C5BW0(n0.localPositionOf-S_NoaFU(this, i.unaryMinus-F1C5BW0(v), z));
        }
        NodeCoordinator nodeCoordinator0 = NodeCoordinator.r(n0);
        nodeCoordinator0.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinator1 = this.findCommonAncestor$ui_release(nodeCoordinator0);
        while(nodeCoordinator0 != nodeCoordinator1) {
            v = nodeCoordinator0.toParentPosition-8S9VItk(v, z);
            nodeCoordinator0 = nodeCoordinator0.s;
            A.checkNotNull(nodeCoordinator0);
        }
        return this.l(nodeCoordinator1, v, z);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToRoot-MK-Hz9U(long v) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        this.onCoordinatesUsed$ui_release();
        long v1 = v;
        for(NodeCoordinator nodeCoordinator0 = this; nodeCoordinator0 != null; nodeCoordinator0 = nodeCoordinator0.s) {
            v1 = NodeCoordinator.toParentPosition-8S9VItk$default(nodeCoordinator0, v1, false, 2, null);
        }
        return v1;
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToScreen-MK-Hz9U(long v) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        long v1 = this.localToRoot-MK-Hz9U(v);
        return ((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).localToScreen-MK-Hz9U(v1);
    }

    @Override  // androidx.compose.ui.layout.N
    public long localToWindow-MK-Hz9U(long v) {
        long v1 = this.localToRoot-MK-Hz9U(v);
        return ((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).calculatePositionInWindow-MK-Hz9U(v1);
    }

    public final long m(long v) {
        return s.Size(Math.max(0.0f, (r.getWidth-impl(v) - ((float)this.getMeasuredWidth())) / 2.0f), Math.max(0.0f, (r.getHeight-impl(v) - ((float)this.getMeasuredHeight())) / 2.0f));
    }

    @Override  // androidx.compose.ui.layout.m0
    public abstract int maxIntrinsicHeight(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    public abstract int maxIntrinsicWidth(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    public abstract N0 measure-BRTryo0(long arg1);

    @Override  // androidx.compose.ui.layout.m0
    public abstract int minIntrinsicHeight(int arg1);

    @Override  // androidx.compose.ui.layout.m0
    public abstract int minIntrinsicWidth(int arg1);

    public final float n(long v, long v1) {
        if(Float.compare(this.getMeasuredWidth(), r.getWidth-impl(v1)) >= 0 && ((float)this.getMeasuredHeight()) >= r.getHeight-impl(v1)) {
            return Infinityf;
        }
        long v2 = this.m(v1);
        float f = r.getWidth-impl(v2);
        float f1 = r.getHeight-impl(v2);
        float f2 = i.getX-impl(v);
        float f3 = i.getY-impl(v);
        long v3 = j.Offset(Math.max(0.0f, (f2 < 0.0f ? -f2 : f2 - ((float)this.getMeasuredWidth()))), Math.max(0.0f, (f3 < 0.0f ? -f3 : f3 - ((float)this.getMeasuredHeight()))));
        return f <= 0.0f && f1 <= 0.0f || i.getX-impl(v3) > f || i.getY-impl(v3) > f1 ? Infinityf : i.getDistanceSquared-impl(v3);
    }

    public final v o(boolean z) {
        if(this.getLayoutNode().getOuterCoordinator$ui_release() == this) {
            return this.getLayoutNode().getNodes$ui_release().getHead$ui_release();
        }
        if(z) {
            NodeCoordinator nodeCoordinator0 = this.s;
            if(nodeCoordinator0 != null) {
                v v0 = nodeCoordinator0.getTail();
                return v0 == null ? null : v0.getChild$ui_release();
            }
            return null;
        }
        return this.s == null ? null : this.s.getTail();
    }

    public final void onCoordinatesUsed$ui_release() {
        this.getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
    }

    public void onLayoutModifierNodeChanged() {
        U0 u00 = this.I;
        if(u00 != null) {
            u00.invalidate();
        }
    }

    public final void onLayoutNodeAttach() {
        this.updateLayerBlock(this.v, true);
        U0 u00 = this.I;
        if(u00 != null) {
            u00.invalidate();
        }
    }

    public final void onMeasured() {
        v v2;
        v v1;
        v v0 = this.o(H0.getIncludeSelfInTraversal-H91voCI(0x80));
        if(v0 != null && k.has-64DMado(v0, 0x80)) {
            androidx.compose.runtime.snapshots.k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            try {
                if(H0.getIncludeSelfInTraversal-H91voCI(0x80)) {
                    v1 = this.getTail();
                    v2 = this.o(true);
                    goto label_13;
                }
                else {
                    v1 = this.getTail().getParent$ui_release();
                    if(v1 != null) {
                        v2 = this.o(false);
                    label_13:
                        while(v2 != null && (v2.getAggregateChildKindSet$ui_release() & 0x80) != 0) {
                            if((v2.getKindSet$ui_release() & 0x80) != 0) {
                                androidx.compose.runtime.collection.e e0 = null;
                                v v3 = v2;
                                while(v3 != null) {
                                    if(v3 instanceof F) {
                                        ((F)v3).onRemeasured-ozmzZPI(this.d);
                                    }
                                    else if((v3.getKindSet$ui_release() & 0x80) != 0 && v3 instanceof m) {
                                        v v4 = ((m)v3).getDelegate$ui_release();
                                        int v5 = 0;
                                        while(v4 != null) {
                                            if((v4.getKindSet$ui_release() & 0x80) != 0) {
                                                ++v5;
                                                if(v5 == 1) {
                                                    v3 = v4;
                                                }
                                                else {
                                                    if(e0 == null) {
                                                        e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                    }
                                                    if(v3 != null) {
                                                        e0.add(v3);
                                                        v3 = null;
                                                    }
                                                    e0.add(v4);
                                                }
                                            }
                                            v4 = v4.getChild$ui_release();
                                        }
                                        if(v5 != 1) {
                                            goto label_39;
                                        }
                                        continue;
                                    }
                                label_39:
                                    v3 = k.access$pop(e0);
                                }
                            }
                            if(v2 == v1) {
                                break;
                            }
                            v2 = v2.getChild$ui_release();
                        }
                    }
                }
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
        }
    }

    public final void onPlaced() {
        v v1;
        v v0 = this.getTail();
        if(H0.getIncludeSelfInTraversal-H91voCI(0x80)) {
            v1 = this.o(true);
        label_7:
            while(v1 != null && (v1.getAggregateChildKindSet$ui_release() & 0x80) != 0) {
                if((v1.getKindSet$ui_release() & 0x80) != 0) {
                    v v2 = v1;
                    androidx.compose.runtime.collection.e e0 = null;
                    while(v2 != null) {
                        if(v2 instanceof F) {
                            ((F)v2).onPlaced(this);
                        }
                        else if((v2.getKindSet$ui_release() & 0x80) != 0 && v2 instanceof m) {
                            v v3 = ((m)v2).getDelegate$ui_release();
                            int v4 = 0;
                            while(v3 != null) {
                                if((v3.getKindSet$ui_release() & 0x80) != 0) {
                                    ++v4;
                                    if(v4 == 1) {
                                        v2 = v3;
                                    }
                                    else {
                                        if(e0 == null) {
                                            e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                        }
                                        if(v2 != null) {
                                            e0.add(v2);
                                            v2 = null;
                                        }
                                        e0.add(v3);
                                    }
                                }
                                v3 = v3.getChild$ui_release();
                            }
                            if(v4 != 1) {
                                goto label_33;
                            }
                            continue;
                        }
                    label_33:
                        v2 = k.access$pop(e0);
                    }
                }
                if(v1 == v0) {
                    break;
                }
                v1 = v1.getChild$ui_release();
            }
        }
        else {
            v0 = v0.getParent$ui_release();
            if(v0 != null) {
                v1 = this.o(false);
                goto label_7;
            }
        }
    }

    public final void onRelease() {
        this.t = true;
        this.G.invoke();
        this.releaseLayer();
    }

    public final void p(long v, float f, l l0, GraphicsLayer graphicsLayer0) {
        if(graphicsLayer0 == null) {
            if(this.J != null) {
                this.J = null;
                NodeCoordinator.updateLayerBlock$default(this, null, false, 2, null);
            }
            NodeCoordinator.updateLayerBlock$default(this, l0, false, 2, null);
        }
        else {
            if(l0 != null) {
                W.a.throwIllegalArgumentException("both ways to create layers shouldn\'t be used together");
            }
            if(this.J != graphicsLayer0) {
                this.J = null;
                NodeCoordinator.updateLayerBlock$default(this, null, false, 2, null);
                this.J = graphicsLayer0;
            }
            if(this.I == null) {
                U0 u00 = ((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).createLayer(this.F, this.G, graphicsLayer0);
                u00.resize-ozmzZPI(this.d);
                u00.move--gyyYBs(v);
                this.I = u00;
                this.getLayoutNode().setInnerLayerCoordinatorIsDirty$ui_release(true);
                this.G.invoke();
            }
        }
        if(!u.equals-impl0(this.getPosition-nOcc-ac(), v)) {
            this.B = v;
            this.getLayoutNode().getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
            U0 u01 = this.I;
            if(u01 == null) {
                NodeCoordinator nodeCoordinator0 = this.s;
                if(nodeCoordinator0 != null) {
                    nodeCoordinator0.invalidateLayer();
                }
            }
            else {
                u01.move--gyyYBs(v);
            }
            j0.i(this);
            X0 x00 = this.getLayoutNode().getOwner$ui_release();
            if(x00 != null) {
                ((AndroidComposeView)x00).onLayoutChange(this.getLayoutNode());
            }
        }
        this.C = f;
        if(!this.isPlacingForAlignment$ui_release()) {
            this.captureRulers$ui_release(this.getMeasureResult$ui_release());
        }
    }

    public void performDraw(T t0, GraphicsLayer graphicsLayer0) {
        NodeCoordinator nodeCoordinator0 = this.r;
        if(nodeCoordinator0 != null) {
            nodeCoordinator0.draw(t0, graphicsLayer0);
        }
    }

    public final void placeSelfApparentToRealOffset-MLgxB_4(long v, float f, l l0, GraphicsLayer graphicsLayer0) {
        this.p(u.plus-qkQi6aY(v, this.f), f, l0, graphicsLayer0);
    }

    public final void q(v v0, E0 e00, long v1, w w0, boolean z, boolean z1, float f) {
        if(v0 == null) {
            this.hitTestChild-YqVAtuI(e00, v1, w0, z, z1);
            return;
        }
        if(e00.interceptOutOfBoundsChildEvents(v0)) {
            w0.speculativeHit(v0, f, z1, new NodeCoordinator.speculativeHit.1(this, v0, e00, v1, w0, z, z1, f));
            return;
        }
        this.q(F0.access$nextUntil-hw7D004(v0, e00.entityType-OLwlOKw(), 2), e00, v1, w0, z, z1, f);
    }

    public static NodeCoordinator r(N n0) {
        i0 i00 = n0 instanceof i0 ? ((i0)n0) : null;
        if(i00 != null) {
            NodeCoordinator nodeCoordinator0 = i00.getCoordinator();
            if(nodeCoordinator0 != null) {
                return nodeCoordinator0;
            }
        }
        A.checkNotNull(n0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (NodeCoordinator)n0;
    }

    public final void rectInParent$ui_release(f f0, boolean z, boolean z1) {
        U0 u00 = this.I;
        if(u00 != null) {
            if(this.u) {
                if(z1) {
                    long v = this.getMinimumTouchTargetSize-NH-jbRc();
                    float f1 = r.getWidth-impl(v);
                    float f2 = r.getHeight-impl(v);
                    f0.intersect(-(f1 / 2.0f), -(f2 / 2.0f), ((float)g0.A.getWidth-impl(this.getSize-YbymL2g())) + f1 / 2.0f, ((float)g0.A.getHeight-impl(this.getSize-YbymL2g())) + f2 / 2.0f);
                }
                else if(z) {
                    f0.intersect(0.0f, 0.0f, ((float)g0.A.getWidth-impl(this.getSize-YbymL2g())), ((float)g0.A.getHeight-impl(this.getSize-YbymL2g())));
                }
                if(f0.isEmpty()) {
                    return;
                }
            }
            u00.mapBounds(f0, false);
        }
        float f3 = (float)u.getX-impl(this.getPosition-nOcc-ac());
        f0.setLeft(f0.getLeft() + f3);
        f0.setRight(f0.getRight() + f3);
        float f4 = (float)u.getY-impl(this.getPosition-nOcc-ac());
        f0.setTop(f0.getTop() + f4);
        f0.setBottom(f0.getBottom() + f4);
    }

    public static void rectInParent$ui_release$default(NodeCoordinator nodeCoordinator0, f f0, boolean z, boolean z1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        nodeCoordinator0.rectInParent$ui_release(f0, z, z1);
    }

    public final void releaseLayer() {
        if(this.I != null) {
            if(this.J != null) {
                this.J = null;
            }
            NodeCoordinator.updateLayerBlock$default(this, null, false, 2, null);
            LayoutNode.requestRelayout$ui_release$default(this.getLayoutNode(), false, 1, null);
        }
    }

    @Override  // androidx.compose.ui.node.j0
    public void replace$ui_release() {
        GraphicsLayer graphicsLayer0 = this.J;
        if(graphicsLayer0 != null) {
            this.d(this.getPosition-nOcc-ac(), this.C, graphicsLayer0);
            return;
        }
        this.c(this.getPosition-nOcc-ac(), this.C, this.v);
    }

    @Override  // androidx.compose.ui.node.j0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    public final void s(NodeCoordinator nodeCoordinator0, float[] arr_f) {
        if(!A.areEqual(nodeCoordinator0, this)) {
            NodeCoordinator nodeCoordinator1 = this.s;
            A.checkNotNull(nodeCoordinator1);
            nodeCoordinator1.s(nodeCoordinator0, arr_f);
            if(!u.equals-impl0(this.getPosition-nOcc-ac(), u.Companion.getZero-nOcc-ac())) {
                I0.reset-impl(NodeCoordinator.O);
                I0.translate-impl$default(NodeCoordinator.O, -((float)u.getX-impl(this.getPosition-nOcc-ac())), -((float)u.getY-impl(this.getPosition-nOcc-ac())), 0.0f, 4, null);
                I0.timesAssign-58bKbWc(arr_f, NodeCoordinator.O);
            }
            U0 u00 = this.I;
            if(u00 != null) {
                u00.inverseTransform-58bKbWc(arr_f);
            }
        }
    }

    @Override  // androidx.compose.ui.layout.N
    public long screenToLocal-MK-Hz9U(long v) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        long v1 = ((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).screenToLocal-MK-Hz9U(v);
        return this.localPositionOf-R5De75A(O.findRootCoordinates(this), v1);
    }

    public final void setForceMeasureWithLookaheadConstraints$ui_release(boolean z) {
        this.q = z;
    }

    public final void setForcePlaceWithLookaheadOffset$ui_release(boolean z) {
        this.p = z;
    }

    public void setMeasureResult$ui_release(o0 o00) {
        v v3;
        o0 o01 = this.z;
        if(o00 != o01) {
            this.z = o00;
            if(o01 == null || o00.getWidth() != o01.getWidth() || o00.getHeight() != o01.getHeight()) {
                int v = o00.getWidth();
                int v1 = o00.getHeight();
                U0 u00 = this.I;
                if(u00 != null) {
                    u00.resize-ozmzZPI(B.IntSize(v, v1));
                }
                else if(this.getLayoutNode().isPlaced()) {
                    NodeCoordinator nodeCoordinator0 = this.s;
                    if(nodeCoordinator0 != null) {
                        nodeCoordinator0.invalidateLayer();
                    }
                }
                this.e(B.IntSize(v, v1));
                if(this.v != null) {
                    this.u(false);
                }
                v v2 = this.getTail();
                if(H0.getIncludeSelfInTraversal-H91voCI(4)) {
                    v3 = this.o(true);
                label_24:
                    while(v3 != null && (v3.getAggregateChildKindSet$ui_release() & 4) != 0) {
                        if((v3.getKindSet$ui_release() & 4) != 0) {
                            v v4 = v3;
                            androidx.compose.runtime.collection.e e0 = null;
                            while(v4 != null) {
                                if(v4 instanceof androidx.compose.ui.node.r) {
                                    ((androidx.compose.ui.node.r)v4).onMeasureResultChanged();
                                }
                                else if((v4.getKindSet$ui_release() & 4) != 0 && v4 instanceof m) {
                                    v v5 = ((m)v4).getDelegate$ui_release();
                                    int v6 = 0;
                                    while(v5 != null) {
                                        if((v5.getKindSet$ui_release() & 4) != 0) {
                                            ++v6;
                                            if(v6 == 1) {
                                                v4 = v5;
                                            }
                                            else {
                                                if(e0 == null) {
                                                    e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                                }
                                                if(v4 != null) {
                                                    e0.add(v4);
                                                    v4 = null;
                                                }
                                                e0.add(v5);
                                            }
                                        }
                                        v5 = v5.getChild$ui_release();
                                    }
                                    if(v6 != 1) {
                                        goto label_50;
                                    }
                                    continue;
                                }
                            label_50:
                                v4 = k.access$pop(e0);
                            }
                        }
                        if(v3 == v2) {
                            break;
                        }
                        v3 = v3.getChild$ui_release();
                    }
                label_55:
                    X0 x00 = this.getLayoutNode().getOwner$ui_release();
                    if(x00 != null) {
                        ((AndroidComposeView)x00).onLayoutChange(this.getLayoutNode());
                    }
                }
                else {
                    v2 = v2.getParent$ui_release();
                    if(v2 == null) {
                        goto label_55;
                    }
                    else {
                        v3 = this.o(false);
                        goto label_24;
                    }
                }
            }
            if((this.A != null && !this.A.isEmpty() || !o00.getAlignmentLines().isEmpty()) && !A.areEqual(o00.getAlignmentLines(), this.A)) {
                this.getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
                LinkedHashMap linkedHashMap0 = this.A;
                if(linkedHashMap0 == null) {
                    linkedHashMap0 = new LinkedHashMap();
                    this.A = linkedHashMap0;
                }
                linkedHashMap0.clear();
                linkedHashMap0.putAll(o00.getAlignmentLines());
            }
        }
    }

    public final void setWrapped$ui_release(NodeCoordinator nodeCoordinator0) {
        this.r = nodeCoordinator0;
    }

    public final void setWrappedBy$ui_release(NodeCoordinator nodeCoordinator0) {
        this.s = nodeCoordinator0;
    }

    public final boolean shouldSharePointerInputWithSiblings() {
        v v0 = this.o(H0.getIncludeSelfInTraversal-H91voCI(16));
        if(v0 == null) {
            return false;
        }
        if(v0.isAttached()) {
            if(!v0.getNode().isAttached()) {
                W.a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
            }
            v v1 = v0.getNode();
            if((v1.getAggregateChildKindSet$ui_release() & 16) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 16) != 0) {
                        v v2 = v1;
                        androidx.compose.runtime.collection.e e0 = null;
                        while(v2 != null) {
                            if(v2 instanceof c1) {
                                if(((c1)v2).sharePointerInputWithSiblings()) {
                                    return true;
                                }
                            }
                            else if((v2.getKindSet$ui_release() & 16) != 0 && v2 instanceof m) {
                                v v3 = ((m)v2).getDelegate$ui_release();
                                int v4 = 0;
                                while(v3 != null) {
                                    if((v3.getKindSet$ui_release() & 16) != 0) {
                                        ++v4;
                                        if(v4 == 1) {
                                            v2 = v3;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                            }
                                            if(v2 != null) {
                                                e0.add(v2);
                                                v2 = null;
                                            }
                                            e0.add(v3);
                                        }
                                    }
                                    v3 = v3.getChild$ui_release();
                                }
                                if(v4 != 1) {
                                    goto label_34;
                                }
                                continue;
                            }
                        label_34:
                            v2 = k.access$pop(e0);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
        return false;
    }

    public final void t(NodeCoordinator nodeCoordinator0, float[] arr_f) {
        while(!A.areEqual(this, nodeCoordinator0)) {
            U0 u00 = this.I;
            if(u00 != null) {
                u00.transform-58bKbWc(arr_f);
            }
            long v = this.getPosition-nOcc-ac();
            if(!u.equals-impl0(v, u.Companion.getZero-nOcc-ac())) {
                I0.reset-impl(NodeCoordinator.O);
                I0.translate-impl$default(NodeCoordinator.O, ((float)u.getX-impl(v)), ((float)u.getY-impl(v)), 0.0f, 4, null);
                I0.timesAssign-58bKbWc(arr_f, NodeCoordinator.O);
            }
            this = this.s;
            A.checkNotNull(this);
        }
    }

    @Override  // androidx.compose.ui.node.j0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.node.j0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    public long toParentPosition-8S9VItk(long v, boolean z) {
        U0 u00 = this.I;
        if(u00 != null) {
            v = u00.mapOffset-8S9VItk(v, false);
        }
        return !z && this.isPlacedUnderMotionFrameOfReference() ? v : g0.v.plus-Nv-tHpc(v, this.getPosition-nOcc-ac());
    }

    public static long toParentPosition-8S9VItk$default(NodeCoordinator nodeCoordinator0, long v, boolean z, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if((v1 & 2) != 0) {
            z = true;
        }
        return nodeCoordinator0.toParentPosition-8S9VItk(v, z);
    }

    @Override  // androidx.compose.ui.node.j0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.node.j0
    public O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.node.j0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.node.j0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.node.j0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }

    public final O.l touchBoundsInRoot() {
        if(!this.isAttached()) {
            return O.l.Companion.getZero();
        }
        N n0 = O.findRootCoordinates(this);
        f f0 = this.D;
        if(f0 == null) {
            f0 = new f(0.0f, 0.0f, 0.0f, 0.0f);
            this.D = f0;
        }
        long v = this.m(this.getMinimumTouchTargetSize-NH-jbRc());
        f0.setLeft(-r.getWidth-impl(v));
        f0.setTop(-r.getHeight-impl(v));
        float f1 = (float)this.getMeasuredWidth();
        f0.setRight(r.getWidth-impl(v) + f1);
        float f2 = (float)this.getMeasuredHeight();
        f0.setBottom(r.getHeight-impl(v) + f2);
        NodeCoordinator nodeCoordinator0 = this;
        while(nodeCoordinator0 != n0) {
            nodeCoordinator0.rectInParent$ui_release(f0, false, true);
            if(f0.isEmpty()) {
                return O.l.Companion.getZero();
            }
            nodeCoordinator0 = nodeCoordinator0.s;
            A.checkNotNull(nodeCoordinator0);
        }
        return g.toRect(f0);
    }

    @Override  // androidx.compose.ui.layout.N
    public void transformFrom-EL8BTi8(N n0, float[] arr_f) {
        NodeCoordinator nodeCoordinator0 = NodeCoordinator.r(n0);
        nodeCoordinator0.onCoordinatesUsed$ui_release();
        NodeCoordinator nodeCoordinator1 = this.findCommonAncestor$ui_release(nodeCoordinator0);
        I0.reset-impl(arr_f);
        nodeCoordinator0.t(nodeCoordinator1, arr_f);
        this.s(nodeCoordinator1, arr_f);
    }

    @Override  // androidx.compose.ui.layout.N
    public void transformToScreen-58bKbWc(float[] arr_f) {
        X0 x00 = a0.requireOwner(this.getLayoutNode());
        this.t(NodeCoordinator.r(O.findRootCoordinates(this)), arr_f);
        ((AndroidComposeView)x00).localToScreen-58bKbWc(arr_f);
    }

    public final void u(boolean z) {
        if(this.J != null) {
            return;
        }
        U0 u00 = this.I;
        if(u00 != null) {
            l l0 = this.v;
            if(l0 == null) {
                throw androidx.compose.ui.contentcapture.a.y("updateLayerParameters requires a non-null layerBlock");
            }
            q1 q10 = NodeCoordinator.M;
            q10.reset();
            q10.setGraphicsDensity$ui_release(this.getLayoutNode().getDensity());
            q10.setLayoutDirection$ui_release(this.getLayoutNode().getLayoutDirection());
            q10.setSize-uvyYCjk(B.toSize-ozmzZPI(this.getSize-YbymL2g()));
            OwnerSnapshotObserver ownerSnapshotObserver0 = ((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).getSnapshotObserver();
            NodeCoordinator.updateLayerParameters.1 nodeCoordinator$updateLayerParameters$10 = new NodeCoordinator.updateLayerParameters.1(l0);
            ownerSnapshotObserver0.observeReads$ui_release(this, NodeCoordinator.K, nodeCoordinator$updateLayerParameters$10);
            E e0 = this.E;
            if(e0 == null) {
                e0 = new E();
                this.E = e0;
            }
            e0.copyFrom(q10);
            u00.updateLayerProperties(q10);
            this.u = q10.getClip();
            this.y = q10.getAlpha();
            if(z) {
                X0 x00 = this.getLayoutNode().getOwner$ui_release();
                if(x00 != null) {
                    ((AndroidComposeView)x00).onLayoutChange(this.getLayoutNode());
                }
            }
        }
        else if(this.v != null) {
            W.a.throwIllegalStateException("null layer with a non-null layerBlock");
        }
    }

    public final void updateLayerBlock(l l0, boolean z) {
        if(l0 != null && this.J != null) {
            W.a.throwIllegalArgumentException("layerBlock can\'t be provided when explicitLayer is provided");
        }
        LayoutNode layoutNode0 = this.getLayoutNode();
        boolean z1 = z || this.v != l0 || !A.areEqual(this.w, layoutNode0.getDensity()) || this.x != layoutNode0.getLayoutDirection();
        this.w = layoutNode0.getDensity();
        this.x = layoutNode0.getLayoutDirection();
        a a0 = this.G;
        if(!layoutNode0.isAttached() || l0 == null) {
            this.v = null;
            U0 u01 = this.I;
            if(u01 != null) {
                u01.destroy();
                layoutNode0.setInnerLayerCoordinatorIsDirty$ui_release(true);
                a0.invoke();
                if(this.isAttached()) {
                    X0 x00 = layoutNode0.getOwner$ui_release();
                    if(x00 != null) {
                        ((AndroidComposeView)x00).onLayoutChange(layoutNode0);
                    }
                }
            }
            this.I = null;
            this.H = false;
        }
        else {
            this.v = l0;
            if(this.I == null) {
                U0 u00 = X0.createLayer$default(a0.requireOwner(layoutNode0), this.F, a0, null, 4, null);
                u00.resize-ozmzZPI(this.d);
                u00.move--gyyYBs(this.getPosition-nOcc-ac());
                this.I = u00;
                this.u(true);
                layoutNode0.setInnerLayerCoordinatorIsDirty$ui_release(true);
                a0.invoke();
                return;
            }
            if(z1) {
                this.u(true);
            }
        }
    }

    public static void updateLayerBlock$default(NodeCoordinator nodeCoordinator0, l l0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if((v & 2) != 0) {
            z = false;
        }
        nodeCoordinator0.updateLayerBlock(l0, z);
    }

    public final void visitNodes(int v, boolean z, l l0) {
        v v1 = this.getTail();
        if(!z) {
            v1 = v1.getParent$ui_release();
            if(v1 == null) {
                return;
            }
        }
        for(v v2 = this.o(z); true; v2 = v2.getChild$ui_release()) {
            if(v2 == null || (v2.getAggregateChildKindSet$ui_release() & v) == 0) {
                return;
            }
            if((v2.getKindSet$ui_release() & v) != 0) {
                l0.invoke(v2);
            }
            if(v2 == v1) {
                break;
            }
        }
    }

    public final void visitNodes-aLcG6gQ(int v, l l0) {
        v v2;
        v v1 = this.getTail();
        if(H0.getIncludeSelfInTraversal-H91voCI(v)) {
            v2 = this.o(true);
        label_7:
            while(v2 != null && (v2.getAggregateChildKindSet$ui_release() & v) != 0) {
                if((v2.getKindSet$ui_release() & v) != 0) {
                    for(v v3 = v2; v3 != null; v3 = k.access$pop(null)) {
                        A.reifiedOperationMarker(3, "T");
                        l0.invoke(v3);
                    }
                }
                if(v2 == v1) {
                    break;
                }
                v2 = v2.getChild$ui_release();
            }
        }
        else {
            v1 = v1.getParent$ui_release();
            if(v1 != null) {
                v2 = this.o(false);
                goto label_7;
            }
        }
    }

    @Override  // androidx.compose.ui.layout.N
    public long windowToLocal-MK-Hz9U(long v) {
        if(!this.isAttached()) {
            W.a.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        N n0 = O.findRootCoordinates(this);
        return this.localPositionOf-R5De75A(n0, i.minus-MK-Hz9U(((AndroidComposeView)a0.requireOwner(this.getLayoutNode())).calculateLocalPosition-MK-Hz9U(v), O.positionInRoot(n0)));
    }
}

