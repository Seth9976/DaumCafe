package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.s;

public abstract class g {
    public static final d Main;
    private static volatile Choreographer choreographer;

    static {
        Object object1;
        Object object0 = null;
        try {
            object1 = Result.constructor-impl(new HandlerContext(g.asHandler(Looper.getMainLooper(), true), null, 2, null));
        }
        catch(Throwable throwable0) {
            object1 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(!Result.isFailure-impl(object1)) {
            object0 = object1;
        }
        g.Main = (d)object0;
    }

    public static final Object a(kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        if(Looper.myLooper() == Looper.getMainLooper()) {
            g.access$updateChoreographerAndPostFrameCallback(s0);
        }
        else {
            j0.getMain().dispatch(s0.getContext(), new f(s0));
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object access$awaitFrameSlowPath(kotlin.coroutines.d d0) {
        return g.a(d0);
    }

    public static final void access$postFrameCallback(Choreographer choreographer0, kotlinx.coroutines.r r0) {
        choreographer0.postFrameCallback(new e(r0));
    }

    public static final void access$updateChoreographerAndPostFrameCallback(kotlinx.coroutines.r r0) {
        Choreographer choreographer0 = g.choreographer;
        if(choreographer0 == null) {
            choreographer0 = Choreographer.getInstance();
            A.checkNotNull(choreographer0);
            g.choreographer = choreographer0;
        }
        choreographer0.postFrameCallback(new e(r0));
    }

    public static final Handler asHandler(Looper looper0, boolean z) {
        if(z) {
            Object object0 = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper0);
            A.checkNotNull(object0, "null cannot be cast to non-null type android.os.Handler");
            return (Handler)object0;
        }
        return new Handler(looper0);
    }

    public static final Object awaitFrame(kotlin.coroutines.d d0) {
        Choreographer choreographer0 = g.choreographer;
        if(choreographer0 != null) {
            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
            s0.initCancellability();
            g.access$postFrameCallback(choreographer0, s0);
            Object object0 = s0.getResult();
            if(object0 == a.getCOROUTINE_SUSPENDED()) {
                O7.f.probeCoroutineSuspended(d0);
            }
            return object0;
        }
        return g.a(d0);
    }

    public static final d from(Handler handler0) {
        return g.from$default(handler0, null, 1, null);
    }

    public static final d from(Handler handler0, String s) {
        return new HandlerContext(handler0, s);
    }

    public static d from$default(Handler handler0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return g.from(handler0, s);
    }

    @kotlin.f
    public static void getMain$annotations() {
    }
}

