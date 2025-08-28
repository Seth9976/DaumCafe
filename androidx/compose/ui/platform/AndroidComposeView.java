package androidx.compose.ui.platform;

import N.j;
import O.r;
import R.d;
import S.b;
import T.g;
import U7.a;
import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent.PointerCoords;
import android.view.MotionEvent.PointerProperties;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTransactionsKt;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.B;
import androidx.compose.ui.input.pointer.C;
import androidx.compose.ui.input.pointer.D;
import androidx.compose.ui.input.pointer.E;
import androidx.compose.ui.input.pointer.K;
import androidx.compose.ui.input.pointer.N;
import androidx.compose.ui.input.pointer.O;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.input.pointer.h;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.O0;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.LayoutNode.UsageByParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.U0;
import androidx.compose.ui.node.W0;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.e1;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.node.v0;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.semantics.f;
import androidx.compose.ui.text.input.S;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.w;
import androidx.core.view.G0;
import androidx.core.view.K0;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.i;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import g0.c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlinx.coroutines.V;

public final class AndroidComposeView extends ViewGroup implements N, X0, P1, i {
    public static final int $stable;
    public boolean A;
    public static Class A0;
    public final q B;
    public static Method B0;
    public final OwnerSnapshotObserver C;
    public static final v Companion;
    public boolean D;
    public o0 E;
    public F0 F;
    public c G;
    public boolean H;
    public final n0 I;
    public final m0 J;
    public long K;
    public final int[] L;
    public final float[] M;
    public final float[] N;
    public final float[] O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public final D0 T;
    public final a2 U;
    public l V;
    public final s W;
    public final t a0;
    public long b;
    public final u b0;
    public final boolean c;
    public final TextInputServiceAndroid c0;
    public final Y d;
    public final a0 d0;
    public final D0 e;
    public final AtomicReference e0;
    public final FocusOwnerImpl f;
    public final A0 f0;
    public m g;
    public final d0 g0;
    public final DragAndDropModifierOnDragListener h;
    public final D0 h0;
    public final T1 i;
    public int i0;
    public final U j;
    public final D0 j0;
    public final LayoutNode k;
    public final d k0;
    public final AndroidComposeView l;
    public final S.d l0;
    public final androidx.compose.ui.semantics.t m;
    public final ModifierLocalManager m0;
    public final AndroidComposeViewAccessibilityDelegateCompat n;
    public final AndroidTextToolbar n0;
    public AndroidContentCaptureManager o;
    public MotionEvent o0;
    public final p p;
    public long p0;
    public final u0 q;
    public final Q1 q0;
    public final j r;
    public final e r0;
    public final ArrayList s;
    public final y s0;
    public ArrayList t;
    public final z t0;
    public boolean u;
    public boolean u0;
    public boolean v;
    public final a v0;
    public final h w;
    public final r0 w0;
    public final D x;
    public boolean x0;
    public l y;
    public final ScrollCapture y0;
    public final N.a z;
    public final x z0;

    static {
        AndroidComposeView.Companion = new v(null);
        AndroidComposeView.$stable = 8;
    }

