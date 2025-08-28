package androidx.core.splashscreen;

import android.app.Activity;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final r installSplashScreen(Activity activity0) {
        A.checkNotNullParameter(activity0, "<this>");
        r r0 = new r(activity0, null);
        r.access$install(r0);
        return r0;
    }
}

