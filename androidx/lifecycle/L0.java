package androidx.lifecycle;

import android.app.Activity;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l0 {
    public l0(s s0) {
        super();
    }

    public final void registerIn(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        activity0.registerActivityLifecycleCallbacks(new m0());
    }
}

