package androidx.privacysandbox.ads.adservices.adselection;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import w1.b;

public final class c {
    public c(s s0) {
        super();
    }

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public final d obtain(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return b.INSTANCE.version() >= 4 ? new AdSelectionManager.Api33Ext4Impl(context0) : null;
    }
}

