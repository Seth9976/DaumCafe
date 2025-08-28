package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class k implements C {
    public final i b;
    public final C c;

    public k(i i0, C c0) {
        A.checkNotNullParameter(i0, "defaultLifecycleObserver");
        super();
        this.b = i0;
        this.c = c0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        i i0 = this.b;
        switch(j.$EnumSwitchMapping$0[lifecycle$Event0.ordinal()]) {
            case 1: {
                i0.onCreate(f0);
                break;
            }
            case 2: {
                i0.onStart(f0);
                break;
            }
            case 3: {
                i0.onResume(f0);
                break;
            }
            case 4: {
                i0.onPause(f0);
                break;
            }
            case 5: {
                i0.onStop(f0);
                break;
            }
            case 6: {
                i0.onDestroy(f0);
                break;
            }
            case 7: {
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            }
        }
        C c0 = this.c;
        if(c0 != null) {
            c0.onStateChanged(f0, lifecycle$Event0);
        }
    }
}

