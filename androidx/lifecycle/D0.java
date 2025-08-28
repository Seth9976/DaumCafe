package androidx.lifecycle;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d0 {
    public d0(s s0) {
        super();
    }

    public final F get() {
        return h0.access$getNewInstance$cp();
    }

    public static void getTIMEOUT_MS$lifecycle_process_release$annotations() {
    }

    public final void init$lifecycle_process_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        h0.access$getNewInstance$cp().attach$lifecycle_process_release(context0);
    }
}

