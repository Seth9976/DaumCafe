package androidx.compose.ui.node;

import U7.a;
import androidx.compose.ui.platform.AndroidComposeView;
import g0.c;
import g0.d;
import kotlin.L;

public final class LayoutNodeLayoutDelegate {
    public static final int $stable = 8;
    public final LayoutNode a;
    public boolean b;
    public LayoutNode.LayoutState c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;
    public final LayoutNodeLayoutDelegate.MeasurePassDelegate r;
    public LayoutNodeLayoutDelegate.LookaheadPassDelegate s;
    public long t;
    public final a u;

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode0) {
        super();
        this.a = layoutNode0;
        this.c = LayoutNode.LayoutState.Idle;
        this.r = new LayoutNodeLayoutDelegate.MeasurePassDelegate(this);
        this.t = d.Constraints$default(0, 0, 0, 0, 15, null);
        this.u = new a() {
            {
                LayoutNodeLayoutDelegate.this = layoutNodeLayoutDelegate0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                LayoutNodeLayoutDelegate.this.getOuterCoordinator().measure-BRTryo0(LayoutNodeLayoutDelegate.access$getPerformMeasureConstraints$p(LayoutNodeLayoutDelegate.this));
            }
        };
    }

    public static final LayoutNode access$getLayoutNode$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.a;
    }

    public static final boolean access$getLayoutPendingForAlignment$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.f;
    }

    public static final boolean access$getLookaheadLayoutPendingForAlignment$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.i;
    }

    public static final int access$getNextChildLookaheadPlaceOrder$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.j;
    }

    public static final int access$getNextChildPlaceOrder$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.k;
    }

    public static final long access$getPerformMeasureConstraints$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0) {
        return layoutNodeLayoutDelegate0.t;
    }

    public static final void access$performLookaheadMeasure-BRTryo0(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, long v) {
        layoutNodeLayoutDelegate0.getClass();
        layoutNodeLayoutDelegate0.c = LayoutNode.LayoutState.LookaheadMeasuring;
        layoutNodeLayoutDelegate0.g = false;
        OwnerSnapshotObserver ownerSnapshotObserver0 = ((AndroidComposeView)a0.requireOwner(layoutNodeLayoutDelegate0.a)).getSnapshotObserver();
        LayoutNodeLayoutDelegate.performLookaheadMeasure.1 layoutNodeLayoutDelegate$performLookaheadMeasure$10 = new LayoutNodeLayoutDelegate.performLookaheadMeasure.1(layoutNodeLayoutDelegate0, v);
        OwnerSnapshotObserver.observeMeasureSnapshotReads$ui_release$default(ownerSnapshotObserver0, layoutNodeLayoutDelegate0.a, false, layoutNodeLayoutDelegate$performLookaheadMeasure$10, 2, null);
        layoutNodeLayoutDelegate0.markLookaheadLayoutPending$ui_release();
        if(d0.isOutMostLookaheadRoot(layoutNodeLayoutDelegate0.a)) {
            layoutNodeLayoutDelegate0.markLayoutPending$ui_release();
        }
        else {
            layoutNodeLayoutDelegate0.markMeasurePending$ui_release();
        }
        layoutNodeLayoutDelegate0.c = LayoutNode.LayoutState.Idle;
    }

    public static final void access$performMeasure-BRTryo0(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, long v) {
        LayoutNode.LayoutState layoutNode$LayoutState0 = LayoutNode.LayoutState.Idle;
        if(layoutNodeLayoutDelegate0.c != layoutNode$LayoutState0) {
            W.a.throwIllegalStateException("layout state is not idle before measure starts");
        }
        layoutNodeLayoutDelegate0.c = LayoutNode.LayoutState.Measuring;
        layoutNodeLayoutDelegate0.d = false;
        layoutNodeLayoutDelegate0.t = v;
        ((AndroidComposeView)a0.requireOwner(layoutNodeLayoutDelegate0.a)).getSnapshotObserver().observeMeasureSnapshotReads$ui_release(layoutNodeLayoutDelegate0.a, false, layoutNodeLayoutDelegate0.u);
        if(layoutNodeLayoutDelegate0.c == LayoutNode.LayoutState.Measuring) {
            layoutNodeLayoutDelegate0.markLayoutPending$ui_release();
            layoutNodeLayoutDelegate0.c = layoutNode$LayoutState0;
        }
    }

    public static final void access$setDetachedFromParentLookaheadPass$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, boolean z) {
        layoutNodeLayoutDelegate0.b = z;
    }

    public static final void access$setLayoutPending$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, boolean z) {
        layoutNodeLayoutDelegate0.e = z;
    }

    public static final void access$setLayoutPendingForAlignment$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, boolean z) {
        layoutNodeLayoutDelegate0.f = z;
    }

    public static final void access$setLayoutState$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, LayoutNode.LayoutState layoutNode$LayoutState0) {
        layoutNodeLayoutDelegate0.c = layoutNode$LayoutState0;
    }

    public static final void access$setLookaheadLayoutPending$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, boolean z) {
        layoutNodeLayoutDelegate0.h = z;
    }

    public static final void access$setLookaheadLayoutPendingForAlignment$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, boolean z) {
        layoutNodeLayoutDelegate0.i = z;
    }

    public static final void access$setNextChildLookaheadPlaceOrder$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, int v) {
        layoutNodeLayoutDelegate0.j = v;
    }

    public static final void access$setNextChildPlaceOrder$p(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0, int v) {
        layoutNodeLayoutDelegate0.k = v;
    }

    public final void ensureLookaheadDelegateCreated$ui_release() {
        if(this.s == null) {
            this.s = new LayoutNodeLayoutDelegate.LookaheadPassDelegate(this);
        }
    }

    public final androidx.compose.ui.node.a getAlignmentLinesOwner$ui_release() {
        return this.r;
    }

    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.n;
    }

    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.q;
    }

    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.m;
    }

    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.l;
    }

    public final boolean getDetachedFromParentLookaheadPass$ui_release() {
        return this.b;
    }

    public final int getHeight$ui_release() {
        return this.r.getHeight();
    }

    public final c getLastConstraints-DWUhwKw() {
        return this.r.getLastConstraints-DWUhwKw();
    }

    public final c getLastLookaheadConstraints-DWUhwKw() {
        return this.s == null ? null : this.s.getLastConstraints-DWUhwKw();
    }

    public final boolean getLayoutPending$ui_release() {
        return this.e;
    }

    public final LayoutNode.LayoutState getLayoutState$ui_release() {
        return this.c;
    }

    public final androidx.compose.ui.node.a getLookaheadAlignmentLinesOwner$ui_release() {
        return this.s;
    }

    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.p;
    }

    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.o;
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
        return this.h;
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
        return this.g;
    }

    public final LayoutNodeLayoutDelegate.LookaheadPassDelegate getLookaheadPassDelegate$ui_release() {
        return this.s;
    }

    public final LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
        return this.r;
    }

    public final boolean getMeasurePending$ui_release() {
        return this.d;
    }

    public final NodeCoordinator getOuterCoordinator() {
        return this.a.getNodes$ui_release().getOuterCoordinator$ui_release();
    }

    public final int getWidth$ui_release() {
        return this.r.getWidth();
    }

    public final void invalidateParentData() {
        this.r.invalidateParentData();
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.s;
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
            layoutNodeLayoutDelegate$LookaheadPassDelegate0.invalidateParentData();
        }
    }

    public final void markChildrenDirty() {
        this.r.setChildDelegatesDirty$ui_release(true);
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.s;
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
            layoutNodeLayoutDelegate$LookaheadPassDelegate0.setChildDelegatesDirty$ui_release(true);
        }
    }

    public final void markLayoutPending$ui_release() {
        this.e = true;
        this.f = true;
    }

    public final void markLookaheadLayoutPending$ui_release() {
        this.h = true;
        this.i = true;
    }

    public final void markLookaheadMeasurePending$ui_release() {
        this.g = true;
    }

    public final void markMeasurePending$ui_release() {
        this.d = true;
    }

    public final void onCoordinatesUsed() {
        LayoutNode.LayoutState layoutNode$LayoutState0 = this.a.getLayoutState$ui_release();
        if(layoutNode$LayoutState0 == LayoutNode.LayoutState.LayingOut || layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadLayingOut) {
            if(this.r.getLayingOutChildren()) {
                this.setCoordinatesAccessedDuringPlacement(true);
            }
            else {
                this.setCoordinatesAccessedDuringModifierPlacement(true);
            }
        }
        if(layoutNode$LayoutState0 == LayoutNode.LayoutState.LookaheadLayingOut) {
            if(this.s != null && this.s.getLayingOutChildren()) {
                this.setLookaheadCoordinatesAccessedDuringPlacement(true);
                return;
            }
            this.setLookaheadCoordinatesAccessedDuringModifierPlacement(true);
        }
    }

    public final void resetAlignmentLines() {
        this.r.getAlignmentLines().reset$ui_release();
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.s;
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
            AlignmentLines alignmentLines0 = layoutNodeLayoutDelegate$LookaheadPassDelegate0.getAlignmentLines();
            if(alignmentLines0 != null) {
                alignmentLines0.reset$ui_release();
            }
        }
    }

    public final void setChildrenAccessingCoordinatesDuringPlacement(int v) {
        int v1 = this.n;
        this.n = v;
        if((v1 == 0 ? 1 : 0) != (v == 0 ? 1 : 0)) {
            LayoutNode layoutNode0 = this.a.getParent$ui_release();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0 == null ? null : layoutNode0.getLayoutDelegate$ui_release();
            if(layoutNodeLayoutDelegate0 != null) {
                if(v == 0) {
                    layoutNodeLayoutDelegate0.setChildrenAccessingCoordinatesDuringPlacement(layoutNodeLayoutDelegate0.n - 1);
                    return;
                }
                layoutNodeLayoutDelegate0.setChildrenAccessingCoordinatesDuringPlacement(layoutNodeLayoutDelegate0.n + 1);
            }
        }
    }

    public final void setChildrenAccessingLookaheadCoordinatesDuringPlacement(int v) {
        int v1 = this.q;
        this.q = v;
        if((v1 == 0 ? 1 : 0) != (v == 0 ? 1 : 0)) {
            LayoutNode layoutNode0 = this.a.getParent$ui_release();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0 == null ? null : layoutNode0.getLayoutDelegate$ui_release();
            if(layoutNodeLayoutDelegate0 != null) {
                if(v == 0) {
                    layoutNodeLayoutDelegate0.setChildrenAccessingLookaheadCoordinatesDuringPlacement(layoutNodeLayoutDelegate0.q - 1);
                    return;
                }
                layoutNodeLayoutDelegate0.setChildrenAccessingLookaheadCoordinatesDuringPlacement(layoutNodeLayoutDelegate0.q + 1);
            }
        }
    }

    public final void setCoordinatesAccessedDuringModifierPlacement(boolean z) {
        if(this.m != z) {
            this.m = z;
            if(z && !this.l) {
                this.setChildrenAccessingCoordinatesDuringPlacement(this.n + 1);
                return;
            }
            if(!z && !this.l) {
                this.setChildrenAccessingCoordinatesDuringPlacement(this.n - 1);
            }
        }
    }

    public final void setCoordinatesAccessedDuringPlacement(boolean z) {
        if(this.l != z) {
            this.l = z;
            if(z && !this.m) {
                this.setChildrenAccessingCoordinatesDuringPlacement(this.n + 1);
                return;
            }
            if(!z && !this.m) {
                this.setChildrenAccessingCoordinatesDuringPlacement(this.n - 1);
            }
        }
    }

    public final void setLookaheadCoordinatesAccessedDuringModifierPlacement(boolean z) {
        if(this.p != z) {
            this.p = z;
            if(z && !this.o) {
                this.setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q + 1);
                return;
            }
            if(!z && !this.o) {
                this.setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q - 1);
            }
        }
    }

    public final void setLookaheadCoordinatesAccessedDuringPlacement(boolean z) {
        if(this.o != z) {
            this.o = z;
            if(z && !this.p) {
                this.setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q + 1);
                return;
            }
            if(!z && !this.p) {
                this.setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q - 1);
            }
        }
    }

    public final void updateParentData() {
        boolean z = this.r.updateParentData();
        LayoutNode layoutNode0 = this.a;
        if(z) {
            LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
            if(layoutNode1 != null) {
                LayoutNode.requestRemeasure$ui_release$default(layoutNode1, false, false, false, 7, null);
            }
        }
        if(this.s != null && this.s.updateParentData()) {
            if(d0.isOutMostLookaheadRoot(layoutNode0)) {
                LayoutNode layoutNode2 = layoutNode0.getParent$ui_release();
                if(layoutNode2 != null) {
                    LayoutNode.requestRemeasure$ui_release$default(layoutNode2, false, false, false, 7, null);
                }
            }
            else {
                LayoutNode layoutNode3 = layoutNode0.getParent$ui_release();
                if(layoutNode3 != null) {
                    LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode3, false, false, false, 7, null);
                }
            }
        }
    }
}

