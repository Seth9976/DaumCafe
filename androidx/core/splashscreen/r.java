package androidx.core.splashscreen;

import android.app.Activity;
import android.os.Build.VERSION;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public static final g Companion;
    public final o a;

    static {
        r.Companion = new g(null);
    }

    public r(Activity activity0, s s0) {
        super();
        o o0 = Build.VERSION.SDK_INT >= 0x1F ? new n(activity0) : new o(activity0);
        this.a = o0;
    }

    public static final void access$install(r r0) {
        r0.a.install();
    }

    public static final r installSplashScreen(Activity activity0) {
        return r.Companion.installSplashScreen(activity0);
    }

    public final void setKeepOnScreenCondition(p p0) {
        A.checkNotNullParameter(p0, "condition");
        this.a.setKeepOnScreenCondition(p0);
    }

    public final void setOnExitAnimationListener(q q0) {
        A.checkNotNullParameter(q0, "listener");
        this.a.setOnExitAnimationListener(q0);
    }
}

