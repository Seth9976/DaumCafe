package G5;

import android.os.StrictMode.ThreadPolicy.Builder;
import c6.c;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.a;
import com.google.firebase.concurrent.e;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final class k implements c {
    public final int a;

    public k(int v) {
        this.a = v;
        super();
    }

    @Override  // c6.c
    public final Object get() {
        switch(this.a) {
            case 0: {
                return Collections.emptySet();
            }
            case 1: {
                return null;
            }
            case 2: {
                StrictMode.ThreadPolicy.Builder strictMode$ThreadPolicy$Builder0 = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                strictMode$ThreadPolicy$Builder0.detectResourceMismatches();
                strictMode$ThreadPolicy$Builder0.detectUnbufferedIo();
                return new e(Executors.newFixedThreadPool(4, new a("Firebase Background", 10, strictMode$ThreadPolicy$Builder0.penaltyLog().build())), ((ScheduledExecutorService)ExecutorsRegistrar.d.get()));
            }
            case 3: {
                return new e(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), ((ScheduledExecutorService)ExecutorsRegistrar.d.get()));
            }
            case 4: {
                return new e(Executors.newCachedThreadPool(new a("Firebase Blocking", 11, null)), ((ScheduledExecutorService)ExecutorsRegistrar.d.get()));
            }
            default: {
                return Executors.newSingleThreadScheduledExecutor(new a("Firebase Scheduler", 0, null));
            }
        }
    }
}