    public AndroidComposeView(Context context0, m m0) {
        super(context0);
        this.b = O.i.Companion.getUnspecified-F1C5BW0();
        this.c = true;
        ScrollCapture scrollCapture0 = null;
        this.d = new Y(null, 1, null);
        this.e = N1.mutableStateOf(g0.a.Density(context0), N1.referentialEqualityPolicy());
        f f0 = new f();
        EmptySemanticsElement emptySemanticsElement0 = new EmptySemanticsElement(f0);
        this.f = new FocusOwnerImpl(new l() {
            {
                super(1, object0, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                ((AndroidComposeView)this.receiver).registerOnEndApplyChangesListener(a0);
            }
        }, new U7.p() {
            {
                super(2, object0, AndroidComposeView.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke-7o62pno(((androidx.compose.ui.focus.e)object0), ((O.l)object1));
            }

            public final Boolean invoke-7o62pno(androidx.compose.ui.focus.e e0, O.l l0) {
                return Boolean.valueOf(AndroidComposeView.access$onRequestFocusForOwner-7o62pno(((AndroidComposeView)this.receiver), e0, l0));
            }
        }, new l() {
            {
                super(1, object0, AndroidComposeView.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((androidx.compose.ui.focus.e)object0).unbox-impl());
            }

            public final Boolean invoke-3ESFkO8(int v) {
                return Boolean.valueOf(AndroidComposeView.access$onMoveFocusInChildren-3ESFkO8(((AndroidComposeView)this.receiver), v));
            }
        }, new a() {
            {
                super(0, object0, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                AndroidComposeView.access$onClearFocusForOwner(((AndroidComposeView)this.receiver));
            }
        }, new a() {
            {
                super(0, object0, AndroidComposeView.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0);
            }

            public final O.l invoke() {
                return AndroidComposeView.access$onFetchFocusRect(((AndroidComposeView)this.receiver));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new MutablePropertyReference0Impl() {
            {
                super(object0, AndroidComposeView.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0);
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
            public Object get() {
                return ((AndroidComposeView)this.receiver).getLayoutDirection();
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
            public void set(Object object0) {
                AndroidComposeView.access$setLayoutDirection(((AndroidComposeView)this.receiver), ((LayoutDirection)object0));
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener0 = new DragAndDropModifierOnDragListener(new U7.q() {
            {
                super(3, object0, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-12SF9DM(((androidx.compose.ui.draganddrop.h)object0), ((r)object1).unbox-impl(), ((l)object2));
            }

            public final Boolean invoke-12SF9DM(androidx.compose.ui.draganddrop.h h0, long v, l l0) {
                return Boolean.valueOf(AndroidComposeView.access$startDrag-12SF9DM(((AndroidComposeView)this.receiver), h0, v, l0));
            }
        });
        this.g = m0;
        this.h = dragAndDropModifierOnDragListener0;
        this.i = new T1();
        androidx.compose.ui.platform.AndroidComposeView.keyInputModifier.1 androidComposeView$keyInputModifier$10 = new l() {
            {
                AndroidComposeView.this = androidComposeView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-ZmokQxo(((T.d)object0).unbox-impl());
            }

            public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                androidx.compose.ui.focus.e e0 = AndroidComposeView.this.getFocusDirection-P8AzH3I(keyEvent0);
                if(e0 != null && T.f.equals-impl0(g.getType-ZmokQxo(keyEvent0), T.f.Companion.getKeyDown-CS__XNY())) {
                    O.l l0 = AndroidComposeView.access$onFetchFocusRect(AndroidComposeView.this);
                    androidx.compose.ui.platform.AndroidComposeView.keyInputModifier.1.focusWasMovedOrCancelled.1 androidComposeView$keyInputModifier$1$focusWasMovedOrCancelled$10 = new l() {
                        final androidx.compose.ui.focus.e $focusDirection;

                        {
                            this.$focusDirection = e0;
                            super(1);
                        }

                        public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                            Boolean boolean0 = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, this.$focusDirection.unbox-impl());
                            return boolean0 == null ? true : Boolean.valueOf(boolean0.booleanValue());
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((FocusTargetNode)object0));
                        }
                    };
                    Boolean boolean0 = ((FocusOwnerImpl)AndroidComposeView.this.getFocusOwner()).focusSearch-ULY8qGw(e0.unbox-impl(), l0, androidComposeView$keyInputModifier$1$focusWasMovedOrCancelled$10);
                    boolean z = true;
                    if((boolean0 == null ? true : boolean0.booleanValue())) {
                        return true;
                    }
                    if(!androidx.compose.ui.focus.r.is1dFocusSearch-3ESFkO8(e0.unbox-impl())) {
                        return false;
                    }
                    Integer integer0 = k.toAndroidFocusDirection-3ESFkO8(e0.unbox-impl());
                    if(integer0 == null) {
                        throw new IllegalStateException("Invalid focus direction");
                    }
                    int v = integer0.intValue();
                    Rect rect0 = l0 == null ? null : k1.toAndroidRect(l0);
                    if(rect0 == null) {
                        throw new IllegalStateException("Invalid rect");
                    }
                    View view0 = AndroidComposeView.access$findNextNonChildView(AndroidComposeView.this, v);
                    if(A.areEqual(view0, AndroidComposeView.this)) {
                        view0 = null;
                    }
                    if(view0 != null && k.requestInteropFocus(view0, v, rect0)) {
                        return true;
                    }
                    if(!((FocusOwnerImpl)AndroidComposeView.this.getFocusOwner()).clearFocus-I7lrPNg(false, true, false, e0.unbox-impl())) {
                        return true;
                    }
                    androidx.compose.ui.platform.AndroidComposeView.keyInputModifier.1.1 androidComposeView$keyInputModifier$1$10 = new l() {
                        final androidx.compose.ui.focus.e $focusDirection;

                        {
                            this.$focusDirection = e0;
                            super(1);
                        }

                        public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                            Boolean boolean0 = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, this.$focusDirection.unbox-impl());
                            return boolean0 == null ? true : Boolean.valueOf(boolean0.booleanValue());
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((FocusTargetNode)object0));
                        }
                    };
                    Boolean boolean1 = ((FocusOwnerImpl)AndroidComposeView.this.getFocusOwner()).focusSearch-ULY8qGw(e0.unbox-impl(), null, androidComposeView$keyInputModifier$1$10);
                    if(boolean1 != null) {
                        z = boolean1.booleanValue();
                    }
                    return Boolean.valueOf(z);
                }
                return false;
            }
        };
        w w0 = androidx.compose.ui.input.key.a.onKeyEvent(w.Companion, androidComposeView$keyInputModifier$10);
        w w1 = androidx.compose.ui.input.rotary.a.onRotaryScrollEvent(w.Companion, androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1.INSTANCE);
        this.j = new U();
        LayoutNode layoutNode0 = new LayoutNode(false, 0, 3, null);
        layoutNode0.setMeasurePolicy(RootMeasurePolicy.INSTANCE);
        layoutNode0.setDensity(this.getDensity());
        layoutNode0.setModifier(emptySemanticsElement0.then(w1).then(w0).then(((FocusOwnerImpl)this.getFocusOwner()).getModifier()).then(dragAndDropModifierOnDragListener0.getModifier()));
        this.k = layoutNode0;
        this.l = this;
        this.m = new androidx.compose.ui.semantics.t(this.getRoot(), f0);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0 = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.n = androidComposeViewAccessibilityDelegateCompat0;
        this.o = new AndroidContentCaptureManager(this, new a() {
            {
                super(0, object0, X.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
            }

            public final Y.e invoke() {
                return X.access$getContentCaptureSessionCompat(((View)this.receiver));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.p = new p(context0);
        this.q = androidx.compose.ui.graphics.k.GraphicsContext(this);
        this.r = new j();
        this.s = new ArrayList();
        this.w = new h();
        this.x = new D(this.getRoot());
        this.y = androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1.INSTANCE;
        this.z = new N.a(this, this.getAutofillTree());
        this.B = new q(context0);
        this.C = new OwnerSnapshotObserver(new l() {
            {
                AndroidComposeView.this = androidComposeView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a)object0));
                return L.INSTANCE;
            }

            public final void invoke(a a0) {
                Handler handler0 = AndroidComposeView.this.getHandler();
                if((handler0 == null ? null : handler0.getLooper()) == Looper.myLooper()) {
                    a0.invoke();
                    return;
                }
                Handler handler1 = AndroidComposeView.this.getHandler();
                if(handler1 != null) {
                    handler1.post(new z(a0, 0));
                }
            }

            private static final void invoke$lambda$0(a a0) {
                a0.invoke();
            }
        });
        this.I = new n0(this.getRoot());
        this.J = new m0(ViewConfiguration.get(context0));
        this.K = g0.v.IntOffset(0x7FFFFFFF, 0x7FFFFFFF);
        this.L = new int[]{0, 0};
        float[] arr_f = I0.constructor-impl$default(null, 1, null);
        this.M = arr_f;
        this.N = I0.constructor-impl$default(null, 1, null);
        this.O = I0.constructor-impl$default(null, 1, null);
        this.P = -1L;
        this.R = O.i.Companion.getInfinite-F1C5BW0();
        this.S = true;
        this.T = S1.mutableStateOf$default(null, null, 2, null);
        this.U = N1.derivedStateOf(new a() {
            {
                AndroidComposeView.this = androidComposeView0;
                super(0);
            }

            public final androidx.compose.ui.platform.w invoke() {
                return AndroidComposeView.access$get_viewTreeOwners(AndroidComposeView.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.W = new s(this);
        this.a0 = new t(this);
        this.b0 = new u(this);
        TextInputServiceAndroid textInputServiceAndroid0 = new TextInputServiceAndroid(this, this);
        this.c0 = textInputServiceAndroid0;
        this.d0 = new a0(((S)X.getPlatformTextInputServiceInterceptor().invoke(textInputServiceAndroid0)));
        this.e0 = SessionMutex.constructor-impl();
        this.f0 = new A0(this.getTextInputService());
        this.g0 = new d0(context0);
        this.h0 = N1.mutableStateOf(androidx.compose.ui.text.font.w.createFontFamilyResolver(context0), N1.referentialEqualityPolicy());
        Configuration configuration0 = context0.getResources().getConfiguration();
        int v = Build.VERSION.SDK_INT;
        this.i0 = v < 0x1F ? 0 : T1.a.a(configuration0);
        LayoutDirection layoutDirection0 = k.toLayoutDirection(context0.getResources().getConfiguration().getLayoutDirection());
        if(layoutDirection0 == null) {
            layoutDirection0 = LayoutDirection.Ltr;
        }
        this.j0 = S1.mutableStateOf$default(layoutDirection0, null, 2, null);
        this.k0 = new d(this);
        this.l0 = new S.d((this.isInTouchMode() ? b.Companion.getTouch-aOaMEAU() : b.Companion.getKeyboard-aOaMEAU()), new l() {
            {
                AndroidComposeView.this = androidComposeView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-iuPiT84(((b)object0).unbox-impl());
            }

            public final Boolean invoke-iuPiT84(int v) {
                S.a a0 = b.Companion;
                if(b.equals-impl0(v, a0.getTouch-aOaMEAU())) {
                    return Boolean.valueOf(AndroidComposeView.this.isInTouchMode());
                }
                if(b.equals-impl0(v, a0.getKeyboard-aOaMEAU())) {
                    return AndroidComposeView.this.isInTouchMode() ? Boolean.valueOf(AndroidComposeView.this.requestFocusFromTouch()) : true;
                }
                return false;
            }
        }, null);
        this.m0 = new ModifierLocalManager(this);
        this.n0 = new AndroidTextToolbar(this);
        this.q0 = new Q1();
        this.r0 = new e(new a[16], 0);
        this.s0 = new y(this);
        this.t0 = new z(this, 1);
        this.v0 = new a() {
            {
                AndroidComposeView.this = androidComposeView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                MotionEvent motionEvent0 = AndroidComposeView.access$getPreviousMotionEvent$p(AndroidComposeView.this);
                if(motionEvent0 != null) {
                    switch(motionEvent0.getActionMasked()) {
                        case 7: 
                        case 9: {
                            long v = SystemClock.uptimeMillis();
                            AndroidComposeView.access$setRelayoutTime$p(AndroidComposeView.this, v);
                            AndroidComposeView.this.post(AndroidComposeView.access$getResendMotionEventRunnable$p(AndroidComposeView.this));
                            break;
                        }
                    }
                }
            }
        };
        s0 s00 = v < 29 ? new s0(arr_f, null) : new androidx.compose.ui.platform.u0();
        this.w0 = s00;
        this.addOnAttachStateChangeListener(this.o);
        this.setWillNotDraw(false);
        this.setFocusable(true);
        W.INSTANCE.focusable(this, 1, false);
        this.setFocusableInTouchMode(true);
        this.setClipChildren(false);
        G0.setAccessibilityDelegate(this, androidComposeViewAccessibilityDelegateCompat0);
        l l0 = P1.Companion.getOnViewCreatedCallback();
        if(l0 != null) {
            l0.invoke(this);
        }
        this.setOnDragListener(dragAndDropModifierOnDragListener0);
        this.getRoot().attach$ui_release(this);
        if(v >= 29) {
            Q.INSTANCE.disallowForceDark(this);
        }
        if(v >= 0x1F) {
            scrollCapture0 = new ScrollCapture();
        }
        this.y0 = scrollCapture0;
        this.z0 = new x(this);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/Configuration;", "it", "Lkotlin/L;", "invoke", "(Landroid/content/res/Configuration;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1.INSTANCE = new androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1();
            }

            public androidx.compose.ui.platform.AndroidComposeView.configurationChangeObserver.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Configuration)object0));
                return L.INSTANCE;
            }

            public final void invoke(Configuration configuration0) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LV/c;", "it", "", "invoke", "(LV/c;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1.INSTANCE = new androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1();
            }

            public androidx.compose.ui.platform.AndroidComposeView.rotaryInputModifier.1() {
                super(1);
            }

            public final Boolean invoke(V.c c0) {
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((V.c)object0));
            }
        }

    }

    public static void a(ViewGroup viewGroup0) {
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = viewGroup0.getChildAt(v1);
            if(view0 instanceof AndroidComposeView) {
                ((AndroidComposeView)view0).onEndApplyChanges();
            }
            else if(view0 instanceof ViewGroup) {
                AndroidComposeView.a(((ViewGroup)view0));
            }
        }
    }

    public static final void access$addExtraDataToAccessibilityNodeInfoHelper(AndroidComposeView androidComposeView0, int v, AccessibilityNodeInfo accessibilityNodeInfo0, String s) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0 = androidComposeView0.n;
        if(A.areEqual(s, androidComposeViewAccessibilityDelegateCompat0.getExtraDataTestTraversalBeforeVal$ui_release())) {
            int v1 = androidComposeViewAccessibilityDelegateCompat0.getIdToBeforeMap$ui_release().getOrDefault(v, -1);
            if(v1 != -1) {
                accessibilityNodeInfo0.getExtras().putInt(s, v1);
            }
        }
        else if(A.areEqual(s, androidComposeViewAccessibilityDelegateCompat0.getExtraDataTestTraversalAfterVal$ui_release())) {
            int v2 = androidComposeViewAccessibilityDelegateCompat0.getIdToAfterMap$ui_release().getOrDefault(v, -1);
            if(v2 != -1) {
                accessibilityNodeInfo0.getExtras().putInt(s, v2);
            }
        }
    }

    public static final View access$findNextNonChildView(AndroidComposeView androidComposeView0, int v) {
        androidComposeView0.getClass();
        View view0 = androidComposeView0;
        while(view0 != null) {
            FocusFinder focusFinder0 = FocusFinder.getInstance();
            View view1 = androidComposeView0.getRootView();
            A.checkNotNull(view1, "null cannot be cast to non-null type android.view.ViewGroup");
            view0 = focusFinder0.findNextFocus(((ViewGroup)view1), view0, v);
            if(view0 != null && !X.access$containsDescendant(androidComposeView0, view0)) {
                return view0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final AndroidComposeViewAccessibilityDelegateCompat access$getComposeAccessibilityDelegate$p(AndroidComposeView androidComposeView0) {
        return androidComposeView0.n;
    }

    public static final y access$getResendMotionEventRunnable$p(AndroidComposeView androidComposeView0) {
        return androidComposeView0.s0;
    }

    public static final androidx.compose.ui.platform.w access$get_viewTreeOwners(AndroidComposeView androidComposeView0) {
        return androidComposeView0.get_viewTreeOwners();
    }

    public static final void access$onClearFocusForOwner(AndroidComposeView androidComposeView0) {
        if(androidComposeView0.isFocused() || androidComposeView0.hasFocus()) {
            androidComposeView0.clearFocus();
        }
    }

    public static final O.l access$onFetchFocusRect(AndroidComposeView androidComposeView0) {
        return androidComposeView0.j();
    }

    public static final boolean access$onMoveFocusInChildren-3ESFkO8(AndroidComposeView androidComposeView0, int v) {
        androidComposeView0.getClass();
        if(!androidx.compose.ui.focus.e.equals-impl0(v, androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s()) && !androidx.compose.ui.focus.e.equals-impl0(v, androidx.compose.ui.focus.e.Companion.getExit-dhqQ-8s())) {
            Integer integer0 = k.toAndroidFocusDirection-3ESFkO8(v);
            if(integer0 == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int v1 = integer0.intValue();
            O.l l0 = androidComposeView0.j();
            Rect rect0 = l0 == null ? null : k1.toAndroidRect(l0);
            FocusFinder focusFinder0 = FocusFinder.getInstance();
            View view0 = rect0 == null ? focusFinder0.findNextFocus(androidComposeView0, androidComposeView0.findFocus(), v1) : focusFinder0.findNextFocusFromRect(androidComposeView0, rect0, v1);
            return view0 == null ? false : k.requestInteropFocus(view0, v1, rect0);
        }
        return false;
    }

    public static final boolean access$onRequestFocusForOwner-7o62pno(AndroidComposeView androidComposeView0, androidx.compose.ui.focus.e e0, O.l l0) {
        if(!androidComposeView0.isFocused() && !androidComposeView0.hasFocus()) {
            if(e0 != null) {
                Integer integer0 = k.toAndroidFocusDirection-3ESFkO8(e0.unbox-impl());
                if(integer0 != null) {
                    int v = (int)integer0;
                    return l0 == null ? androidComposeView0.super.requestFocus(v, null) : androidComposeView0.super.requestFocus(v, k1.toAndroidRect(l0));
                }
            }
            return l0 == null ? androidComposeView0.super.requestFocus(130, null) : androidComposeView0.super.requestFocus(130, k1.toAndroidRect(l0));
        }
        return true;
    }

    public static final void access$setLayoutDirection(AndroidComposeView androidComposeView0, LayoutDirection layoutDirection0) {
        androidComposeView0.setLayoutDirection(layoutDirection0);
    }

    public static final void access$setRelayoutTime$p(AndroidComposeView androidComposeView0, long v) {
        androidComposeView0.p0 = v;
    }

    public static final boolean access$startDrag-12SF9DM(AndroidComposeView androidComposeView0, androidx.compose.ui.draganddrop.h h0, long v, l l0) {
        Resources resources0 = androidComposeView0.getContext().getResources();
        androidx.compose.ui.draganddrop.a a0 = new androidx.compose.ui.draganddrop.a(g0.g.Density(resources0.getDisplayMetrics().density, resources0.getConfiguration().fontScale), v, l0, null);
        return androidx.compose.ui.platform.S.INSTANCE.startDragAndDrop(androidComposeView0, h0, a0);
    }

    public final void addAndroidView(AndroidViewHolder androidViewHolder0, LayoutNode layoutNode0) {
        this.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(androidViewHolder0, layoutNode0);
        this.getAndroidViewsHandler$ui_release().addView(androidViewHolder0);
        this.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode0, androidViewHolder0);
        androidViewHolder0.setImportantForAccessibility(1);
        G0.setAccessibilityDelegate(androidViewHolder0, new AndroidComposeView.addAndroidView.1(this, layoutNode0, this));
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
        this.addView(view0, -1);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v) {
        A.checkNotNull(view0);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            viewGroup$LayoutParams0 = this.generateDefaultLayoutParams();
        }
        this.addView(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, int v1) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.generateDefaultLayoutParams();
        viewGroup$LayoutParams0.width = v;
        viewGroup$LayoutParams0.height = v1;
        this.addView(view0, -1, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.addViewInLayout(view0, v, viewGroup$LayoutParams0, true);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.addView(view0, -1, viewGroup$LayoutParams0);
    }

    @Override  // android.view.View
    public void autofill(SparseArray sparseArray0) {
        N.a a0 = this.z;
        if(a0 != null) {
            N.c.performAutofill(a0, sparseArray0);
        }
    }

    public static long b(int v) {
        int v1 = View.MeasureSpec.getMode(v);
        int v2 = View.MeasureSpec.getSize(v);
        switch(v1) {
            case 0x80000000: {
                return AndroidComposeView.k(0, v2);
            }
            case 0: {
                return AndroidComposeView.k(0, 0x7FFFFFFF);
            }
            default: {
                if(v1 != 0x40000000) {
                    throw new IllegalStateException();
                }
                return AndroidComposeView.k(v2, v2);
            }
        }
    }

    public final Object boundsUpdatesAccessibilityEventLoop(kotlin.coroutines.d d0) {
        Object object0 = this.n.boundsUpdatesEventLoop$ui_release(d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object boundsUpdatesContentCaptureEventLoop(kotlin.coroutines.d d0) {
        Object object0 = this.o.boundsUpdatesEventLoop$ui_release(d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static View c(int v, View view0) {
        if(Build.VERSION.SDK_INT < 29) {
            Method method0 = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            method0.setAccessible(true);
            if(A.areEqual(method0.invoke(view0, null), v)) {
                return view0;
            }
            if(view0 instanceof ViewGroup) {
                int v1 = ((ViewGroup)view0).getChildCount();
                for(int v2 = 0; v2 < v1; ++v2) {
                    View view1 = AndroidComposeView.c(v, ((ViewGroup)view0).getChildAt(v2));
                    if(view1 != null) {
                        return view1;
                    }
                }
            }
        }
        return null;
    }

    @Override  // androidx.compose.ui.node.X0
    public long calculateLocalPosition-MK-Hz9U(long v) {
        this.l();
        return I0.map-MK-Hz9U(this.O, v);
    }

    @Override  // androidx.compose.ui.node.X0
    public long calculatePositionInWindow-MK-Hz9U(long v) {
        this.l();
        return I0.map-MK-Hz9U(this.N, v);
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        return this.n.canScroll-0AR0LA0$ui_release(false, v, this.b);
    }

    @Override  // android.view.View
    public boolean canScrollVertically(int v) {
        return this.n.canScroll-0AR0LA0$ui_release(true, v, this.b);
    }

    @Override  // androidx.compose.ui.node.X0
    public U0 createLayer(U7.p p0, a a0, GraphicsLayer graphicsLayer0) {
        if(graphicsLayer0 != null) {
            return new GraphicsLayerOwnerLayer(graphicsLayer0, null, this, p0, a0);
        }
        U0 u00 = (U0)this.q0.pop();
        if(u00 != null) {
            u00.reuseLayer(p0, a0);
            return u00;
        }
        if(this.isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new GraphicsLayerOwnerLayer(this.getGraphicsContext().createGraphicsLayer(), this.getGraphicsContext(), this, p0, a0);
        }
        if(this.isHardwareAccelerated() && this.S) {
            try {
                return new RenderNodeLayer(this, p0, a0);
            }
            catch(Throwable unused_ex) {
                this.S = false;
            }
        }
        if(this.F == null) {
            H1 h10 = J1.Companion;
            if(!h10.getHasRetrievedMethod()) {
                h10.updateDisplayList(new View(this.getContext()));
            }
            F0 f00 = h10.getShouldUseDispatchDraw() ? new F0(this.getContext()) : new K1(this.getContext());
            this.F = f00;
            this.addView(f00);
        }
        F0 f01 = this.F;
        A.checkNotNull(f01);
        return new J1(this, f01, p0, a0);
    }

    public final int d(MotionEvent motionEvent0) {
        int v5;
        this.removeCallbacks(this.s0);
        try {
            this.P = AnimationUtils.currentAnimationTimeMillis();
            this.w0.calculateMatrixToWindow-EL8BTi8(this, this.N);
            P0.invertTo-JiSxe2E(this.N, this.O);
            long v = O.j.Offset(motionEvent0.getX(), motionEvent0.getY());
            long v1 = I0.map-MK-Hz9U(this.N, v);
            this.R = O.j.Offset(motionEvent0.getRawX() - O.i.getX-impl(v1), motionEvent0.getRawY() - O.i.getY-impl(v1));
            boolean z = true;
            this.Q = true;
            this.measureAndLayout(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int v2 = motionEvent0.getActionMasked();
                MotionEvent motionEvent1 = this.o0;
                boolean z1 = motionEvent1 == null || motionEvent1.getToolType(0) != 3 ? false : true;
                D d0 = this.x;
                if(motionEvent1 != null && (motionEvent1.getSource() != motionEvent0.getSource() || motionEvent1.getToolType(0) != motionEvent0.getToolType(0))) {
                    if(motionEvent1.getButtonState() == 0) {
                        switch(motionEvent1.getActionMasked()) {
                            case 0: 
                            case 2: 
                            case 6: {
                                d0.processCancel();
                                break;
                            }
                            default: {
                                if(motionEvent1.getActionMasked() != 10 && z1) {
                                    this.o(motionEvent1, 10, motionEvent1.getEventTime(), true);
                                }
                            }
                        }
                    }
                    else {
                        d0.processCancel();
                    }
                }
                if(!z1 && motionEvent0.getToolType(0) == 3 && (v2 != 3 && v2 != 9) && this.h(motionEvent0)) {
                    this.o(motionEvent0, 9, motionEvent0.getEventTime(), true);
                }
                if(motionEvent1 != null) {
                    motionEvent1.recycle();
                }
                if(this.o0 != null && this.o0.getAction() == 10) {
                    int v3 = this.o0 == null ? -1 : this.o0.getPointerId(0);
                    int v4 = motionEvent0.getAction();
                    h h0 = this.w;
                    if(v4 != 9 || motionEvent0.getHistorySize() != 0) {
                        if(motionEvent0.getAction() == 0 && motionEvent0.getHistorySize() == 0) {
                            float f = NaNf;
                            float f1 = this.o0 == null ? NaNf : this.o0.getX();
                            MotionEvent motionEvent2 = this.o0;
                            if(motionEvent2 != null) {
                                f = motionEvent2.getY();
                            }
                            boolean z2 = f1 != motionEvent0.getX() || f != motionEvent0.getY();
                            if((this.o0 == null ? -1L : this.o0.getEventTime()) == motionEvent0.getEventTime()) {
                                z = false;
                            }
                            if(z2 || z) {
                                if(v3 >= 0) {
                                    h0.endStream(v3);
                                }
                                d0.clearPreviouslyHitModifierNodes();
                            }
                        }
                    }
                    else if(v3 >= 0) {
                        h0.endStream(v3);
                    }
                }
                this.o0 = MotionEvent.obtainNoHistory(motionEvent0);
                v5 = this.n(motionEvent0);
            }
            catch(Throwable throwable1) {
                Trace.endSection();
                throw throwable1;
            }
            Trace.endSection();
            this.Q = false;
            return v5;
        }
        catch(Throwable throwable0) {
            this.Q = false;
            throw throwable0;
        }
    }

    @Override  // android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas0) {
        if(!this.isAttachedToWindow()) {
            AndroidComposeView.e(this.getRoot());
        }
        X0.measureAndLayout$default(this, false, 1, null);
        androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
        this.u = true;
        this.j.getAndroidCanvas().setInternalCanvas(canvas0);
        this.getRoot().draw$ui_release(this.j.getAndroidCanvas(), null);
        this.j.getAndroidCanvas().setInternalCanvas(this.j.getAndroidCanvas().getInternalCanvas());
        ArrayList arrayList0 = this.s;
        if(!arrayList0.isEmpty()) {
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((U0)arrayList0.get(v1)).updateDisplayList();
            }
        }
        if(J1.Companion.getShouldUseDispatchDraw()) {
            int v2 = canvas0.save();
            canvas0.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas0);
            canvas0.restoreToCount(v2);
        }
        arrayList0.clear();
        this.u = false;
        ArrayList arrayList1 = this.t;
        if(arrayList1 != null) {
            A.checkNotNull(arrayList1);
            arrayList0.addAll(arrayList1);
            arrayList1.clear();
        }
    }

    @Override  // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent0) {
        if(this.u0) {
            z z0 = this.t0;
            this.removeCallbacks(z0);
            if(motionEvent0.getActionMasked() == 8) {
                this.u0 = false;
            }
            else {
                z0.run();
            }
        }
        if(motionEvent0.getActionMasked() == 8 && (!AndroidComposeView.g(motionEvent0) && this.isAttachedToWindow())) {
            if(motionEvent0.isFromSource(0x400000)) {
                ViewConfiguration viewConfiguration0 = ViewConfiguration.get(this.getContext());
                float f = motionEvent0.getAxisValue(26);
                return ((FocusOwnerImpl)this.getFocusOwner()).dispatchRotaryEvent(new V.c(K0.getScaledVerticalScrollFactor(viewConfiguration0, this.getContext()) * -f, K0.getScaledHorizontalScrollFactor(viewConfiguration0, this.getContext()) * -f, motionEvent0.getEventTime(), motionEvent0.getDeviceId()));
            }
            return O.getDispatchedToAPointerInputModifier-impl(this.d(motionEvent0));
        }
        return super.dispatchGenericMotionEvent(motionEvent0);
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchHoverEvent(MotionEvent motionEvent0) {
        z z0 = this.t0;
        if(this.u0) {
            this.removeCallbacks(z0);
            z0.run();
        }
        if(!AndroidComposeView.g(motionEvent0) && this.isAttachedToWindow()) {
            this.n.dispatchHoverEvent$ui_release(motionEvent0);
            switch(motionEvent0.getActionMasked()) {
                case 7: {
                    return this.i(motionEvent0) ? O.getDispatchedToAPointerInputModifier-impl(this.d(motionEvent0)) : false;
                }
                case 10: {
                    if(this.h(motionEvent0)) {
                        if(motionEvent0.getToolType(0) == 3 && motionEvent0.getButtonState() != 0) {
                            return false;
                        }
                        MotionEvent motionEvent1 = this.o0;
                        if(motionEvent1 != null) {
                            motionEvent1.recycle();
                        }
                        this.o0 = MotionEvent.obtainNoHistory(motionEvent0);
                        this.u0 = true;
                        this.postDelayed(z0, 8L);
                        return false;
                    }
                    return O.getDispatchedToAPointerInputModifier-impl(this.d(motionEvent0));
                }
                default: {
                    return O.getDispatchedToAPointerInputModifier-impl(this.d(motionEvent0));
                }
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(this.isFocused()) {
            int v = K.constructor-impl(keyEvent0.getMetaState());
            this.i.setKeyboardModifiers-5xRPYO0(v);
            return FocusOwner.dispatchKeyEvent-YhN2O0w$default(this.getFocusOwner(), keyEvent0, null, 2, null) || super.dispatchKeyEvent(keyEvent0);
        }
        return ((FocusOwnerImpl)this.getFocusOwner()).dispatchKeyEvent-YhN2O0w(keyEvent0, new a(keyEvent0) {
            final KeyEvent $event;

            {
                AndroidComposeView.this = androidComposeView0;
                this.$event = keyEvent0;
                super(0);
            }

            public final Boolean invoke() {
                return Boolean.valueOf(AndroidComposeView.this.super.dispatchKeyEvent(this.$event));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    // 去混淆评级： 低(30)
    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent0) {
        return this.isFocused() && ((FocusOwnerImpl)this.getFocusOwner()).dispatchInterceptedSoftKeyboardEvent-ZmokQxo(keyEvent0) || super.dispatchKeyEventPreIme(keyEvent0);
    }

    @Override  // android.view.ViewGroup
    public void dispatchProvideStructure(ViewStructure viewStructure0) {
        super.dispatchProvideStructure(viewStructure0);
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        if(this.u0) {
            z z0 = this.t0;
            this.removeCallbacks(z0);
            MotionEvent motionEvent1 = this.o0;
            A.checkNotNull(motionEvent1);
            if(motionEvent0.getActionMasked() != 0 || motionEvent1.getSource() != motionEvent0.getSource() || motionEvent1.getToolType(0) != motionEvent0.getToolType(0)) {
                z0.run();
            }
            else {
                this.u0 = false;
            }
        }
        if(AndroidComposeView.g(motionEvent0) || !this.isAttachedToWindow() || motionEvent0.getActionMasked() == 2 && !this.i(motionEvent0)) {
            return false;
        }
        int v = this.d(motionEvent0);
        if(O.getAnyMovementConsumed-impl(v)) {
            this.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return O.getDispatchedToAPointerInputModifier-impl(v);
    }

    public final void drawAndroidView(AndroidViewHolder androidViewHolder0, Canvas canvas0) {
        this.getAndroidViewsHandler$ui_release().drawView(androidViewHolder0, canvas0);
    }

    public static void e(LayoutNode layoutNode0) {
        layoutNode0.invalidateLayers$ui_release();
        e e0 = layoutNode0.get_children$ui_release();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                AndroidComposeView.e(((LayoutNode)arr_object[v1]));
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void f(LayoutNode layoutNode0) {
        int v = 0;
        n0.requestRemeasure$default(this.I, layoutNode0, false, 2, null);
        e e0 = layoutNode0.get_children$ui_release();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            while(true) {
                this.f(((LayoutNode)arr_object[v]));
                ++v;
                if(v >= v1) {
                    break;
                }
            }
        }
    }

    public final View findViewByAccessibilityIdTraversal(int v) {
        try {
            if(Build.VERSION.SDK_INT < 29) {
                return AndroidComposeView.c(v, this);
            }
            Method method0 = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            method0.setAccessible(true);
            Object object0 = method0.invoke(this, v);
            return object0 instanceof View ? ((View)object0) : null;
        }
        catch(NoSuchMethodException unused_ex) {
        }
        return null;
    }

    @Override  // android.view.ViewGroup
    public View focusSearch(View view0, int v) {
        if(view0 != null) {
            O.l l0 = k.calculateBoundingRect(view0);
            androidx.compose.ui.focus.e e0 = k.toFocusDirection(v);
            if(A.areEqual(((FocusOwnerImpl)this.getFocusOwner()).focusSearch-ULY8qGw((e0 == null ? androidx.compose.ui.focus.e.Companion.getDown-dhqQ-8s() : e0.unbox-impl()), l0, androidx.compose.ui.platform.AndroidComposeView.focusSearch.1.INSTANCE), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view0, v);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/focus/FocusTargetNode;", "invoke", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.AndroidComposeView.focusSearch.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.AndroidComposeView.focusSearch.1 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeView.focusSearch.1.INSTANCE = new androidx.compose.ui.platform.AndroidComposeView.focusSearch.1();
            }

            public androidx.compose.ui.platform.AndroidComposeView.focusSearch.1() {
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        }

    }

    @Override  // androidx.compose.ui.platform.P1
    public void forceAccessibilityForTesting(boolean z) {
        this.n.setAccessibilityForceEnabledForTesting$ui_release(z);
    }

    @Override  // androidx.compose.ui.node.X0
    public void forceMeasureTheSubtree(LayoutNode layoutNode0, boolean z) {
        this.I.forceMeasureTheSubtree(layoutNode0, z);
    }

    public static boolean g(MotionEvent motionEvent0) {
        boolean z;
        float f = motionEvent0.getX();
        if(Float.isInfinite(f) || Float.isNaN(f)) {
            z = true;
        }
        else {
            float f1 = motionEvent0.getY();
            if(Float.isInfinite(f1) || Float.isNaN(f1)) {
                z = true;
            }
            else {
                float f2 = motionEvent0.getRawX();
                if(Float.isInfinite(f2) || Float.isNaN(f2)) {
                    z = true;
                }
                else {
                    float f3 = motionEvent0.getRawY();
                    z = Float.isInfinite(f3) || Float.isNaN(f3);
                }
            }
        }
        if(!z) {
            int v = motionEvent0.getPointerCount();
            for(int v1 = 1; v1 < v; ++v1) {
                float f4 = motionEvent0.getX(v1);
                if(Float.isInfinite(f4) || Float.isNaN(f4)) {
                    z = true;
                }
                else {
                    float f5 = motionEvent0.getY(v1);
                    if(!Float.isInfinite(f5) && !Float.isNaN(f5) && (Build.VERSION.SDK_INT < 29 || T0.INSTANCE.isValidMotionEvent(motionEvent0, v1))) {
                        z = false;
                    }
                }
                if(z) {
                    break;
                }
            }
        }
        return z;
    }

    @Override  // androidx.compose.ui.node.X0
    public n getAccessibilityManager() {
        return this.getAccessibilityManager();
    }

    public p getAccessibilityManager() {
        return this.p;
    }

    public final o0 getAndroidViewsHandler$ui_release() {
        if(this.E == null) {
            o0 o00 = new o0(this.getContext());
            this.E = o00;
            this.addView(o00);
            this.requestLayout();
        }
        o0 o01 = this.E;
        A.checkNotNull(o01);
        return o01;
    }

    @Override  // androidx.compose.ui.node.X0
    public N.d getAutofill() {
        return this.z;
    }

    @Override  // androidx.compose.ui.node.X0
    public j getAutofillTree() {
        return this.r;
    }

    public q getClipboardManager() {
        return this.B;
    }

    @Override  // androidx.compose.ui.node.X0
    public x0 getClipboardManager() {
        return this.getClipboardManager();
    }

    public final l getConfigurationChangeObserver() {
        return this.y;
    }

    public final AndroidContentCaptureManager getContentCaptureManager$ui_release() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.X0
    public m getCoroutineContext() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.X0, androidx.compose.ui.platform.P1
    public g0.e getDensity() {
        return (g0.e)this.e.getValue();
    }

    @Override  // androidx.compose.ui.node.X0
    public androidx.compose.ui.draganddrop.c getDragAndDropManager() {
        return this.h;
    }

    @Override  // androidx.compose.ui.node.X0
    public androidx.compose.ui.focus.e getFocusDirection-P8AzH3I(KeyEvent keyEvent0) {
        boolean z = true;
        long v = g.getKey-ZmokQxo(keyEvent0);
        T.b b0 = T.c.Companion;
        if(T.c.equals-impl0(v, b0.getTab-EK5gGoQ())) {
            return g.isShiftPressed-ZmokQxo(keyEvent0) ? androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getPrevious-dhqQ-8s()) : androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getNext-dhqQ-8s());
        }
        if(T.c.equals-impl0(v, b0.getDirectionRight-EK5gGoQ())) {
            return androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getRight-dhqQ-8s());
        }
        if(T.c.equals-impl0(v, b0.getDirectionLeft-EK5gGoQ())) {
            return androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getLeft-dhqQ-8s());
        }
        if((T.c.equals-impl0(v, b0.getDirectionUp-EK5gGoQ()) ? true : T.c.equals-impl0(v, b0.getPageUp-EK5gGoQ()))) {
            return androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getUp-dhqQ-8s());
        }
        if((T.c.equals-impl0(v, b0.getDirectionDown-EK5gGoQ()) ? true : T.c.equals-impl0(v, b0.getPageDown-EK5gGoQ()))) {
            return androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getDown-dhqQ-8s());
        }
        if(((T.c.equals-impl0(v, b0.getDirectionCenter-EK5gGoQ()) ? true : T.c.equals-impl0(v, b0.getEnter-EK5gGoQ())) ? true : T.c.equals-impl0(v, b0.getNumPadEnter-EK5gGoQ()))) {
            return androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s());
        }
        if(!T.c.equals-impl0(v, b0.getBack-EK5gGoQ())) {
            z = T.c.equals-impl0(v, b0.getEscape-EK5gGoQ());
        }
        return z ? androidx.compose.ui.focus.e.box-impl(androidx.compose.ui.focus.e.Companion.getExit-dhqQ-8s()) : null;
    }

    @Override  // androidx.compose.ui.node.X0
    public FocusOwner getFocusOwner() {
        return this.f;
    }

    @Override  // android.view.View
    public void getFocusedRect(Rect rect0) {
        L l1;
        O.l l0 = this.j();
        if(l0 == null) {
            l1 = null;
        }
        else {
            rect0.left = Math.round(l0.getLeft());
            rect0.top = Math.round(l0.getTop());
            rect0.right = Math.round(l0.getRight());
            rect0.bottom = Math.round(l0.getBottom());
            l1 = L.INSTANCE;
        }
        if(l1 == null) {
            super.getFocusedRect(rect0);
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public androidx.compose.ui.text.font.s getFontFamilyResolver() {
        return (androidx.compose.ui.text.font.s)this.h0.getValue();
    }

    @Override  // androidx.compose.ui.node.X0
    public androidx.compose.ui.text.font.p getFontLoader() {
        return this.g0;
    }

    @Override  // androidx.compose.ui.node.X0
    @kotlin.f
    public static void getFontLoader$annotations() {
    }

    @Override  // androidx.compose.ui.node.X0
    public u0 getGraphicsContext() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.X0
    public R.a getHapticFeedBack() {
        return this.k0;
    }

    @Override  // androidx.compose.ui.platform.P1
    public boolean getHasPendingMeasureOrLayout() {
        return this.I.getHasPendingMeasureOrLayout();
    }

    @Override  // androidx.compose.ui.node.X0
    public S.c getInputModeManager() {
        return this.l0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.P;
    }

    public static void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    @Override  // androidx.compose.ui.node.X0
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection)this.j0.getValue();
    }

    @Override  // androidx.compose.ui.node.X0
    public long getMeasureIteration() {
        return this.I.getMeasureIteration();
    }

    @Override  // androidx.compose.ui.node.X0
    public ModifierLocalManager getModifierLocalManager() {
        return this.m0;
    }

    @Override  // androidx.compose.ui.node.X0
    public M0 getPlacementScope() {
        return O0.PlacementScope(this);
    }

    @Override  // androidx.compose.ui.node.X0
    public androidx.compose.ui.input.pointer.v getPointerIconService() {
        return this.z0;
    }

    @Override  // androidx.compose.ui.node.X0
    public LayoutNode getRoot() {
        return this.k;
    }

    @Override  // androidx.compose.ui.node.X0
    public e1 getRootForTest() {
        return this.l;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            return this.y0 == null ? false : this.y0.getScrollCaptureInProgress();
        }
        return false;
    }

    @Override  // androidx.compose.ui.platform.P1
    public androidx.compose.ui.semantics.t getSemanticsOwner() {
        return this.m;
    }

    @Override  // androidx.compose.ui.node.X0
    public Y getSharedDrawScope() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.X0
    public boolean getShowLayoutBounds() {
        return this.D;
    }

    public static void getShowLayoutBounds$annotations() {
    }

    @Override  // androidx.compose.ui.node.X0
    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.C;
    }

    @Override  // androidx.compose.ui.node.X0
    public r1 getSoftwareKeyboardController() {
        return this.f0;
    }

    @Override  // androidx.compose.ui.node.X0, androidx.compose.ui.platform.P1
    public a0 getTextInputService() {
        return this.d0;
    }

    @Override  // androidx.compose.ui.node.X0
    public s1 getTextToolbar() {
        return this.n0;
    }

    @Override  // androidx.compose.ui.platform.P1
    public View getView() [...] // Inlined contents

    @Override  // androidx.compose.ui.node.X0
    public F1 getViewConfiguration() {
        return this.J;
    }

    public final androidx.compose.ui.platform.w getViewTreeOwners() {
        return (androidx.compose.ui.platform.w)this.U.getValue();
    }

    @Override  // androidx.compose.ui.node.X0
    public R1 getWindowInfo() {
        return this.i;
    }

    private final androidx.compose.ui.platform.w get_viewTreeOwners() {
        return (androidx.compose.ui.platform.w)this.T.getValue();
    }

    public final boolean h(MotionEvent motionEvent0) {
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        return 0.0f <= f && f <= ((float)this.getWidth()) && 0.0f <= f1 && f1 <= ((float)this.getHeight());
    }

    public final boolean i(MotionEvent motionEvent0) {
        if(motionEvent0.getPointerCount() != 1) {
            return true;
        }
        MotionEvent motionEvent1 = this.o0;
        return motionEvent1 == null || motionEvent1.getPointerCount() != motionEvent0.getPointerCount() || motionEvent0.getRawX() != motionEvent1.getRawX() || motionEvent0.getRawY() != motionEvent1.getRawY();
    }

    @Override  // androidx.compose.ui.platform.P1
    public void invalidateDescendants() {
        AndroidComposeView.e(this.getRoot());
    }

    @Override  // androidx.compose.ui.platform.P1
    public boolean isLifecycleInResumedState() {
        androidx.compose.ui.platform.w w0 = this.getViewTreeOwners();
        if(w0 != null) {
            F f0 = w0.getLifecycleOwner();
            if(f0 != null) {
                androidx.lifecycle.y y0 = f0.getLifecycle();
                return y0 == null ? null == Lifecycle.State.RESUMED : y0.getCurrentState() == Lifecycle.State.RESUMED;
            }
        }
        return null == Lifecycle.State.RESUMED;
    }

    public final O.l j() {
        if(this.isFocused()) {
            return ((FocusOwnerImpl)this.getFocusOwner()).getFocusRect();
        }
        View view0 = this.findFocus();
        return view0 == null ? null : k.calculateBoundingRect(view0);
    }

    public static long k(int v, int v1) {
        return ((long)v1) | ((long)v) << 0x20;
    }

    public final void l() {
        if(!this.Q) {
            long v = AnimationUtils.currentAnimationTimeMillis();
            if(v != this.P) {
                this.P = v;
                this.w0.calculateMatrixToWindow-EL8BTi8(this, this.N);
                P0.invertTo-JiSxe2E(this.N, this.O);
                ViewParent viewParent0 = this.getParent();
                View view0 = this;
                while(viewParent0 instanceof ViewGroup) {
                    view0 = (View)viewParent0;
                    viewParent0 = ((ViewGroup)view0).getParent();
                }
                view0.getLocationOnScreen(this.L);
                float f = (float)this.L[0];
                float f1 = (float)this.L[1];
                view0.getLocationInWindow(this.L);
                this.R = O.j.Offset(f - ((float)this.L[0]), f1 - ((float)this.L[1]));
            }
        }
    }

    @Override  // androidx.compose.ui.node.X0, androidx.compose.ui.input.pointer.N
    public void localToScreen-58bKbWc(float[] arr_f) {
        this.l();
        I0.timesAssign-58bKbWc(arr_f, this.N);
        X.access$preTranslate-cG2Xzmc(arr_f, O.i.getX-impl(this.R), O.i.getY-impl(this.R), this.M);
    }

    @Override  // androidx.compose.ui.node.X0, androidx.compose.ui.input.pointer.N
    public long localToScreen-MK-Hz9U(long v) {
        this.l();
        long v1 = I0.map-MK-Hz9U(this.N, v);
        return O.j.Offset(O.i.getX-impl(this.R) + O.i.getX-impl(v1), O.i.getY-impl(this.R) + O.i.getY-impl(v1));
    }

    public final void m(LayoutNode layoutNode0) {
        if(!this.isLayoutRequested() && this.isAttachedToWindow()) {
            if(layoutNode0 != null) {
                while(layoutNode0 != null && layoutNode0.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock) {
                    if(!this.H) {
                        LayoutNode layoutNode1 = layoutNode0.getParent$ui_release();
                        if(layoutNode1 != null && !layoutNode1.getHasFixedInnerContentConstraints$ui_release()) {
                            goto label_6;
                        }
                        break;
                    }
                label_6:
                    layoutNode0 = layoutNode0.getParent$ui_release();
                }
                if(layoutNode0 == this.getRoot()) {
                    this.requestLayout();
                    return;
                }
            }
            if(this.getWidth() != 0 && this.getHeight() != 0) {
                this.invalidate();
                return;
            }
            this.requestLayout();
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void measureAndLayout(boolean z) {
        n0 n00 = this.I;
        if(n00.getHasPendingMeasureOrLayout() || n00.getHasPendingOnPositionedCallbacks()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if(n00.measureAndLayout((z ? this.v0 : null))) {
                    this.requestLayout();
                }
                n0.dispatchOnPositionedCallbacks$default(n00, false, 1, null);
                if(this.v) {
                    this.getViewTreeObserver().dispatchOnGlobalLayout();
                    this.v = false;
                }
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
            Trace.endSection();
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void measureAndLayout-0kLqBqw(LayoutNode layoutNode0, long v) {
        n0 n00 = this.I;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            n00.measureAndLayout-0kLqBqw(layoutNode0, v);
            if(!n00.getHasPendingMeasureOrLayout()) {
                n0.dispatchOnPositionedCallbacks$default(n00, false, 1, null);
                if(this.v) {
                    this.getViewTreeObserver().dispatchOnGlobalLayout();
                    this.v = false;
                }
            }
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
    }

    @Override  // androidx.compose.ui.platform.P1
    public void measureAndLayoutForTest() {
        X0.measureAndLayout$default(this, false, 1, null);
    }

    public final int n(MotionEvent motionEvent0) {
        Object object1;
        if(this.x0) {
            this.x0 = false;
            int v = K.constructor-impl(motionEvent0.getMetaState());
            this.i.setKeyboardModifiers-5xRPYO0(v);
        }
        h h0 = this.w;
        B b0 = h0.convertToPointerInputEvent$ui_release(motionEvent0, this);
        D d0 = this.x;
        if(b0 != null) {
            List list0 = b0.getPointers();
            int v1 = list0.size() - 1;
            if(v1 >= 0) {
                while(true) {
                    Object object0 = list0.get(v1);
                    if(((C)object0).getDown()) {
                        object1 = object0;
                        goto label_19;
                    }
                    if(v1 - 1 < 0) {
                        break;
                    }
                    --v1;
                }
            }
            object1 = null;
        label_19:
            if(((C)object1) != null) {
                this.b = ((C)object1).getPosition-F1C5BW0();
            }
            int v2 = d0.process-BIzXfog(b0, this, this.h(motionEvent0));
            switch(motionEvent0.getActionMasked()) {
                case 0: 
                case 5: {
                    if(!O.getDispatchedToAPointerInputModifier-impl(v2)) {
                        h0.endStream(motionEvent0.getPointerId(motionEvent0.getActionIndex()));
                        return v2;
                    }
                    return v2;
                }
                default: {
                    return v2;
                }
            }
        }
        d0.processCancel();
        return E.ProcessResult(false, false);
    }

    public final void notifyLayerIsDirty$ui_release(U0 u00, boolean z) {
        ArrayList arrayList0 = this.s;
        if(z) {
            if(!this.u) {
                arrayList0.add(u00);
                return;
            }
            ArrayList arrayList2 = this.t;
            if(arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.t = arrayList2;
            }
            arrayList2.add(u00);
        }
        else if(!this.u) {
            arrayList0.remove(u00);
            ArrayList arrayList1 = this.t;
            if(arrayList1 != null) {
                arrayList1.remove(u00);
            }
        }
    }

    public final void o(MotionEvent motionEvent0, int v, long v1, boolean z) {
        int v2 = -1;
        switch(motionEvent0.getActionMasked()) {
            case 1: {
                if(v != 9 && v != 10) {
                    v2 = 0;
                }
                break;
            }
            case 6: {
                v2 = motionEvent0.getActionIndex();
            }
        }
        int v3 = motionEvent0.getPointerCount() - (v2 < 0 ? 0 : 1);
        if(v3 == 0) {
            return;
        }
        MotionEvent.PointerProperties[] arr_motionEvent$PointerProperties = new MotionEvent.PointerProperties[v3];
        for(int v4 = 0; v4 < v3; ++v4) {
            arr_motionEvent$PointerProperties[v4] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] arr_motionEvent$PointerCoords = new MotionEvent.PointerCoords[v3];
        for(int v5 = 0; v5 < v3; ++v5) {
            arr_motionEvent$PointerCoords[v5] = new MotionEvent.PointerCoords();
        }
        for(int v6 = 0; v6 < v3; ++v6) {
            int v7 = (v2 < 0 || v6 < v2 ? 0 : 1) + v6;
            motionEvent0.getPointerProperties(v7, arr_motionEvent$PointerProperties[v6]);
            MotionEvent.PointerCoords motionEvent$PointerCoords0 = arr_motionEvent$PointerCoords[v6];
            motionEvent0.getPointerCoords(v7, motionEvent$PointerCoords0);
            long v8 = this.localToScreen-MK-Hz9U(O.j.Offset(motionEvent$PointerCoords0.x, motionEvent$PointerCoords0.y));
            motionEvent$PointerCoords0.x = O.i.getX-impl(v8);
            motionEvent$PointerCoords0.y = O.i.getY-impl(v8);
        }
        int v9 = z ? 0 : motionEvent0.getButtonState();
        MotionEvent motionEvent1 = MotionEvent.obtain((motionEvent0.getDownTime() == motionEvent0.getEventTime() ? v1 : motionEvent0.getDownTime()), v1, v, v3, arr_motionEvent$PointerProperties, arr_motionEvent$PointerCoords, motionEvent0.getMetaState(), v9, motionEvent0.getXPrecision(), motionEvent0.getYPrecision(), motionEvent0.getDeviceId(), motionEvent0.getEdgeFlags(), motionEvent0.getSource(), motionEvent0.getFlags());
        B b0 = this.w.convertToPointerInputEvent$ui_release(motionEvent1, this);
        A.checkNotNull(b0);
        this.x.process-BIzXfog(b0, this, true);
        motionEvent1.recycle();
    }

    @Override  // androidx.compose.ui.node.X0
    public void onAttach(LayoutNode layoutNode0) {
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.hasWindowFocus();
        this.i.setWindowFocused(z);
        this.f(this.getRoot());
        AndroidComposeView.e(this.getRoot());
        this.getSnapshotObserver().startObserving$ui_release();
        N.a a0 = this.z;
        if(a0 != null) {
            N.g.INSTANCE.register(a0);
        }
        F f0 = ViewTreeLifecycleOwner.get(this);
        androidx.savedstate.k k0 = ViewTreeSavedStateRegistryOwner.get(this);
        androidx.compose.ui.platform.w w0 = this.getViewTreeOwners();
        androidx.lifecycle.y y0 = null;
        if(w0 == null || f0 != null && k0 != null && (f0 != w0.getLifecycleOwner() || k0 != w0.getLifecycleOwner())) {
            if(f0 == null) {
                throw new IllegalStateException("Composed into the View which doesn\'t propagate ViewTreeLifecycleOwner!");
            }
            if(k0 == null) {
                throw new IllegalStateException("Composed into the View which doesn\'t propagateViewTreeSavedStateRegistryOwner!");
            }
            if(w0 != null) {
                F f1 = w0.getLifecycleOwner();
                if(f1 != null) {
                    androidx.lifecycle.y y1 = f1.getLifecycle();
                    if(y1 != null) {
                        y1.removeObserver(this);
                    }
                }
            }
            f0.getLifecycle().addObserver(this);
            androidx.compose.ui.platform.w w1 = new androidx.compose.ui.platform.w(f0, k0);
            this.set_viewTreeOwners(w1);
            l l0 = this.V;
            if(l0 != null) {
                l0.invoke(w1);
            }
            this.V = null;
        }
        int v = this.isInTouchMode() ? b.Companion.getTouch-aOaMEAU() : b.Companion.getKeyboard-aOaMEAU();
        this.l0.setInputMode-iuPiT84(v);
        androidx.compose.ui.platform.w w2 = this.getViewTreeOwners();
        if(w2 != null) {
            F f2 = w2.getLifecycleOwner();
            if(f2 != null) {
                y0 = f2.getLifecycle();
            }
        }
        if(y0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("No lifecycle owner exists");
        }
        y0.addObserver(this);
        y0.addObserver(this.o);
        this.getViewTreeObserver().addOnGlobalLayoutListener(this.W);
        this.getViewTreeObserver().addOnScrollChangedListener(this.a0);
        this.getViewTreeObserver().addOnTouchModeChangeListener(this.b0);
        if(Build.VERSION.SDK_INT >= 0x1F) {
            androidx.compose.ui.platform.U.INSTANCE.setViewTranslationCallback(this);
        }
    }

    @Override  // android.view.View
    public boolean onCheckIsTextEditor() {
        AndroidPlatformTextInputSession androidPlatformTextInputSession0 = (AndroidPlatformTextInputSession)SessionMutex.getCurrentSession-impl(this.e0);
        return androidPlatformTextInputSession0 == null ? this.c0.isEditorFocused() : androidPlatformTextInputSession0.isReadyForConnection();
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.setDensity(g0.a.Density(this.getContext()));
        int v = Build.VERSION.SDK_INT;
        int v1 = 0;
        if((v < 0x1F ? 0 : T1.a.a(configuration0)) != this.i0) {
            if(v >= 0x1F) {
                v1 = T1.a.a(configuration0);
            }
            this.i0 = v1;
            this.setFontFamilyResolver(androidx.compose.ui.text.font.w.createFontFamilyResolver(this.getContext()));
        }
        this.y.invoke(configuration0);
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        AndroidPlatformTextInputSession androidPlatformTextInputSession0 = (AndroidPlatformTextInputSession)SessionMutex.getCurrentSession-impl(this.e0);
        return androidPlatformTextInputSession0 == null ? this.c0.createInputConnection(editorInfo0) : androidPlatformTextInputSession0.createInputConnection(editorInfo0);
    }

    @Override  // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] arr_v, int[] arr_v1, Consumer consumer0) {
        this.o.onCreateVirtualViewTranslationRequests$ui_release(arr_v, arr_v1, consumer0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    @Override  // androidx.compose.ui.node.X0
    public void onDetach(LayoutNode layoutNode0) {
        this.I.onNodeDetached(layoutNode0);
        this.requestClearInvalidObservations();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        androidx.lifecycle.y y0;
        super.onDetachedFromWindow();
        this.getSnapshotObserver().stopObserving$ui_release();
        androidx.compose.ui.platform.w w0 = this.getViewTreeOwners();
        if(w0 == null) {
            y0 = null;
        }
        else {
            F f0 = w0.getLifecycleOwner();
            y0 = f0 == null ? null : f0.getLifecycle();
        }
        if(y0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("No lifecycle owner exists");
        }
        y0.removeObserver(this.o);
        y0.removeObserver(this);
        N.a a0 = this.z;
        if(a0 != null) {
            N.g.INSTANCE.unregister(a0);
        }
        this.getViewTreeObserver().removeOnGlobalLayoutListener(this.W);
        this.getViewTreeObserver().removeOnScrollChangedListener(this.a0);
        this.getViewTreeObserver().removeOnTouchModeChangeListener(this.b0);
        if(Build.VERSION.SDK_INT >= 0x1F) {
            androidx.compose.ui.platform.U.INSTANCE.clearViewTranslationCallback(this);
        }
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
    }

    @Override  // androidx.compose.ui.node.X0
    public void onEndApplyChanges() {
        if(this.A) {
            this.getSnapshotObserver().clearInvalidObservations$ui_release();
            this.A = false;
        }
        o0 o00 = this.E;
        if(o00 != null) {
            AndroidComposeView.a(o00);
        }
        while(true) {
            e e0 = this.r0;
            if(!e0.isNotEmpty()) {
                break;
            }
            int v = e0.getSize();
            for(int v1 = 0; v1 < v; ++v1) {
                a a0 = (a)e0.getContent()[v1];
                e0.set(v1, null);
                if(a0 != null) {
                    a0.invoke();
                }
            }
            e0.removeRange(0, v);
        }
    }

    @Override  // android.view.View
    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        super.onFocusChanged(z, v, rect0);
        if(!z && !this.hasFocus()) {
            ((FocusOwnerImpl)this.getFocusOwner()).releaseFocus();
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void onInteropViewLayoutChange(View view0) {
        this.v = true;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.I.measureAndLayout(this.v0);
        this.G = null;
        this.p();
        if(this.E != null) {
            this.getAndroidViewsHandler$ui_release().layout(0, 0, v2 - v, v3 - v1);
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void onLayoutChange(LayoutNode layoutNode0) {
        this.n.onLayoutChange$ui_release(layoutNode0);
        this.o.onLayoutChange$ui_release(layoutNode0);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        n0 n00 = this.I;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if(!this.isAttachedToWindow()) {
                this.f(this.getRoot());
            }
            long v2 = AndroidComposeView.b(v);
            long v3 = AndroidComposeView.b(v1);
            long v4 = c.Companion.fitPrioritizingHeight-Zbe2FdA(((int)(v2 >>> 0x20)), ((int)(v2 & 0xFFFFFFFFL)), ((int)(v3 >>> 0x20)), ((int)(0xFFFFFFFFL & v3)));
            c c0 = this.G;
            if(c0 == null) {
                this.G = c.box-impl(v4);
                this.H = false;
            }
            else if(!c.equals-impl0(c0.unbox-impl(), v4)) {
                this.H = true;
            }
            n00.updateRootConstraints-BRTryo0(v4);
            n00.measureOnly();
            this.setMeasuredDimension(this.getRoot().getWidth(), this.getRoot().getHeight());
            if(this.E != null) {
                this.getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(this.getRoot().getWidth(), 0x40000000), View.MeasureSpec.makeMeasureSpec(this.getRoot().getHeight(), 0x40000000));
            }
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure0, int v) {
        if(viewStructure0 != null) {
            N.a a0 = this.z;
            if(a0 != null) {
                N.c.populateViewStructure(a0, viewStructure0);
            }
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void onRequestMeasure(LayoutNode layoutNode0, boolean z, boolean z1, boolean z2) {
        n0 n00 = this.I;
        if(z) {
            if(n00.requestLookaheadRemeasure(layoutNode0, z1) && z2) {
                this.m(layoutNode0);
            }
        }
        else if(n00.requestRemeasure(layoutNode0, z1) && z2) {
            this.m(layoutNode0);
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void onRequestRelayout(LayoutNode layoutNode0, boolean z, boolean z1) {
        n0 n00 = this.I;
        if(z) {
            if(n00.requestLookaheadRelayout(layoutNode0, z1)) {
                this.m(null);
            }
        }
        else if(n00.requestRelayout(layoutNode0, z1)) {
            this.m(null);
        }
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        this.setShowLayoutBounds(v.access$getIsShowingLayoutBounds(AndroidComposeView.Companion));
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
        if(this.c) {
            LayoutDirection layoutDirection0 = k.toLayoutDirection(v);
            if(layoutDirection0 == null) {
                layoutDirection0 = LayoutDirection.Ltr;
            }
            this.setLayoutDirection(layoutDirection0);
        }
    }

    @Override  // android.view.View
    public void onScrollCaptureSearch(Rect rect0, Point point0, Consumer consumer0) {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            ScrollCapture scrollCapture0 = this.y0;
            if(scrollCapture0 != null) {
                scrollCapture0.onScrollCaptureSearch(this, this.getSemanticsOwner(), this.getCoroutineContext(), consumer0);
            }
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void onSemanticsChange() {
        this.n.onSemanticsChange$ui_release();
        this.o.onSemanticsChange$ui_release();
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }

    @Override  // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray longSparseArray0) {
        this.o.onVirtualViewTranslationResponses$ui_release(this.o, longSparseArray0);
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
        this.i.setWindowFocused(z);
        this.x0 = true;
        super.onWindowFocusChanged(z);
        if(z) {
            boolean z1 = v.access$getIsShowingLayoutBounds(AndroidComposeView.Companion);
            if(this.getShowLayoutBounds() != z1) {
                this.setShowLayoutBounds(z1);
                this.invalidateDescendants();
            }
        }
    }

    public final void p() {
        int[] arr_v = this.L;
        this.getLocationOnScreen(arr_v);
        int v = g0.u.getX-impl(this.K);
        int v1 = g0.u.getY-impl(this.K);
        boolean z = false;
        int v2 = arr_v[0];
        if(v != v2 || v1 != arr_v[1]) {
            this.K = g0.v.IntOffset(v2, arr_v[1]);
            if(v != 0x7FFFFFFF && v1 != 0x7FFFFFFF) {
                this.getRoot().getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                z = true;
            }
        }
        this.I.dispatchOnPositionedCallbacks(z);
    }

    public final boolean recycle$ui_release(U0 u00) {
        if(this.F != null) {
            J1.Companion.getShouldUseDispatchDraw();
        }
        this.q0.push(u00);
        return true;
    }

    @Override  // androidx.compose.ui.node.X0
    public void registerOnEndApplyChangesListener(a a0) {
        e e0 = this.r0;
        if(!e0.contains(a0)) {
            e0.add(a0);
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void registerOnLayoutCompletedListener(W0 w00) {
        this.I.registerOnLayoutCompletedListener(w00);
        this.m(null);
    }

    public final void removeAndroidView(AndroidViewHolder androidViewHolder0) {
        this.registerOnEndApplyChangesListener(new a(androidViewHolder0) {
            final AndroidViewHolder $view;

            {
                AndroidComposeView.this = androidComposeView0;
                this.$view = androidViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                AndroidComposeView.this.getAndroidViewsHandler$ui_release().removeViewInLayout(this.$view);
                HashMap hashMap0 = AndroidComposeView.this.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
                Object object0 = AndroidComposeView.this.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(this.$view);
                M.asMutableMap(hashMap0).remove(object0);
                this.$view.setImportantForAccessibility(0);
            }
        });
    }

    public final void requestClearInvalidObservations() {
        this.A = true;
    }

    @Override  // android.view.ViewGroup
    public boolean requestFocus(int v, Rect rect0) {
        if(this.isFocused()) {
            return true;
        }
        if(((FocusOwnerImpl)this.getFocusOwner()).getRootState().getHasFocus()) {
            return super.requestFocus(v, rect0);
        }
        androidx.compose.ui.focus.e e0 = k.toFocusDirection(v);
        int v1 = e0 == null ? androidx.compose.ui.focus.e.Companion.getEnter-dhqQ-8s() : e0.unbox-impl();
        Boolean boolean0 = ((FocusOwnerImpl)this.getFocusOwner()).focusSearch-ULY8qGw(v1, (rect0 == null ? null : k1.toComposeRect(rect0)), new l() {
            final int $focusDirection;

            {
                this.$focusDirection = v;
                super(1);
            }

            public final Boolean invoke(FocusTargetNode focusTargetNode0) {
                Boolean boolean0 = FocusTransactionsKt.requestFocus-Mxy_nc0(focusTargetNode0, this.$focusDirection);
                return boolean0 == null ? false : Boolean.valueOf(boolean0.booleanValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((FocusTargetNode)object0));
            }
        });
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    @Override  // androidx.compose.ui.node.X0
    public void requestOnPositionedCallback(LayoutNode layoutNode0) {
        this.I.requestOnPositionedCallback(layoutNode0);
        this.m(null);
    }

    @Override  // androidx.compose.ui.node.X0, androidx.compose.ui.input.pointer.N
    public long screenToLocal-MK-Hz9U(long v) {
        this.l();
        return I0.map-MK-Hz9U(this.O, O.j.Offset(O.i.getX-impl(v) - O.i.getX-impl(this.R), O.i.getY-impl(v) - O.i.getY-impl(this.R)));
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.platform.P1
    public boolean sendKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        return ((FocusOwnerImpl)this.getFocusOwner()).dispatchInterceptedSoftKeyboardEvent-ZmokQxo(keyEvent0) || FocusOwner.dispatchKeyEvent-YhN2O0w$default(this.getFocusOwner(), keyEvent0, null, 2, null);
    }

    @Override  // androidx.compose.ui.platform.P1
    public void setAccessibilityEventBatchIntervalMillis(long v) {
        this.n.setSendRecurringAccessibilityEventsIntervalMillis$ui_release(v);
    }

    public final void setConfigurationChangeObserver(l l0) {
        this.y = l0;
    }

    public final void setContentCaptureManager$ui_release(AndroidContentCaptureManager androidContentCaptureManager0) {
        this.o = androidContentCaptureManager0;
    }

    public void setCoroutineContext(m m0) {
        this.g = m0;
        androidx.compose.ui.v v0 = this.getRoot().getNodes$ui_release().getHead$ui_release();
        if(v0 instanceof T) {
            ((SuspendingPointerInputModifierNodeImpl)(((T)v0))).resetPointerInputHandler();
        }
        if(!v0.getNode().isAttached()) {
            W.a.throwIllegalStateException("visitSubtree called on an unattached node");
        }
        androidx.compose.ui.v v1 = v0.getNode().getChild$ui_release();
        LayoutNode layoutNode0 = androidx.compose.ui.node.k.requireLayoutNode(v0);
        v0 v00 = new v0();
        while(layoutNode0 != null) {
            if(v1 == null) {
                v1 = layoutNode0.getNodes$ui_release().getHead$ui_release();
            }
            if((v1.getAggregateChildKindSet$ui_release() & 16) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 16) != 0) {
                        androidx.compose.ui.v v2 = v1;
                        e e0 = null;
                        while(v2 != null) {
                            if(!(v2 instanceof c1)) {
                                if((v2.getKindSet$ui_release() & 16) != 0 && v2 instanceof androidx.compose.ui.node.m) {
                                    androidx.compose.ui.v v3 = ((androidx.compose.ui.node.m)v2).getDelegate$ui_release();
                                    int v4 = 0;
                                    while(v3 != null) {
                                        if((v3.getKindSet$ui_release() & 16) != 0) {
                                            ++v4;
                                            if(v4 == 1) {
                                                v2 = v3;
                                            }
                                            else {
                                                if(e0 == null) {
                                                    e0 = new e(new androidx.compose.ui.v[16], 0);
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
                                        goto label_40;
                                    }
                                    continue;
                                }
                            }
                            else if(((c1)v2) instanceof T) {
                                ((SuspendingPointerInputModifierNodeImpl)(((T)(((c1)v2))))).resetPointerInputHandler();
                            }
                        label_40:
                            v2 = androidx.compose.ui.node.k.access$pop(e0);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
            v00.push(layoutNode0.get_children$ui_release());
            layoutNode0 = v00.isNotEmpty() ? ((LayoutNode)v00.pop()) : null;
            v1 = null;
        }
    }

    private void setDensity(g0.e e0) {
        this.e.setValue(e0);
    }

    private void setFontFamilyResolver(androidx.compose.ui.text.font.s s0) {
        this.h0.setValue(s0);
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long v) {
        this.P = v;
    }

    private void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.j0.setValue(layoutDirection0);
    }

    public final void setOnViewTreeOwnersAvailable(l l0) {
        androidx.compose.ui.platform.w w0 = this.getViewTreeOwners();
        if(w0 != null) {
            l0.invoke(w0);
        }
        if(!this.isAttachedToWindow()) {
            this.V = l0;
        }
    }

    @Override  // androidx.compose.ui.node.X0
    public void setShowLayoutBounds(boolean z) {
        this.D = z;
    }

    private final void set_viewTreeOwners(androidx.compose.ui.platform.w w0) {
        this.T.setValue(w0);
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override  // androidx.compose.ui.node.X0
    public Object textInputSession(U7.p p0, kotlin.coroutines.d d0) {
        androidx.compose.ui.platform.AndroidComposeView.textInputSession.1 androidComposeView$textInputSession$10;
        if(d0 instanceof androidx.compose.ui.platform.AndroidComposeView.textInputSession.1) {
            androidComposeView$textInputSession$10 = (androidx.compose.ui.platform.AndroidComposeView.textInputSession.1)d0;
            int v = androidComposeView$textInputSession$10.label;
            if((v & 0x80000000) == 0) {
                androidComposeView$textInputSession$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AndroidComposeView.this = androidComposeView0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidComposeView.this.textInputSession(null, this);
                    }
                };
            }
            else {
                androidComposeView$textInputSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidComposeView$textInputSession$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AndroidComposeView.this = androidComposeView0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidComposeView.this.textInputSession(null, this);
                }
            };
        }
        Object object0 = androidComposeView$textInputSession$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(androidComposeView$textInputSession$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                androidx.compose.ui.platform.AndroidComposeView.textInputSession.2 androidComposeView$textInputSession$20 = new l() {
                    {
                        AndroidComposeView.this = androidComposeView0;
                        super(1);
                    }

                    public final AndroidPlatformTextInputSession invoke(V v0) {
                        return new AndroidPlatformTextInputSession(AndroidComposeView.this, AndroidComposeView.this.getTextInputService(), v0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((V)object0));
                    }
                };
                androidComposeView$textInputSession$10.label = 1;
                if(SessionMutex.withSessionCancellingPrevious-impl(this.e0, androidComposeView$textInputSession$20, p0, androidComposeView$textInputSession$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}

