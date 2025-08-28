package androidx.sqlite.db.framework;

import C1.d;
import E1.b;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class j extends SQLiteOpenHelper {
    public static final h Companion;
    public final Context b;
    public final f c;
    public final C1.f d;
    public final boolean e;
    public boolean f;
    public final b g;
    public boolean h;

    static {
        j.Companion = new h(null);
    }

    public j(Context context0, String s, f f0, C1.f f1, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "dbRef");
        A.checkNotNullParameter(f1, "callback");
        g g0 = new g(f1, f0);
        super(context0, s, null, f1.version, g0);
        this.b = context0;
        this.c = f0;
        this.d = f1;
        this.e = z;
        if(s == null) {
            s = UUID.randomUUID().toString();
            A.checkNotNullExpressionValue(s, "toString(...)");
        }
        this.g = new b(s, context0.getCacheDir(), false);
    }

    public final SQLiteDatabase a(boolean z) {
        SQLiteDatabase sQLiteDatabase0;
        if(z) {
            sQLiteDatabase0 = this.getWritableDatabase();
            A.checkNotNull(sQLiteDatabase0);
            return sQLiteDatabase0;
        }
        sQLiteDatabase0 = this.getReadableDatabase();
        A.checkNotNull(sQLiteDatabase0);
        return sQLiteDatabase0;
    }

    public final SQLiteDatabase b(boolean z) {
        String s = this.getDatabaseName();
        Context context0 = this.b;
        if(s != null && !this.h) {
            File file0 = context0.getDatabasePath(s).getParentFile();
            if(file0 != null) {
                file0.mkdirs();
                if(!file0.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + file0);
                }
            }
        }
        try {
            return this.a(z);
        }
        catch(Throwable unused_ex) {
            try {
                Thread.sleep(500L);
            }
            catch(InterruptedException unused_ex) {
            }
            try {
                return this.a(z);
            }
            catch(Throwable throwable0) {
            }
        }
        if(throwable0 instanceof FrameworkSQLiteOpenHelper.OpenHelper.CallbackException) {
            Throwable throwable1 = ((FrameworkSQLiteOpenHelper.OpenHelper.CallbackException)throwable0).getCause();
            switch(i.$EnumSwitchMapping$0[((FrameworkSQLiteOpenHelper.OpenHelper.CallbackException)throwable0).getCallbackName().ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: {
                    throw throwable1;
                }
                case 5: {
                    if(!(throwable1 instanceof SQLiteException)) {
                        throw throwable1;
                    }
                    throwable0 = throwable1;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(throwable0 instanceof SQLiteException && s != null && this.e) {
            context0.deleteDatabase(s);
            try {
                return this.a(z);
            }
            catch(FrameworkSQLiteOpenHelper.OpenHelper.CallbackException frameworkSQLiteOpenHelper$OpenHelper$CallbackException0) {
                throw frameworkSQLiteOpenHelper$OpenHelper$CallbackException0.getCause();
            }
        }
        throw throwable0;
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void close() {
        b b0;
        try {
            b0 = this.g;
            b.lock$default(b0, false, 1, null);
            super.close();
            this.c.setDb(null);
            this.h = false;
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
        b0.unlock();
    }

    public final boolean getAllowDataLossOnRecovery() {
        return this.e;
    }

    public final C1.f getCallback() {
        return this.d;
    }

    public final Context getContext() {
        return this.b;
    }

    public final f getDbRef() {
        return this.c;
    }

    public final d getSupportDatabase(boolean z) {
        d d1;
        d d0;
        SQLiteDatabase sQLiteDatabase0;
        b b0;
        try {
            b0 = this.g;
            b0.lock(!this.h && this.getDatabaseName() != null);
            this.f = false;
            sQLiteDatabase0 = this.b(z);
            if(this.f) {
                this.close();
                d0 = this.getSupportDatabase(z);
                goto label_7;
            }
            d1 = this.getWrappedDb(sQLiteDatabase0);
            goto label_14;
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
    label_7:
        b0.unlock();
        return d0;
        try {
            d1 = this.getWrappedDb(sQLiteDatabase0);
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
    label_14:
        b0.unlock();
        return d1;
    }

    public final androidx.sqlite.db.framework.d getWrappedDb(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "sqLiteDatabase");
        return j.Companion.getWrappedDb(this.c, sQLiteDatabase0);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "db");
        C1.f f0 = this.d;
        if(!this.f) {
            int v = sQLiteDatabase0.getVersion();
            if(f0.version != v) {
                sQLiteDatabase0.setMaxSqlCacheSize(1);
            }
        }
        try {
            f0.onConfigure(this.getWrappedDb(sQLiteDatabase0));
        }
        catch(Throwable throwable0) {
            throw new FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CONFIGURE, throwable0);
        }
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "sqLiteDatabase");
        try {
            androidx.sqlite.db.framework.d d0 = this.getWrappedDb(sQLiteDatabase0);
            this.d.onCreate(d0);
        }
        catch(Throwable throwable0) {
            throw new FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CREATE, throwable0);
        }
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        A.checkNotNullParameter(sQLiteDatabase0, "db");
        this.f = true;
        try {
            androidx.sqlite.db.framework.d d0 = this.getWrappedDb(sQLiteDatabase0);
            this.d.onDowngrade(d0, v, v1);
        }
        catch(Throwable throwable0) {
            throw new FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_DOWNGRADE, throwable0);
        }
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "db");
        if(!this.f) {
            try {
                androidx.sqlite.db.framework.d d0 = this.getWrappedDb(sQLiteDatabase0);
                this.d.onOpen(d0);
            }
            catch(Throwable throwable0) {
                throw new FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_OPEN, throwable0);
            }
        }
        this.h = true;
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        A.checkNotNullParameter(sQLiteDatabase0, "sqLiteDatabase");
        this.f = true;
        try {
            androidx.sqlite.db.framework.d d0 = this.getWrappedDb(sQLiteDatabase0);
            this.d.onUpgrade(d0, v, v1);
        }
        catch(Throwable throwable0) {
            throw new FrameworkSQLiteOpenHelper.OpenHelper.CallbackException(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_UPGRADE, throwable0);
        }
    }
}

