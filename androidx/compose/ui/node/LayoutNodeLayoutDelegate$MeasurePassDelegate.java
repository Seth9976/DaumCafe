package androidx.compose.ui.node;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.platform.AndroidComposeView;
import g0.B;
import g0.c;
import g0.u;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class LayoutNodeLayoutDelegate.MeasurePassDelegate extends N0 implements m0, a, s0 {
    public float A;
    public boolean B;
    public l C;
    public GraphicsLayer D;
    public long E;
    public float F;
    public final U7.a G;
    public boolean H;
    public boolean I;
    public final LayoutNodeLayoutDelegate J;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public LayoutNode.UsageByParent l;
    public boolean m;
    public long n;
    public l o;
    public GraphicsLayer p;
    public float q;
    public boolean r;
    public Object s;
    public boolean t;
    public boolean u;
    public final X v;
    public final e w;
    public boolean x;
    public boolean y;
    public final U7.a z;

    public LayoutNodeLayoutDelegate.MeasurePassDelegate(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        this.J = layoutNodeLayoutDelegate0;
        super();
        this.h = 0x7FFFFFFF;
        this.i = 0x7FFFFFFF;
        this.l = LayoutNode.UsageByParent.NotUsed;
        this.n = u.Companion.getZero-nOcc-ac();
        this.r = true;
        this.v = new X(this);
        this.w = new e(new LayoutNodeLayoutDelegate.MeasurePassDelegate[16], 0);
        this.x = true;
        this.z = new U7.a() {
            {
                LayoutNodeLayoutDelegate.MeasurePassDelegate.this = layoutNodeLayoutDelegate$MeasurePassDelegate0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                LayoutNodeLayoutDelegate.MeasurePassDelegate.access$clearPlaceOrder(LayoutNodeLayoutDelegate.MeasurePassDelegate.this);
                LayoutNodeLayoutDelegate.MeasurePassDelegate.this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1.INSTANCE);
                LayoutNodeLayoutDelegate.MeasurePassDelegate.this.getInnerCoordinator().getMeasureResult$ui_release().placeChildren();
                LayoutNodeLayoutDelegate.MeasurePassDelegate.access$checkChildrenPlaceOrderForUpdates(LayoutNodeLayoutDelegate.MeasurePassDelegate.this);
                LayoutNodeLayoutDelegate.MeasurePassDelegate.this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2.INSTANCE);

                @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1 extends Lambda implements l {
                    public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1 INSTANCE;

                    static {
                        androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1();
                    }

                    public androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((a)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(a a0) {
                        a0.getAlignmentLines().setUsedDuringParentLayout$ui_release(false);
                    }
                }


                @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2 extends Lambda implements l {
                    public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2 INSTANCE;

                    static {
                        androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2();
                    }

                    public androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.layoutChildrenBlock.1.2() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((a)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(a a0) {
                        a0.getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(a0.getAlignmentLines().getUsedDuringParentLayout$ui_release());
                    }
                }

            }
        };
        this.E = u.Companion.getZero-nOcc-ac();
        this.G = new U7.a(this) {
            {
                LayoutNodeLayoutDelegate.this = layoutNodeLayoutDelegate0;
                LayoutNodeLayoutDelegate.MeasurePassDelegate.this = layoutNodeLayoutDelegate$MeasurePassDelegate0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                M0 m00;
                NodeCoordinator nodeCoordinator0 = LayoutNodeLayoutDelegate.this.getOuterCoordinator().getWrappedBy$ui_release();
                if(nodeCoordinator0 == null) {
                    m00 = ((AndroidComposeView)a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(LayoutNodeLayoutDelegate.this))).getPlacementScope();
                }
                else {
                    m00 = nodeCoordinator0.getPlacementScope();
                    if(m00 == null) {
                        m00 = ((AndroidComposeView)a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(LayoutNodeLayoutDelegate.this))).getPlacementScope();
                    }
                }
                LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0 = LayoutNodeLayoutDelegate.MeasurePassDelegate.this;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = LayoutNodeLayoutDelegate.this;
                l l0 = LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorLayerBlock$p(layoutNodeLayoutDelegate$MeasurePassDelegate0);
                GraphicsLayer graphicsLayer0 = LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorLayer$p(layoutNodeLayoutDelegate$MeasurePassDelegate0);
                if(graphicsLayer0 != null) {
                    m00.placeWithLayer-aW-9-wM(layoutNodeLayoutDelegate0.getOuterCoordinator(), LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorPosition$p(layoutNodeLayoutDelegate$MeasurePassDelegate0), graphicsLayer0, LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorZIndex$p(layoutNodeLayoutDelegate$MeasurePassDelegate0));
                    return;
                }
                if(l0 == null) {
                    m00.place-70tqf50(layoutNodeLayoutDelegate0.getOuterCoordinator(), LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorPosition$p(layoutNodeLayoutDelegate$MeasurePassDelegate0), LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorZIndex$p(layoutNodeLayoutDelegate$MeasurePassDelegate0));
                    return;
                }
                m00.placeWithLayer-aW-9-wM(layoutNodeLayoutDelegate0.getOuterCoordinator(), LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorPosition$p(layoutNodeLayoutDelegate$MeasurePassDelegate0), LayoutNodeLayoutDelegate.MeasurePassDelegate.access$getPlaceOuterCoordinatorZIndex$p(layoutNodeLayoutDelegate$MeasurePassDelegate0), l0);
            }
        };
    }

    public static final void access$checkChildrenPlaceOrderForUpdates(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate$MeasurePassDelegate0.J);
        e e0 = layoutNode0.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode1 = (LayoutNode)arr_object[v1];
                if(layoutNode1.getMeasurePassDelegate$ui_release().h != layoutNode1.getPlaceOrder$ui_release()) {
                    layoutNode0.onZSortedChildrenInvalidated$ui_release();
                    layoutNode0.invalidateLayer$ui_release();
                    if(layoutNode1.getPlaceOrder$ui_release() == 0x7FFFFFFF) {
                        layoutNode1.getMeasurePassDelegate$ui_release().h();
                    }
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public static final void access$clearPlaceOrder(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        LayoutNodeLayoutDelegate.access$setNextChildPlaceOrder$p(layoutNodeLayoutDelegate$MeasurePassDelegate0.J, 0);
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate$MeasurePassDelegate0.J).get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate1 = ((LayoutNode)arr_object[v1]).getMeasurePassDelegate$ui_release();
                layoutNodeLayoutDelegate$MeasurePassDelegate1.h = layoutNodeLayoutDelegate$MeasurePassDelegate1.i;
                layoutNodeLayoutDelegate$MeasurePassDelegate1.i = 0x7FFFFFFF;
                layoutNodeLayoutDelegate$MeasurePassDelegate1.u = false;
                if(layoutNodeLayoutDelegate$MeasurePassDelegate1.l == LayoutNode.UsageByParent.InLayoutBlock) {
                    layoutNodeLayoutDelegate$MeasurePassDelegate1.l = LayoutNode.UsageByParent.NotUsed;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public static final GraphicsLayer access$getPlaceOuterCoordinatorLayer$p(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        return layoutNodeLayoutDelegate$MeasurePassDelegate0.D;
    }

    public static final l access$getPlaceOuterCoordinatorLayerBlock$p(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        return layoutNodeLayoutDelegate$MeasurePassDelegate0.C;
    }

    public static final long access$getPlaceOuterCoordinatorPosition$p(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        return layoutNodeLayoutDelegate$MeasurePassDelegate0.E;
    }

    public static final float access$getPlaceOuterCoordinatorZIndex$p(LayoutNodeLayoutDelegate.MeasurePassDelegate layoutNodeLayoutDelegate$MeasurePassDelegate0) {
        return layoutNodeLayoutDelegate$MeasurePassDelegate0.F;
    }

    @Override  // androidx.compose.ui.layout.N0
    public final void c(long v, float f, l l0) {
        this.k(v, f, l0, null);
    }

    @Override  // androidx.compose.ui.node.a
    public Map calculateAlignmentLines() {
        if(!this.m) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
            if(layoutNodeLayoutDelegate0.getLayoutState$ui_release() == LayoutNode.LayoutState.Measuring) {
                this.getAlignmentLines().setUsedByModifierMeasurement$ui_release(true);
                if(this.getAlignmentLines().getDirty$ui_release()) {
                    layoutNodeLayoutDelegate0.markLayoutPending$ui_release();
                }
            }
            else {
                this.getAlignmentLines().setUsedByModifierLayout$ui_release(true);
            }
        }
        this.getInnerCoordinator().setPlacingForAlignment$ui_release(true);
        this.layoutChildren();
        this.getInnerCoordinator().setPlacingForAlignment$ui_release(false);
        return this.getAlignmentLines().getLastCalculation();
    }

    @Override  // androidx.compose.ui.layout.N0
    public final void d(long v, float f, GraphicsLayer graphicsLayer0) {
        this.k(v, f, null, graphicsLayer0);
    }

    @Override  // androidx.compose.ui.node.a
    public void forEachChildAlignmentLinesOwner(l l0) {
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                l0.invoke(((LayoutNode)arr_object[v1]).getLayoutDelegate$ui_release().getAlignmentLinesOwner$ui_release());
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void g() {
        this.setPlaced$ui_release(true);
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J);
        if(!this.isPlaced()) {
            if(layoutNode0.getMeasurePending$ui_release()) {
                LayoutNode.requestRemeasure$ui_release$default(layoutNode0, true, false, false, 6, null);
            }
            else if(layoutNode0.getLookaheadMeasurePending$ui_release()) {
                LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode0, true, false, false, 6, null);
            }
        }
        NodeCoordinator nodeCoordinator0 = layoutNode0.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = layoutNode0.getInnerCoordinator$ui_release().getWrapped$ui_release();
        while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
            if(nodeCoordinator0.getLastLayerDrawingWasSkipped$ui_release()) {
                nodeCoordinator0.invalidateLayer();
            }
            nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
        }
        e e0 = layoutNode0.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode1 = (LayoutNode)arr_object[v1];
                if(layoutNode1.getPlaceOrder$ui_release() != 0x7FFFFFFF) {
                    layoutNode1.getMeasurePassDelegate$ui_release().g();
                    layoutNode0.rescheduleRemeasureOrRelayout$ui_release(layoutNode1);
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    @Override  // androidx.compose.ui.layout.N0
    public int get(b b0) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        LayoutNode.LayoutState layoutNode$LayoutState0 = null;
        if((layoutNode0 == null ? null : layoutNode0.getLayoutState$ui_release()) == LayoutNode.LayoutState.Measuring) {
            this.getAlignmentLines().setUsedDuringParentMeasurement$ui_release(true);
        }
        else {
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
            if(layoutNode1 != null) {
                layoutNode$LayoutState0 = layoutNode1.getLayoutState$ui_release();
            }
            if(layoutNode$LayoutState0 == LayoutNode.LayoutState.LayingOut) {
                this.getAlignmentLines().setUsedDuringParentLayout$ui_release(true);
            }
        }
        this.m = true;
        int v = layoutNodeLayoutDelegate0.getOuterCoordinator().get(b0);
        this.m = false;
        return v;
    }

    @Override  // androidx.compose.ui.node.a
    public AlignmentLines getAlignmentLines() {
        return this.v;
    }

    public final List getChildDelegates$ui_release() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).updateChildrenIfDirty$ui_release();
        e e0 = this.w;
        if(!this.x) {
            return e0.asMutableList();
        }
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
        e e1 = layoutNode0.get_children$ui_release();
        int v = e1.getSize();
        if(v > 0) {
            Object[] arr_object = e1.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode1 = (LayoutNode)arr_object[v1];
                if(e0.getSize() <= v1) {
                    e0.add(layoutNode1.getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release());
                }
                else {
                    e0.set(v1, layoutNode1.getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release());
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        e0.removeRange(layoutNode0.getChildren$ui_release().size(), e0.getSize());
        this.x = false;
        return e0.asMutableList();
    }

    public final boolean getChildDelegatesDirty$ui_release() {
        return this.x;
    }

    public final boolean getDuringAlignmentLinesQuery$ui_release() {
        return this.m;
    }

    @Override  // androidx.compose.ui.node.a
    public NodeCoordinator getInnerCoordinator() {
        return LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getInnerCoordinator$ui_release();
    }

    // 去混淆评级： 低(20)
    public final c getLastConstraints-DWUhwKw() {
        return this.j ? c.box-impl(this.e) : null;
    }

    public final boolean getLayingOutChildren() {
        return this.y;
    }

    public final LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
        return this.l;
    }

    @Override  // androidx.compose.ui.layout.N0
    public int getMeasuredHeight() {
        return this.J.getOuterCoordinator().getMeasuredHeight();
    }

    @Override  // androidx.compose.ui.layout.N0
    public int getMeasuredWidth() {
        return this.J.getOuterCoordinator().getMeasuredWidth();
    }

    @Override  // androidx.compose.ui.node.a
    public a getParentAlignmentLinesOwner() {
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getParent$ui_release();
        if(layoutNode0 != null) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0.getLayoutDelegate$ui_release();
            return layoutNodeLayoutDelegate0 == null ? null : layoutNodeLayoutDelegate0.getAlignmentLinesOwner$ui_release();
        }
        return null;
    }

    @Override  // androidx.compose.ui.layout.N0, androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public Object getParentData() {
        return this.s;
    }

    public final int getPlaceOrder$ui_release() {
        return this.i;
    }

    public final int getPreviousPlaceOrder$ui_release() {
        return this.h;
    }

    public final float getZIndex$ui_release() {
        return this.A;
    }

    public final void h() {
        if(this.isPlaced()) {
            int v = 0;
            this.setPlaced$ui_release(false);
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
            LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
            NodeCoordinator nodeCoordinator0 = layoutNode0.getOuterCoordinator$ui_release();
            NodeCoordinator nodeCoordinator1 = layoutNode0.getInnerCoordinator$ui_release().getWrapped$ui_release();
            while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
                nodeCoordinator0.releaseLayer();
                nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
            }
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
            int v1 = e0.getSize();
            if(v1 > 0) {
                Object[] arr_object = e0.getContent();
                while(true) {
                    ((LayoutNode)arr_object[v]).getMeasurePassDelegate$ui_release().h();
                    ++v;
                    if(v >= v1) {
                        break;
                    }
                }
            }
        }
    }

    public final void i() {
        LayoutNode.UsageByParent layoutNode$UsageByParent0;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        LayoutNode.requestRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, false, false, 7, null);
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        if(layoutNode0 != null && LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getIntrinsicsUsageByParent$ui_release() == LayoutNode.UsageByParent.NotUsed) {
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
            switch(c0.$EnumSwitchMapping$0[layoutNode0.getLayoutState$ui_release().ordinal()]) {
                case 1: {
                    layoutNode$UsageByParent0 = LayoutNode.UsageByParent.InMeasureBlock;
                    break;
                }
                case 2: {
                    layoutNode$UsageByParent0 = LayoutNode.UsageByParent.InLayoutBlock;
                    break;
                }
                default: {
                    layoutNode$UsageByParent0 = layoutNode0.getIntrinsicsUsageByParent$ui_release();
                }
            }
            layoutNode1.setIntrinsicsUsageByParent$ui_release(layoutNode$UsageByParent0);
        }
    }

    public final void invalidateIntrinsicsParent(boolean z) {
        LayoutNode layoutNode1;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getParent$ui_release();
        LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getIntrinsicsUsageByParent$ui_release();
        if(layoutNode0 != null && layoutNode$UsageByParent0 != LayoutNode.UsageByParent.NotUsed) {
            do {
                layoutNode1 = layoutNode0;
                if(layoutNode1.getIntrinsicsUsageByParent$ui_release() != layoutNode$UsageByParent0) {
                    break;
                }
                layoutNode0 = layoutNode1.getParent$ui_release();
            }
            while(layoutNode0 != null);
            switch(c0.$EnumSwitchMapping$1[layoutNode$UsageByParent0.ordinal()]) {
                case 1: {
                    LayoutNode.requestRemeasure$ui_release$default(layoutNode1, z, false, false, 6, null);
                    break;
                }
                case 2: {
                    layoutNode1.requestRelayout$ui_release(z);
                    return;
                }
                default: {
                    throw new IllegalStateException("Intrinsics isn\'t used by the parent");
                }
            }
        }
    }

    public final void invalidateParentData() {
        this.r = true;
    }

    @Override  // androidx.compose.ui.node.a
    public boolean isPlaced() {
        return this.t;
    }

    public final boolean isPlacedByParent() {
        return this.u;
    }

    @Override  // androidx.compose.ui.node.s0
    public boolean isPlacedUnderMotionFrameOfReference() {
        return this.I;
    }

    public final void j(long v, float f, l l0, GraphicsLayer graphicsLayer0) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).isDeactivated()) {
            W.a.throwIllegalArgumentException("place is called on a deactivated node");
        }
        LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.LayingOut);
        this.n = v;
        this.q = f;
        this.o = l0;
        this.p = graphicsLayer0;
        this.k = true;
        this.B = false;
        X0 x00 = a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0));
        if(layoutNodeLayoutDelegate0.getLayoutPending$ui_release() || !this.isPlaced()) {
            this.getAlignmentLines().setUsedByModifierLayout$ui_release(false);
            layoutNodeLayoutDelegate0.setCoordinatesAccessedDuringModifierPlacement(false);
            this.C = l0;
            this.E = v;
            this.F = f;
            this.D = graphicsLayer0;
            ((AndroidComposeView)x00).getSnapshotObserver().observeLayoutModifierSnapshotReads$ui_release(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, this.G);
        }
        else {
            layoutNodeLayoutDelegate0.getOuterCoordinator().placeSelfApparentToRealOffset-MLgxB_4(v, f, l0, graphicsLayer0);
            this.onNodePlaced$ui_release();
        }
        LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.Idle);
    }

    public final void k(long v, float f, l l0, GraphicsLayer graphicsLayer0) {
        M0 m00;
        this.u = true;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(!u.equals-impl0(v, this.n) || this.H) {
            if(layoutNodeLayoutDelegate0.getCoordinatesAccessedDuringModifierPlacement() || layoutNodeLayoutDelegate0.getCoordinatesAccessedDuringPlacement() || this.H) {
                LayoutNodeLayoutDelegate.access$setLayoutPending$p(layoutNodeLayoutDelegate0, true);
                this.H = false;
            }
            this.notifyChildrenUsingCoordinatesWhilePlacing();
        }
        if(d0.isOutMostLookaheadRoot(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0))) {
            NodeCoordinator nodeCoordinator0 = layoutNodeLayoutDelegate0.getOuterCoordinator().getWrappedBy$ui_release();
            if(nodeCoordinator0 == null) {
                m00 = ((AndroidComposeView)a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0))).getPlacementScope();
            }
            else {
                m00 = nodeCoordinator0.getPlacementScope();
                if(m00 == null) {
                    m00 = ((AndroidComposeView)a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0))).getPlacementScope();
                }
            }
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNodeLayoutDelegate0.getLookaheadPassDelegate$ui_release();
            A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
            LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
            if(layoutNode0 != null) {
                LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(layoutNode0.getLayoutDelegate$ui_release(), 0);
            }
            layoutNodeLayoutDelegate$LookaheadPassDelegate0.setPlaceOrder$ui_release(0x7FFFFFFF);
            M0.place$default(m00, layoutNodeLayoutDelegate$LookaheadPassDelegate0, u.getX-impl(v), u.getY-impl(v), 0.0f, 4, null);
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate1 = layoutNodeLayoutDelegate0.getLookaheadPassDelegate$ui_release();
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate1 != null && !layoutNodeLayoutDelegate$LookaheadPassDelegate1.getPlacedOnce$ui_release()) {
            W.a.throwIllegalStateException("Error: Placement happened before lookahead.");
        }
        this.j(v, f, l0, graphicsLayer0);
    }

    @Override  // androidx.compose.ui.node.a
    public void layoutChildren() {
        this.y = true;
        this.getAlignmentLines().recalculateQueryOwner();
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(layoutNodeLayoutDelegate0.getLayoutPending$ui_release()) {
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                    if(layoutNode0.getMeasurePending$ui_release() && layoutNode0.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock && LayoutNode.remeasure-_Sx5XlM$ui_release$default(layoutNode0, null, 1, null)) {
                        LayoutNode.requestRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, false, false, 7, null);
                    }
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
        if(LayoutNodeLayoutDelegate.access$getLayoutPendingForAlignment$p(layoutNodeLayoutDelegate0) || !this.m && !this.getInnerCoordinator().isPlacingForAlignment$ui_release() && layoutNodeLayoutDelegate0.getLayoutPending$ui_release()) {
            LayoutNodeLayoutDelegate.access$setLayoutPending$p(layoutNodeLayoutDelegate0, false);
            LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.LayingOut);
            layoutNodeLayoutDelegate0.setCoordinatesAccessedDuringPlacement(false);
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
            ((AndroidComposeView)a0.requireOwner(layoutNode1)).getSnapshotObserver().observeLayoutSnapshotReads$ui_release(layoutNode1, false, this.z);
            LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, layoutNodeLayoutDelegate0.getLayoutState$ui_release());
            if(this.getInnerCoordinator().isPlacingForAlignment$ui_release() && layoutNodeLayoutDelegate0.getCoordinatesAccessedDuringPlacement()) {
                this.requestLayout();
            }
            LayoutNodeLayoutDelegate.access$setLayoutPendingForAlignment$p(layoutNodeLayoutDelegate0, false);
        }
        if(this.getAlignmentLines().getUsedDuringParentLayout$ui_release()) {
            this.getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(true);
        }
        if(this.getAlignmentLines().getDirty$ui_release() && this.getAlignmentLines().getRequired$ui_release()) {
            this.getAlignmentLines().recalculate();
        }
        this.y = false;
    }

    public final void markDetachedFromParentLookaheadPass$ui_release() {
        LayoutNodeLayoutDelegate.access$setDetachedFromParentLookaheadPass$p(this.J, true);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int maxIntrinsicHeight(int v) {
        this.i();
        return this.J.getOuterCoordinator().maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int maxIntrinsicWidth(int v) {
        this.i();
        return this.J.getOuterCoordinator().maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public N0 measure-BRTryo0(long v) {
        LayoutNode.UsageByParent layoutNode$UsageByParent1;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNode.UsageByParent.NotUsed;
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getIntrinsicsUsageByParent$ui_release() == layoutNode$UsageByParent0) {
            LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).clearSubtreeIntrinsicsUsage$ui_release();
        }
        if(d0.isOutMostLookaheadRoot(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0))) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNodeLayoutDelegate0.getLookaheadPassDelegate$ui_release();
            A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
            layoutNodeLayoutDelegate$LookaheadPassDelegate0.setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
            layoutNodeLayoutDelegate$LookaheadPassDelegate0.measure-BRTryo0(v);
        }
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
        LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
        if(layoutNode1 == null) {
            this.l = layoutNode$UsageByParent0;
        }
        else {
            if(this.l != layoutNode$UsageByParent0 && !layoutNode0.getCanMultiMeasure$ui_release()) {
                W.a.throwIllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            switch(c0.$EnumSwitchMapping$0[layoutNode1.getLayoutState$ui_release().ordinal()]) {
                case 1: {
                    layoutNode$UsageByParent1 = LayoutNode.UsageByParent.InMeasureBlock;
                    break;
                }
                case 2: {
                    layoutNode$UsageByParent1 = LayoutNode.UsageByParent.InLayoutBlock;
                    break;
                }
                default: {
                    throw new IllegalStateException("Measurable could be only measured from the parent\'s measure or layout block. Parents state is " + layoutNode1.getLayoutState$ui_release());
                }
            }
            this.l = layoutNode$UsageByParent1;
        }
        this.remeasure-BRTryo0(v);
        return this;
    }

    public final void measureBasedOnLookahead() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.J.getLookaheadPassDelegate$ui_release();
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getParent$ui_release();
        if(layoutNode0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("layoutNode parent is not set");
        }
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("invalid lookaheadDelegate");
        }
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock && layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.Measuring) {
            c c0 = layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastConstraints-DWUhwKw();
            A.checkNotNull(c0);
            this.measure-BRTryo0(c0.unbox-impl());
            return;
        }
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InLayoutBlock && layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LayingOut) {
            c c1 = layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastConstraints-DWUhwKw();
            A.checkNotNull(c1);
            this.measure-BRTryo0(c1.unbox-impl());
        }
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int minIntrinsicHeight(int v) {
        this.i();
        return this.J.getOuterCoordinator().minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int minIntrinsicWidth(int v) {
        this.i();
        return this.J.getOuterCoordinator().minIntrinsicWidth(v);
    }

    public final void notifyChildrenUsingCoordinatesWhilePlacing() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(layoutNodeLayoutDelegate0.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate1 = layoutNode0.getLayoutDelegate$ui_release();
                    if((layoutNodeLayoutDelegate1.getCoordinatesAccessedDuringPlacement() || layoutNodeLayoutDelegate1.getCoordinatesAccessedDuringModifierPlacement()) && !layoutNodeLayoutDelegate1.getLayoutPending$ui_release()) {
                        LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
                    }
                    layoutNodeLayoutDelegate1.getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
    }

    public final void onNodeDetached() {
        this.i = 0x7FFFFFFF;
        this.h = 0x7FFFFFFF;
        this.setPlaced$ui_release(false);
    }

    public final void onNodePlaced$ui_release() {
        this.B = true;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getParent$ui_release();
        float f = this.getInnerCoordinator().getZIndex();
        LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J);
        NodeCoordinator nodeCoordinator0 = layoutNode1.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = layoutNode1.getInnerCoordinator$ui_release();
        while(nodeCoordinator0 != nodeCoordinator1) {
            A.checkNotNull(nodeCoordinator0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f += ((O)nodeCoordinator0).getZIndex();
            nodeCoordinator0 = ((O)nodeCoordinator0).getWrapped$ui_release();
        }
        if(f != this.A) {
            this.A = f;
            if(layoutNode0 != null) {
                layoutNode0.onZSortedChildrenInvalidated$ui_release();
            }
            if(layoutNode0 != null) {
                layoutNode0.invalidateLayer$ui_release();
            }
        }
        if(!this.isPlaced()) {
            if(layoutNode0 != null) {
                layoutNode0.invalidateLayer$ui_release();
            }
            this.g();
            if(this.g && layoutNode0 != null) {
                LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
            }
        }
        if(layoutNode0 == null) {
            this.i = 0;
        }
        else if(!this.g && layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LayingOut) {
            if(this.i != 0x7FFFFFFF) {
                W.a.throwIllegalStateException("Place was called on a node which was placed already");
            }
            this.i = LayoutNodeLayoutDelegate.access$getNextChildPlaceOrder$p(layoutNode0.getLayoutDelegate$ui_release());
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0.getLayoutDelegate$ui_release();
            LayoutNodeLayoutDelegate.access$setNextChildPlaceOrder$p(layoutNodeLayoutDelegate0, LayoutNodeLayoutDelegate.access$getNextChildPlaceOrder$p(layoutNodeLayoutDelegate0) + 1);
        }
        this.layoutChildren();
    }

    public final void placeBasedOnLookahead() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.J.getLookaheadPassDelegate$ui_release();
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("invalid lookaheadDelegate");
        }
        this.k(layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastPosition-nOcc-ac$ui_release(), layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastZIndex$ui_release(), layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastLayerBlock$ui_release(), layoutNodeLayoutDelegate$LookaheadPassDelegate0.getLastExplicitLayer$ui_release());
    }

    public final boolean remeasure-BRTryo0(long v) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).isDeactivated()) {
            W.a.throwIllegalArgumentException("measure is called on a deactivated node");
        }
        X0 x00 = a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0));
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        boolean z = true;
        LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).setCanMultiMeasure$ui_release(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getCanMultiMeasure$ui_release() || layoutNode0 != null && layoutNode0.getCanMultiMeasure$ui_release());
        if(!LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getMeasurePending$ui_release() && c.equals-impl0(this.e, v)) {
            X0.forceMeasureTheSubtree$default(x00, LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, 2, null);
            LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).resetSubtreeIntrinsicsUsage$ui_release();
            return false;
        }
        this.getAlignmentLines().setUsedByModifierMeasurement$ui_release(false);
        this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2.INSTANCE);
        this.j = true;
        long v1 = layoutNodeLayoutDelegate0.getOuterCoordinator().getSize-YbymL2g();
        this.f(v);
        LayoutNodeLayoutDelegate.access$performMeasure-BRTryo0(layoutNodeLayoutDelegate0, v);
        if(g0.A.equals-impl0(layoutNodeLayoutDelegate0.getOuterCoordinator().getSize-YbymL2g(), v1) && layoutNodeLayoutDelegate0.getOuterCoordinator().getWidth() == this.getWidth() && layoutNodeLayoutDelegate0.getOuterCoordinator().getHeight() == this.getHeight()) {
            z = false;
        }
        this.e(B.IntSize(layoutNodeLayoutDelegate0.getOuterCoordinator().getWidth(), layoutNodeLayoutDelegate0.getOuterCoordinator().getHeight()));
        return z;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2 extends Lambda implements l {
            public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2 INSTANCE;

            static {
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2();
            }

            public androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.remeasure.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                a0.getAlignmentLines().setUsedDuringParentMeasurement$ui_release(false);
            }
        }

    }

    public final void replace() {
        try {
            this.g = true;
            if(!this.k) {
                W.a.throwIllegalStateException("replace called on unplaced item");
            }
            this.j(this.n, this.q, this.o, this.p);
            if(this.isPlaced() && !this.B) {
                LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J).getParent$ui_release();
                if(layoutNode0 != null) {
                    LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
                }
            }
            this.g = false;
            return;
        }
        catch(Throwable throwable0) {
        }
        this.g = false;
        throw throwable0;
    }

    @Override  // androidx.compose.ui.node.a
    public void requestLayout() {
        LayoutNode.requestRelayout$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J), false, 1, null);
    }

    @Override  // androidx.compose.ui.node.a
    public void requestMeasure() {
        LayoutNode.requestRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.J), false, false, false, 7, null);
    }

    public final void setChildDelegatesDirty$ui_release(boolean z) {
        this.x = z;
    }

    public final void setDuringAlignmentLinesQuery$ui_release(boolean z) {
        this.m = z;
    }

    public final void setMeasuredByParent$ui_release(LayoutNode.UsageByParent layoutNode$UsageByParent0) {
        this.l = layoutNode$UsageByParent0;
    }

    public void setPlaced$ui_release(boolean z) {
        this.t = z;
    }

    public final void setPlacedByParent$ui_release(boolean z) {
        this.u = z;
    }

    @Override  // androidx.compose.ui.node.s0
    public void setPlacedUnderMotionFrameOfReference(boolean z) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        boolean z1 = layoutNodeLayoutDelegate0.getOuterCoordinator().isPlacedUnderMotionFrameOfReference();
        if(z != z1) {
            layoutNodeLayoutDelegate0.getOuterCoordinator().setPlacedUnderMotionFrameOfReference(z1);
            this.H = true;
        }
        this.I = z;
    }

    public final boolean updateParentData() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.J;
        if(this.getParentData() == null && layoutNodeLayoutDelegate0.getOuterCoordinator().getParentData() == null) {
            return false;
        }
        if(!this.r) {
            return false;
        }
        this.r = false;
        this.s = layoutNodeLayoutDelegate0.getOuterCoordinator().getParentData();
        return true;
    }
}

