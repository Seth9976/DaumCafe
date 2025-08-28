package androidx.compose.ui.window;

import O.i;
import U7.l;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent.DispatcherState;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.view.WindowManager;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.B;
import androidx.compose.ui.C;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.platform.N1;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.google.common.base.z;
import g0.e;
import g0.x;
import g0.y;
import java.util.UUID;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.s;

public final class PopupLayout extends a implements N1 {
    public static final int $stable;
    public boolean A;
    public final int[] B;
    public static final l C;
    public U7.a j;
    public u k;
    public String l;
    public final View m;
    public final q n;
    public final WindowManager o;
    public final WindowManager.LayoutParams p;
    public t q;
    public LayoutDirection r;
    public final D0 s;
    public final D0 t;
    public x u;
    public final a2 v;
    public final Rect w;
    public final SnapshotStateObserver x;
    public Object y;
    public final D0 z;

    static {
        new n(null);
        PopupLayout.$stable = 8;
        PopupLayout.C = PopupLayout.Companion.onCommitAffectingPopupPosition.1.INSTANCE;
    }

    public PopupLayout(U7.a a0, u u0, String s, View view0, e e0, t t0, UUID uUID0, q q0) {
        super(view0.getContext(), null, 0, 6, null);
        this.j = a0;
        this.k = u0;
        this.l = s;
        this.m = view0;
        this.n = q0;
        Object object0 = view0.getContext().getSystemService("window");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.WindowManager");
        this.o = (WindowManager)object0;
        WindowManager.LayoutParams windowManager$LayoutParams0 = new WindowManager.LayoutParams();
        windowManager$LayoutParams0.gravity = 0x800033;
        windowManager$LayoutParams0.flags = AndroidPopup_androidKt.access$flagsWithSecureFlagInherited(this.k, AndroidPopup_androidKt.isFlagSecureEnabled(view0));
        windowManager$LayoutParams0.type = 1002;
        windowManager$LayoutParams0.token = view0.getApplicationWindowToken();
        windowManager$LayoutParams0.width = -2;
        windowManager$LayoutParams0.height = -2;
        windowManager$LayoutParams0.format = -3;
        windowManager$LayoutParams0.setTitle(view0.getContext().getResources().getString(C.default_popup_window_title));
        this.p = windowManager$LayoutParams0;
        this.q = t0;
        this.r = LayoutDirection.Ltr;
        this.s = S1.mutableStateOf$default(null, null, 2, null);
        this.t = S1.mutableStateOf$default(null, null, 2, null);
        this.v = androidx.compose.runtime.N1.derivedStateOf(new U7.a() {
            {
                PopupLayout.this = popupLayout0;
                super(0);
            }

            public final Boolean invoke() {
                N n0 = PopupLayout.access$getParentLayoutCoordinates(PopupLayout.this);
                if(n0 == null || !n0.isAttached()) {
                    n0 = null;
                }
                return n0 == null || PopupLayout.this.getPopupContentSize-bOM6tXw() == null ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.w = new Rect();
        this.x = new SnapshotStateObserver(new l() {
            {
                PopupLayout.this = popupLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((U7.a)object0));
                return L.INSTANCE;
            }

            public final void invoke(U7.a a0) {
                Handler handler0 = PopupLayout.this.getHandler();
                if((handler0 == null ? null : handler0.getLooper()) == Looper.myLooper()) {
                    a0.invoke();
                    return;
                }
                Handler handler1 = PopupLayout.this.getHandler();
                if(handler1 != null) {
                    handler1.post(new p(a0));
                }
            }

            private static final void invoke$lambda$0(U7.a a0) {
                a0.invoke();
            }
        });
        this.setId(0x1020002);
        ViewTreeLifecycleOwner.set(this, ViewTreeLifecycleOwner.get(view0));
        ViewTreeViewModelStoreOwner.set(this, ViewTreeViewModelStoreOwner.get(view0));
        ViewTreeSavedStateRegistryOwner.set(this, ViewTreeSavedStateRegistryOwner.get(view0));
        this.setTag(B.compose_view_saveable_id_tag, "Popup:" + uUID0);
        this.setClipChildren(false);
        this.setElevation(e0.toPx-0680j_4(8.0f));
        this.setOutlineProvider(new m());  // 初始化器: Landroid/view/ViewOutlineProvider;-><init>()V
        this.z = S1.mutableStateOf$default(h.INSTANCE.getLambda-1$ui_release(), null, 2, null);
        this.B = new int[2];
    }

    public PopupLayout(U7.a a0, u u0, String s, View view0, e e0, t t0, UUID uUID0, q q0, int v, s s1) {
        q q1;
        if((v & 0x80) == 0) {
            q1 = q0;
        }
        else {
            androidx.compose.ui.window.s s2 = Build.VERSION.SDK_INT >= 29 ? new r() : new androidx.compose.ui.window.s();
            q1 = s2;
        }
        this(a0, u0, s, view0, e0, t0, uUID0, q1);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-857613600);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            boolean z = !z.A(this.getContent(), o1, 0);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(v) {
                final int $$changed;
                final PopupLayout $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = popupLayout0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Content(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final N access$getParentLayoutCoordinates(PopupLayout popupLayout0) {
        return popupLayout0.getParentLayoutCoordinates();
    }

    public final void dismiss() {
        ViewTreeLifecycleOwner.set(this, null);
        this.o.removeViewImmediate(this);
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(keyEvent0.getKeyCode() != 4 || !this.k.getDismissOnBackPress() || this.getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent0);
        }
        if(keyEvent0.getAction() == 0 && keyEvent0.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyEvent$DispatcherState0 = this.getKeyDispatcherState();
            if(keyEvent$DispatcherState0 != null) {
                keyEvent$DispatcherState0.startTracking(keyEvent0, this);
            }
            return true;
        }
        if(keyEvent0.getAction() == 1) {
            KeyEvent.DispatcherState keyEvent$DispatcherState1 = this.getKeyDispatcherState();
            if(keyEvent$DispatcherState1 != null && keyEvent$DispatcherState1.isTracking(keyEvent0) && !keyEvent0.isCanceled()) {
                U7.a a0 = this.j;
                if(a0 != null) {
                    a0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent0);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean)this.v.getValue()).booleanValue();
    }

    private final U7.p getContent() {
        return (U7.p)this.z.getValue();
    }

    private final int getDisplayHeight() {
        float f = this.getContext().getResources().getDisplayMetrics().density;
        return Math.round(((float)this.getContext().getResources().getConfiguration().screenHeightDp) * f);
    }

    private final int getDisplayWidth() {
        float f = this.getContext().getResources().getDisplayMetrics().density;
        return Math.round(((float)this.getContext().getResources().getConfiguration().screenWidthDp) * f);
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.p;
    }

    public static void getParams$ui_release$annotations() {
    }

    private final N getParentLayoutCoordinates() {
        return (N)this.t.getValue();
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.r;
    }

    public final g0.A getPopupContentSize-bOM6tXw() {
        return (g0.A)this.s.getValue();
    }

    public final t getPositionProvider() {
        return this.q;
    }

    @Override  // androidx.compose.ui.platform.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.A;
    }

    @Override  // androidx.compose.ui.platform.N1
    public a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.l;
    }

    @Override  // androidx.compose.ui.platform.N1
    public View getViewRoot() {
        return N1.super.getViewRoot();
    }

    @Override  // androidx.compose.ui.platform.a
    public void internalOnLayout$ui_release(boolean z, int v, int v1, int v2, int v3) {
        super.internalOnLayout$ui_release(z, v, v1, v2, v3);
        if(!this.k.getUsePlatformDefaultWidth()) {
            View view0 = this.getChildAt(0);
            if(view0 == null) {
                return;
            }
            this.p.width = view0.getMeasuredWidth();
            this.p.height = view0.getMeasuredHeight();
            ((androidx.compose.ui.window.s)this.n).updateViewLayout(this.o, this, this.p);
        }
    }

    @Override  // androidx.compose.ui.platform.a
    public void internalOnMeasure$ui_release(int v, int v1) {
        if(this.k.getUsePlatformDefaultWidth()) {
            super.internalOnMeasure$ui_release(v, v1);
            return;
        }
        super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(this.getDisplayWidth(), 0x80000000), View.MeasureSpec.makeMeasureSpec(this.getDisplayHeight(), 0x80000000));
    }

