package androidx.sqlite.db.framework;

import C1.b;
import C1.m;
import D1.e;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build.VERSION;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class d implements C1.d {
    public static final c Companion;
    public final SQLiteDatabase b;
    public static final String[] c;
    public static final String[] d;
    public static final l e;
    public static final l f;

    static {
        d.Companion = new c(null);
        d.c = new String[]{"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
        d.d = new String[0];
        Ca.c c0 = new Ca.c(14);
        d.e = n.lazy(LazyThreadSafetyMode.NONE, c0);
        Ca.c c1 = new Ca.c(15);
        d.f = n.lazy(LazyThreadSafetyMode.NONE, c1);
    }

    public d(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "delegate");
        super();
        this.b = sQLiteDatabase0;
    }

    public final void a(SQLiteTransactionListener sQLiteTransactionListener0) {
        c c0 = d.Companion;
        if(c.access$getBeginTransactionMethod(c0) != null && c.access$getGetThreadSessionMethod(c0) != null) {
            Method method0 = c.access$getBeginTransactionMethod(c0);
            A.checkNotNull(method0);
            Method method1 = c.access$getGetThreadSessionMethod(c0);
            A.checkNotNull(method1);
            Object object0 = method1.invoke(this.b, null);
            if(object0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            method0.invoke(object0, 0, sQLiteTransactionListener0, 0, 0);
            return;
        }
        if(sQLiteTransactionListener0 != null) {
            this.beginTransactionWithListener(sQLiteTransactionListener0);
            return;
        }
        this.beginTransaction();
    }

    public static final l access$getBeginTransactionMethod$delegate$cp() {
        return d.f;
    }

    public static final l access$getGetThreadSessionMethod$delegate$cp() {
        return d.e;
    }

    @Override  // C1.d
    public void beginTransaction() {
        this.b.beginTransaction();
    }

    @Override  // C1.d
    public void beginTransactionNonExclusive() {
        this.b.beginTransactionNonExclusive();
    }

    @Override  // C1.d
    public void beginTransactionReadOnly() {
        this.a(null);
    }

    @Override  // C1.d
    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        this.b.beginTransactionWithListener(sQLiteTransactionListener0);
    }

    @Override  // C1.d
    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        this.b.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener0);
    }

    @Override  // C1.d
    public void beginTransactionWithListenerReadOnly(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        this.a(sQLiteTransactionListener0);
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override  // C1.d
    public C1.n compileStatement(String s) {
        A.checkNotNullParameter(s, "sql");
        SQLiteStatement sQLiteStatement0 = this.b.compileStatement(s);
        A.checkNotNullExpressionValue(sQLiteStatement0, "compileStatement(...)");
        return new androidx.sqlite.db.framework.n(sQLiteStatement0);
    }

    @Override  // C1.d
    public int delete(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        StringBuilder stringBuilder0 = new StringBuilder("DELETE FROM ");
        stringBuilder0.append(s);
        if(s1 != null && s1.length() != 0) {
            stringBuilder0.append(" WHERE ");
            stringBuilder0.append(s1);
        }
        C1.n n0 = this.compileStatement(stringBuilder0.toString());
        b.Companion.bind(n0, arr_object);
        return n0.executeUpdateDelete();
    }

    @Override  // C1.d
    public void disableWriteAheadLogging() {
        this.b.disableWriteAheadLogging();
    }

    @Override  // C1.d
    public boolean enableWriteAheadLogging() {
        return this.b.enableWriteAheadLogging();
    }

    @Override  // C1.d
    public void endTransaction() {
        this.b.endTransaction();
    }

    @Override  // C1.d
    public void execPerConnectionSQL(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "sql");
        int v = Build.VERSION.SDK_INT;
        if(v < 30) {
            throw new UnsupportedOperationException("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: " + v);
        }
        androidx.sqlite.db.framework.b.INSTANCE.execPerConnectionSQL(this.b, s, arr_object);
    }

    @Override  // C1.d
    public void execSQL(String s) {
        A.checkNotNullParameter(s, "sql");
        this.b.execSQL(s);
    }

    @Override  // C1.d
    public void execSQL(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "sql");
        A.checkNotNullParameter(arr_object, "bindArgs");
        this.b.execSQL(s, arr_object);
    }

    @Override  // C1.d
    public List getAttachedDbs() {
        return this.b.getAttachedDbs();
    }

    @Override  // C1.d
    public long getMaximumSize() {
        return this.b.getMaximumSize();
    }

    @Override  // C1.d
    public long getPageSize() {
        return this.b.getPageSize();
    }

    @Override  // C1.d
    public String getPath() {
        return this.b.getPath();
    }

    @Override  // C1.d
    public int getVersion() {
        return this.b.getVersion();
    }

    @Override  // C1.d
    public boolean inTransaction() {
        return this.b.inTransaction();
    }

    @Override  // C1.d
    public long insert(String s, int v, ContentValues contentValues0) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        return this.b.insertWithOnConflict(s, null, contentValues0, v);
    }

    @Override  // C1.d
    public boolean isDatabaseIntegrityOk() {
        return this.b.isDatabaseIntegrityOk();
    }

    @Override  // C1.d
    public boolean isDbLockedByCurrentThread() {
        return this.b.isDbLockedByCurrentThread();
    }

    public final boolean isDelegate(SQLiteDatabase sQLiteDatabase0) {
        A.checkNotNullParameter(sQLiteDatabase0, "sqLiteDatabase");
        return A.areEqual(this.b, sQLiteDatabase0);
    }

    @Override  // C1.d
    public boolean isExecPerConnectionSQLSupported() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override  // C1.d
    public boolean isOpen() {
        return this.b.isOpen();
    }

    @Override  // C1.d
    public boolean isReadOnly() {
        return this.b.isReadOnly();
    }

    @Override  // C1.d
    public boolean isWriteAheadLoggingEnabled() {
        return this.b.isWriteAheadLoggingEnabled();
    }

    @Override  // C1.d
    public boolean needUpgrade(int v) {
        return this.b.needUpgrade(v);
    }

    @Override  // C1.d
    public Cursor query(m m0) {
        A.checkNotNullParameter(m0, "query");
        e e0 = new e(new a(m0, 0), 2);
        String s = m0.getSql();
        Cursor cursor0 = this.b.rawQueryWithFactory(e0, s, d.d, null);
        A.checkNotNullExpressionValue(cursor0, "rawQueryWithFactory(...)");
        return cursor0;
    }

    @Override  // C1.d
    public Cursor query(m m0, CancellationSignal cancellationSignal0) {
        A.checkNotNullParameter(m0, "query");
        e e0 = new e(m0, 1);
        String s = m0.getSql();
        A.checkNotNull(cancellationSignal0);
        Cursor cursor0 = this.b.rawQueryWithFactory(e0, s, d.d, null, cancellationSignal0);
        A.checkNotNullExpressionValue(cursor0, "rawQueryWithFactory(...)");
        return cursor0;
    }

    @Override  // C1.d
    public Cursor query(String s) {
        A.checkNotNullParameter(s, "query");
        return this.query(new b(s));
    }

    @Override  // C1.d
    public Cursor query(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(arr_object, "bindArgs");
        return this.query(new b(s, arr_object));
    }

    @Override  // C1.d
    public void setForeignKeyConstraintsEnabled(boolean z) {
        this.b.setForeignKeyConstraintsEnabled(z);
    }

    @Override  // C1.d
    public void setLocale(Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        this.b.setLocale(locale0);
    }

    @Override  // C1.d
    public void setMaxSqlCacheSize(int v) {
        this.b.setMaxSqlCacheSize(v);
    }

    @Override  // C1.d
    public long setMaximumSize(long v) {
        this.b.setMaximumSize(v);
        return this.b.getMaximumSize();
    }

    public void setMaximumSize(long v) {
        this.b.setMaximumSize(v);
    }

    @Override  // C1.d
    public void setPageSize(long v) {
        this.b.setPageSize(v);
    }

    @Override  // C1.d
    public void setTransactionSuccessful() {
        this.b.setTransactionSuccessful();
    }

    @Override  // C1.d
    public void setVersion(int v) {
        this.b.setVersion(v);
    }

    @Override  // C1.d
    public int update(String s, int v, ContentValues contentValues0, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        if(contentValues0.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int v1 = contentValues0.size();
        int v2 = arr_object == null ? v1 : arr_object.length + v1;
        Object[] arr_object1 = new Object[v2];
        StringBuilder stringBuilder0 = new StringBuilder("UPDATE ");
        stringBuilder0.append(d.c[v]);
        stringBuilder0.append(s);
        stringBuilder0.append(" SET ");
        int v3 = 0;
        for(Object object0: contentValues0.keySet()) {
            stringBuilder0.append((v3 <= 0 ? "" : ","));
            stringBuilder0.append(((String)object0));
            arr_object1[v3] = contentValues0.get(((String)object0));
            stringBuilder0.append("=?");
            ++v3;
        }
        if(arr_object != null) {
            for(int v4 = v1; v4 < v2; ++v4) {
                arr_object1[v4] = arr_object[v4 - v1];
            }
        }
        if(!TextUtils.isEmpty(s1)) {
            stringBuilder0.append(" WHERE ");
            stringBuilder0.append(s1);
        }
        C1.n n0 = this.compileStatement(stringBuilder0.toString());
        b.Companion.bind(n0, arr_object1);
        return n0.executeUpdateDelete();
    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely() {
        return this.b.yieldIfContendedSafely();
    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely(long v) {
        return this.b.yieldIfContendedSafely(v);
    }
}

