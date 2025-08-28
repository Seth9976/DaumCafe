package androidx.privacysandbox.ads.adservices.java.customaudience;

import android.content.Context;
import com.google.common.util.concurrent.l1;
import v1.f;
import v1.g;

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

    public abstract l1 joinCustomAudienceAsync(f arg1);

    public abstract l1 leaveCustomAudienceAsync(g arg1);
}

