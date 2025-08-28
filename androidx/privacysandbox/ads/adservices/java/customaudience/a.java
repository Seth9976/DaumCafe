package androidx.privacysandbox.ads.adservices.java.customaudience;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import v1.e;

public final class a {
    public a(s s0) {
        super();
    }

    public final b from(Context context0) {
        A.checkNotNullParameter(context0, "context");
        e e0 = e.Companion.obtain(context0);
        return e0 != null ? new CustomAudienceManagerFutures.Api33Ext4JavaImpl(e0) : null;
    }
}