    @Override  // androidx.compose.ui.platform.a
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x.start();
        if(this.k.getDismissOnBackPress() && Build.VERSION.SDK_INT >= 33) {
            if(this.y == null) {
                this.y = f.createBackCallback(this.j);
            }
            f.maybeRegisterBackCallback(this, this.y);
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x.stop();
        this.x.clear();
        if(Build.VERSION.SDK_INT >= 33) {
            f.maybeUnregisterBackCallback(this, this.y);
        }
        this.y = null;
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(!this.k.getDismissOnClickOutside()) {
            return super.onTouchEvent(motionEvent0);
        }
        if(motionEvent0 != null && motionEvent0.getAction() == 0 && (motionEvent0.getX() < 0.0f || motionEvent0.getX() >= ((float)this.getWidth()) || motionEvent0.getY() < 0.0f || motionEvent0.getY() >= ((float)this.getHeight()))) {
            U7.a a0 = this.j;
            if(a0 != null) {
                a0.invoke();
            }
            return true;
        }
        if(motionEvent0 != null && motionEvent0.getAction() == 4) {
            U7.a a1 = this.j;
            if(a1 != null) {
                a1.invoke();
            }
            return true;
        }
        return super.onTouchEvent(motionEvent0);
    }

    public final void pollForLocationOnScreenChange() {
        int v = this.B[0];
        int v1 = this.B[1];
        this.m.getLocationOnScreen(this.B);
        if(v != this.B[0] || v1 != this.B[1]) {
            this.updateParentBounds$ui_release();
        }
    }

