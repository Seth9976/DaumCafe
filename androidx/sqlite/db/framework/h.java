package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public final d getWrappedDb(f f0, SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(f0, "refHolder");
        A.checkNotNullParameter(sQLiteDatabase0, "sqLiteDatabase");
        d d0 = f0.getDb();
        if(d0 == null || !d0.isDelegate(sQLiteDatabase0)) {
            d0 = new d(sQLiteDatabase0);
            f0.setDb(d0);
        }
        return d0;
    }
}

