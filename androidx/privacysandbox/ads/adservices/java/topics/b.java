package androidx.privacysandbox.ads.adservices.java.topics;

import android.content.Context;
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

    public abstract l1 getTopicsAsync(androidx.privacysandbox.ads.adservices.topics.a arg1);
}

