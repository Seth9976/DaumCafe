package androidx.compose.ui.node;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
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

public final class LayoutNodeLayoutDelegate.LookaheadPassDelegate extends N0 implements m0, a, s0 {
    public boolean A;
    public final LayoutNodeLayoutDelegate B;
    public boolean g;
    public int h;
    public int i;
    public LayoutNode.UsageByParent j;
    public boolean k;
    public boolean l;
    public boolean m;
    public c n;
    public long o;
    public float p;
    public l q;
    public GraphicsLayer r;
    public boolean s;
    public final f0 t;
    public final e u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Object y;
    public boolean z;

    public LayoutNodeLayoutDelegate.LookaheadPassDelegate(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        this.B = layoutNodeLayoutDelegate0;
        super();
        this.h = 0x7FFFFFFF;
        this.i = 0x7FFFFFFF;
        this.j = LayoutNode.UsageByParent.NotUsed;
        this.o = u.Companion.getZero-nOcc-ac();
        this.t = new f0(this);
        this.u = new e(new LayoutNodeLayoutDelegate.LookaheadPassDelegate[16], 0);
        this.v = true;
        this.x = true;
        this.y = this.getMeasurePassDelegate$ui_release().getParentData();
    }

    public static final void access$checkChildrenPlaceOrderForUpdates(LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0) {
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate$LookaheadPassDelegate0.B).get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate1 = ((LayoutNode)arr_object[v1]).getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate1);
                if(layoutNodeLayoutDelegate$LookaheadPassDelegate1.h != layoutNodeLayoutDelegate$LookaheadPassDelegate1.i && layoutNodeLayoutDelegate$LookaheadPassDelegate1.i == 0x7FFFFFFF) {
                    layoutNodeLayoutDelegate$LookaheadPassDelegate1.h();
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public static final void access$clearPlaceOrder(LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0) {
        int v = 0;
        LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(layoutNodeLayoutDelegate$LookaheadPassDelegate0.B, 0);
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate$LookaheadPassDelegate0.B).get_children$ui_release();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            while(true) {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate1 = ((LayoutNode)arr_object[v]).getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate1);
                layoutNodeLayoutDelegate$LookaheadPassDelegate1.h = layoutNodeLayoutDelegate$LookaheadPassDelegate1.i;
                layoutNodeLayoutDelegate$LookaheadPassDelegate1.i = 0x7FFFFFFF;
                if(layoutNodeLayoutDelegate$LookaheadPassDelegate1.j == LayoutNode.UsageByParent.InLayoutBlock) {
                    layoutNodeLayoutDelegate$LookaheadPassDelegate1.j = LayoutNode.UsageByParent.NotUsed;
                }
                ++v;
                if(v >= v1) {
                    break;
                }
            }
        }
    }

    @Override  // androidx.compose.ui.layout.N0
    public final void c(long v, float f, l l0) {
        this.j(v, f, l0, null);
    }

    @Override  // androidx.compose.ui.node.a
    public Map calculateAlignmentLines() {
        if(!this.k) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
            if(layoutNodeLayoutDelegate0.getLayoutState$ui_release() == LayoutNode.LayoutState.LookaheadMeasuring) {
                this.getAlignmentLines().setUsedByModifierMeasurement$ui_release(true);
                if(this.getAlignmentLines().getDirty$ui_release()) {
                    layoutNodeLayoutDelegate0.markLookaheadLayoutPending$ui_release();
                }
            }
            else {
                this.getAlignmentLines().setUsedByModifierLayout$ui_release(true);
            }
        }
        k0 k00 = this.getInnerCoordinator().getLookaheadDelegate();
        if(k00 != null) {
            k00.setPlacingForAlignment$ui_release(true);
        }
        this.layoutChildren();
        k0 k01 = this.getInnerCoordinator().getLookaheadDelegate();
        if(k01 != null) {
            k01.setPlacingForAlignment$ui_release(false);
        }
        return this.getAlignmentLines().getLastCalculation();
    }

    @Override  // androidx.compose.ui.layout.N0
    public final void d(long v, float f, GraphicsLayer graphicsLayer0) {
        this.j(v, f, null, graphicsLayer0);
    }

    @Override  // androidx.compose.ui.node.a
    public void forEachChildAlignmentLinesOwner(l l0) {
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                a a0 = ((LayoutNode)arr_object[v1]).getLayoutDelegate$ui_release().getLookaheadAlignmentLinesOwner$ui_release();
                A.checkNotNull(a0);
                l0.invoke(a0);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void g() {
        this.setPlaced(true);
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(!this.isPlaced() && layoutNodeLayoutDelegate0.getLookaheadMeasurePending$ui_release()) {
            LayoutNode.requestLookaheadRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), true, false, false, 6, null);
        }
        e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNode0.getLookaheadPassDelegate$ui_release();
                if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 == null) {
                    break;
                }
                if(layoutNodeLayoutDelegate$LookaheadPassDelegate0.i != 0x7FFFFFFF) {
                    layoutNodeLayoutDelegate$LookaheadPassDelegate0.g();
                    layoutNode0.rescheduleRemeasureOrRelayout$ui_release(layoutNode0);
                }
                ++v1;
                if(v1 >= v) {
                    return;
                }
            }
            throw new IllegalArgumentException("Error: Child node\'s lookahead pass delegate cannot be null when in a lookahead scope.");
        }
    }

    @Override  // androidx.compose.ui.layout.N0
    public int get(b b0) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        LayoutNode.LayoutState layoutNode$LayoutState0 = null;
        if((layoutNode0 == null ? null : layoutNode0.getLayoutState$ui_release()) == LayoutNode.LayoutState.LookaheadMeasuring) {
            this.getAlignmentLines().setUsedDuringParentMeasurement$ui_release(true);
        }
        else {
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
            if(layoutNode1 != null) {
                layoutNode$LayoutState0 = layoutNode1.getLayoutState$ui_release();
            }
            if(layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadLayingOut) {
                this.getAlignmentLines().setUsedDuringParentLayout$ui_release(true);
            }
        }
        this.k = true;
        k0 k00 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        int v = k00.get(b0);
        this.k = false;
        return v;
    }

    @Override  // androidx.compose.ui.node.a
    public AlignmentLines getAlignmentLines() {
        return this.t;
    }

    public final List getChildDelegates$ui_release() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getChildren$ui_release();
        e e0 = this.u;
        if(!this.v) {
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
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNode1.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                    e0.add(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                }
                else {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate1 = layoutNode1.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate1);
                    e0.set(v1, layoutNodeLayoutDelegate$LookaheadPassDelegate1);
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        e0.removeRange(layoutNode0.getChildren$ui_release().size(), e0.getSize());
        this.v = false;
        return e0.asMutableList();
    }

    public final boolean getChildDelegatesDirty$ui_release() {
        return this.v;
    }

    public final boolean getDuringAlignmentLinesQuery$ui_release() {
        return this.k;
    }

    @Override  // androidx.compose.ui.node.a
    public NodeCoordinator getInnerCoordinator() {
        return LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getInnerCoordinator$ui_release();
    }

    public final c getLastConstraints-DWUhwKw() {
        return this.n;
    }

    public final GraphicsLayer getLastExplicitLayer$ui_release() {
        return this.r;
    }

    public final l getLastLayerBlock$ui_release() {
        return this.q;
    }

    public final long getLastPosition-nOcc-ac$ui_release() {
        return this.o;
    }

    public final float getLastZIndex$ui_release() {
        return this.p;
    }

    public final boolean getLayingOutChildren() {
        return this.w;
    }

    public final LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
        return this.B.getMeasurePassDelegate$ui_release();
    }

    public final LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
        return this.j;
    }

    @Override  // androidx.compose.ui.layout.N0
    public int getMeasuredHeight() {
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.getMeasuredHeight();
    }

    @Override  // androidx.compose.ui.layout.N0
    public int getMeasuredWidth() {
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.getMeasuredWidth();
    }

    @Override  // androidx.compose.ui.node.a
    public a getParentAlignmentLinesOwner() {
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getParent$ui_release();
        if(layoutNode0 != null) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0.getLayoutDelegate$ui_release();
            return layoutNodeLayoutDelegate0 == null ? null : layoutNodeLayoutDelegate0.getLookaheadAlignmentLinesOwner$ui_release();
        }
        return null;
    }

    @Override  // androidx.compose.ui.layout.N0, androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public Object getParentData() {
        return this.y;
    }

    public final int getPlaceOrder$ui_release() {
        return this.i;
    }

    public final boolean getPlacedOnce$ui_release() {
        return this.l;
    }

    public final void h() {
        if(this.isPlaced()) {
            int v = 0;
            this.setPlaced(false);
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).get_children$ui_release();
            int v1 = e0.getSize();
            if(v1 > 0) {
                Object[] arr_object = e0.getContent();
                while(true) {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = ((LayoutNode)arr_object[v]).getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                    layoutNodeLayoutDelegate$LookaheadPassDelegate0.h();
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
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        LayoutNode.requestLookaheadRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, false, false, 7, null);
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        if(layoutNode0 != null && LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getIntrinsicsUsageByParent$ui_release() == LayoutNode.UsageByParent.NotUsed) {
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
            switch(b0.$EnumSwitchMapping$0[layoutNode0.getLayoutState$ui_release().ordinal()]) {
                case 2: {
                    layoutNode$UsageByParent0 = LayoutNode.UsageByParent.InMeasureBlock;
                    break;
                }
                case 3: {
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
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getParent$ui_release();
        LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getIntrinsicsUsageByParent$ui_release();
        if(layoutNode0 != null && layoutNode$UsageByParent0 != LayoutNode.UsageByParent.NotUsed) {
            do {
                layoutNode1 = layoutNode0;
                if(layoutNode1.getIntrinsicsUsageByParent$ui_release() != layoutNode$UsageByParent0) {
                    break;
                }
                layoutNode0 = layoutNode1.getParent$ui_release();
            }
            while(layoutNode0 != null);
            switch(b0.$EnumSwitchMapping$1[layoutNode$UsageByParent0.ordinal()]) {
                case 1: {
                    if(layoutNode1.getLookaheadRoot$ui_release() != null) {
                        LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode1, z, false, false, 6, null);
                        return;
                    }
                    LayoutNode.requestRemeasure$ui_release$default(layoutNode1, z, false, false, 6, null);
                    break;
                }
                case 2: {
                    if(layoutNode1.getLookaheadRoot$ui_release() != null) {
                        layoutNode1.requestLookaheadRelayout$ui_release(z);
                        return;
                    }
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
        this.x = true;
    }

    @Override  // androidx.compose.ui.node.a
    public boolean isPlaced() {
        return this.s;
    }

    @Override  // androidx.compose.ui.node.s0
    public boolean isPlacedUnderMotionFrameOfReference() {
        return this.z;
    }

    public final void j(long v, float f, l l0, GraphicsLayer graphicsLayer0) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).isDeactivated()) {
            W.a.throwIllegalArgumentException("place is called on a deactivated node");
        }
        LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.LookaheadLayingOut);
        this.l = true;
        this.A = false;
        if(!u.equals-impl0(v, this.o)) {
            if(layoutNodeLayoutDelegate0.getLookaheadCoordinatesAccessedDuringModifierPlacement() || layoutNodeLayoutDelegate0.getLookaheadCoordinatesAccessedDuringPlacement()) {
                LayoutNodeLayoutDelegate.access$setLookaheadLayoutPending$p(layoutNodeLayoutDelegate0, true);
            }
            this.notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
        }
        X0 x00 = a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0));
        if(layoutNodeLayoutDelegate0.getLookaheadLayoutPending$ui_release() || !this.isPlaced()) {
            layoutNodeLayoutDelegate0.setLookaheadCoordinatesAccessedDuringModifierPlacement(false);
            this.getAlignmentLines().setUsedByModifierLayout$ui_release(false);
            OwnerSnapshotObserver.observeLayoutModifierSnapshotReads$ui_release$default(((AndroidComposeView)x00).getSnapshotObserver(), LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, new LayoutNodeLayoutDelegate.LookaheadPassDelegate.placeSelf.2(layoutNodeLayoutDelegate0, ((AndroidComposeView)x00), v), 2, null);
        }
        else {
            k0 k00 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
            A.checkNotNull(k00);
            k00.placeSelfApparentToRealOffset--gyyYBs$ui_release(v);
            this.onNodePlaced$ui_release();
        }
        this.o = v;
        this.p = f;
        this.q = l0;
        this.r = graphicsLayer0;
        LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.Idle);
    }

    @Override  // androidx.compose.ui.node.a
    public void layoutChildren() {
        this.w = true;
        this.getAlignmentLines().recalculateQueryOwner();
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(layoutNodeLayoutDelegate0.getLookaheadLayoutPending$ui_release()) {
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                    if(layoutNode0.getLookaheadMeasurePending$ui_release() && layoutNode0.getMeasuredByParentInLookahead$ui_release() == LayoutNode.UsageByParent.InMeasureBlock) {
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNode0.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                        A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                        c c0 = layoutNode0.getLayoutDelegate$ui_release().getLastLookaheadConstraints-DWUhwKw();
                        A.checkNotNull(c0);
                        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0.remeasure-BRTryo0(c0.unbox-impl())) {
                            LayoutNode.requestLookaheadRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, false, false, 7, null);
                        }
                    }
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
        k0 k00 = this.getInnerCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        if(LayoutNodeLayoutDelegate.access$getLookaheadLayoutPendingForAlignment$p(layoutNodeLayoutDelegate0) || !this.k && !k00.isPlacingForAlignment$ui_release() && layoutNodeLayoutDelegate0.getLookaheadLayoutPending$ui_release()) {
            LayoutNodeLayoutDelegate.access$setLookaheadLayoutPending$p(layoutNodeLayoutDelegate0, false);
            LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, LayoutNode.LayoutState.LookaheadLayingOut);
            X0 x00 = a0.requireOwner(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0));
            layoutNodeLayoutDelegate0.setLookaheadCoordinatesAccessedDuringPlacement(false);
            OwnerSnapshotObserver.observeLayoutSnapshotReads$ui_release$default(((AndroidComposeView)x00).getSnapshotObserver(), LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), false, new U7.a(k00, layoutNodeLayoutDelegate0) {
                final k0 $lookaheadDelegate;

                {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate.this = layoutNodeLayoutDelegate$LookaheadPassDelegate0;
                    this.$lookaheadDelegate = k00;
                    LayoutNodeLayoutDelegate.this = layoutNodeLayoutDelegate0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate.access$clearPlaceOrder(LayoutNodeLayoutDelegate.LookaheadPassDelegate.this);
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate.this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1.INSTANCE);
                    k0 k00 = LayoutNodeLayoutDelegate.LookaheadPassDelegate.this.getInnerCoordinator().getLookaheadDelegate();
                    if(k00 != null) {
                        boolean z = k00.isPlacingForAlignment$ui_release();
                        List list0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(LayoutNodeLayoutDelegate.this).getChildren$ui_release();
                        int v = list0.size();
                        for(int v1 = 0; v1 < v; ++v1) {
                            k0 k01 = ((LayoutNode)list0.get(v1)).getOuterCoordinator$ui_release().getLookaheadDelegate();
                            if(k01 != null) {
                                k01.setPlacingForAlignment$ui_release(z);
                            }
                        }
                    }
                    this.$lookaheadDelegate.getMeasureResult$ui_release().placeChildren();
                    k0 k02 = LayoutNodeLayoutDelegate.LookaheadPassDelegate.this.getInnerCoordinator().getLookaheadDelegate();
                    if(k02 != null) {
                        k02.isPlacingForAlignment$ui_release();
                        List list1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(LayoutNodeLayoutDelegate.this).getChildren$ui_release();
                        int v2 = list1.size();
                        for(int v3 = 0; v3 < v2; ++v3) {
                            k0 k03 = ((LayoutNode)list1.get(v3)).getOuterCoordinator$ui_release().getLookaheadDelegate();
                            if(k03 != null) {
                                k03.setPlacingForAlignment$ui_release(false);
                            }
                        }
                    }
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate.access$checkChildrenPlaceOrderForUpdates(LayoutNodeLayoutDelegate.LookaheadPassDelegate.this);
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate.this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4.INSTANCE);

                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "child", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1 extends Lambda implements l {
                        public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1 INSTANCE;

                        static {
                            androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1();
                        }

                        public androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.1() {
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


                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "child", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4 extends Lambda implements l {
                        public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4 INSTANCE;

                        static {
                            androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4();
                        }

                        public androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.layoutChildren.1.4() {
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
            }, 2, null);
            LayoutNodeLayoutDelegate.access$setLayoutState$p(layoutNodeLayoutDelegate0, layoutNodeLayoutDelegate0.getLayoutState$ui_release());
            if(layoutNodeLayoutDelegate0.getLookaheadCoordinatesAccessedDuringPlacement() && k00.isPlacingForAlignment$ui_release()) {
                this.requestLayout();
            }
            LayoutNodeLayoutDelegate.access$setLookaheadLayoutPendingForAlignment$p(layoutNodeLayoutDelegate0, false);
        }
        if(this.getAlignmentLines().getUsedDuringParentLayout$ui_release()) {
            this.getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(true);
        }
        if(this.getAlignmentLines().getDirty$ui_release() && this.getAlignmentLines().getRequired$ui_release()) {
            this.getAlignmentLines().recalculate();
        }
        this.w = false;
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int maxIntrinsicHeight(int v) {
        this.i();
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int maxIntrinsicWidth(int v) {
        this.i();
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public N0 measure-BRTryo0(long v) {
        LayoutNode.UsageByParent layoutNode$UsageByParent0;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        LayoutNode.LayoutState layoutNode$LayoutState0 = null;
        if((layoutNode0 == null ? null : layoutNode0.getLayoutState$ui_release()) == LayoutNode.LayoutState.LookaheadMeasuring) {
            LayoutNodeLayoutDelegate.access$setDetachedFromParentLookaheadPass$p(layoutNodeLayoutDelegate0, false);
        }
        else {
            LayoutNode layoutNode1 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
            if(layoutNode1 != null) {
                layoutNode$LayoutState0 = layoutNode1.getLayoutState$ui_release();
            }
            if(layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadLayingOut) {
                LayoutNodeLayoutDelegate.access$setDetachedFromParentLookaheadPass$p(layoutNodeLayoutDelegate0, false);
            }
        }
        LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0);
        LayoutNode layoutNode3 = layoutNode2.getParent$ui_release();
        if(layoutNode3 == null) {
            this.j = LayoutNode.UsageByParent.NotUsed;
        }
        else {
            if(this.j != LayoutNode.UsageByParent.NotUsed && !layoutNode2.getCanMultiMeasure$ui_release()) {
                W.a.throwIllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            switch(b0.$EnumSwitchMapping$0[layoutNode3.getLayoutState$ui_release().ordinal()]) {
                case 1: 
                case 2: {
                    layoutNode$UsageByParent0 = LayoutNode.UsageByParent.InMeasureBlock;
                    break;
                }
                case 3: 
                case 4: {
                    layoutNode$UsageByParent0 = LayoutNode.UsageByParent.InLayoutBlock;
                    break;
                }
                default: {
                    throw new IllegalStateException("Measurable could be only measured from the parent\'s measure or layout block. Parents state is " + layoutNode3.getLayoutState$ui_release());
                }
            }
            this.j = layoutNode$UsageByParent0;
        }
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getIntrinsicsUsageByParent$ui_release() == LayoutNode.UsageByParent.NotUsed) {
            LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).clearSubtreeIntrinsicsUsage$ui_release();
        }
        this.remeasure-BRTryo0(v);
        return this;
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int minIntrinsicHeight(int v) {
        this.i();
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0, androidx.compose.ui.node.a
    public int minIntrinsicWidth(int v) {
        this.i();
        k0 k00 = this.B.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k00);
        return k00.minIntrinsicWidth(v);
    }

    public final void notifyChildrenUsingLookaheadCoordinatesWhilePlacing() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(layoutNodeLayoutDelegate0.getChildrenAccessingLookaheadCoordinatesDuringPlacement() > 0) {
            e e0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).get_children$ui_release();
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate1 = layoutNode0.getLayoutDelegate$ui_release();
                    if((layoutNodeLayoutDelegate1.getLookaheadCoordinatesAccessedDuringPlacement() || layoutNodeLayoutDelegate1.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutNodeLayoutDelegate1.getLookaheadLayoutPending$ui_release()) {
                        LayoutNode.requestLookaheadRelayout$ui_release$default(layoutNode0, false, 1, null);
                    }
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNodeLayoutDelegate1.getLookaheadPassDelegate$ui_release();
                    if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                        layoutNodeLayoutDelegate$LookaheadPassDelegate0.notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
                    }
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
        this.setPlaced(false);
    }

    public final void onNodePlaced$ui_release() {
        this.A = true;
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getParent$ui_release();
        if(!this.isPlaced()) {
            this.g();
            if(this.g && layoutNode0 != null) {
                LayoutNode.requestLookaheadRelayout$ui_release$default(layoutNode0, false, 1, null);
            }
        }
        if(layoutNode0 == null) {
            this.i = 0;
        }
        else if(!this.g && (layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LayingOut || layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LookaheadLayingOut)) {
            if(this.i != 0x7FFFFFFF) {
                W.a.throwIllegalStateException("Place was called on a node which was placed already");
            }
            this.i = LayoutNodeLayoutDelegate.access$getNextChildLookaheadPlaceOrder$p(layoutNode0.getLayoutDelegate$ui_release());
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0.getLayoutDelegate$ui_release();
            LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(layoutNodeLayoutDelegate0, LayoutNodeLayoutDelegate.access$getNextChildLookaheadPlaceOrder$p(layoutNodeLayoutDelegate0) + 1);
        }
        this.layoutChildren();
    }

    public final boolean remeasure-BRTryo0(long v) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).isDeactivated()) {
            W.a.throwIllegalArgumentException("measure is called on a deactivated node");
        }
        LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getParent$ui_release();
        LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).setCanMultiMeasure$ui_release(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getCanMultiMeasure$ui_release() || layoutNode0 != null && layoutNode0.getCanMultiMeasure$ui_release());
        if(!LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getLookaheadMeasurePending$ui_release() && (this.n == null ? false : c.equals-impl0(this.n.unbox-impl(), v))) {
            X0 x00 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).getOwner$ui_release();
            if(x00 != null) {
                ((AndroidComposeView)x00).forceMeasureTheSubtree(LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0), true);
            }
            LayoutNodeLayoutDelegate.access$getLayoutNode$p(layoutNodeLayoutDelegate0).resetSubtreeIntrinsicsUsage$ui_release();
            return false;
        }
        this.n = c.box-impl(v);
        this.f(v);
        this.getAlignmentLines().setUsedByModifierMeasurement$ui_release(false);
        this.forEachChildAlignmentLinesOwner(androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2.INSTANCE);
        long v1 = this.m ? this.d : B.IntSize(0x80000000, 0x80000000);
        this.m = true;
        k0 k00 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
        if(k00 == null) {
            W.a.throwIllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
        }
        LayoutNodeLayoutDelegate.access$performLookaheadMeasure-BRTryo0(layoutNodeLayoutDelegate0, v);
        this.e(B.IntSize(k00.getWidth(), k00.getHeight()));
        return g0.A.getWidth-impl(v1) != k00.getWidth() || g0.A.getHeight-impl(v1) != k00.getHeight();

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/a;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/a;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2 extends Lambda implements l {
            public static final androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2 INSTANCE;

            static {
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2.INSTANCE = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2();
            }

            public androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.remeasure.2() {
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
            if(!this.l) {
                W.a.throwIllegalStateException("replace() called on item that was not placed");
            }
            this.A = false;
            this.j(this.o, 0.0f, this.q, this.r);
            if(this.isPlaced() && !this.A) {
                LayoutNode layoutNode0 = LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B).getParent$ui_release();
                if(layoutNode0 != null) {
                    LayoutNode.requestLookaheadRelayout$ui_release$default(layoutNode0, false, 1, null);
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
        LayoutNode.requestLookaheadRelayout$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B), false, 1, null);
    }

    @Override  // androidx.compose.ui.node.a
    public void requestMeasure() {
        LayoutNode.requestLookaheadRemeasure$ui_release$default(LayoutNodeLayoutDelegate.access$getLayoutNode$p(this.B), false, false, false, 7, null);
    }

    public final void setChildDelegatesDirty$ui_release(boolean z) {
        this.v = z;
    }

    public final void setDuringAlignmentLinesQuery$ui_release(boolean z) {
        this.k = z;
    }

    public final void setMeasuredByParent$ui_release(LayoutNode.UsageByParent layoutNode$UsageByParent0) {
        this.j = layoutNode$UsageByParent0;
    }

    public final void setPlaceOrder$ui_release(int v) {
        this.i = v;
    }

    public void setPlaced(boolean z) {
        this.s = z;
    }

    public final void setPlacedOnce$ui_release(boolean z) {
        this.l = z;
    }

    @Override  // androidx.compose.ui.node.s0
    public void setPlacedUnderMotionFrameOfReference(boolean z) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        k0 k00 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
        if(!A.areEqual(Boolean.valueOf(z), (k00 == null ? null : Boolean.valueOf(k00.isPlacedUnderMotionFrameOfReference())))) {
            k0 k01 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
            if(k01 != null) {
                k01.setPlacedUnderMotionFrameOfReference(z);
            }
        }
        this.z = z;
    }

    public final boolean updateParentData() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.B;
        if(this.getParentData() == null) {
            k0 k00 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
            A.checkNotNull(k00);
            if(k00.getParentData() == null) {
                return false;
            }
        }
        if(!this.x) {
            return false;
        }
        this.x = false;
        k0 k01 = layoutNodeLayoutDelegate0.getOuterCoordinator().getLookaheadDelegate();
        A.checkNotNull(k01);
        this.y = k01.getParentData();
        return true;
    }
}

