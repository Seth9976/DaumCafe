package androidx.sqlite.db.framework;

import C1.f;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.A;

public final class g implements DatabaseErrorHandler {
    public final f a;
    public final androidx.sqlite.db.framework.f b;

    public g(f f0, androidx.sqlite.db.framework.f f1) {
        super();
        this.a = f0;
        this.b = f1;
    }

    @Override  // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNull(sQLiteDatabase0);
        d d0 = j.Companion.getWrappedDb(this.b, sQLiteDatabase0);
        this.a.onCorruption(d0);
    }
}

