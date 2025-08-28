package pc;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e builder(Context context0, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "target");
        return new e(context0, s, s1);
    }

    public static e builder$default(d d0, Context context0, String s, String s1, int v, Object object0) {
        if((v & 2) != 0) {
            s = "";
        }
        if((v & 4) != 0) {
            s1 = "";
        }
        return d0.builder(context0, s, s1);
    }
}

