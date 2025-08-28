package androidx.privacysandbox.ads.adservices.adselection;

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

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final d obtain(Context context0) {
        return d.Companion.obtain(context0);
    }

    public abstract Object reportImpression(f arg1, kotlin.coroutines.d arg2);

    public abstract Object selectAds(a arg1, kotlin.coroutines.d arg2);
}

