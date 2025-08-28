package androidx.privacysandbox.ads.adservices.appsetid;

import android.annotation.SuppressLint;
import android.content.Context;

public abstract class d {
    public static final c Companion;

    static {
        d.Companion = new c(null);
    }

    public d() {
        super();
    }

    public abstract Object getAppSetId(kotlin.coroutines.d arg1);

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final d obtain(Context context0) {
        return d.Companion.obtain(context0);
    }
}

