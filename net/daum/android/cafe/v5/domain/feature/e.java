package net.daum.android.cafe.v5.domain.feature;

import android.content.Context;
import j7.b;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.F;

public final class e {
    public e(s s0) {
        super();
    }

    public final g resolve(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return ((F)(((f)b.fromApplication(context0, f.class)))).getMainTabFeature();
    }
}

