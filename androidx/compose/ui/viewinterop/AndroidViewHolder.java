package androidx.compose.ui.viewinterop;

import O.j;
import U7.a;
import U7.p;
import Z7.B;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.l;
import androidx.compose.runtime.v;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.Y0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import androidx.core.view.Y;
import androidx.core.view.a0;
import androidx.lifecycle.F;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.savedstate.k;
import g0.J;
import g0.K;
import g0.e;
import g0.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

public class AndroidViewHolder extends ViewGroup implements l, Y0, Y {
    public static final int $stable;
    public static final b Companion;
    public final NestedScrollDispatcher b;
    public final View c;
    public final X0 d;
    public a e;
    public boolean f;
    public a g;
    public a h;
    public w i;
    public U7.l j;
    public e k;
    public U7.l l;
    public F m;
    public k n;
    public final a o;
    public final a p;
    public U7.l q;
    public final int[] r;
    public int s;
    public int t;
    public final a0 u;
    public boolean v;
    public final LayoutNode w;
    public static final U7.l x;

    static {
        AndroidViewHolder.Companion = new b(null);
        AndroidViewHolder.$stable = 8;
        AndroidViewHolder.x = AndroidViewHolder.Companion.OnCommitAffectingUpdate.1.INSTANCE;
    }

    public AndroidViewHolder(Context context0, v v0, int v1, NestedScrollDispatcher nestedScrollDispatcher0, View view0, X0 x00) {
        super(context0);
        this.b = nestedScrollDispatcher0;
        this.c = view0;
        this.d = x00;
        if(v0 != null) {
            d2.setCompositionContext(this, v0);
        }
        this.setSaveFromParentEnabled(false);
        this.addView(view0);
        this.e = androidx.compose.ui.viewinterop.AndroidViewHolder.update.1.INSTANCE;
        this.g = androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1.INSTANCE;
        this.h = androidx.compose.ui.viewinterop.AndroidViewHolder.release.1.INSTANCE;
        this.i = w.Companion;
        this.k = g.Density$default(1.0f, 0.0f, 2, null);
        this.o = new a() {
            {
                AndroidViewHolder.this = androidViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(AndroidViewHolder.access$getHasUpdateBlock$p(AndroidViewHolder.this) && AndroidViewHolder.this.isAttachedToWindow()) {
                    ViewParent viewParent0 = AndroidViewHolder.this.getView().getParent();
                    AndroidViewHolder androidViewHolder0 = AndroidViewHolder.this;
                    if(viewParent0 == androidViewHolder0) {
                        AndroidViewHolder.access$getSnapshotObserver(androidViewHolder0).observeReads$ui_release(AndroidViewHolder.this, AndroidViewHolder.access$getOnCommitAffectingUpdate$cp(), AndroidViewHolder.this.getUpdate());
                    }
                }
            }
        };
        this.p = new a() {
            {
                AndroidViewHolder.this = androidViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                AndroidViewHolder.this.getLayoutNode().invalidateLayer$ui_release();
            }
        };
        this.r = new int[2];
        this.s = 0x80000000;
        this.t = 0x80000000;
        this.u = new a0(this);
        LayoutNode layoutNode0 = new LayoutNode(false, 0, 3, null);
        layoutNode0.setInteropViewFactoryHolder$ui_release(this);
        w w0 = B0.onGloballyPositioned(i.drawBehind(PointerInteropFilter_androidKt.pointerInteropFilter(q.semantics(androidx.compose.ui.input.nestedscroll.b.nestedScroll(w.Companion, d.access$getNoOpScrollConnection$p(), nestedScrollDispatcher0), true, androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1.INSTANCE), this), new U7.l(layoutNode0, this) {
            final LayoutNode $layoutNode;
            final AndroidViewHolder $this_run;

            {
                this.$this_run = androidViewHolder0;
                this.$layoutNode = layoutNode0;
                AndroidViewHolder.this = androidViewHolder1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                AndroidViewHolder androidViewHolder0 = this.$this_run;
                LayoutNode layoutNode0 = this.$layoutNode;
                AndroidViewHolder androidViewHolder1 = AndroidViewHolder.this;
                T t0 = ((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getCanvas();
                if(androidViewHolder0.getView().getVisibility() != 8) {
                    AndroidViewHolder.access$setDrawing$p(androidViewHolder0, true);
                    X0 x00 = layoutNode0.getOwner$ui_release();
                    AndroidComposeView androidComposeView0 = x00 instanceof AndroidComposeView ? ((AndroidComposeView)x00) : null;
                    if(androidComposeView0 != null) {
                        androidComposeView0.drawAndroidView(androidViewHolder1, androidx.compose.ui.graphics.e.getNativeCanvas(t0));
                    }
                    AndroidViewHolder.access$setDrawing$p(androidViewHolder0, false);
                }
            }
        }), new U7.l(layoutNode0) {
            final LayoutNode $layoutNode;
            final AndroidViewHolder $this_run;

            {
                this.$this_run = androidViewHolder0;
                this.$layoutNode = layoutNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N)object0));
                return L.INSTANCE;
            }

            public final void invoke(N n0) {
                d.access$layoutAccordingTo(this.$this_run, this.$layoutNode);
                ((AndroidComposeView)AndroidViewHolder.access$getOwner$p(this.$this_run)).onInteropViewLayoutChange(this.$this_run);
            }
        });
        layoutNode0.setCompositeKeyHash(v1);
        layoutNode0.setModifier(this.i.then(w0));
        this.j = new U7.l(w0) {
            final w $coreModifier;
            final LayoutNode $layoutNode;

            {
                this.$layoutNode = layoutNode0;
                this.$coreModifier = w0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((w)object0));
                return L.INSTANCE;
            }

