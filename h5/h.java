package H5;

import A5.i;
import I5.g;
import N4.j;
import com.google.firebase.crashlytics.internal.common.H;

public final class h {
    public final H a;

    public h(H h0) {
        super();
        this.a = h0;
    }

    public j checkForUnsentReports() {
        return this.a.checkForUnsentReports();
    }

    public void deleteUnsentReports() {
        this.a.deleteUnsentReports();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.didCrashOnPreviousExecution();
    }

    public static h getInstance() {
        h h0 = (h)i.getInstance().get(h.class);
        if(h0 == null) {
            throw new NullPointerException("FirebaseCrashlytics component is not present.");
        }
        return h0;
    }

    public void log(String s) {
        this.a.log(s);
    }

    public void recordException(Throwable throwable0) {
        if(throwable0 == null) {
            g.getLogger().w("A null value was passed to recordException. Ignoring.");
            return;
        }
        this.a.logException(throwable0);
    }

    public void sendUnsentReports() {
        this.a.sendUnsentReports();
    }

    public void setCrashlyticsCollectionEnabled(Boolean boolean0) {
        this.a.setCrashlyticsCollectionEnabled(boolean0);
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.setCrashlyticsCollectionEnabled(Boolean.valueOf(z));
    }

    public void setCustomKey(String s, double f) {
        this.a.setCustomKey(s, Double.toString(f));
    }

    public void setCustomKey(String s, float f) {
        this.a.setCustomKey(s, Float.toString(f));
    }

    public void setCustomKey(String s, int v) {
        this.a.setCustomKey(s, Integer.toString(v));
    }

    public void setCustomKey(String s, long v) {
        this.a.setCustomKey(s, Long.toString(v));
    }

    public void setCustomKey(String s, String s1) {
        this.a.setCustomKey(s, s1);
    }

    public void setCustomKey(String s, boolean z) {
        this.a.setCustomKey(s, Boolean.toString(z));
    }

    public void setCustomKeys(e e0) {
        this.a.setCustomKeys(e0.a);
    }

    public void setUserId(String s) {
        this.a.setUserId(s);
    }
}

