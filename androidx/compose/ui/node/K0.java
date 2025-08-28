package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.i0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.o;
import g0.u;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;

public abstract class k0 extends j0 implements m0 {
    public static final int $stable;
    public final NodeCoordinator o;
    public long p;
    public LinkedHashMap q;
    public final i0 r;
    public o0 s;
    public final LinkedHashMap t;

    public k0(NodeCoordinator nodeCoordinator0) {
        super();
        this.o = nodeCoordinator0;
        this.p = u.Companion.getZero-nOcc-ac();
        this.r = new i0(this);
        this.t = new LinkedHashMap();
    }

    public static final void access$set_measureResult(k0 k00, o0 o00) {
        L l0;
        k00.getClass();
        if(o00 == null) {
            l0 = null;
        }
        else {
            k00.e(B.IntSize(o00.getWidth(), o00.getHeight()));
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            k00.e(A.Companion.getZero-YbymL2g());
        }
        if(!kotlin.jvm.internal.A.areEqual(k00.s, o00) && o00 != null && ((k00.q != null && !k00.q.isEmpty() || !o00.getAlignmentLines().isEmpty()) && !kotlin.jvm.internal.A.areEqual(o00.getAlignmentLines(), k00.q))) {
            k00.getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            LinkedHashMap linkedHashMap0 = k00.q;
            if(linkedHashMap0 == null) {
                linkedHashMap0 = new LinkedHashMap();
                k00.q = linkedHashMap0;
            }
            linkedHashMap0.clear();
            linkedHashMap0.putAll(o00.getAlignmentLines());
        }
        k00.s = o00;
    }

    @Override  // androidx.compose.ui.layout.N0
    public final void c(long v, float f, l l0) {
        this.l(v);
        if(this.isShallowPlacing$ui_release()) {
            return;
        }
        this.k();
    }

    @Override  // androidx.compose.ui.node.j0
    public a getAlignmentLinesOwner() {
        a a0 = this.o.getLayoutNode().getLayoutDelegate$ui_release().getLookaheadAlignmentLinesOwner$ui_release();
        kotlin.jvm.internal.A.checkNotNull(a0);
        return a0;
    }

    public final int getCachedAlignmentLine$ui_release(b b0) {
        Integer integer0 = (Integer)this.t.get(b0);
        return integer0 == null ? 0x80000000 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.node.j0
    public j0 getChild() {
        NodeCoordinator nodeCoordinator0 = this.o.getWrapped$ui_release();
        return nodeCoordinator0 != null ? nodeCoordinator0.getLookaheadDelegate() : null;
    }

    public final long getConstraints-msEJaDk$ui_release() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.j0
    public N getCoordinates() {
        return this.r;
    }

    public final NodeCoordinator getCoordinator() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.j0
    public float getDensity() {
        return this.o.getDensity();
    }

    @Override  // androidx.compose.ui.node.j0
    public float getFontScale() {
        return this.o.getFontScale();
    }

    @Override  // androidx.compose.ui.node.j0
    public boolean getHasMeasureResult() {
        return this.s != null;
    }

    @Override  // androidx.compose.ui.node.j0
    public LayoutDirection getLayoutDirection() {
        return this.o.getLayoutDirection();
    }

    @Override  // androidx.compose.ui.node.j0
    public LayoutNode getLayoutNode() {
        return this.o.getLayoutNode();
    }

    public final i0 getLookaheadLayoutCoordinates() {
        return this.r;
    }

    @Override  // androidx.compose.ui.node.j0
    public o0 getMeasureResult$ui_release() {
        o0 o00 = this.s;
        if(o00 == null) {
            throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
        }
        return o00;
    }

    @Override  // androidx.compose.ui.node.j0
    public j0 getParent() {
        NodeCoordinator nodeCoordinator0 = this.o.getWrappedBy$ui_release();
        return nodeCoordinator0 != null ? nodeCoordinator0.getLookaheadDelegate() : null;
    }

    @Override  // androidx.compose.ui.node.j0, androidx.compose.ui.layout.m0
    public Object getParentData() {
        return this.o.getParentData();
    }

    @Override  // androidx.compose.ui.node.j0
    public long getPosition-nOcc-ac() {
        return this.p;
    }

    public final long getSize-YbymL2g$ui_release() {
        return B.IntSize(this.getWidth(), this.getHeight());
    }

    @Override  // androidx.compose.ui.node.j0
    public boolean isLookingAhead() {
        return true;
    }

    public void k() {
        this.getMeasureResult$ui_release().placeChildren();
    }

    public final void l(long v) {
        if(!u.equals-impl0(this.getPosition-nOcc-ac(), v)) {
            this.setPosition--gyyYBs(v);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLayoutNode().getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
            if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                layoutNodeLayoutDelegate$LookaheadPassDelegate0.notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
            }
            j0.i(this.o);
        }
        if(!this.isPlacingForAlignment$ui_release()) {
            this.captureRulers$ui_release(this.getMeasureResult$ui_release());
        }
    }

