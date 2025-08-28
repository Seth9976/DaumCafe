package androidx.compose.ui.platform;

import W.a;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings.Global;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.u0;
import androidx.compose.runtime.v;
import androidx.compose.ui.A;
import androidx.compose.ui.B;
import androidx.core.os.m;
import androidx.lifecycle.F;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.y;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;

public abstract class d2 {
    public static final LinkedHashMap a;

    static {
        d2.a = new LinkedHashMap();
    }

    public static final e0 access$getAnimationScaleFlowFor(Context context0) {
        e0 e00;
        LinkedHashMap linkedHashMap0 = d2.a;
        __monitor_enter(linkedHashMap0);
        try {
            Object object0 = linkedHashMap0.get(context0);
            if(object0 == null) {
                ContentResolver contentResolver0 = context0.getContentResolver();
                Uri uri0 = Settings.Global.getUriFor("animator_duration_scale");
                k k0 = n.Channel$default(-1, null, null, 6, null);
                object0 = j.stateIn(j.flow(new WindowRecomposer_androidKt.getAnimationScaleFlowFor.1.1.1(contentResolver0, uri0, new c2(k0, m.createAsync(Looper.getMainLooper())), k0, context0, null)), W.MainScope(), b0.WhileSubscribed$default(c0.Companion, 0L, 0L, 3, null), Settings.Global.getFloat(context0.getContentResolver(), "animator_duration_scale", 1.0f));
                linkedHashMap0.put(context0, object0);
            }
            e00 = (e0)object0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(linkedHashMap0);
            throw throwable0;
        }
        __monitor_exit(linkedHashMap0);
        return e00;
    }

    public static final Recomposer createLifecycleAwareWindowRecomposer(View view0, kotlin.coroutines.m m0, y y0) {
        PausableMonotonicFrameClock pausableMonotonicFrameClock1;
        if(m0.get(g.Key) == null || m0.get(u0.Key) == null) {
            m0 = i0.Companion.getCurrentThread().plus(m0);
        }
        u0 u00 = (u0)m0.get(u0.Key);
        if(u00 == null) {
            pausableMonotonicFrameClock1 = null;
        }
        else {
            PausableMonotonicFrameClock pausableMonotonicFrameClock0 = new PausableMonotonicFrameClock(u00);
            pausableMonotonicFrameClock0.pause();
            pausableMonotonicFrameClock1 = pausableMonotonicFrameClock0;
        }
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        A a0 = (A)m0.get(A.Key);
        if(a0 == null) {
            a0 = new S0();
            ref$ObjectRef0.element = a0;
        }
        PausableMonotonicFrameClock pausableMonotonicFrameClock2 = pausableMonotonicFrameClock1 == null ? EmptyCoroutineContext.INSTANCE : pausableMonotonicFrameClock1;
        kotlin.coroutines.m m1 = m0.plus(pausableMonotonicFrameClock2).plus(a0);
        Recomposer recomposer0 = new Recomposer(m1);
        recomposer0.pauseCompositionFrameClock();
        V v0 = W.CoroutineScope(m1);
        if(y0 == null) {
            F f0 = ViewTreeLifecycleOwner.get(view0);
            y0 = f0 == null ? null : f0.getLifecycle();
        }
        if(y0 != null) {
            view0.addOnAttachStateChangeListener(new Z1(view0, recomposer0));
            y0.addObserver(new WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2(v0, pausableMonotonicFrameClock1, recomposer0, ref$ObjectRef0, view0));
            return recomposer0;
        }
        a.throwIllegalStateExceptionForNullCheck(("ViewTreeLifecycleOwner not found from " + view0));
        throw new KotlinNothingValueException();
    }

    public static Recomposer createLifecycleAwareWindowRecomposer$default(View view0, kotlin.coroutines.m m0, y y0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v & 2) != 0) {
            y0 = null;
        }
        return d2.createLifecycleAwareWindowRecomposer(view0, m0, y0);
    }

    public static final v findViewTreeCompositionContext(View view0) {
        v v0 = d2.getCompositionContext(view0);
        if(v0 != null) {
            return v0;
        }
        for(ViewParent viewParent0 = view0.getParent(); v0 == null && viewParent0 instanceof View; viewParent0 = viewParent0.getParent()) {
            v0 = d2.getCompositionContext(((View)viewParent0));
        }
        return v0;
    }

    public static final v getCompositionContext(View view0) {
        Object object0 = view0.getTag(B.androidx_compose_ui_view_composition_context);
        return object0 instanceof v ? ((v)object0) : null;
    }

    public static final Recomposer getWindowRecomposer(View view0) {
        if(!view0.isAttachedToWindow()) {
            a.throwIllegalStateException(("Cannot locate windowRecomposer; View " + view0 + " is not attached to a window"));
        }
        ViewParent viewParent0 = view0.getParent();
        while(viewParent0 instanceof View && ((View)viewParent0).getId() != 0x1020002) {
            ViewParent viewParent1 = ((View)viewParent0).getParent();
            View view1 = (View)viewParent0;
            viewParent0 = viewParent1;
            view0 = view1;
        }
        v v0 = d2.getCompositionContext(view0);
        if(v0 == null) {
            return WindowRecomposerPolicy.INSTANCE.createAndInstallWindowRecomposer$ui_release(view0);
        }
        if(!(v0 instanceof Recomposer)) {
            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
        }
        return (Recomposer)v0;
    }

    public static void getWindowRecomposer$annotations(View view0) {
    }

    public static final void setCompositionContext(View view0, v v0) {
        view0.setTag(B.androidx_compose_ui_view_composition_context, v0);
    }
}

