package androidx.compose.ui.text.platform;

import U7.a;

public abstract class s {
    public static final t createSynchronizedObject() {
        return new t();
    }

    public static final Object synchronized(t t0, a a0) {
        Object object0;
        __monitor_enter(t0);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
        __monitor_exit(t0);
        return object0;
    }
}

