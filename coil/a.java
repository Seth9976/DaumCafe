package coil;

import android.content.Context;
import coil.request.d;
import coil.request.l;
import kotlin.f;

public final class a {
    public static final a INSTANCE;
    public static i a;
    public static j b;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @f
    public static final d enqueue(l l0) {
        throw new IllegalStateException("Unsupported");
    }

    @f
    public static final Object execute(l l0, kotlin.coroutines.d d0) {
        throw new IllegalStateException("Unsupported");
    }

    public static final i imageLoader(Context context0) {
        i i0 = a.a;
        if(i0 == null) {
            a a0 = a.INSTANCE;
            __monitor_enter(a0);
            try {
                i0 = a.a;
                if(i0 == null) {
                    j j0 = a.b;
                    if(j0 == null) {
                    label_10:
                        Context context1 = context0.getApplicationContext();
                        j j1 = context1 instanceof j ? ((j)context1) : null;
                        i0 = j1 == null ? ImageLoaders.create(context0) : j1.newImageLoader();
                    }
                    else {
                        i0 = j0.newImageLoader();
                        if(i0 == null) {
                            goto label_10;
                        }
                    }
                    a.b = null;
                    a.a = i0;
                    goto label_19;
                }
                goto label_21;
            }
            catch(Throwable throwable0) {
                __monitor_exit(a0);
                throw throwable0;
            }
        label_19:
            __monitor_exit(a0);
            return i0;
        label_21:
            __monitor_exit(a0);
            return i0;
        }
        return i0;
    }

    public static final void reset() {
        __monitor_enter(a.class);
        a.a = null;
        a.b = null;
        __monitor_exit(a.class);
    }

    public static final void setImageLoader(i i0) {
        __monitor_enter(a.class);
        a.b = null;
        a.a = i0;
        __monitor_exit(a.class);
    }

    public static final void setImageLoader(j j0) {
        __monitor_enter(a.class);
        a.b = j0;
        a.a = null;
        __monitor_exit(a.class);
    }
}

