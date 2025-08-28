package androidx.privacysandbox.ads.adservices.java.appsetid;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.appsetid.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final b from(Context context0) {
        A.checkNotNullParameter(context0, "context");
        d d0 = d.Companion.obtain(context0);
        return d0 != null ? new AppSetIdManagerFutures.Api33Ext4JavaImpl(d0) : null;
    }
}

