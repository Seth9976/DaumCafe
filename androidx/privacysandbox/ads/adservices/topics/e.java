package androidx.privacysandbox.ads.adservices.topics;

import android.annotation.SuppressLint;
import android.content.Context;

public abstract class e {
    public static final d Companion;

    static {
        e.Companion = new d(null);
    }

    public e() {
        super();
    }

    public abstract Object getTopics(a arg1, kotlin.coroutines.d arg2);

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final e obtain(Context context0) {
        return e.Companion.obtain(context0);
    }
}

