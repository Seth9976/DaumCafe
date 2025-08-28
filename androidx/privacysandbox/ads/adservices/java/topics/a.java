package androidx.privacysandbox.ads.adservices.java.topics;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final b from(Context context0) {
        A.checkNotNullParameter(context0, "context");
        e e0 = e.Companion.obtain(context0);
        return e0 != null ? new TopicsManagerFutures.Api33Ext4JavaImpl(e0) : null;
    }
}

