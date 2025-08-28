package androidx.compose.foundation.gestures;

import O.i;
import O.r;
import O7.f;
import U7.a;
import androidx.compose.foundation.relocation.g;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.h;
import androidx.compose.ui.v;
import g0.A;
import g0.B;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.s;

public final class l extends v implements g, F, h {
    public static final int $stable = 8;
    public Orientation o;
    public final ScrollingLogic p;
    public boolean q;
    public androidx.compose.foundation.gestures.g r;
    public final BringIntoViewRequestPriorityQueue s;
    public N t;
    public O.l u;
    public boolean v;
    public long w;
    public boolean x;

    public l(Orientation orientation0, ScrollingLogic scrollingLogic0, boolean z, androidx.compose.foundation.gestures.g g0) {
        super();
        this.o = orientation0;
        this.p = scrollingLogic0;
        this.q = z;
        this.r = g0;
        this.s = new BringIntoViewRequestPriorityQueue();
        this.w = A.Companion.getZero-YbymL2g();
    }

    public static final float access$calculateScrollDelta(l l0, androidx.compose.foundation.gestures.g g0) {
        int v4;
        O.l l2;
        if(!A.equals-impl0(l0.w, A.Companion.getZero-YbymL2g())) {
            e e0 = l0.s.a;
            int v = e0.getSize();
            O.l l1 = null;
            if(v > 0) {
                int v1 = v - 1;
                Object[] arr_object = e0.getContent();
                l2 = null;
                do {
                    O.l l3 = (O.l)((j)arr_object[v1]).getCurrentBounds().invoke();
                    if(l3 != null) {
                        long v2 = l3.getSize-NH-jbRc();
                        long v3 = B.toSize-ozmzZPI(l0.w);
                        switch(k.$EnumSwitchMapping$0[l0.o.ordinal()]) {
                            case 1: {
                                v4 = Float.compare(r.getHeight-impl(v2), r.getHeight-impl(v3));
                                break;
                            }
                            case 2: {
                                v4 = Float.compare(r.getWidth-impl(v2), r.getWidth-impl(v3));
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        if(v4 <= 0) {
                            l2 = l3;
                            goto label_23;
                        }
                        if(l2 != null) {
                            break;
                        }
                        l2 = l3;
                        break;
                    }
                label_23:
                    --v1;
                }
                while(v1 >= 0);
            }
            else {
                l2 = null;
            }
            if(l2 != null) {
                goto label_32;
            }
            if(l0.v) {
                l1 = l0.b();
            }
            if(l1 != null) {
                l2 = l1;
            label_32:
                long v5 = B.toSize-ozmzZPI(l0.w);
                switch(k.$EnumSwitchMapping$0[l0.o.ordinal()]) {
                    case 1: {
                        return g0.calculateScrollDistance(l2.getTop(), l2.getBottom() - l2.getTop(), r.getHeight-impl(v5));
                    }
                    case 2: {
                        return g0.calculateScrollDistance(l2.getLeft(), l2.getRight() - l2.getLeft(), r.getWidth-impl(v5));
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        return 0.0f;
    }

    public static final O.l access$getFocusedChildBounds(l l0) {
        return l0.b();
    }

    public static final boolean access$getReverseDirection$p(l l0) {
        return l0.q;
    }

    public static final ScrollingLogic access$getScrollingLogic$p(l l0) {
        return l0.p;
    }

    public static final boolean access$getTrackingFocusedChild$p(l l0) {
        return l0.v;
    }

    public static final void access$setAnimationRunning$p(l l0, boolean z) {
        l0.x = z;
    }

    public static final void access$setTrackingFocusedChild$p(l l0, boolean z) {
        l0.v = z;
    }

    public final O.l b() {
        if(!this.isAttached()) {
            return null;
        }
        N n0 = androidx.compose.ui.node.k.requireLayoutCoordinates(this);
        N n1 = this.t;
        if(n1 != null) {
            if(!n1.isAttached()) {
                n1 = null;
            }
            return n1 == null ? null : n0.localBoundingBoxOf(n1, false);
        }
        return null;
    }

    @Override  // androidx.compose.foundation.relocation.g
    public Object bringChildIntoView(a a0, d d0) {
        O.l l0 = (O.l)a0.invoke();
        if(l0 != null && !this.c(this.w, l0)) {
            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
            s0.initCancellability();
            if(this.s.enqueue(new j(a0, s0)) && !this.x) {
                this.d();
            }
            Object object0 = s0.getResult();
            if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                f.probeCoroutineSuspended(d0);
            }
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final boolean c(long v, O.l l0) {
        long v1 = this.e(v, l0);
        return Math.abs(i.getX-impl(v1)) <= 0.5f && Math.abs(i.getY-impl(v1)) <= 0.5f;
    }

    @Override  // androidx.compose.foundation.relocation.g
    public O.l calculateRectForParent(O.l l0) {
        if(A.equals-impl0(this.w, A.Companion.getZero-YbymL2g())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return l0.translate-k-4lQ0M(i.unaryMinus-F1C5BW0(this.e(this.w, l0)));
    }

    public final void d() {
        androidx.compose.foundation.gestures.g g0 = this.r == null ? ((androidx.compose.foundation.gestures.g)androidx.compose.ui.node.i.currentValueOf(this, androidx.compose.foundation.gestures.i.getLocalBringIntoViewSpec())) : this.r;
        if(this.x) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        UpdatableAnimationState updatableAnimationState0 = new UpdatableAnimationState(g0.getScrollAnimationSpec());
        V v0 = this.getCoroutineScope();
        ContentInViewNode.launchAnimation.2 contentInViewNode$launchAnimation$20 = new ContentInViewNode.launchAnimation.2(this, updatableAnimationState0, g0, null);
        kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, contentInViewNode$launchAnimation$20, 1, null);
    }

    public final long e(long v, O.l l0) {
        long v1 = B.toSize-ozmzZPI(v);
        switch(k.$EnumSwitchMapping$0[this.o.ordinal()]) {
            case 1: {
                return O.j.Offset(0.0f, (this.r == null ? ((androidx.compose.foundation.gestures.g)androidx.compose.ui.node.i.currentValueOf(this, androidx.compose.foundation.gestures.i.getLocalBringIntoViewSpec())) : this.r).calculateScrollDistance(l0.getTop(), l0.getBottom() - l0.getTop(), r.getHeight-impl(v1)));
            }
            case 2: {
                return O.j.Offset((this.r == null ? ((androidx.compose.foundation.gestures.g)androidx.compose.ui.node.i.currentValueOf(this, androidx.compose.foundation.gestures.i.getLocalBringIntoViewSpec())) : this.r).calculateScrollDistance(l0.getLeft(), l0.getRight() - l0.getLeft(), r.getWidth-impl(v1)), 0.0f);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final long getViewportSize-YbymL2g$foundation_release() {
        return this.w;
    }

    public final void onFocusBoundsChanged(N n0) {
        this.t = n0;
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        F.super.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        int v2;
        long v1 = this.w;
        this.w = v;
        switch(k.$EnumSwitchMapping$0[this.o.ordinal()]) {
            case 1: {
                v2 = kotlin.jvm.internal.A.compare(A.getHeight-impl(v), A.getHeight-impl(v1));
                break;
            }
            case 2: {
                v2 = kotlin.jvm.internal.A.compare(A.getWidth-impl(v), A.getWidth-impl(v1));
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        if(v2 >= 0) {
            return;
        }
        O.l l0 = this.b();
        if(l0 != null) {
            if(!this.x && !this.v && this.c(v1, (this.u == null ? l0 : this.u)) && !this.c(v, l0)) {
                this.v = true;
                this.d();
            }
            this.u = l0;
        }
    }

    public final void update(Orientation orientation0, boolean z, androidx.compose.foundation.gestures.g g0) {
        this.o = orientation0;
        this.q = z;
        this.r = g0;
    }
}

