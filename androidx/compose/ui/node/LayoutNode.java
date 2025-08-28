package androidx.compose.ui.node;

import D0.d;
import U7.a;
import U7.p;
import android.view.View;
import androidx.compose.runtime.F;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.l;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.T;
import androidx.compose.ui.layout.g0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.Q0;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.w;
import g0.c;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class LayoutNode implements l, P0, T, C, W0, Y0, g {
    public static final int $stable = 0;
    public boolean A;
    public final y0 B;
    public final LayoutNodeLayoutDelegate C;
    public static final U Companion = null;
    public g0 D;
    public NodeCoordinator E;
    public boolean F;
    public w G;
    public w H;
    public U7.l I;
    public U7.l J;
    public boolean K;
    public boolean L;
    public static final androidx.compose.ui.node.T M = null;
    public static final a N = null;
    public static final int NotPlacedPlaceOrder = 0x7FFFFFFF;
    public static final S O;
    public static final d P;
    public final boolean b;
    public int c;
    public int d;
    public boolean e;
    public LayoutNode f;
    public int g;
    public final t0 h;
    public e i;
    public boolean j;
    public LayoutNode k;
    public X0 l;
    public AndroidViewHolder m;
    public int n;
    public boolean o;
    public o p;
    public final e q;
    public boolean r;
    public n0 s;
    public D t;
    public g0.e u;
    public LayoutDirection v;
    public F1 w;
    public F x;
    public LayoutNode.UsageByParent y;
    public LayoutNode.UsageByParent z;

    static {
        LayoutNode.Companion = new U(null);
        LayoutNode.$stable = 8;
        LayoutNode.M = new androidx.compose.ui.node.T("Undefined intrinsics block and it is required");  // 初始化器: Landroidx/compose/ui/node/V;-><init>(Ljava/lang/String;)V
        LayoutNode.N = LayoutNode.Companion.Constructor.1.INSTANCE;
        LayoutNode.O = new S();  // 初始化器: Ljava/lang/Object;-><init>()V
        LayoutNode.P = new d(4);
    }

    public LayoutNode() {
        this(false, 0, 3, null);
    }

    public LayoutNode(boolean z, int v) {
        super();
        this.b = z;
        this.c = v;
        this.h = new t0(new e(new LayoutNode[16], 0), new a() {
            {
                LayoutNode.this = layoutNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                LayoutNode.this.getLayoutDelegate$ui_release().markChildrenDirty();
            }
        });
        this.q = new e(new LayoutNode[16], 0);
        this.r = true;
        this.s = LayoutNode.M;
        this.u = a0.access$getDefaultDensity$p();
        this.v = LayoutDirection.Ltr;
        this.w = LayoutNode.O;
        this.x = F.Companion.getEmpty();
        this.y = LayoutNode.UsageByParent.NotUsed;
        this.z = LayoutNode.UsageByParent.NotUsed;
        this.B = new y0(this);
        this.C = new LayoutNodeLayoutDelegate(this);
        this.F = true;
        this.G = w.Companion;
    }

    public LayoutNode(boolean z, int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            z = false;
        }
        if((v1 & 2) != 0) {
            v = q.generateSemanticsId();
        }
        this(z, v);
    }

    public final void a(w w0) {
        this.G = w0;
        this.B.updateFrom$ui_release(w0);
        this.C.updateParentData();
        if(this.f == null && this.B.has-H91voCI$ui_release(0x200)) {
            this.g(this);
        }
    }

    public final void attach$ui_release(X0 x00) {
        LayoutNode layoutNode3;
        if(this.l != null) {
            W.a.throwIllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + this.c(0)));
        }
        if(this.k != null && !A.areEqual(this.k.l, x00)) {
            LayoutNode layoutNode0 = this.getParent$ui_release();
            W.a.throwIllegalStateException(("Attaching to a different owner(" + x00 + ") than the parent\'s owner(" + (layoutNode0 == null ? null : layoutNode0.l) + "). This tree: " + this.c(0) + " Parent tree: " + (this.k == null ? null : this.k.c(0))));
        }
        LayoutNode layoutNode1 = this.getParent$ui_release();
        if(layoutNode1 == null) {
            this.getMeasurePassDelegate$ui_release().setPlaced$ui_release(true);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
            if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                layoutNodeLayoutDelegate$LookaheadPassDelegate0.setPlaced(true);
            }
        }
        this.getOuterCoordinator$ui_release().setWrappedBy$ui_release((layoutNode1 == null ? null : layoutNode1.getInnerCoordinator$ui_release()));
        this.l = x00;
        this.n = (layoutNode1 == null ? -1 : layoutNode1.n) + 1;
        w w0 = this.H;
        if(w0 != null) {
            this.a(w0);
        }
        this.H = null;
        y0 y00 = this.B;
        if(y00.has-H91voCI$ui_release(8)) {
            this.invalidateSemantics$ui_release();
        }
        ((AndroidComposeView)x00).onAttach(this);
        if(this.e) {
            this.g(this);
        }
        else {
            LayoutNode layoutNode2 = this.k;
            if(layoutNode2 == null) {
                layoutNode3 = this.f;
            }
            else {
                layoutNode3 = layoutNode2.f;
                if(layoutNode3 == null) {
                    layoutNode3 = this.f;
                }
            }
            this.g(layoutNode3);
            if(this.f == null && y00.has-H91voCI$ui_release(0x200)) {
                this.g(this);
            }
        }
        if(!this.isDeactivated()) {
            y00.markAsAttached();
        }
        e e0 = this.h.getVector();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((LayoutNode)arr_object[v1]).attach$ui_release(((AndroidComposeView)x00));
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        if(!this.isDeactivated()) {
            y00.runAttachLifecycle();
        }
        this.invalidateMeasurements$ui_release();
        if(layoutNode1 != null) {
            layoutNode1.invalidateMeasurements$ui_release();
        }
        NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release().getWrapped$ui_release();
        while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
            nodeCoordinator0.onLayoutNodeAttach();
            nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
        }
        U7.l l0 = this.I;
        if(l0 != null) {
            l0.invoke(((AndroidComposeView)x00));
        }
        this.C.updateParentData();
        if(!this.isDeactivated() && y00.has$ui_release(0x1C00)) {
            for(v v2 = y00.getHead$ui_release(); v2 != null; v2 = v2.getChild$ui_release()) {
                if((((0x400 & v2.getKindSet$ui_release()) == 0 ? 0 : 1) | ((0x800 & v2.getKindSet$ui_release()) == 0 ? 0 : 1) | ((0x1000 & v2.getKindSet$ui_release()) == 0 ? 0 : 1)) != 0) {
                    H0.autoInvalidateInsertedNode(v2);
                }
            }
        }
    }

    public final void b() {
        this.z = this.y;
        this.y = LayoutNode.UsageByParent.NotUsed;
        e e0 = this.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                if(layoutNode0.y == LayoutNode.UsageByParent.InLayoutBlock) {
                    layoutNode0.b();
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final String c(int v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append("  ");
        }
        stringBuilder0.append("|-");
        stringBuilder0.append(this.toString());
        stringBuilder0.append('\n');
        e e0 = this.get_children$ui_release();
        int v2 = e0.getSize();
        if(v2 > 0) {
            Object[] arr_object = e0.getContent();
            int v3 = 0;
            while(true) {
                stringBuilder0.append(((LayoutNode)arr_object[v3]).c(v + 1));
                ++v3;
                if(v3 >= v2) {
                    break;
                }
            }
        }
        String s = stringBuilder0.toString();
        if(v == 0) {
            s = s.substring(0, s.length() - 1);
            A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return s;
    }

    public final void clearSubtreeIntrinsicsUsage$ui_release() {
        this.z = this.y;
        this.y = LayoutNode.UsageByParent.NotUsed;
        e e0 = this.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                if(layoutNode0.y != LayoutNode.UsageByParent.NotUsed) {
                    layoutNode0.clearSubtreeIntrinsicsUsage$ui_release();
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final D d() {
        D d0 = this.t;
        if(d0 == null) {
            d0 = new D(this, this.getMeasurePolicy());
            this.t = d0;
        }
        return d0;
    }

    public final void detach$ui_release() {
        X0 x00 = this.l;
        String s = null;
        if(x00 == null) {
            StringBuilder stringBuilder0 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNode0 = this.getParent$ui_release();
            if(layoutNode0 != null) {
                s = layoutNode0.c(0);
            }
            stringBuilder0.append(s);
            W.a.throwIllegalStateExceptionForNullCheck(stringBuilder0.toString());
            throw new KotlinNothingValueException();
        }
        LayoutNode layoutNode1 = this.getParent$ui_release();
        if(layoutNode1 != null) {
            layoutNode1.invalidateLayer$ui_release();
            layoutNode1.invalidateMeasurements$ui_release();
            LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNode.UsageByParent.NotUsed;
            this.getMeasurePassDelegate$ui_release().setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
            if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                layoutNodeLayoutDelegate$LookaheadPassDelegate0.setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
            }
        }
        this.C.resetAlignmentLines();
        U7.l l0 = this.J;
        if(l0 != null) {
            l0.invoke(x00);
        }
        y0 y00 = this.B;
        if(y00.has-H91voCI$ui_release(8)) {
            this.invalidateSemantics$ui_release();
        }
        y00.runDetachLifecycle$ui_release();
        this.o = true;
        e e0 = this.h.getVector();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((LayoutNode)arr_object[v1]).detach$ui_release();
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        this.o = false;
        y00.markAsDetached$ui_release();
        ((AndroidComposeView)x00).onDetach(this);
        this.l = null;
        this.g(null);
        this.n = 0;
        this.getMeasurePassDelegate$ui_release().onNodeDetached();
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate1 = this.getLookaheadPassDelegate$ui_release();
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate1 != null) {
            layoutNodeLayoutDelegate$LookaheadPassDelegate1.onNodeDetached();
        }
    }

    public final void dispatchOnPositionedCallbacks$ui_release() {
        if(this.getLayoutState$ui_release() != LayoutNode.LayoutState.Idle || this.getLayoutPending$ui_release() || this.getMeasurePending$ui_release() || this.isDeactivated() || !this.isPlaced()) {
            return;
        }
        y0 y00 = this.B;
        if((y0.access$getAggregateChildKindSet(y00) & 0x100) != 0) {
            v v0 = y00.getHead$ui_release();
            while(v0 != null) {
                if((v0.getKindSet$ui_release() & 0x100) != 0) {
                    v v1 = v0;
                    e e0 = null;
                    while(v1 != null) {
                        if(v1 instanceof t) {
                            ((t)v1).onGloballyPositioned(k.requireCoordinator-64DMado(((t)v1), 0x100));
                        }
                        else if((v1.getKindSet$ui_release() & 0x100) != 0 && v1 instanceof m) {
                            v v2 = ((m)v1).getDelegate$ui_release();
                            int v3 = 0;
                            while(v2 != null) {
                                if((v2.getKindSet$ui_release() & 0x100) != 0) {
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
                                goto label_31;
                            }
                            continue;
                        }
                    label_31:
                        v1 = k.access$pop(e0);
                    }
                }
                if((v0.getAggregateChildKindSet$ui_release() & 0x100) == 0) {
                    break;
                }
                v0 = v0.getChild$ui_release();
            }
        }
    }

    public final void draw$ui_release(androidx.compose.ui.graphics.T t0, GraphicsLayer graphicsLayer0) {
        this.getOuterCoordinator$ui_release().draw(t0, graphicsLayer0);
    }

    public final void e() {
        if(this.g > 0) {
            this.j = true;
        }
        if(this.b) {
            LayoutNode layoutNode0 = this.k;
            if(layoutNode0 != null) {
                layoutNode0.e();
            }
        }
    }

    public final void f(LayoutNode layoutNode0) {
        if(layoutNode0.C.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            this.C.setChildrenAccessingCoordinatesDuringPlacement(this.C.getChildrenAccessingCoordinatesDuringPlacement() - 1);
        }
        if(this.l != null) {
            layoutNode0.detach$ui_release();
        }
        layoutNode0.k = null;
        layoutNode0.getOuterCoordinator$ui_release().setWrappedBy$ui_release(null);
        if(layoutNode0.b) {
            --this.g;
            e e0 = layoutNode0.h.getVector();
            int v = e0.getSize();
            if(v > 0) {
                Object[] arr_object = e0.getContent();
                int v1 = 0;
                while(true) {
                    ((LayoutNode)arr_object[v1]).getOuterCoordinator$ui_release().setWrappedBy$ui_release(null);
                    ++v1;
                    if(v1 >= v) {
                        break;
                    }
                }
            }
        }
        this.e();
        this.onZSortedChildrenInvalidated$ui_release();
    }

    public final void forEachChild(U7.l l0) {
        e e0 = this.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                l0.invoke(arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void forEachChildIndexed(p p0) {
        e e0 = this.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                p0.invoke(v1, arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void forEachCoordinator$ui_release(U7.l l0) {
        NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release();
        while(nodeCoordinator0 != nodeCoordinator1) {
            A.checkNotNull(nodeCoordinator0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            l0.invoke(((O)nodeCoordinator0));
            nodeCoordinator0 = ((O)nodeCoordinator0).getWrapped$ui_release();
        }
    }

    public final void forEachCoordinatorIncludingInner$ui_release(U7.l l0) {
        NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release().getWrapped$ui_release();
        while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
            l0.invoke(nodeCoordinator0);
            nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
        }
    }

    @Override  // androidx.compose.ui.layout.P0
    public void forceRemeasure() {
        if(this.f == null) {
            LayoutNode.requestRemeasure$ui_release$default(this, false, false, false, 5, null);
        }
        else {
            LayoutNode.requestLookaheadRemeasure$ui_release$default(this, false, false, false, 5, null);
        }
        c c0 = this.C.getLastConstraints-DWUhwKw();
        if(c0 == null) {
            X0 x01 = this.l;
            if(x01 != null) {
                X0.measureAndLayout$default(x01, false, 1, null);
            }
        }
        else {
            X0 x00 = this.l;
            if(x00 != null) {
                ((AndroidComposeView)x00).measureAndLayout-0kLqBqw(this, c0.unbox-impl());
            }
        }
    }

    public final void g(LayoutNode layoutNode0) {
        if(!A.areEqual(layoutNode0, this.f)) {
            this.f = layoutNode0;
            if(layoutNode0 != null) {
                this.C.ensureLookaheadDelegateCreated$ui_release();
                NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
                NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release().getWrapped$ui_release();
                while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
                    nodeCoordinator0.ensureLookaheadDelegateCreated();
                    nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
                }
            }
            this.invalidateMeasurements$ui_release();
        }
    }

    public final boolean getAlignmentLinesRequired$ui_release() {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = this.C;
        if(!layoutNodeLayoutDelegate0.getAlignmentLinesOwner$ui_release().getAlignmentLines().getRequired$ui_release()) {
            androidx.compose.ui.node.a a0 = layoutNodeLayoutDelegate0.getLookaheadAlignmentLinesOwner$ui_release();
            if(a0 != null) {
                AlignmentLines alignmentLines0 = a0.getAlignmentLines();
                return alignmentLines0 != null && alignmentLines0.getRequired$ui_release();
            }
            return false;
        }
        return true;
    }

    public final boolean getApplyingModifierOnAttach$ui_release() {
        return this.H != null;
    }

    public final boolean getCanMultiMeasure$ui_release() {
        return this.A;
    }

    @f
    public static void getCanMultiMeasure$ui_release$annotations() {
    }

    public final List getChildLookaheadMeasurables$ui_release() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
        A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
        return layoutNodeLayoutDelegate$LookaheadPassDelegate0.getChildDelegates$ui_release();
    }

    public final List getChildMeasurables$ui_release() {
        return this.getMeasurePassDelegate$ui_release().getChildDelegates$ui_release();
    }

    public final List getChildren$ui_release() {
        return this.get_children$ui_release().asMutableList();
    }

    public final o getCollapsedSemantics$ui_release() {
        if(this.isAttached() && !this.isDeactivated()) {
            if(this.B.has-H91voCI$ui_release(8) && this.p == null) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = new o();
                ((AndroidComposeView)a0.requireOwner(this)).getSnapshotObserver().observeSemanticsReads$ui_release(this, new a(ref$ObjectRef0) {
                    final Ref.ObjectRef $config;

                    {
                        LayoutNode.this = layoutNode0;
                        this.$config = ref$ObjectRef0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        y0 y00 = LayoutNode.this.getNodes$ui_release();
                        Ref.ObjectRef ref$ObjectRef0 = this.$config;
                        if((y0.access$getAggregateChildKindSet(y00) & 8) != 0) {
                            v v0 = y00.getTail$ui_release();
                            while(v0 != null) {
                                if((v0.getKindSet$ui_release() & 8) != 0) {
                                    v v1 = v0;
                                    e e0 = null;
                                    while(v1 != null) {
                                        if(v1 instanceof f1) {
                                            if(((f1)v1).getShouldClearDescendantSemantics()) {
                                                o o0 = new o();
                                                ref$ObjectRef0.element = o0;
                                                o0.setClearingSemantics(true);
                                            }
                                            if(((f1)v1).getShouldMergeDescendantSemantics()) {
                                                ((o)ref$ObjectRef0.element).setMergingSemanticsOfDescendants(true);
                                            }
                                            ((f1)v1).applySemantics(((o)ref$ObjectRef0.element));
                                        }
                                        else if((v1.getKindSet$ui_release() & 8) != 0 && v1 instanceof m) {
                                            v v2 = ((m)v1).getDelegate$ui_release();
                                            int v3 = 0;
                                            while(v2 != null) {
                                                if((v2.getKindSet$ui_release() & 8) != 0) {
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
                                                goto label_36;
                                            }
                                            continue;
                                        }
                                    label_36:
                                        v1 = k.access$pop(e0);
                                    }
                                }
                                v0 = v0.getParent$ui_release();
                            }
                        }
                    }
                });
                Object object0 = ref$ObjectRef0.element;
                this.p = (o)object0;
                return (o)object0;
            }
            return this.p;
        }
        return null;
    }

    @Override  // androidx.compose.ui.node.g
    public int getCompositeKeyHash() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.g
    public static void getCompositeKeyHash$annotations() {
    }

    @Override  // androidx.compose.ui.node.g
    public F getCompositionLocalMap() {
        return this.x;
    }

    @Override  // androidx.compose.ui.layout.T
    public N getCoordinates() {
        return this.getInnerCoordinator$ui_release();
    }

    @Override  // androidx.compose.ui.layout.T, androidx.compose.ui.node.g
    public g0.e getDensity() {
        return this.u;
    }

    public final int getDepth$ui_release() {
        return this.n;
    }

    public final List getFoldedChildren$ui_release() {
        return this.h.asList();
    }

    public final boolean getHasFixedInnerContentConstraints$ui_release() {
        long v = this.getInnerCoordinator$ui_release().getLastMeasurementConstraints-msEJaDk$ui_release();
        return c.getHasFixedWidth-impl(v) && c.getHasFixedHeight-impl(v);
    }

    @Override  // androidx.compose.ui.layout.T
    public int getHeight() {
        return this.C.getHeight$ui_release();
    }

    public final NodeCoordinator getInnerCoordinator$ui_release() {
        return this.B.getInnerCoordinator$ui_release();
    }

    public final boolean getInnerLayerCoordinatorIsDirty$ui_release() {
        return this.F;
    }

    @Override  // androidx.compose.ui.node.C
    public View getInteropView() {
        return this.m == null ? null : this.m.getInteropView();
    }

    public final AndroidViewHolder getInteropViewFactoryHolder$ui_release() {
        return this.m;
    }

    public final LayoutNode.UsageByParent getIntrinsicsUsageByParent$ui_release() {
        return this.y;
    }

    public final LayoutNodeLayoutDelegate getLayoutDelegate$ui_release() {
        return this.C;
    }

    @Override  // androidx.compose.ui.layout.T, androidx.compose.ui.node.g
    public LayoutDirection getLayoutDirection() {
        return this.v;
    }

    public final boolean getLayoutPending$ui_release() {
        return this.C.getLayoutPending$ui_release();
    }

    public final LayoutNode.LayoutState getLayoutState$ui_release() {
        return this.C.getLayoutState$ui_release();
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
        return this.C.getLookaheadLayoutPending$ui_release();
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
        return this.C.getLookaheadMeasurePending$ui_release();
    }

    public final LayoutNodeLayoutDelegate.LookaheadPassDelegate getLookaheadPassDelegate$ui_release() {
        return this.C.getLookaheadPassDelegate$ui_release();
    }

    public final LayoutNode getLookaheadRoot$ui_release() {
        return this.f;
    }

    public final Y getMDrawScope$ui_release() {
        return ((AndroidComposeView)a0.requireOwner(this)).getSharedDrawScope();
    }

    public final LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
        return this.C.getMeasurePassDelegate$ui_release();
    }

    public final boolean getMeasurePending$ui_release() {
        return this.C.getMeasurePending$ui_release();
    }

    @Override  // androidx.compose.ui.node.g
    public n0 getMeasurePolicy() {
        return this.s;
    }

    public final LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
        return this.getMeasurePassDelegate$ui_release().getMeasuredByParent$ui_release();
    }

    public final LayoutNode.UsageByParent getMeasuredByParentInLookahead$ui_release() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
            LayoutNode.UsageByParent layoutNode$UsageByParent0 = layoutNodeLayoutDelegate$LookaheadPassDelegate0.getMeasuredByParent$ui_release();
            return layoutNode$UsageByParent0 == null ? LayoutNode.UsageByParent.NotUsed : layoutNode$UsageByParent0;
        }
        return LayoutNode.UsageByParent.NotUsed;
    }

    @Override  // androidx.compose.ui.node.g
    public w getModifier() {
        return this.G;
    }

    @Override  // androidx.compose.ui.layout.T
    public List getModifierInfo() {
        return this.B.getModifierInfo();
    }

    public final boolean getNeedsOnPositionedDispatch$ui_release() {
        return this.K;
    }

    public final y0 getNodes$ui_release() {
        return this.B;
    }

    public final U7.l getOnAttach$ui_release() {
        return this.I;
    }

    public final U7.l getOnDetach$ui_release() {
        return this.J;
    }

    public final NodeCoordinator getOuterCoordinator$ui_release() {
        return this.B.getOuterCoordinator$ui_release();
    }

    public final X0 getOwner$ui_release() {
        return this.l;
    }

    public final LayoutNode getParent$ui_release() {
        LayoutNode layoutNode0;
        for(layoutNode0 = this.k; layoutNode0 != null && layoutNode0.b; layoutNode0 = layoutNode0.k) {
        }
        return layoutNode0;
    }

    @Override  // androidx.compose.ui.layout.T
    public T getParentInfo() {
        return this.getParent$ui_release();
    }

    public final int getPlaceOrder$ui_release() {
        return this.getMeasurePassDelegate$ui_release().getPlaceOrder$ui_release();
    }

    @Override  // androidx.compose.ui.layout.T
    public int getSemanticsId() {
        return this.c;
    }

    public final g0 getSubcompositionsState$ui_release() {
        return this.D;
    }

    @Override  // androidx.compose.ui.layout.T, androidx.compose.ui.node.g
    public F1 getViewConfiguration() {
        return this.w;
    }

    @Override  // androidx.compose.ui.layout.T
    public int getWidth() {
        return this.C.getWidth$ui_release();
    }

    public final e getZSortedChildren() {
        e e0 = this.q;
        if(this.r) {
            e0.clear();
            e0.addAll(e0.getSize(), this.get_children$ui_release());
            e0.sortWith(LayoutNode.P);
            this.r = false;
        }
        return e0;
    }

    public static void getZSortedChildren$annotations() {
    }

    public final e get_children$ui_release() {
        this.updateChildrenIfDirty$ui_release();
        if(this.g == 0) {
            return this.h.getVector();
        }
        e e0 = this.i;
        A.checkNotNull(e0);
        return e0;
    }

    public final void hitTest-M_7yMNQ$ui_release(long v, androidx.compose.ui.node.w w0, boolean z, boolean z1) {
        long v1 = NodeCoordinator.fromParentPosition-8S9VItk$default(this.getOuterCoordinator$ui_release(), v, false, 2, null);
        this.getOuterCoordinator$ui_release().hitTest-YqVAtuI(NodeCoordinator.Companion.getPointerInputSource(), v1, w0, z, z1);
    }

    public static void hitTest-M_7yMNQ$ui_release$default(LayoutNode layoutNode0, long v, androidx.compose.ui.node.w w0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z = false;
        }
        if((v1 & 8) != 0) {
            z1 = true;
        }
        layoutNode0.hitTest-M_7yMNQ$ui_release(v, w0, z, z1);
    }

    public final void hitTestSemantics-M_7yMNQ$ui_release(long v, androidx.compose.ui.node.w w0, boolean z, boolean z1) {
        long v1 = NodeCoordinator.fromParentPosition-8S9VItk$default(this.getOuterCoordinator$ui_release(), v, false, 2, null);
        this.getOuterCoordinator$ui_release().hitTest-YqVAtuI(NodeCoordinator.Companion.getSemanticsSource(), v1, w0, true, z1);
    }

    public static void hitTestSemantics-M_7yMNQ$ui_release$default(LayoutNode layoutNode0, long v, androidx.compose.ui.node.w w0, boolean z, boolean z1, int v1, Object object0) {
        layoutNode0.hitTestSemantics-M_7yMNQ$ui_release(v, w0, ((v1 & 4) == 0 ? z : true), ((v1 & 8) == 0 ? z1 : true));
    }

    public final void ignoreRemeasureRequests$ui_release(a a0) {
        this.o = true;
        a0.invoke();
        this.o = false;
    }

    public final void insertAt$ui_release(int v, LayoutNode layoutNode0) {
        if(layoutNode0.k != null) {
            W.a.throwIllegalStateException(("Cannot insert " + layoutNode0 + " because it already has a parent. This tree: " + this.c(0) + " Other tree: " + (layoutNode0.k == null ? null : layoutNode0.k.c(0))));
        }
        if(layoutNode0.l != null) {
            W.a.throwIllegalStateException(("Cannot insert " + layoutNode0 + " because it already has an owner. This tree: " + this.c(0) + " Other tree: " + layoutNode0.c(0)));
        }
        layoutNode0.k = this;
        this.h.add(v, layoutNode0);
        this.onZSortedChildrenInvalidated$ui_release();
        if(layoutNode0.b) {
            ++this.g;
        }
        this.e();
        X0 x00 = this.l;
        if(x00 != null) {
            layoutNode0.attach$ui_release(x00);
        }
        if(layoutNode0.C.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            this.C.setChildrenAccessingCoordinatesDuringPlacement(this.C.getChildrenAccessingCoordinatesDuringPlacement() + 1);
        }
    }

    public final void invalidateLayer$ui_release() {
        if(this.F) {
            NodeCoordinator nodeCoordinator0 = this.getInnerCoordinator$ui_release();
            NodeCoordinator nodeCoordinator1 = this.getOuterCoordinator$ui_release().getWrappedBy$ui_release();
            this.E = null;
            while(!A.areEqual(nodeCoordinator0, nodeCoordinator1)) {
                if((nodeCoordinator0 == null ? null : nodeCoordinator0.getLayer()) != null) {
                    this.E = nodeCoordinator0;
                    break;
                }
                nodeCoordinator0 = nodeCoordinator0 == null ? null : nodeCoordinator0.getWrappedBy$ui_release();
            }
        }
        NodeCoordinator nodeCoordinator2 = this.E;
        if(nodeCoordinator2 != null && nodeCoordinator2.getLayer() == null) {
            throw androidx.compose.ui.contentcapture.a.y("layer was not set");
        }
        if(nodeCoordinator2 != null) {
            nodeCoordinator2.invalidateLayer();
            return;
        }
        LayoutNode layoutNode0 = this.getParent$ui_release();
        if(layoutNode0 != null) {
            layoutNode0.invalidateLayer$ui_release();
        }
    }

    public final void invalidateLayers$ui_release() {
        NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release();
        while(nodeCoordinator0 != nodeCoordinator1) {
            A.checkNotNull(nodeCoordinator0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            U0 u00 = ((O)nodeCoordinator0).getLayer();
            if(u00 != null) {
                u00.invalidate();
            }
            nodeCoordinator0 = ((O)nodeCoordinator0).getWrapped$ui_release();
        }
        U0 u01 = this.getInnerCoordinator$ui_release().getLayer();
        if(u01 != null) {
            u01.invalidate();
        }
    }

    public final void invalidateMeasurements$ui_release() {
        if(this.f != null) {
            LayoutNode.requestLookaheadRemeasure$ui_release$default(this, false, false, false, 7, null);
            return;
        }
        LayoutNode.requestRemeasure$ui_release$default(this, false, false, false, 7, null);
    }

    public final void invalidateOnPositioned$ui_release() {
        if(!this.getLayoutPending$ui_release() && !this.getMeasurePending$ui_release() && !this.K) {
            ((AndroidComposeView)a0.requireOwner(this)).requestOnPositionedCallback(this);
        }
    }

    public final void invalidateParentData$ui_release() {
        this.C.invalidateParentData();
    }

    public final void invalidateSemantics$ui_release() {
        this.p = null;
        ((AndroidComposeView)a0.requireOwner(this)).onSemanticsChange();
    }

    public final void invalidateSubtree(boolean z) {
        if(z) {
            LayoutNode layoutNode0 = this.getParent$ui_release();
            if(layoutNode0 != null) {
                layoutNode0.invalidateLayer$ui_release();
            }
        }
        this.invalidateSemantics$ui_release();
        LayoutNode.requestRemeasure$ui_release$default(this, false, false, false, 7, null);
        y0 y00 = this.B;
        if((y0.access$getAggregateChildKindSet(y00) & 2) == 0) {
        label_42:
            e e1 = this.get_children$ui_release();
            int v4 = e1.getSize();
            if(v4 > 0) {
                Object[] arr_object = e1.getContent();
                int v5 = 0;
                while(true) {
                    ((LayoutNode)arr_object[v5]).invalidateSubtree(false);
                    ++v5;
                    if(v5 >= v4) {
                        break;
                    }
                }
            }
        }
        else {
            v v0 = y00.getHead$ui_release();
            while(true) {
                if(v0 == null) {
                    goto label_42;
                }
                if((v0.getKindSet$ui_release() & 2) != 0) {
                    v v1 = v0;
                    e e0 = null;
                    while(v1 != null) {
                        if(v1 instanceof K) {
                            U0 u00 = k.requireCoordinator-64DMado(((K)v1), 2).getLayer();
                            if(u00 != null) {
                                u00.invalidate();
                            }
                        }
                        else if((v1.getKindSet$ui_release() & 2) != 0 && v1 instanceof m) {
                            v v2 = ((m)v1).getDelegate$ui_release();
                            int v3 = 0;
                            while(v2 != null) {
                                if((v2.getKindSet$ui_release() & 2) != 0) {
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
                                goto label_37;
                            }
                            continue;
                        }
                    label_37:
                        v1 = k.access$pop(e0);
                    }
                }
                if((v0.getAggregateChildKindSet$ui_release() & 2) != 0) {
                    v0 = v0.getChild$ui_release();
                    continue;
                }
                goto label_42;
            }
        }
    }

    public static void invalidateSubtree$default(LayoutNode layoutNode0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        layoutNode0.invalidateSubtree(z);
    }

    @Override  // androidx.compose.ui.layout.T
    public boolean isAttached() {
        return this.l != null;
    }

    @Override  // androidx.compose.ui.layout.T
    public boolean isDeactivated() {
        return this.L;
    }

    @Override  // androidx.compose.ui.layout.T
    public boolean isPlaced() {
        return this.getMeasurePassDelegate$ui_release().isPlaced();
    }

    public final boolean isPlacedByParent() {
        return this.getMeasurePassDelegate$ui_release().isPlacedByParent();
    }

    public final Boolean isPlacedInLookahead() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
        return layoutNodeLayoutDelegate$LookaheadPassDelegate0 == null ? null : Boolean.valueOf(layoutNodeLayoutDelegate$LookaheadPassDelegate0.isPlaced());
    }

    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.isAttached();
    }

    public final boolean isVirtualLookaheadRoot$ui_release() {
        return this.e;
    }

    public final boolean lookaheadRemeasure-_Sx5XlM$ui_release(c c0) {
        if(c0 != null && this.f != null) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
            A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
            return layoutNodeLayoutDelegate$LookaheadPassDelegate0.remeasure-BRTryo0(c0.unbox-impl());
        }
        return false;
    }

    public static boolean lookaheadRemeasure-_Sx5XlM$ui_release$default(LayoutNode layoutNode0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            c0 = layoutNode0.C.getLastLookaheadConstraints-DWUhwKw();
        }
        return layoutNode0.lookaheadRemeasure-_Sx5XlM$ui_release(c0);
    }

    public final void lookaheadReplace$ui_release() {
        if(this.y == LayoutNode.UsageByParent.NotUsed) {
            this.b();
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
        A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
        layoutNodeLayoutDelegate$LookaheadPassDelegate0.replace();
    }

    public final void markLayoutPending$ui_release() {
        this.C.markLayoutPending$ui_release();
    }

    public final void markLookaheadLayoutPending$ui_release() {
        this.C.markLookaheadLayoutPending$ui_release();
    }

    public final void markLookaheadMeasurePending$ui_release() {
        this.C.markLookaheadMeasurePending$ui_release();
    }

    public final void markMeasurePending$ui_release() {
        this.C.markMeasurePending$ui_release();
    }

    public final int maxIntrinsicHeight(int v) {
        return this.d().maxIntrinsicHeight(v);
    }

    public final int maxIntrinsicWidth(int v) {
        return this.d().maxIntrinsicWidth(v);
    }

    public final int maxLookaheadIntrinsicHeight(int v) {
        return this.d().maxLookaheadIntrinsicHeight(v);
    }

    public final int maxLookaheadIntrinsicWidth(int v) {
        return this.d().maxLookaheadIntrinsicWidth(v);
    }

    public final int minIntrinsicHeight(int v) {
        return this.d().minIntrinsicHeight(v);
    }

    public final int minIntrinsicWidth(int v) {
        return this.d().minIntrinsicWidth(v);
    }

    public final int minLookaheadIntrinsicHeight(int v) {
        return this.d().minLookaheadIntrinsicHeight(v);
    }

    public final int minLookaheadIntrinsicWidth(int v) {
        return this.d().minLookaheadIntrinsicWidth(v);
    }

    public final void move$ui_release(int v, int v1, int v2) {
        if(v == v1) {
            return;
        }
        for(int v3 = 0; v3 < v2; ++v3) {
            LayoutNode layoutNode0 = (LayoutNode)this.h.removeAt((v <= v1 ? v : v + v3));
            this.h.add((v <= v1 ? v1 + v2 - 2 : v1 + v3), layoutNode0);
        }
        this.onZSortedChildrenInvalidated$ui_release();
        this.e();
        this.invalidateMeasurements$ui_release();
    }

    @Override  // androidx.compose.runtime.l
    public void onDeactivate() {
        AndroidViewHolder androidViewHolder0 = this.m;
        if(androidViewHolder0 != null) {
            androidViewHolder0.onDeactivate();
        }
        g0 g00 = this.D;
        if(g00 != null) {
            g00.onDeactivate();
        }
        this.L = true;
        this.B.resetState$ui_release();
        if(this.isAttached()) {
            this.invalidateSemantics$ui_release();
        }
    }

    @Override  // androidx.compose.ui.node.W0
    public void onLayoutComplete() {
        v v1;
        NodeCoordinator nodeCoordinator0 = this.getInnerCoordinator$ui_release();
        v v0 = nodeCoordinator0.getTail();
        if(H0.getIncludeSelfInTraversal-H91voCI(0x80)) {
            v1 = nodeCoordinator0.o(true);
        label_8:
            while(v1 != null && (v1.getAggregateChildKindSet$ui_release() & 0x80) != 0) {
                if((v1.getKindSet$ui_release() & 0x80) != 0) {
                    v v2 = v1;
                    e e0 = null;
                    while(v2 != null) {
                        if(v2 instanceof androidx.compose.ui.node.F) {
                            ((androidx.compose.ui.node.F)v2).onPlaced(this.getInnerCoordinator$ui_release());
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
                                            e0 = new e(new v[16], 0);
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
                if(v1 == v0) {
                    break;
                }
                v1 = v1.getChild$ui_release();
            }
        }
        else {
            v0 = v0.getParent$ui_release();
            if(v0 != null) {
                v1 = nodeCoordinator0.o(false);
                goto label_8;
            }
        }
    }

    @Override  // androidx.compose.runtime.l
    public void onRelease() {
        AndroidViewHolder androidViewHolder0 = this.m;
        if(androidViewHolder0 != null) {
            androidViewHolder0.onRelease();
        }
        g0 g00 = this.D;
        if(g00 != null) {
            g00.onRelease();
        }
        NodeCoordinator nodeCoordinator0 = this.getOuterCoordinator$ui_release();
        NodeCoordinator nodeCoordinator1 = this.getInnerCoordinator$ui_release().getWrapped$ui_release();
        while(!A.areEqual(nodeCoordinator0, nodeCoordinator1) && nodeCoordinator0 != null) {
            nodeCoordinator0.onRelease();
            nodeCoordinator0 = nodeCoordinator0.getWrapped$ui_release();
        }
    }

    @Override  // androidx.compose.runtime.l
    public void onReuse() {
        if(!this.isAttached()) {
            W.a.throwIllegalArgumentException("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder0 = this.m;
        if(androidViewHolder0 != null) {
            androidViewHolder0.onReuse();
        }
        g0 g00 = this.D;
        if(g00 != null) {
            g00.onReuse();
        }
        y0 y00 = this.B;
        if(this.isDeactivated()) {
            this.L = false;
            this.invalidateSemantics$ui_release();
        }
        else {
            y00.resetState$ui_release();
        }
        this.setSemanticsId(q.generateSemanticsId());
        y00.markAsAttached();
        y00.runAttachLifecycle();
        this.rescheduleRemeasureOrRelayout$ui_release(this);
    }

    public final void onZSortedChildrenInvalidated$ui_release() {
        if(this.b) {
            LayoutNode layoutNode0 = this.getParent$ui_release();
            if(layoutNode0 != null) {
                layoutNode0.onZSortedChildrenInvalidated$ui_release();
            }
        }
        else {
            this.r = true;
        }
    }

    public final void place$ui_release(int v, int v1) {
        M0 m00;
        if(this.y == LayoutNode.UsageByParent.NotUsed) {
            this.b();
        }
        LayoutNode layoutNode0 = this.getParent$ui_release();
        if(layoutNode0 == null) {
            m00 = ((AndroidComposeView)a0.requireOwner(this)).getPlacementScope();
        }
        else {
            NodeCoordinator nodeCoordinator0 = layoutNode0.getInnerCoordinator$ui_release();
            if(nodeCoordinator0 == null) {
                m00 = ((AndroidComposeView)a0.requireOwner(this)).getPlacementScope();
            }
            else {
                m00 = nodeCoordinator0.getPlacementScope();
                if(m00 == null) {
                    m00 = ((AndroidComposeView)a0.requireOwner(this)).getPlacementScope();
                }
            }
        }
        M0.placeRelative$default(m00, this.getMeasurePassDelegate$ui_release(), v, v1, 0.0f, 4, null);
    }

    public final boolean remeasure-_Sx5XlM$ui_release(c c0) {
        if(c0 != null) {
            if(this.y == LayoutNode.UsageByParent.NotUsed) {
                this.clearSubtreeIntrinsicsUsage$ui_release();
            }
            return this.getMeasurePassDelegate$ui_release().remeasure-BRTryo0(c0.unbox-impl());
        }
        return false;
    }

    public static boolean remeasure-_Sx5XlM$ui_release$default(LayoutNode layoutNode0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            c0 = layoutNode0.C.getLastConstraints-DWUhwKw();
        }
        return layoutNode0.remeasure-_Sx5XlM$ui_release(c0);
    }

    public final void removeAll$ui_release() {
        t0 t00 = this.h;
        for(int v = t00.getSize() - 1; -1 < v; --v) {
            this.f(((LayoutNode)t00.get(v)));
        }
        t00.clear();
    }

    public final void removeAt$ui_release(int v, int v1) {
        if(v1 < 0) {
            W.a.throwIllegalArgumentException(("count (" + v1 + ") must be greater than 0"));
        }
        int v2 = v1 + v - 1;
        if(v <= v2) {
            while(true) {
                this.f(((LayoutNode)this.h.get(v2)));
                LayoutNode layoutNode0 = (LayoutNode)this.h.removeAt(v2);
                if(v2 == v) {
                    break;
                }
                --v2;
            }
        }
    }

    public final void replace$ui_release() {
        if(this.y == LayoutNode.UsageByParent.NotUsed) {
            this.b();
        }
        this.getMeasurePassDelegate$ui_release().replace();
    }

    public final void requestLookaheadRelayout$ui_release(boolean z) {
        if(!this.b) {
            X0 x00 = this.l;
            if(x00 != null) {
                ((AndroidComposeView)x00).onRequestRelayout(this, true, z);
            }
        }
    }

    public static void requestLookaheadRelayout$ui_release$default(LayoutNode layoutNode0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        layoutNode0.requestLookaheadRelayout$ui_release(z);
    }

    public final void requestLookaheadRemeasure$ui_release(boolean z, boolean z1, boolean z2) {
        if(this.f == null) {
            W.a.throwIllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        X0 x00 = this.l;
        if(x00 == null) {
            return;
        }
        if(!this.o && !this.b) {
            ((AndroidComposeView)x00).onRequestMeasure(this, true, z, z1);
            if(z2) {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = this.getLookaheadPassDelegate$ui_release();
                A.checkNotNull(layoutNodeLayoutDelegate$LookaheadPassDelegate0);
                layoutNodeLayoutDelegate$LookaheadPassDelegate0.invalidateIntrinsicsParent(z);
            }
        }
    }

    public static void requestLookaheadRemeasure$ui_release$default(LayoutNode layoutNode0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        layoutNode0.requestLookaheadRemeasure$ui_release(z, z1, z2);
    }

    public final void requestRelayout$ui_release(boolean z) {
        if(!this.b) {
            X0 x00 = this.l;
            if(x00 != null) {
                X0.onRequestRelayout$default(x00, this, false, z, 2, null);
            }
        }
    }

    public static void requestRelayout$ui_release$default(LayoutNode layoutNode0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        layoutNode0.requestRelayout$ui_release(z);
    }

    public final void requestRemeasure$ui_release(boolean z, boolean z1, boolean z2) {
        if(!this.o && !this.b) {
            X0 x00 = this.l;
            if(x00 == null) {
                return;
            }
            X0.onRequestMeasure$default(x00, this, false, z, z1, 2, null);
            if(z2) {
                this.getMeasurePassDelegate$ui_release().invalidateIntrinsicsParent(z);
            }
        }
    }

    public static void requestRemeasure$ui_release$default(LayoutNode layoutNode0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        layoutNode0.requestRemeasure$ui_release(z, z1, z2);
    }

    public final void rescheduleRemeasureOrRelayout$ui_release(LayoutNode layoutNode0) {
        if(W.$EnumSwitchMapping$0[layoutNode0.getLayoutState$ui_release().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + layoutNode0.getLayoutState$ui_release());
        }
        if(layoutNode0.getLookaheadMeasurePending$ui_release()) {
            LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode0, true, false, false, 6, null);
            return;
        }
        if(layoutNode0.getLookaheadLayoutPending$ui_release()) {
            layoutNode0.requestLookaheadRelayout$ui_release(true);
        }
        if(layoutNode0.getMeasurePending$ui_release()) {
            LayoutNode.requestRemeasure$ui_release$default(layoutNode0, true, false, false, 6, null);
            return;
        }
        if(layoutNode0.getLayoutPending$ui_release()) {
            layoutNode0.requestRelayout$ui_release(true);
        }
    }

    public final void resetSubtreeIntrinsicsUsage$ui_release() {
        e e0 = this.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                LayoutNode layoutNode0 = (LayoutNode)arr_object[v1];
                layoutNode0.y = layoutNode0.z;
                if(layoutNode0.z != LayoutNode.UsageByParent.NotUsed) {
                    layoutNode0.resetSubtreeIntrinsicsUsage$ui_release();
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void setCanMultiMeasure$ui_release(boolean z) {
        this.A = z;
    }

    @Override  // androidx.compose.ui.node.g
    public void setCompositeKeyHash(int v) {
        this.d = v;
    }

    @Override  // androidx.compose.ui.node.g
    public void setCompositionLocalMap(F f0) {
        this.x = f0;
        this.setDensity(((g0.e)((androidx.compose.runtime.internal.g)f0).get(CompositionLocalsKt.getLocalDensity())));
        this.setLayoutDirection(((LayoutDirection)((androidx.compose.runtime.internal.g)f0).get(CompositionLocalsKt.getLocalLayoutDirection())));
        this.setViewConfiguration(((F1)((androidx.compose.runtime.internal.g)f0).get(CompositionLocalsKt.getLocalViewConfiguration())));
        y0 y00 = this.B;
        if((y0.access$getAggregateChildKindSet(y00) & 0x8000) != 0) {
            v v0 = y00.getHead$ui_release();
            while(v0 != null) {
                if((v0.getKindSet$ui_release() & 0x8000) != 0) {
                    v v1 = v0;
                    e e0 = null;
                    while(v1 != null) {
                        if(v1 instanceof h) {
                            v v2 = ((v)(((h)v1))).getNode();
                            if(v2.isAttached()) {
                                H0.autoInvalidateUpdatedNode(v2);
                            }
                            else {
                                v2.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
                            }
                        }
                        else if((v1.getKindSet$ui_release() & 0x8000) != 0 && v1 instanceof m) {
                            v v3 = ((m)v1).getDelegate$ui_release();
                            int v4 = 0;
                            while(v3 != null) {
                                if((v3.getKindSet$ui_release() & 0x8000) != 0) {
                                    ++v4;
                                    if(v4 == 1) {
                                        v1 = v3;
                                    }
                                    else {
                                        if(e0 == null) {
                                            e0 = new e(new v[16], 0);
                                        }
                                        if(v1 != null) {
                                            e0.add(v1);
                                            v1 = null;
                                        }
                                        e0.add(v3);
                                    }
                                }
                                v3 = v3.getChild$ui_release();
                            }
                            if(v4 != 1) {
                                goto label_37;
                            }
                            continue;
                        }
                    label_37:
                        v1 = k.access$pop(e0);
                    }
                }
                if((v0.getAggregateChildKindSet$ui_release() & 0x8000) == 0) {
                    break;
                }
                v0 = v0.getChild$ui_release();
            }
        }
    }

    @Override  // androidx.compose.ui.node.g
    public void setDensity(g0.e e0) {
        if(!A.areEqual(this.u, e0)) {
            this.u = e0;
            this.invalidateMeasurements$ui_release();
            LayoutNode layoutNode0 = this.getParent$ui_release();
            if(layoutNode0 != null) {
                layoutNode0.invalidateLayer$ui_release();
            }
            this.invalidateLayers$ui_release();
            for(v v0 = this.B.getHead$ui_release(); v0 != null; v0 = v0.getChild$ui_release()) {
                if((16 & v0.getKindSet$ui_release()) != 0) {
                    ((c1)v0).onDensityChange();
                }
                else if(v0 instanceof androidx.compose.ui.draw.e) {
                    ((CacheDrawModifierNodeImpl)(((androidx.compose.ui.draw.e)v0))).invalidateDrawCache();
                }
            }
        }
    }

    public final void setDepth$ui_release(int v) {
        this.n = v;
    }

    public final void setInnerLayerCoordinatorIsDirty$ui_release(boolean z) {
        this.F = z;
    }

    public final void setInteropViewFactoryHolder$ui_release(AndroidViewHolder androidViewHolder0) {
        this.m = androidViewHolder0;
    }

    public final void setIntrinsicsUsageByParent$ui_release(LayoutNode.UsageByParent layoutNode$UsageByParent0) {
        this.y = layoutNode$UsageByParent0;
    }

    @Override  // androidx.compose.ui.node.g
    public void setLayoutDirection(LayoutDirection layoutDirection0) {
        if(this.v != layoutDirection0) {
            this.v = layoutDirection0;
            this.invalidateMeasurements$ui_release();
            LayoutNode layoutNode0 = this.getParent$ui_release();
            if(layoutNode0 != null) {
                layoutNode0.invalidateLayer$ui_release();
            }
            this.invalidateLayers$ui_release();
            y0 y00 = this.B;
            if((y0.access$getAggregateChildKindSet(y00) & 4) != 0) {
                v v0 = y00.getHead$ui_release();
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 4) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(!(v1 instanceof r)) {
                                if((v1.getKindSet$ui_release() & 4) != 0 && v1 instanceof m) {
                                    v v2 = ((m)v1).getDelegate$ui_release();
                                    int v3 = 0;
                                    while(v2 != null) {
                                        if((v2.getKindSet$ui_release() & 4) != 0) {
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
                                        goto label_37;
                                    }
                                    continue;
                                }
                            }
                            else if(((r)v1) instanceof androidx.compose.ui.draw.e) {
                                ((CacheDrawModifierNodeImpl)(((androidx.compose.ui.draw.e)(((r)v1))))).invalidateDrawCache();
                            }
                        label_37:
                            v1 = k.access$pop(e0);
                        }
                    }
                    if((v0.getAggregateChildKindSet$ui_release() & 4) == 0) {
                        break;
                    }
                    v0 = v0.getChild$ui_release();
                }
            }
        }
    }

    @Override  // androidx.compose.ui.node.g
    public void setMeasurePolicy(n0 n00) {
        if(!A.areEqual(this.s, n00)) {
            this.s = n00;
            D d0 = this.t;
            if(d0 != null) {
                d0.updateFrom(this.getMeasurePolicy());
            }
            this.invalidateMeasurements$ui_release();
        }
    }

    @Override  // androidx.compose.ui.node.g
    public void setModifier(w w0) {
        if(this.b && this.getModifier() != w.Companion) {
            W.a.throwIllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if(this.isDeactivated()) {
            W.a.throwIllegalArgumentException("modifier is updated when deactivated");
        }
        if(this.isAttached()) {
            this.a(w0);
            return;
        }
        this.H = w0;
    }

    public final void setNeedsOnPositionedDispatch$ui_release(boolean z) {
        this.K = z;
    }

    public final void setOnAttach$ui_release(U7.l l0) {
        this.I = l0;
    }

    public final void setOnDetach$ui_release(U7.l l0) {
        this.J = l0;
    }

    public void setSemanticsId(int v) {
        this.c = v;
    }

    public final void setSubcompositionsState$ui_release(g0 g00) {
        this.D = g00;
    }

    @Override  // androidx.compose.ui.node.g
    public void setViewConfiguration(F1 f10) {
        if(!A.areEqual(this.w, f10)) {
            this.w = f10;
            y0 y00 = this.B;
            if((y0.access$getAggregateChildKindSet(y00) & 16) != 0) {
                v v0 = y00.getHead$ui_release();
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 16) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof c1) {
                                ((c1)v1).onViewConfigurationChange();
                            }
                            else if((v1.getKindSet$ui_release() & 16) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 16) != 0) {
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
                                    goto label_31;
                                }
                                continue;
                            }
                        label_31:
                            v1 = k.access$pop(e0);
                        }
                    }
                    if((v0.getAggregateChildKindSet$ui_release() & 16) == 0) {
                        break;
                    }
                    v0 = v0.getChild$ui_release();
                }
            }
        }
    }

    public final void setVirtualLookaheadRoot$ui_release(boolean z) {
        this.e = z;
    }

    @Override
    public String toString() {
        return Q0.simpleIdentityToString(this, null) + " children: " + this.getChildren$ui_release().size() + " measurePolicy: " + this.getMeasurePolicy();
    }

    public final void updateChildrenIfDirty$ui_release() {
        if(this.g > 0 && this.j) {
            int v = 0;
            this.j = false;
            e e0 = this.i;
            if(e0 == null) {
                e0 = new e(new LayoutNode[16], 0);
                this.i = e0;
            }
            e0.clear();
            e e1 = this.h.getVector();
            int v1 = e1.getSize();
            if(v1 > 0) {
                Object[] arr_object = e1.getContent();
                while(true) {
                    LayoutNode layoutNode0 = (LayoutNode)arr_object[v];
                    if(layoutNode0.b) {
                        e0.addAll(e0.getSize(), layoutNode0.get_children$ui_release());
                    }
                    else {
                        e0.add(layoutNode0);
                    }
                    ++v;
                    if(v >= v1) {
                        break;
                    }
                }
            }
            this.C.markChildrenDirty();
        }
    }
}

