package androidx.work;

import android.content.Context;
import androidx.compose.ui.contentcapture.a;

public abstract class e0 {
    public static final String a;

    static {
        e0.a = z.tagWithPrefix("WorkerFactory");
    }

    public e0() {
        super();
    }

    public abstract x createWorker(Context arg1, String arg2, WorkerParameters arg3);

    public final x createWorkerWithDefaultFallback(Context context0, String s, WorkerParameters workerParameters0) {
        Class class0;
        String s1 = e0.a;
        x x0 = this.createWorker(context0, s, workerParameters0);
        if(x0 == null) {
            try {
                class0 = Class.forName(s).asSubclass(x.class);
            }
            catch(Throwable throwable0) {
                z.get().error(s1, "Invalid class: " + s, throwable0);
                class0 = null;
            }
            if(class0 != null) {
                try {
                    x0 = (x)class0.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context0, workerParameters0);
                }
                catch(Throwable throwable1) {
                    z.get().error(s1, "Could not instantiate " + s, throwable1);
                }
            }
        }
        if(x0 != null && x0.isUsed()) {
            throw new IllegalStateException(a.r("WorkerFactory (", this.getClass().getName(), ") returned an instance of a ListenableWorker (", s, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        }
        return x0;
    }

    public static e0 getDefaultWorkerFactory() {
        return new d0();  // 初始化器: Landroidx/work/e0;-><init>()V
    }
}

