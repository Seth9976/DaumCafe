package androidx.compose.ui.layout;

import U7.p;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.collection.e;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.l;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.runtime.v;
import androidx.compose.runtime.z;
import androidx.compose.ui.node.LayoutNode.LayoutState;
import androidx.compose.ui.node.LayoutNode.UsageByParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate;
import androidx.compose.ui.platform.f2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class g0 implements l {
    public static final int $stable = 8;
    public final LayoutNode b;
    public v c;
    public b1 d;
    public int e;
    public int f;
    public final HashMap g;
    public final HashMap h;
    public final a0 i;
    public final Y j;
    public final HashMap k;
    public final a1 l;
    public final LinkedHashMap m;
    public final e n;
    public int o;
    public int p;
    public final String q;

    public g0(LayoutNode layoutNode0, b1 b10) {
        super();
        this.b = layoutNode0;
        this.d = b10;
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new a0(this);
        this.j = new Y(this);
        this.k = new HashMap();
        this.l = new a1(null, 1, null);
        this.m = new LinkedHashMap();
        this.n = new e(new Object[16], 0);
        this.q = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve \'match parent\' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public final void a(boolean z) {
        this.p = 0;
        this.k.clear();
        LayoutNode layoutNode0 = this.b;
        int v = layoutNode0.getFoldedChildren$ui_release().size();
        if(this.o != v) {
            this.o = v;
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            U7.l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            int v1 = 0;
            while(v1 < v) {
                try {
                    LayoutNode layoutNode1 = (LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v1);
                    X x0 = (X)this.g.get(layoutNode1);
                    if(x0 != null && x0.getActive()) {
                        LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNode.UsageByParent.NotUsed;
                        layoutNode1.getMeasurePassDelegate$ui_release().setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
                        LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNode1.getLookaheadPassDelegate$ui_release();
                        if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                            layoutNodeLayoutDelegate$LookaheadPassDelegate0.setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
                        }
                        if(z) {
                            r1 r10 = x0.getComposition();
                            if(r10 != null) {
                                ((z)r10).deactivate();
                            }
                            x0.setActiveState(S1.mutableStateOf$default(Boolean.FALSE, null, 2, null));
                        }
                        else {
                            x0.setActive(false);
                        }
                        x0.setSlotId(SubcomposeLayoutKt.a);
                    }
                    ++v1;
                    continue;
                }
                catch(Throwable throwable0) {
                }
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
            this.h.clear();
        }
        this.makeSureStateIsConsistent();
    }

    public static final void access$disposeUnusedSlotsInPostLookahead(g0 g00) {
        n0.removeAll(g00.m.entrySet(), new LayoutNodeSubcompositionsState.disposeUnusedSlotsInPostLookahead.1(g00));
    }

    public static final int access$getCurrentIndex$p(g0 g00) {
        return g00.e;
    }

    public static final int access$getCurrentPostLookaheadIndex$p(g0 g00) {
        return g00.f;
    }

    public static final e access$getPostLookaheadComposedSlotIds$p(g0 g00) {
        return g00.n;
    }

    public static final Y access$getPostLookaheadMeasureScope$p(g0 g00) {
        return g00.j;
    }

    public static final HashMap access$getPrecomposeMap$p(g0 g00) {
        return g00.k;
    }

    public static final int access$getPrecomposedCount$p(g0 g00) {
        return g00.p;
    }

    public static final int access$getReusableCount$p(g0 g00) {
        return g00.o;
    }

    public static final LayoutNode access$getRoot$p(g0 g00) {
        return g00.b;
    }

    public static final a0 access$getScope$p(g0 g00) {
        return g00.i;
    }

    public static final HashMap access$getSlotIdToNode$p(g0 g00) {
        return g00.h;
    }

    public static final void access$move(g0 g00, int v, int v1, int v2) {
        g00.b(v, v1, v2);
    }

    public static final List access$postLookaheadSubcompose(g0 g00, Object object0, p p0) {
        e e0 = g00.n;
        if(e0.getSize() < g00.f) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        int v = g00.f;
        if(e0.getSize() == v) {
            e0.add(object0);
        }
        else {
            e0.set(v, object0);
        }
        ++g00.f;
        HashMap hashMap0 = g00.k;
        if(!hashMap0.containsKey(object0)) {
            Y0 y00 = g00.precompose(object0, p0);
            g00.m.put(object0, y00);
            LayoutNode layoutNode0 = g00.b;
            if(layoutNode0.getLayoutState$ui_release() == LayoutNode.LayoutState.LayingOut) {
                layoutNode0.requestLookaheadRelayout$ui_release(true);
            }
            else {
                LayoutNode.requestLookaheadRemeasure$ui_release$default(g00.b, true, false, false, 6, null);
            }
        }
        LayoutNode layoutNode1 = (LayoutNode)hashMap0.get(object0);
        if(layoutNode1 != null) {
            List list0 = layoutNode1.getMeasurePassDelegate$ui_release().getChildDelegates$ui_release();
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                ((LayoutNodeLayoutDelegate.MeasurePassDelegate)list0.get(v2)).markDetachedFromParentLookaheadPass$ui_release();
            }
            return list0;
        }
        return h0.emptyList();
    }

    public static final void access$setCurrentIndex$p(g0 g00, int v) {
        g00.e = v;
    }

    public static final void access$setCurrentPostLookaheadIndex$p(g0 g00, int v) {
        g00.f = v;
    }

    public static final void access$setPrecomposedCount$p(g0 g00, int v) {
        g00.p = v;
    }

    public static final void access$setReusableCount$p(g0 g00, int v) {
        g00.o = v;
    }

    public final void b(int v, int v1, int v2) {
        LayoutNode.access$setIgnoreRemeasureRequests$p(this.b, true);
        this.b.move$ui_release(v, v1, v2);
        LayoutNode.access$setIgnoreRemeasureRequests$p(this.b, false);
    }

    public final void c(LayoutNode layoutNode0, Object object0, p p0) {
        HashMap hashMap0 = this.g;
        Object object1 = hashMap0.get(layoutNode0);
        if(object1 == null) {
            object1 = new X(object0, t.INSTANCE.getLambda-1$ui_release(), null, 4, null);
            hashMap0.put(layoutNode0, object1);
        }
        X x0 = (X)object1;
        r1 r10 = x0.getComposition();
        if(x0.getContent() != p0 || (r10 == null ? true : ((z)r10).getHasInvalidations()) || x0.getForceRecompose()) {
            x0.setContent(p0);
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            U7.l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            try {
                LayoutNode layoutNode1 = this.b;
                LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode1, true);
                p p1 = x0.getContent();
                r1 r11 = x0.getComposition();
                v v0 = this.c;
                if(v0 == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                boolean z = x0.getForceReuse();
                a a0 = b.composableLambdaInstance(-1750409193, true, new LayoutNodeSubcompositionsState.subcompose.3.1.1(x0, p1));
                if(r11 == null || ((z)r11).isDisposed()) {
                    r11 = f2.createSubcomposition(layoutNode0, v0);
                }
                if(z) {
                    ((z)r11).setContentWithReuse(a0);
                }
                else {
                    ((z)r11).setContent(a0);
                }
                x0.setComposition(r11);
                x0.setForceReuse(false);
                LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode1, false);
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
            x0.setForceRecompose(false);
        }
    }

    public final androidx.compose.ui.layout.n0 createMeasurePolicy(p p0) {
        return new d0(this, p0, this.q);
    }

    public final LayoutNode d(Object object0) {
        HashMap hashMap0;
        int v4;
        if(this.o == 0) {
            return null;
        }
        LayoutNode layoutNode0 = this.b;
        int v = layoutNode0.getFoldedChildren$ui_release().size() - this.p;
        int v1 = v - this.o;
        int v2 = v - 1;
        int v3;
        for(v3 = v2; true; --v3) {
            v4 = -1;
            hashMap0 = this.g;
            if(v3 < v1) {
                break;
            }
            Object object1 = hashMap0.get(((LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v3)));
            A.checkNotNull(object1);
            if(A.areEqual(((X)object1).getSlotId(), object0)) {
                v4 = v3;
                break;
            }
        }
        if(v4 == -1) {
            while(v2 >= v1) {
                Object object2 = hashMap0.get(((LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v2)));
                A.checkNotNull(object2);
                X x0 = (X)object2;
                if(x0.getSlotId() != SubcomposeLayoutKt.a && !this.d.areCompatible(object0, x0.getSlotId())) {
                    --v2;
                    continue;
                }
                x0.setSlotId(object0);
                v3 = v2;
                v4 = v3;
                goto label_31;
            }
            v3 = v2;
        }
    label_31:
        if(v4 != -1) {
            if(v3 != v1) {
                this.b(v3, v1, 1);
            }
            --this.o;
            LayoutNode layoutNode1 = (LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v1);
            Object object3 = hashMap0.get(layoutNode1);
            A.checkNotNull(object3);
            ((X)object3).setActiveState(S1.mutableStateOf$default(Boolean.TRUE, null, 2, null));
            ((X)object3).setForceReuse(true);
            ((X)object3).setForceRecompose(true);
            return layoutNode1;
        }
        return null;
    }

    public final void disposeOrReuseStartingFromIndex(int v) {
        int v1 = 0;
        this.o = 0;
        LayoutNode layoutNode0 = this.b;
        int v2 = layoutNode0.getFoldedChildren$ui_release().size() - this.p - 1;
        if(v <= v2) {
            a1 a10 = this.l;
            a10.clear();
            HashMap hashMap0 = this.g;
            if(v <= v2) {
                for(int v3 = v; true; ++v3) {
                    Object object0 = hashMap0.get(((LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v3)));
                    A.checkNotNull(object0);
                    a10.add$ui_release(((X)object0).getSlotId());
                    if(v3 == v2) {
                        break;
                    }
                }
            }
            this.d.getSlotsToRetain(a10);
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
            U7.l l1 = l0 == null ? null : l0.getReadObserver();
            androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
            int v4 = 0;
            while(v2 >= v) {
                try {
                    LayoutNode layoutNode1 = (LayoutNode)layoutNode0.getFoldedChildren$ui_release().get(v2);
                    Object object1 = hashMap0.get(layoutNode1);
                    A.checkNotNull(object1);
                    X x0 = (X)object1;
                    Object object2 = x0.getSlotId();
                    if(a10.contains(object2)) {
                        ++this.o;
                        if(x0.getActive()) {
                            LayoutNode.UsageByParent layoutNode$UsageByParent0 = LayoutNode.UsageByParent.NotUsed;
                            layoutNode1.getMeasurePassDelegate$ui_release().setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate layoutNodeLayoutDelegate$LookaheadPassDelegate0 = layoutNode1.getLookaheadPassDelegate$ui_release();
                            if(layoutNodeLayoutDelegate$LookaheadPassDelegate0 != null) {
                                layoutNodeLayoutDelegate$LookaheadPassDelegate0.setMeasuredByParent$ui_release(layoutNode$UsageByParent0);
                            }
                            x0.setActive(false);
                            v4 = 1;
                        }
                    }
                    else {
                        LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, true);
                        hashMap0.remove(layoutNode1);
                        r1 r10 = x0.getComposition();
                        if(r10 != null) {
                            ((z)r10).dispose();
                        }
                        layoutNode0.removeAt$ui_release(v2, 1);
                        LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, false);
                    }
                    this.h.remove(object2);
                    --v2;
                    continue;
                }
                catch(Throwable throwable0) {
                }
                k0.restoreNonObservable(l0, l2, l1);
                throw throwable0;
            }
            k0.restoreNonObservable(l0, l2, l1);
            v1 = v4;
        }
        if(v1 != 0) {
            androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
        }
        this.makeSureStateIsConsistent();
    }

    public final void forceRecomposeChildren() {
        LayoutNode layoutNode0 = this.b;
        int v = layoutNode0.getFoldedChildren$ui_release().size();
        if(this.o != v) {
            for(Object object0: this.g.entrySet()) {
                ((X)((Map.Entry)object0).getValue()).setForceRecompose(true);
            }
            if(!layoutNode0.getMeasurePending$ui_release()) {
                LayoutNode.requestRemeasure$ui_release$default(this.b, false, false, false, 7, null);
            }
        }
    }

    public final v getCompositionContext() {
        return this.c;
    }

    public final b1 getSlotReusePolicy() {
        return this.d;
    }

    public final void makeSureStateIsConsistent() {
        int v = this.b.getFoldedChildren$ui_release().size();
        HashMap hashMap0 = this.g;
        if(hashMap0.size() != v) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap0.size() + ") and the children count on the SubcomposeLayout (" + v + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if(v - this.o - this.p >= 0) {
            HashMap hashMap1 = this.k;
            if(hashMap1.size() != this.p) {
                throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.p + ". Map size " + hashMap1.size()).toString());
            }
            return;
        }
        StringBuilder stringBuilder0 = d.f(v, "Incorrect state. Total children ", ". Reusable children ");
        stringBuilder0.append(this.o);
        stringBuilder0.append(". Precomposed children ");
        stringBuilder0.append(this.p);
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // androidx.compose.runtime.l
    public void onDeactivate() {
        this.a(true);
    }

    @Override  // androidx.compose.runtime.l
    public void onRelease() {
        LayoutNode layoutNode0 = this.b;
        LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, true);
        HashMap hashMap0 = this.g;
        for(Object object0: hashMap0.values()) {
            r1 r10 = ((X)object0).getComposition();
            if(r10 != null) {
                ((z)r10).dispose();
            }
        }
        layoutNode0.removeAll$ui_release();
        LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, false);
        hashMap0.clear();
        this.h.clear();
        this.p = 0;
        this.o = 0;
        this.k.clear();
        this.makeSureStateIsConsistent();
    }

    @Override  // androidx.compose.runtime.l
    public void onReuse() {
        this.a(false);
    }

    public final Y0 precompose(Object object0, p p0) {
        LayoutNode layoutNode0 = this.b;
        if(!layoutNode0.isAttached()) {
            return new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        this.makeSureStateIsConsistent();
        if(!this.h.containsKey(object0)) {
            this.m.remove(object0);
            HashMap hashMap0 = this.k;
            Object object1 = hashMap0.get(object0);
            if(object1 == null) {
                object1 = this.d(object0);
                if(object1 == null) {
                    int v = layoutNode0.getFoldedChildren$ui_release().size();
                    LayoutNode layoutNode1 = new LayoutNode(true, 0, 2, null);
                    LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, true);
                    layoutNode0.insertAt$ui_release(v, layoutNode1);
                    LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, false);
                    ++this.p;
                    object1 = layoutNode1;
                }
                else {
                    this.b(layoutNode0.getFoldedChildren$ui_release().indexOf(object1), layoutNode0.getFoldedChildren$ui_release().size(), 1);
                    ++this.p;
                }
                hashMap0.put(object0, object1);
            }
            this.c(((LayoutNode)object1), object0, p0);
        }
        return new f0(this, object0);
    }

    public final void setCompositionContext(v v0) {
        this.c = v0;
    }

    public final void setSlotReusePolicy(b1 b10) {
        if(this.d != b10) {
            this.d = b10;
            this.a(false);
            LayoutNode.requestRemeasure$ui_release$default(this.b, false, false, false, 7, null);
        }
    }

    public final List subcompose(Object object0, p p0) {
        this.makeSureStateIsConsistent();
        LayoutNode layoutNode0 = this.b;
        LayoutNode.LayoutState layoutNode$LayoutState0 = layoutNode0.getLayoutState$ui_release();
        LayoutNode.LayoutState layoutNode$LayoutState1 = LayoutNode.LayoutState.Measuring;
        if(layoutNode$LayoutState0 != layoutNode$LayoutState1 && layoutNode$LayoutState0 != LayoutNode.LayoutState.LayingOut && layoutNode$LayoutState0 != LayoutNode.LayoutState.LookaheadMeasuring && layoutNode$LayoutState0 != LayoutNode.LayoutState.LookaheadLayingOut) {
            W.a.throwIllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap hashMap0 = this.h;
        Object object1 = hashMap0.get(object0);
        if(object1 == null) {
            object1 = (LayoutNode)this.k.remove(object0);
            if(object1 == null) {
                object1 = this.d(object0);
                if(object1 == null) {
                    int v = this.e;
                    LayoutNode layoutNode1 = new LayoutNode(true, 0, 2, null);
                    LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, true);
                    layoutNode0.insertAt$ui_release(v, layoutNode1);
                    LayoutNode.access$setIgnoreRemeasureRequests$p(layoutNode0, false);
                    object1 = layoutNode1;
                }
            }
            else {
                if(this.p <= 0) {
                    W.a.throwIllegalStateException("Check failed.");
                }
                --this.p;
            }
            hashMap0.put(object0, object1);
        }
        if(s0.getOrNull(layoutNode0.getFoldedChildren$ui_release(), this.e) != ((LayoutNode)object1)) {
            int v1 = layoutNode0.getFoldedChildren$ui_release().indexOf(((LayoutNode)object1));
            int v2 = this.e;
            if(v1 < v2) {
                throw new IllegalArgumentException(("Key \"" + object0 + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if(v2 != v1) {
                this.b(v1, v2, 1);
            }
        }
        ++this.e;
        this.c(((LayoutNode)object1), object0, p0);
        return layoutNode$LayoutState0 == layoutNode$LayoutState1 || layoutNode$LayoutState0 == LayoutNode.LayoutState.LayingOut ? ((LayoutNode)object1).getChildMeasurables$ui_release() : ((LayoutNode)object1).getChildLookaheadMeasurables$ui_release();
    }
}

