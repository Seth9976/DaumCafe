package androidx.compose.ui.node;

import U7.l;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.o0;
import g0.o;
import java.util.Map;

public final class z extends k0 {
    public z(A a0) {
        super(a0);
    }

    @Override  // androidx.compose.ui.node.j0
    public int calculateAlignmentLine(b b0) {
        Integer integer0 = (Integer)this.getAlignmentLinesOwner().calculateAlignmentLines().get(b0);
        int v = integer0 == null ? 0x80000000 : ((int)integer0);
        this.t.put(b0, v);
        return v;
    }

    @Override  // androidx.compose.ui.node.k0
    public final void k() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLayoutNode().getLookaheadPassDelegate$ui_release();
        kotlin.jvm.internal.A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
        layoutNodeLayoutDelegate$LookaheadPassDelegate0.onNodePlaced$ui_release();
    }

    @Override  // androidx.compose.ui.node.k0
    public o0 layout(int v, int v1, Map map0, l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.node.k0
    public int maxIntrinsicHeight(int v) {
        return this.getLayoutNode().maxLookaheadIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int maxIntrinsicWidth(int v) {
        return this.getLayoutNode().maxLookaheadIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public N0 measure-BRTryo0(long v) {
        this.f(v);
        e e0 = this.getLayoutNode().get_children$ui_release();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = ((LayoutNode)arr_object[v2]).getLookaheadPassDelegate$ui_release();
                kotlin.jvm.internal.A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                layoutNodeLayoutDelegate$LookaheadPassDelegate0.setMeasuredByParent$ui_release(LayoutNode.UsageByParent.NotUsed);
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        k0.access$set_measureResult(this, this.getLayoutNode().getMeasurePolicy().measure-3p2s80s(this, this.getLayoutNode().getChildLookaheadMeasurables$ui_release(), v));
        return this;
    }

    @Override  // androidx.compose.ui.node.k0
    public int minIntrinsicHeight(int v) {
        return this.getLayoutNode().minLookaheadIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int minIntrinsicWidth(int v) {
        return this.getLayoutNode().minLookaheadIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public O.l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.node.k0
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

