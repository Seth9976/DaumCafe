package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import x1.f;

public final class a {
    public a(s s0) {
        super();
    }

    public final b from(Context context0) {
        A.checkNotNullParameter(context0, "context");
        f f0 = f.Companion.obtain(context0);
        return f0 != null ? new MeasurementManagerFutures.Api33Ext5JavaImpl(f0) : null;
    }
}

