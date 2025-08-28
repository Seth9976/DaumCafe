package androidx.work.impl;

import A1.a;
import C1.d;
import android.content.ContentValues;
import kotlin.jvm.internal.A;

public final class b implements a {
    public b() {
        super();
    }

    @Override  // A1.a
    public void onPostMigrate(B1.b b0) {
        a.super.onPostMigrate(b0);
    }

    @Override  // A1.a
    public void onPostMigrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues0 = new ContentValues(1);
        contentValues0.put("last_enqueue_time", System.currentTimeMillis());
        d0.update("WorkSpec", 3, contentValues0, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}

