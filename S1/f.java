package S1;

import android.content.Context;
import androidx.work.a;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.z;

public final class f {
    public final Context a;
    public final a b;
    public final int c;
    public final WorkConstraintsTracker d;
    public static final String e;

    static {
        f.e = z.tagWithPrefix("ConstraintsCmdHandler");
    }

    public f(Context context0, a a0, int v, m m0) {
        super();
        this.a = context0;
        this.b = a0;
        this.c = v;
        this.d = new WorkConstraintsTracker(m0.f.getTrackers());
    }
}

