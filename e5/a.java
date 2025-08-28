package E5;

import U7.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import j6.f;
import kotlin.jvm.internal.A;

public abstract class a {
    public static volatile FirebaseAnalytics a;
    public static final Object b;

    static {
        a.b = new Object();
    }

    public static final FirebaseAnalytics getANALYTICS() {
        return a.a;
    }

    public static final FirebaseAnalytics getAnalytics(j6.a a0) {
        A.checkNotNullParameter(a0, "<this>");
        if(a.a == null) {
            Object object0 = a.b;
            __monitor_enter(object0);
            try {
                if(a.a == null) {
                    a.a = FirebaseAnalytics.getInstance(f.getApp(j6.a.INSTANCE).getApplicationContext());
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        FirebaseAnalytics firebaseAnalytics0 = a.a;
        A.checkNotNull(firebaseAnalytics0);
        return firebaseAnalytics0;
    }

    public static final Object getLOCK() {
        return a.b;
    }

    @kotlin.f
    public static final void logEvent(FirebaseAnalytics firebaseAnalytics0, String s, l l0) {
        A.checkNotNullParameter(firebaseAnalytics0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "block");
        c c0 = new c();
        l0.invoke(c0);
        firebaseAnalytics0.logEvent(s, c0.getBundle());
    }

    public static final void setANALYTICS(FirebaseAnalytics firebaseAnalytics0) {
        a.a = firebaseAnalytics0;
    }

    @kotlin.f
    public static final void setConsent(FirebaseAnalytics firebaseAnalytics0, l l0) {
        A.checkNotNullParameter(firebaseAnalytics0, "<this>");
        A.checkNotNullParameter(l0, "block");
        b b0 = new b();
        l0.invoke(b0);
        firebaseAnalytics0.setConsent(b0.asMap());
    }
}

