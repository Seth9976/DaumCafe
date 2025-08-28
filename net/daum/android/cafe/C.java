package net.daum.android.cafe;

import android.app.Application;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.h0;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class c implements C {
    public static final int $stable;
    public static final c INSTANCE;
    public static a b;
    public static final ArrayList c;
    public static final b d;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.c = new ArrayList();
        c.d = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.$stable = 8;
    }

    public static final void access$setCurrentActivityCallback$p(a a0) {
        c.b = a0;
    }

    public final void addListener(a a0) {
        A.checkNotNullParameter(a0, "listener");
        c.c.add(a0);
    }

    public final void init(Application application0, a a0) {
        A.checkNotNullParameter(application0, "application");
        h0.Companion.get().getLifecycle().addObserver(this);
        application0.registerActivityLifecycleCallbacks(c.d);
        if(a0 != null) {
            c.INSTANCE.addListener(a0);
        }
    }

    public static void init$default(c c0, Application application0, a a0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        c0.init(application0, a0);
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_STOP) {
            try {
                a a0 = c.b;
                if(a0 != null) {
                    a0.onApplicationStop();
                }
                for(Object object0: c.c) {
                    ((a)object0).onApplicationStop();
                }
            }
            catch(Exception unused_ex) {
            }
        }
    }
}

