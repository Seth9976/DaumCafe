package androidx.compose.ui.graphics.vector;

import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public final int generateImageVectorId$ui_release() {
        int v;
        __monitor_enter(this);
        try {
            v = f.access$getImageVectorCount$cp();
            f.access$setImageVectorCount$cp(v + 1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v;
    }
}

