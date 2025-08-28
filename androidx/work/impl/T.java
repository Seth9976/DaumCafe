package androidx.work.impl;

import A1.b;
import C1.d;
import android.content.Context;
import kotlin.jvm.internal.A;

public final class t extends b {
    public final Context a;

    public t(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "mContext");
        super(v, v1);
        this.a = context0;
    }

    public final Context getMContext() {
        return this.a;
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        if(this.endVersion >= 10) {
            d0.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            return;
        }
        this.a.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
    }
}

