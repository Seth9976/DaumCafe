package coil.size;

import O7.f;
import U7.l;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.s;

public interface ViewSizeResolver extends k {
    static boolean access$getSubtractPadding$jd(ViewSizeResolver viewSizeResolver0) {
        return viewSizeResolver0.super.getSubtractPadding();
    }

    static void access$removePreDrawListenerSafe(ViewSizeResolver viewSizeResolver0, ViewTreeObserver viewTreeObserver0, ViewTreeObserver.OnPreDrawListener viewTreeObserver$OnPreDrawListener0) {
        viewSizeResolver0.getClass();
        if(viewTreeObserver0.isAlive()) {
            viewTreeObserver0.removeOnPreDrawListener(viewTreeObserver$OnPreDrawListener0);
            return;
        }
        ((h)viewSizeResolver0).getView().getViewTreeObserver().removeOnPreDrawListener(viewTreeObserver$OnPreDrawListener0);
    }

    static Object access$size$jd(ViewSizeResolver viewSizeResolver0, d d0) {
        return viewSizeResolver0.super.size(d0);
    }

    default j getSize() {
        coil.size.d d1;
        coil.size.d d0;
        int v5;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = ((h)this).getView().getLayoutParams();
        int v = -1;
        int v1 = viewGroup$LayoutParams0 == null ? -1 : viewGroup$LayoutParams0.width;
        int v2 = ((h)this).getView().getWidth();
        int v3 = 0;
        if(((h)this).getSubtractPadding()) {
            int v4 = ((h)this).getView().getPaddingLeft();
            v5 = ((h)this).getView().getPaddingRight() + v4;
        }
        else {
            v5 = 0;
        }
        if(v1 == -2) {
            d0 = coil.size.d.INSTANCE;
        }
        else {
            int v6 = v1 - v5;
            if(v6 > 0) {
                d0 = a.Dimension(v6);
            }
            else {
                int v7 = v2 - v5;
                d0 = v7 > 0 ? a.Dimension(v7) : null;
            }
        }
        if(d0 == null) {
            return null;
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = ((h)this).getView().getLayoutParams();
        if(viewGroup$LayoutParams1 != null) {
            v = viewGroup$LayoutParams1.height;
        }
        int v8 = ((h)this).getView().getHeight();
        if(((h)this).getSubtractPadding()) {
            v3 = ((h)this).getView().getPaddingTop() + ((h)this).getView().getPaddingBottom();
        }
        if(v == -2) {
            return coil.size.d.INSTANCE == null ? null : new j(d0, coil.size.d.INSTANCE);
        }
        int v9 = v - v3;
        if(v9 > 0) {
            d1 = a.Dimension(v9);
            return d1 == null ? null : new j(d0, d1);
        }
        int v10 = v8 - v3;
        if(v10 > 0) {
            d1 = a.Dimension(v10);
            return d1 == null ? null : new j(d0, d1);
        }
        return null;
    }

    default boolean getSubtractPadding() {
        return true;
    }

    View getView();

    @Override  // coil.size.k
    default Object size(d d0) {
        return ViewSizeResolver.size$suspendImpl(this, d0);
    }

    static Object size$suspendImpl(ViewSizeResolver viewSizeResolver0, d d0) {
        Object object0 = viewSizeResolver0.getSize();
        if(object0 != null) {
            return object0;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        ViewTreeObserver viewTreeObserver0 = ((h)viewSizeResolver0).getView().getViewTreeObserver();
        m m0 = new m(viewSizeResolver0, viewTreeObserver0, s0);
        viewTreeObserver0.addOnPreDrawListener(m0);
        s0.invokeOnCancellation(new l(viewSizeResolver0, viewTreeObserver0, m0) {
            final m $preDrawListener;
            final ViewTreeObserver $viewTreeObserver;

            {
                ViewSizeResolver.this = viewSizeResolver0;
                this.$viewTreeObserver = viewTreeObserver0;
                this.$preDrawListener = m0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                ViewSizeResolver.access$removePreDrawListenerSafe(ViewSizeResolver.this, this.$viewTreeObserver, this.$preDrawListener);
            }
        });
        Object object1 = s0.getResult();
        if(object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }
}

