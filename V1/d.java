package v1;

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
        return b.INSTANCE.version() >= 4 ? new c(context0) : null;
    }
}

