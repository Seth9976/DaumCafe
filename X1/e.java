package x1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import w1.b;

public final class e {
    public e(s s0) {
        super();
    }

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public final f obtain(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Log.d("MeasurementManager", "AdServicesInfo.version=" + b.INSTANCE.version());
        return b.INSTANCE.version() >= 5 ? new d(context0) : null;
    }
}