            public final void invoke(w w0) {
                w w1 = w0.then(this.$coreModifier);
                this.$layoutNode.setModifier(w1);
            }
        };
        layoutNode0.setDensity(this.k);
        this.l = new U7.l() {
            final LayoutNode $layoutNode;

            {
                this.$layoutNode = layoutNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((e)object0));
                return L.INSTANCE;
            }

            public final void invoke(e e0) {
                this.$layoutNode.setDensity(e0);
            }
        };
        layoutNode0.setOnAttach$ui_release(new U7.l(layoutNode0) {
            final LayoutNode $layoutNode;
            final AndroidViewHolder $this_run;

            {
                this.$this_run = androidViewHolder0;
                this.$layoutNode = layoutNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((X0)object0));
                return L.INSTANCE;
            }

            public final void invoke(X0 x00) {
                AndroidComposeView androidComposeView0 = x00 instanceof AndroidComposeView ? ((AndroidComposeView)x00) : null;
                if(androidComposeView0 != null) {
                    androidComposeView0.addAndroidView(this.$this_run, this.$layoutNode);
                }
                ViewParent viewParent0 = this.$this_run.getView().getParent();
                AndroidViewHolder androidViewHolder0 = this.$this_run;
                if(viewParent0 != androidViewHolder0) {
                    androidViewHolder0.addView(androidViewHolder0.getView());
                }
            }
        });
        layoutNode0.setOnDetach$ui_release(new U7.l() {
            final AndroidViewHolder $this_run;

            {
                this.$this_run = androidViewHolder0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((X0)object0));
                return L.INSTANCE;
            }

            public final void invoke(X0 x00) {
                AndroidComposeView androidComposeView0 = x00 instanceof AndroidComposeView ? ((AndroidComposeView)x00) : null;
                if(androidComposeView0 != null) {
                    androidComposeView0.removeAndroidView(this.$this_run);
                }
                this.$this_run.removeAllViewsInLayout();
            }
        });
        layoutNode0.setMeasurePolicy(new AndroidViewHolder.layoutNode.1.5(this, layoutNode0));
        this.w = layoutNode0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1 extends Lambda implements U7.l {
            public static final androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1();
            }

            public androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.coreModifier.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidViewHolder.release.1 extends Lambda implements a {
            public static final androidx.compose.ui.viewinterop.AndroidViewHolder.release.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidViewHolder.release.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidViewHolder.release.1();
            }

            public androidx.compose.ui.viewinterop.AndroidViewHolder.release.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1 extends Lambda implements a {
            public static final androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1();
            }

            public androidx.compose.ui.viewinterop.AndroidViewHolder.reset.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidViewHolder.update.1 extends Lambda implements a {
            public static final androidx.compose.ui.viewinterop.AndroidViewHolder.update.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidViewHolder.update.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidViewHolder.update.1();
            }

            public androidx.compose.ui.viewinterop.AndroidViewHolder.update.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final boolean access$getHasUpdateBlock$p(AndroidViewHolder androidViewHolder0) {
        return androidViewHolder0.f;
    }

    public static final U7.l access$getOnCommitAffectingUpdate$cp() {
        return AndroidViewHolder.x;
    }

    public static final X0 access$getOwner$p(AndroidViewHolder androidViewHolder0) {
        return androidViewHolder0.d;
    }

    public static final a access$getRunUpdate$p(AndroidViewHolder androidViewHolder0) {
        return androidViewHolder0.o;
    }

    public static final OwnerSnapshotObserver access$getSnapshotObserver(AndroidViewHolder androidViewHolder0) {
        return androidViewHolder0.getSnapshotObserver();
    }

    public static final int access$obtainMeasureSpec(AndroidViewHolder androidViewHolder0, int v, int v1, int v2) {
        androidViewHolder0.getClass();
        if(v2 < 0 && v != v1) {
            if(v2 == -2 && v1 != 0x7FFFFFFF) {
                return View.MeasureSpec.makeMeasureSpec(v1, 0x80000000);
            }
            return v2 != -1 || v1 == 0x7FFFFFFF ? 0 : View.MeasureSpec.makeMeasureSpec(v1, 0x40000000);
        }
        return View.MeasureSpec.makeMeasureSpec(B.coerceIn(v2, v, v1), 0x40000000);
    }

    public static final void access$setDrawing$p(AndroidViewHolder androidViewHolder0, boolean z) {
        androidViewHolder0.v = z;
    }

    @Override  // android.view.ViewGroup
    public boolean gatherTransparentRegion(Region region0) {
        if(region0 == null) {
            return true;
        }
        this.getLocationInWindow(this.r);
        int v = this.r[0];
        int v1 = this.r[1];
        int v2 = this.getWidth();
        int v3 = this.r[1];
        region0.op(v, v1, v2 + v, this.getHeight() + v3, Region.Op.DIFFERENCE);
        return true;
    }

    @Override  // android.view.ViewGroup
    public CharSequence getAccessibilityClassName() {
        return this.getClass().getName();
    }

    public final e getDensity() {
        return this.k;
    }

    public final View getInteropView() {
        return this.c;
    }

    public final LayoutNode getLayoutNode() {
        return this.w;
    }

    @Override  // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.c.getLayoutParams();
        return viewGroup$LayoutParams0 == null ? new ViewGroup.LayoutParams(-1, -1) : viewGroup$LayoutParams0;
    }

    public final F getLifecycleOwner() {
        return this.m;
    }

    public final w getModifier() {
        return this.i;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Y
    public int getNestedScrollAxes() {
        return this.u.getNestedScrollAxes();
    }

    public final U7.l getOnDensityChanged$ui_release() {
        return this.l;
    }

    public final U7.l getOnModifierChanged$ui_release() {
        return this.j;
    }

    public final U7.l getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.q;
    }

    public final a getRelease() {
        return this.h;
    }

    public final a getReset() {
        return this.g;
    }

    public final k getSavedStateRegistryOwner() {
        return this.n;
    }

    private final OwnerSnapshotObserver getSnapshotObserver() {
        if(!this.isAttachedToWindow()) {
            W.a.throwIllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((AndroidComposeView)this.d).getSnapshotObserver();
    }

    public final a getUpdate() {
        return this.e;
    }

    public final View getView() {
        return this.c;
    }

    @Override  // android.view.ViewGroup
    public ViewParent invalidateChildInParent(int[] arr_v, Rect rect0) {
        super.invalidateChildInParent(arr_v, rect0);
        this.invalidateOrDefer();
        return null;
    }

    public final void invalidateOrDefer() {
        if(this.v) {
            androidx.compose.ui.viewinterop.a a0 = new androidx.compose.ui.viewinterop.a(this.p, 1);
            this.c.postOnAnimation(a0);
            return;
        }
        this.w.invalidateLayer$ui_release();
    }

    @Override  // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.c.isNestedScrollingEnabled();
    }

    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.isAttachedToWindow();
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o.invoke();
    }

    @Override  // androidx.compose.runtime.l
    public void onDeactivate() {
        this.g.invoke();
        this.removeAllViewsInLayout();
    }

    @Override  // android.view.ViewGroup
    public void onDescendantInvalidated(View view0, View view1) {
        super.onDescendantInvalidated(view0, view1);
        this.invalidateOrDefer();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.getSnapshotObserver().clear$ui_release(this);
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.c.layout(0, 0, v2 - v, v3 - v1);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        View view0 = this.c;
        if(view0.getParent() != this) {
            this.setMeasuredDimension(View.MeasureSpec.getSize(v), View.MeasureSpec.getSize(v1));
            return;
        }
        if(view0.getVisibility() == 8) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        view0.measure(v, v1);
        this.setMeasuredDimension(view0.getMeasuredWidth(), view0.getMeasuredHeight());
        this.s = v;
        this.t = v1;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Y
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(!this.isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.l.launch$default(this.b.getCoroutineScope(), null, null, new p(this, K.Velocity(f * -1.0f, f1 * -1.0f), null) {
            final boolean $consumed;
            final long $viewVelocity;
            int label;

            {
                this.$consumed = z;
                AndroidViewHolder.this = androidViewHolder0;
                this.$viewVelocity = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.ui.viewinterop.AndroidViewHolder.onNestedFling.1(this.$consumed, AndroidViewHolder.this, this.$viewVelocity, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.viewinterop.AndroidViewHolder.onNestedFling.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$consumed) {
                            long v1 = J.Companion.getZero-9UxMQ8M();
                            this.label = 2;
                            if(AndroidViewHolder.this.b.dispatchPostFling-RZ2iAVY(this.$viewVelocity, v1, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            long v = J.Companion.getZero-9UxMQ8M();
                            this.label = 1;
                            if(AndroidViewHolder.this.b.dispatchPostFling-RZ2iAVY(v, this.$viewVelocity, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Y
    public boolean onNestedPreFling(View view0, float f, float f1) {
        if(!this.isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.l.launch$default(this.b.getCoroutineScope(), null, null, new p(K.Velocity(f * -1.0f, f1 * -1.0f), null) {
            final long $toBeConsumed;
            int label;

            {
                AndroidViewHolder.this = androidViewHolder0;
                this.$toBeConsumed = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.ui.viewinterop.AndroidViewHolder.onNestedPreFling.1(AndroidViewHolder.this, this.$toBeConsumed, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.viewinterop.AndroidViewHolder.onNestedPreFling.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return AndroidViewHolder.this.b.dispatchPreFling-QWom1Mo(this.$toBeConsumed, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
        return false;
    }

    @Override  // androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
        if(!this.isNestedScrollingEnabled()) {
            return;
        }
        int v3 = d.access$toNestedScrollSource(v2);
        long v4 = this.b.dispatchPreScroll-OzD1aCk(j.Offset(((float)v) * -1.0f, ((float)v1) * -1.0f), v3);
        arr_v[0] = W0.composeToViewOffset(O.i.getX-impl(v4));
        arr_v[1] = W0.composeToViewOffset(O.i.getY-impl(v4));
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4) {
        if(!this.isNestedScrollingEnabled()) {
            return;
        }
        int v5 = d.access$toNestedScrollSource(v4);
        this.b.dispatchPostScroll-DzOQY0M(j.Offset(((float)v) * -1.0f, ((float)v1) * -1.0f), j.Offset(((float)v2) * -1.0f, ((float)v3) * -1.0f), v5);
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        if(!this.isNestedScrollingEnabled()) {
            return;
        }
        int v5 = d.access$toNestedScrollSource(v4);
        long v6 = this.b.dispatchPostScroll-DzOQY0M(j.Offset(((float)v) * -1.0f, ((float)v1) * -1.0f), j.Offset(((float)v2) * -1.0f, ((float)v3) * -1.0f), v5);
        arr_v[0] = W0.composeToViewOffset(O.i.getX-impl(v6));
        arr_v[1] = W0.composeToViewOffset(O.i.getY-impl(v6));
    }

    @Override  // androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
        this.u.onNestedScrollAccepted(view0, view1, v, v1);
    }

    @Override  // androidx.compose.runtime.l
    public void onRelease() {
        this.h.invoke();
    }

    @Override  // androidx.compose.runtime.l
    public void onReuse() {
        View view0 = this.c;
        if(view0.getParent() != this) {
            this.addView(view0);
            return;
        }
        this.g.invoke();
    }

    @Override  // androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
        return (v & 2) != 0 || (v & 1) != 0;
    }

    @Override  // androidx.core.view.Y
    public void onStopNestedScroll(View view0, int v) {
        this.u.onStopNestedScroll(view0, v);
    }

    @Override  // android.view.View
    public final void onWindowVisibilityChanged(int v) {
        super.onWindowVisibilityChanged(v);
    }

    public final void remeasure() {
        int v = this.s;
        if(v != 0x80000000) {
            int v1 = this.t;
            if(v1 != 0x80000000) {
                this.measure(v, v1);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        U7.l l0 = this.q;
        if(l0 != null) {
            l0.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(e e0) {
        if(e0 != this.k) {
            this.k = e0;
            U7.l l0 = this.l;
            if(l0 != null) {
                l0.invoke(e0);
            }
        }
    }

    public final void setLifecycleOwner(F f0) {
        if(f0 != this.m) {
            this.m = f0;
            ViewTreeLifecycleOwner.set(this, f0);
        }
    }

    public final void setModifier(w w0) {
        if(w0 != this.i) {
            this.i = w0;
            U7.l l0 = this.j;
            if(l0 != null) {
                l0.invoke(w0);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(U7.l l0) {
        this.l = l0;
    }

    public final void setOnModifierChanged$ui_release(U7.l l0) {
        this.j = l0;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(U7.l l0) {
        this.q = l0;
    }

    public final void setRelease(a a0) {
        this.h = a0;
    }

    public final void setReset(a a0) {
        this.g = a0;
    }

    public final void setSavedStateRegistryOwner(k k0) {
        if(k0 != this.n) {
            this.n = k0;
            ViewTreeSavedStateRegistryOwner.set(this, k0);
        }
    }

    public final void setUpdate(a a0) {
        this.e = a0;
        this.f = true;
        this.o.invoke();
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }
}

