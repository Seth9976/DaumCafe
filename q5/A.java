package Q5;

import I5.g;
import M5.F1;
import N4.j;
import N5.c;
import android.content.Context;
import c3.h;
import com.google.firebase.crashlytics.internal.common.L;
import com.google.firebase.crashlytics.internal.common.a0;
import com.google.firebase.crashlytics.internal.settings.k;
import f3.F;
import f3.I;
import java.util.concurrent.ArrayBlockingQueue;

public final class a {
    public final d a;
    public static final c b;
    public static final String c;
    public static final String d;
    public static final N5.a e;

    static {
        a.b = new c();
        a.c = a.a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
        a.d = a.a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
        a.e = new N5.a(1);
    }

    public a(d d0) {
        super();
        this.a = d0;
    }

    public static String a(String s, String s1) {
        int v = s.length() - s1.length();
        if(v < 0 || v > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder stringBuilder0 = new StringBuilder(s1.length() + s.length());
        for(int v1 = 0; v1 < s.length(); ++v1) {
            stringBuilder0.append(s.charAt(v1));
            if(s1.length() > v1) {
                stringBuilder0.append(s1.charAt(v1));
            }
        }
        return stringBuilder0.toString();
    }

    public static a create(Context context0, k k0, a0 a00) {
        I.initialize(context0);
        h h0 = I.getInstance().newFactory(new d3.a(a.c, a.d));
        c3.c c0 = c3.c.of("json");
        return new a(new d(((F)h0).getTransport("FIREBASE_CRASHLYTICS_REPORT", F1.class, c0, a.e), ((com.google.firebase.crashlytics.internal.settings.h)k0).getSettingsSync(), a00));
    }

    public j enqueueReport(L l0, boolean z) {
        N4.k k0;
        d d0 = this.a;
        ArrayBlockingQueue arrayBlockingQueue0 = d0.f;
        __monitor_enter(arrayBlockingQueue0);
        try {
            k0 = new N4.k();
            if(z) {
                d0.i.incrementRecordedOnDemandExceptions();
                if(d0.f.size() < d0.e) {
                    g.getLogger().d("Enqueueing report: " + l0.getSessionId());
                    g.getLogger().d("Queue size: " + d0.f.size());
                    Q5.c c0 = new Q5.c(d0, l0, k0);
                    d0.g.execute(c0);
                    g.getLogger().d("Closing task for report: " + l0.getSessionId());
                    k0.trySetResult(l0);
                    goto label_13;
                }
                goto label_15;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayBlockingQueue0);
            throw throwable0;
        }
    label_13:
        __monitor_exit(arrayBlockingQueue0);
        return k0.getTask();
        try {
        label_15:
            d0.a();
            g.getLogger().d("Dropping report due to queue being full: " + l0.getSessionId());
            d0.i.incrementDroppedOnDemandExceptions();
            k0.trySetResult(l0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayBlockingQueue0);
            throw throwable0;
        }
        __monitor_exit(arrayBlockingQueue0);
        return k0.getTask();
        try {
        label_21:
            d0.b(l0, k0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayBlockingQueue0);
            throw throwable0;
        }
        __monitor_exit(arrayBlockingQueue0);
        return k0.getTask();
    }
}

