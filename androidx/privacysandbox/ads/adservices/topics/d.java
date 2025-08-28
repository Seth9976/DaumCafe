package androidx.privacysandbox.ads.adservices.topics;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import w1.b;

public final class d {
    public d(s s0) {
        super();
    }

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public final e obtain(Context context0) {
        A.checkNotNullParameter(context0, "context");
        b b0 = b.INSTANCE;
        if(b0.version() >= 5) {
            return new g(context0);
        }
        return b0.version() == 4 ? new f(context0) : null;
    }
}

