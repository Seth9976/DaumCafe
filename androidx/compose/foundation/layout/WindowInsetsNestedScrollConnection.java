package androidx.compose.foundation.layout;

import G0.k;
import O7.f;
import U7.l;
import Z7.B;
import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.compose.ui.input.nestedscroll.a;
import g0.J;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.W;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class WindowInsetsNestedScrollConnection implements WindowInsetsAnimationControlListener, a {
    public final i b;
    public final View c;
    public final h1 d;
    public final e e;
    public WindowInsetsAnimationController f;
    public boolean g;
    public final CancellationSignal h;
    public float i;
    public N0 j;
    public r k;

    public WindowInsetsNestedScrollConnection(i i0, View view0, h1 h10, e e0) {
        super();
        this.b = i0;
        this.c = view0;
        this.d = h10;
        this.e = e0;
        this.h = new CancellationSignal();
    }

    public final void a() {
        if(this.f != null && k.x(this.f)) {
            WindowInsetsAnimationController windowInsetsAnimationController0 = this.f;
            if(windowInsetsAnimationController0 != null) {
                k.s(windowInsetsAnimationController0, this.b.isVisible());
            }
        }
        this.f = null;
        r r0 = this.k;
        if(r0 != null) {
            r0.resume(null, WindowInsetsNestedScrollConnection.animationEnded.1.INSTANCE);
        }
        this.k = null;
        N0 n00 = this.j;
        if(n00 != null) {
            n00.cancel(new WindowInsetsAnimationCancelledException());
        }
        this.j = null;
        this.i = 0.0f;
        this.g = false;
    }

    public static final void access$adjustInsets(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, float f) {
        WindowInsetsAnimationController windowInsetsAnimationController0 = windowInsetsNestedScrollConnection0.f;
        if(windowInsetsAnimationController0 != null) {
            Insets insets0 = k.g(windowInsetsAnimationController0);
            k.r(windowInsetsAnimationController0, windowInsetsNestedScrollConnection0.d.adjustInsets(insets0, Math.round(f)));
        }
    }

    public static final Object access$fling-huYlsQE(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, long v, float f, boolean z, d d0) {
        return windowInsetsNestedScrollConnection0.b(v, f, z, d0);
    }

    public static final Object access$getAnimationController(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, d d0) {
        return windowInsetsNestedScrollConnection0.c(d0);
    }

    public static final N0 access$getAnimationJob$p(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0) {
        return windowInsetsNestedScrollConnection0.j;
    }

    public static final void access$setAnimationController$p(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, WindowInsetsAnimationController windowInsetsAnimationController0) {
        windowInsetsNestedScrollConnection0.f = windowInsetsAnimationController0;
    }

    public static final void access$setAnimationJob$p(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0, N0 n00) {
        windowInsetsNestedScrollConnection0.j = n00;
    }

    public final Object b(long v, float f, boolean z, d d0) {
        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection2;
        long v4;
        WindowInsetsNestedScrollConnection.fling.1 windowInsetsNestedScrollConnection$fling$10;
        if(d0 instanceof WindowInsetsNestedScrollConnection.fling.1) {
            windowInsetsNestedScrollConnection$fling$10 = (WindowInsetsNestedScrollConnection.fling.1)d0;
            int v1 = windowInsetsNestedScrollConnection$fling$10.label;
            if((v1 & 0x80000000) == 0) {
                windowInsetsNestedScrollConnection$fling$10 = new WindowInsetsNestedScrollConnection.fling.1(this, d0);
            }
            else {
                windowInsetsNestedScrollConnection$fling$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            windowInsetsNestedScrollConnection$fling$10 = new WindowInsetsNestedScrollConnection.fling.1(this, d0);
        }
        Object object0 = windowInsetsNestedScrollConnection$fling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(windowInsetsNestedScrollConnection$fling$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                N0 n00 = this.j;
                if(n00 != null) {
                    n00.cancel(new WindowInsetsAnimationCancelledException());
                }
                this.j = null;
                this.i = 0.0f;
                if(f == 0.0f && !z || this.f == null && this.b.isVisible() == z) {
                    return J.box-impl(J.Companion.getZero-9UxMQ8M());
                }
                windowInsetsNestedScrollConnection$fling$10.L$0 = this;
                windowInsetsNestedScrollConnection$fling$10.J$0 = v;
                windowInsetsNestedScrollConnection$fling$10.F$0 = f;
                windowInsetsNestedScrollConnection$fling$10.label = 1;
                Object object2 = this.c(windowInsetsNestedScrollConnection$fling$10);
                if(object2 == object1) {
                    return object1;
                }
                v4 = v;
                object0 = object2;
                windowInsetsNestedScrollConnection2 = this;
                break;
            }
            case 1: {
                f = windowInsetsNestedScrollConnection$fling$10.F$0;
                v4 = windowInsetsNestedScrollConnection$fling$10.J$0;
                windowInsetsNestedScrollConnection2 = (WindowInsetsNestedScrollConnection)windowInsetsNestedScrollConnection$fling$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            case 2: {
                long v2 = windowInsetsNestedScrollConnection$fling$10.J$0;
                Ref.FloatRef ref$FloatRef0 = (Ref.FloatRef)windowInsetsNestedScrollConnection$fling$10.L$1;
                WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0 = (WindowInsetsNestedScrollConnection)windowInsetsNestedScrollConnection$fling$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return J.box-impl(windowInsetsNestedScrollConnection0.d.consumedVelocity-QWom1Mo(v2, ref$FloatRef0.element));
            }
            case 3: {
                long v3 = windowInsetsNestedScrollConnection$fling$10.J$0;
                WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection1 = (WindowInsetsNestedScrollConnection)windowInsetsNestedScrollConnection$fling$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return J.box-impl(windowInsetsNestedScrollConnection1.d.consumedVelocity-QWom1Mo(v3, 0.0f));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((WindowInsetsAnimationController)object0) == null) {
            return J.box-impl(J.Companion.getZero-9UxMQ8M());
        }
        Insets insets0 = k.y(((WindowInsetsAnimationController)object0));
        int v5 = windowInsetsNestedScrollConnection2.d.valueOf(insets0);
        Insets insets1 = k.C(((WindowInsetsAnimationController)object0));
        int v6 = windowInsetsNestedScrollConnection2.d.valueOf(insets1);
        Insets insets2 = k.g(((WindowInsetsAnimationController)object0));
        int v7 = windowInsetsNestedScrollConnection2.d.valueOf(insets2);
        if(Float.compare(f, 0.0f) <= 0 && v7 == v5 || f >= 0.0f && v7 == v6) {
            k.s(((WindowInsetsAnimationController)object0), v7 == v6);
            windowInsetsNestedScrollConnection2.f = null;
            return J.box-impl(J.Companion.getZero-9UxMQ8M());
        }
        j1 j10 = new j1(windowInsetsNestedScrollConnection2.e);
        float f1 = j10.flingDistance(f) + ((float)v7);
        boolean z1 = (f1 - ((float)v5)) / ((float)(v6 - v5)) > 0.5f;
        if(f1 <= ((float)v6) && f1 >= ((float)v5)) {
            WindowInsetsNestedScrollConnection.fling.3 windowInsetsNestedScrollConnection$fling$30 = new WindowInsetsNestedScrollConnection.fling.3(windowInsetsNestedScrollConnection2, v7, (z1 ? v6 : v5), f, ((WindowInsetsAnimationController)object0), z1, null);
            windowInsetsNestedScrollConnection$fling$10.L$0 = windowInsetsNestedScrollConnection2;
            windowInsetsNestedScrollConnection$fling$10.J$0 = v4;
            windowInsetsNestedScrollConnection$fling$10.label = 3;
            return W.coroutineScope(windowInsetsNestedScrollConnection$fling$30, windowInsetsNestedScrollConnection$fling$10) == object1 ? object1 : J.box-impl(windowInsetsNestedScrollConnection2.d.consumedVelocity-QWom1Mo(v4, 0.0f));
        }
        Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
        WindowInsetsNestedScrollConnection.fling.2 windowInsetsNestedScrollConnection$fling$20 = new WindowInsetsNestedScrollConnection.fling.2(windowInsetsNestedScrollConnection2, v7, f, j10, v5, v6, ref$FloatRef1, ((WindowInsetsAnimationController)object0), z1, null);
        windowInsetsNestedScrollConnection$fling$10.L$0 = windowInsetsNestedScrollConnection2;
        windowInsetsNestedScrollConnection$fling$10.L$1 = ref$FloatRef1;
        windowInsetsNestedScrollConnection$fling$10.J$0 = v4;
        windowInsetsNestedScrollConnection$fling$10.label = 2;
        return W.coroutineScope(windowInsetsNestedScrollConnection$fling$20, windowInsetsNestedScrollConnection$fling$10) == object1 ? object1 : J.box-impl(windowInsetsNestedScrollConnection2.d.consumedVelocity-QWom1Mo(v4, ref$FloatRef1.element));
    }

    public final Object c(d d0) {
        Object object0 = this.f;
        if(object0 == null) {
            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
            s0.initCancellability();
            this.k = s0;
            this.d();
            object0 = s0.getResult();
            if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                f.probeCoroutineSuspended(d0);
            }
        }
        return object0;
    }

    public final void d() {
        if(!this.g) {
            this.g = true;
            WindowInsetsController windowInsetsController0 = k.j(this.c);
            if(windowInsetsController0 != null) {
                k.v(windowInsetsController0, this.b.getType$foundation_layout_release(), this.h, this);
            }
        }
    }

    public final void dispose() {
        r r0 = this.k;
        if(r0 != null) {
            r0.resume(null, androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1.INSTANCE);
        }
        N0 n00 = this.j;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController0 = this.f;
        if(windowInsetsAnimationController0 != null) {
            k.s(windowInsetsAnimationController0, !A.areEqual(k.g(windowInsetsAnimationController0), k.y(windowInsetsAnimationController0)));
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1 extends Lambda implements l {
            public static final androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1 INSTANCE;

            static {
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1.INSTANCE = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1();
            }

            public androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.dispose.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
            }
        }

    }

    public final long e(long v, float f) {
        N0 n00 = this.j;
        if(n00 != null) {
            n00.cancel(new WindowInsetsAnimationCancelledException());
            this.j = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController0 = this.f;
        if(f != 0.0f) {
            int v1 = Float.compare(f, 0.0f);
            if(this.b.isVisible() != v1 > 0 || windowInsetsAnimationController0 != null) {
                if(windowInsetsAnimationController0 == null) {
                    this.i = 0.0f;
                    this.d();
                    return this.d.consumedOffsets-MK-Hz9U(v);
                }
                Insets insets0 = k.y(windowInsetsAnimationController0);
                int v2 = this.d.valueOf(insets0);
                Insets insets1 = k.C(windowInsetsAnimationController0);
                int v3 = this.d.valueOf(insets1);
                Insets insets2 = k.g(windowInsetsAnimationController0);
                int v4 = this.d.valueOf(insets2);
                if(v4 == (v1 <= 0 ? v2 : v3)) {
                    this.i = 0.0f;
                    return O.i.Companion.getZero-F1C5BW0();
                }
                float f1 = ((float)v4) + f + this.i;
                int v5 = B.coerceIn(Math.round(f1), v2, v3);
                this.i = f1 - ((float)Math.round(f1));
                if(v5 != v4) {
                    k.r(windowInsetsAnimationController0, this.d.adjustInsets(insets2, v5));
                }
                return this.d.consumedOffsets-MK-Hz9U(v);
            }
        }
        return O.i.Companion.getZero-F1C5BW0();
    }

    public final e getDensity() {
        return this.e;
    }

    public final h1 getSideCalculator() {
        return this.d;
    }

    public final View getView() {
        return this.c;
    }

    public final i getWindowInsets() {
        return this.b;
    }

    @Override  // android.view.WindowInsetsAnimationControlListener
    public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController0) {
        this.a();
    }

    @Override  // android.view.WindowInsetsAnimationControlListener
    public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController0) {
        this.a();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return this.b(v1, this.d.showMotion(J.getX-impl(v1), J.getY-impl(v1)), true, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        return this.e(v1, this.d.showMotion(O.i.getX-impl(v1), O.i.getY-impl(v1)));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return this.b(v, this.d.hideMotion(J.getX-impl(v), J.getY-impl(v)), false, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        return this.e(v, this.d.hideMotion(O.i.getX-impl(v), O.i.getY-impl(v)));
    }

    @Override  // android.view.WindowInsetsAnimationControlListener
    public void onReady(WindowInsetsAnimationController windowInsetsAnimationController0, int v) {
        this.f = windowInsetsAnimationController0;
        this.g = false;
        r r0 = this.k;
        if(r0 != null) {
            r0.resume(windowInsetsAnimationController0, androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1.INSTANCE);
        }
        this.k = null;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1 extends Lambda implements l {
            public static final androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1 INSTANCE;

            static {
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1.INSTANCE = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1();
            }

            public androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
            }
        }

    }
}

