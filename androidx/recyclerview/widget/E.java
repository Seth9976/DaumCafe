package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class e {
    public Executor a;
    public Executor b;
    public final K c;
    public static final Object d;
    public static ExecutorService e;

    static {
        e.d = new Object();
    }

    public e(K k0) {
        super();
        this.c = k0;
    }

    public f build() {
        if(this.b == null) {
            Object object0 = e.d;
            __monitor_enter(object0);
            try {
                if(e.e == null) {
                    e.e = Executors.newFixedThreadPool(2);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            this.b = e.e;
        }
        return new f(this.a, this.b, this.c);
    }

    public e setBackgroundThreadExecutor(Executor executor0) {
        this.b = executor0;
        return this;
    }

    public e setMainThreadExecutor(Executor executor0) {
        this.a = executor0;
        return this;
    }
}

