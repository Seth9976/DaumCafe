package T1;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.a;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.z;

public final class c {
    public final ComponentName a;
    public final a b;
    public static final String c;

    static {
        c.c = z.tagWithPrefix("SystemJobInfoConverter");
    }

    public c(Context context0, a a0) {
        super();
        this.b = a0;
        this.a = new ComponentName(context0.getApplicationContext(), SystemJobService.class);
    }
}