    private final void setContent(U7.p p0) {
        this.z.setValue(p0);
    }

    public final void setContent(v v0, U7.p p0) {
        this.setParentCompositionContext(v0);
        this.setContent(p0);
        this.A = true;
    }

    @Override  // android.view.View
    public void setLayoutDirection(int v) {
    }

    private final void setParentLayoutCoordinates(N n0) {
        this.t.setValue(n0);
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection0) {
        this.r = layoutDirection0;
    }

    public final void setPopupContentSize-fhxjrPA(g0.A a0) {
        this.s.setValue(a0);
    }

    public final void setPositionProvider(t t0) {
        this.q = t0;
    }

    public final void setTestTag(String s) {
        this.l = s;
    }

    public final void show() {
        this.o.addView(this, this.p);
    }

    public final void updateParameters(U7.a a0, u u0, String s, LayoutDirection layoutDirection0) {
        this.j = a0;
        this.l = s;
        if(!A.areEqual(this.k, u0)) {
            WindowManager.LayoutParams windowManager$LayoutParams0 = this.p;
            if(u0.getUsePlatformDefaultWidth() && !this.k.getUsePlatformDefaultWidth()) {
                windowManager$LayoutParams0.width = -2;
                windowManager$LayoutParams0.height = -2;
            }
            this.k = u0;
            windowManager$LayoutParams0.flags = AndroidPopup_androidKt.access$flagsWithSecureFlagInherited(u0, AndroidPopup_androidKt.isFlagSecureEnabled(this.m));
            ((androidx.compose.ui.window.s)this.n).updateViewLayout(this.o, this, windowManager$LayoutParams0);
        }
        int v = androidx.compose.ui.window.o.$EnumSwitchMapping$0[layoutDirection0.ordinal()];
        int v1 = 1;
        if(v == 1) {
            v1 = 0;
        }
        else if(v != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(v1);
    }

    public final void updateParentBounds$ui_release() {
        N n0 = this.getParentLayoutCoordinates();
        if(n0 != null) {
            if(!n0.isAttached()) {
                n0 = null;
            }
            if(n0 != null) {
                long v = n0.getSize-YbymL2g();
                long v1 = O.positionInWindow(n0);
                x x0 = y.IntRect-VbeCjmY(g0.v.IntOffset(Math.round(i.getX-impl(v1)), Math.round(i.getY-impl(v1))), v);
                if(!A.areEqual(x0, this.u)) {
                    this.u = x0;
                    this.updatePosition();
                }
            }
        }
    }

    public final void updateParentLayoutCoordinates(N n0) {
        this.setParentLayoutCoordinates(n0);
        this.updateParentBounds$ui_release();
    }

    public final void updatePosition() {
        x x0 = this.u;
        if(x0 == null) {
            return;
        }
        g0.A a0 = this.getPopupContentSize-bOM6tXw();
        if(a0 != null) {
            q q0 = this.n;
            ((androidx.compose.ui.window.s)q0).getWindowVisibleDisplayFrame(this.m, this.w);
            x x1 = AndroidPopup_androidKt.access$toIntBounds(this.w);
            long v = g0.B.IntSize(x1.getWidth(), x1.getHeight());
            Ref.LongRef ref$LongRef0 = new Ref.LongRef();
            ref$LongRef0.element = g0.u.Companion.getZero-nOcc-ac();
            androidx.compose.ui.window.PopupLayout.updatePosition.1 popupLayout$updatePosition$10 = new U7.a(this, x0, v, a0.unbox-impl()) {
                final x $parentBounds;
                final long $popupContentSize;
                final Ref.LongRef $popupPosition;
                final long $windowSize;

                {
                    this.$popupPosition = ref$LongRef0;
                    PopupLayout.this = popupLayout0;
                    this.$parentBounds = x0;
                    this.$windowSize = v;
                    this.$popupContentSize = v1;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    t t0 = PopupLayout.this.getPositionProvider();
                    LayoutDirection layoutDirection0 = PopupLayout.this.getParentLayoutDirection();
                    this.$popupPosition.element = t0.calculatePosition-llwVHH4(this.$parentBounds, this.$windowSize, layoutDirection0, this.$popupContentSize);
                }
            };
            this.x.observeReads(this, PopupLayout.C, popupLayout$updatePosition$10);
            WindowManager.LayoutParams windowManager$LayoutParams0 = this.p;
            windowManager$LayoutParams0.x = g0.u.getX-impl(ref$LongRef0.element);
            windowManager$LayoutParams0.y = g0.u.getY-impl(ref$LongRef0.element);
            if(this.k.getExcludeFromSystemGesture()) {
                q0.setGestureExclusionRects(this, g0.A.getWidth-impl(v), g0.A.getHeight-impl(v));
            }
            ((androidx.compose.ui.window.s)q0).updateViewLayout(this.o, this, windowManager$LayoutParams0);
        }
    }
}

