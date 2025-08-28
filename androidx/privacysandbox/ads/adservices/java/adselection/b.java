package androidx.privacysandbox.ads.adservices.java.adselection;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.adselection.f;
import com.google.common.util.concurrent.l1;

public abstract class b {
    public static final a Companion;

    static {
        b.Companion = new a(null);
    }

    public b() {
        super();
    }

    public static final b from(Context context0) {
        return b.Companion.from(context0);
    }

    public abstract l1 reportImpressionAsync(f arg1);

    public abstract l1 selectAdsAsync(androidx.privacysandbox.ads.adservices.adselection.a arg1);
}