    @Override  // androidx.compose.ui.node.j0
    public o0 layout(int v, int v1, Map map0, l l0) {
        return super.layout(v, v1, map0, l0);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int maxIntrinsicHeight(int v) {
        NodeCoordinator nodeCoordinator0 = this.o.getWrapped$ui_release();
        kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0);
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        kotlin.jvm.internal.A.checkNotNull(k00);
        return k00.maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int maxIntrinsicWidth(int v) {
        NodeCoordinator nodeCoordinator0 = this.o.getWrapped$ui_release();
        kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0);
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        kotlin.jvm.internal.A.checkNotNull(k00);
        return k00.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public abstract N0 measure-BRTryo0(long arg1);

    @Override  // androidx.compose.ui.layout.m0
    public int minIntrinsicHeight(int v) {
        NodeCoordinator nodeCoordinator0 = this.o.getWrapped$ui_release();
        kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0);
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        kotlin.jvm.internal.A.checkNotNull(k00);
        return k00.minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int minIntrinsicWidth(int v) {
        NodeCoordinator nodeCoordinator0 = this.o.getWrapped$ui_release();
        kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0);
        k0 k00 = nodeCoordinator0.getLookaheadDelegate();
        kotlin.jvm.internal.A.checkNotNull(k00);
        return k00.minIntrinsicWidth(v);
    }

    public final N0 performingMeasure-K40F9xA(long v, U7.a a0) {
        this.f(v);
        k0.access$set_measureResult(this, ((o0)a0.invoke()));
        return this;
    }

    public final void placeSelfApparentToRealOffset--gyyYBs$ui_release(long v) {
        this.l(u.plus-qkQi6aY(v, this.f));
    }

    public final long positionIn-iSbpLlY$ui_release(k0 k00, boolean z) {
        long v = u.Companion.getZero-nOcc-ac();
        k0 k01 = this;
        while(!kotlin.jvm.internal.A.areEqual(k01, k00)) {
            if(!k01.isPlacedUnderMotionFrameOfReference() || !z) {
                v = u.plus-qkQi6aY(v, k01.getPosition-nOcc-ac());
            }
            NodeCoordinator nodeCoordinator0 = k01.o.getWrappedBy$ui_release();
            kotlin.jvm.internal.A.checkNotNull(nodeCoordinator0);
            k01 = nodeCoordinator0.getLookaheadDelegate();
            kotlin.jvm.internal.A.checkNotNull(k01);
        }
        return v;
    }

    @Override  // androidx.compose.ui.node.j0
    public void replace$ui_release() {
        this.c(this.getPosition-nOcc-ac(), 0.0f, null);
    }

    @Override  // androidx.compose.ui.node.j0
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.node.j0
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    public void setPosition--gyyYBs(long v) {
        this.p = v;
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
}

