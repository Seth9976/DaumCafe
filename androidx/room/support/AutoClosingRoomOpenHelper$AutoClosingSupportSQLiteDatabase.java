package androidx.room.support;

import Bc.c;
import C1.d;
import C1.m;
import C1.n;
import Fa.M;
import Nb.f;
import U7.l;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

public final class AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase implements d {
    public final AutoCloser b;

    public AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase(AutoCloser autoCloser0) {
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        super();
        this.b = autoCloser0;
    }

    @Override  // C1.d
    public void beginTransaction() {
        AutoCloser autoCloser0 = this.b;
        d d0 = autoCloser0.incrementCountAndEnsureDbIsOpen();
        try {
            d0.beginTransaction();
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public void beginTransactionNonExclusive() {
        AutoCloser autoCloser0 = this.b;
        d d0 = autoCloser0.incrementCountAndEnsureDbIsOpen();
        try {
            d0.beginTransactionNonExclusive();
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public void beginTransactionReadOnly() {
        d.super.beginTransactionReadOnly();
    }

    @Override  // C1.d
    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        AutoCloser autoCloser0 = this.b;
        d d0 = autoCloser0.incrementCountAndEnsureDbIsOpen();
        try {
            d0.beginTransactionWithListener(sQLiteTransactionListener0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        AutoCloser autoCloser0 = this.b;
        d d0 = autoCloser0.incrementCountAndEnsureDbIsOpen();
        try {
            d0.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public void beginTransactionWithListenerReadOnly(SQLiteTransactionListener sQLiteTransactionListener0) {
        d.super.beginTransactionWithListenerReadOnly(sQLiteTransactionListener0);
    }

    @Override
    public void close() {
        this.b.closeDatabaseIfOpen();
    }

    @Override  // C1.d
    public n compileStatement(String s) {
        A.checkNotNullParameter(s, "sql");
        return new h(s, this.b);
    }

    @Override  // C1.d
    public int delete(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        f f0 = new f(s, 3, s1, arr_object);
        return ((Number)this.b.executeRefCountingFunction(f0)).intValue();
    }

    @Override  // C1.d
    public void disableWriteAheadLogging() {
        throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
    }

    @Override  // C1.d
    public boolean enableWriteAheadLogging() {
        throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
    }

    @Override  // C1.d
    public void endTransaction() {
        AutoCloser autoCloser0;
        try {
            autoCloser0 = this.b;
            d d0 = autoCloser0.getDelegateDatabase$room_runtime_release();
            A.checkNotNull(d0);
            d0.endTransaction();
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
        autoCloser0.decrementCountAndScheduleClose();
    }

    @Override  // C1.d
    public void execPerConnectionSQL(String s, @SuppressLint({"ArrayReturn"}) Object[] arr_object) {
        d.super.execPerConnectionSQL(s, arr_object);
    }

    @Override  // C1.d
    public void execSQL(String s) {
        A.checkNotNullParameter(s, "sql");
        M m0 = new M(s, 3);
        this.b.executeRefCountingFunction(m0);
    }

    @Override  // C1.d
    public void execSQL(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "sql");
        A.checkNotNullParameter(arr_object, "bindArgs");
        c c0 = new c(arr_object, 10, s);
        this.b.executeRefCountingFunction(c0);
    }

    @Override  // C1.d
    public List getAttachedDbs() {
        return (List)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1.INSTANCE);

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.attachedDbs.1() {
                super(d.class, "attachedDbs", "getAttachedDbs()Ljava/util/List;", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return ((d)object0).getAttachedDbs();
            }
        }

    }

    @Override  // C1.d
    public long getMaximumSize() {
        return ((Number)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1.INSTANCE)).longValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.maximumSize.1() {
                super(d.class, "maximumSize", "getMaximumSize()J", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return ((d)object0).getMaximumSize();
            }
        }

    }

    @Override  // C1.d
    public long getPageSize() {
        return ((Number)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1.INSTANCE)).longValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1 extends MutablePropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pageSize.1() {
                super(d.class, "pageSize", "getPageSize()J", 0);
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference1Impl
            public Object get(Object object0) {
                return ((d)object0).getPageSize();
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference1Impl
            public void set(Object object0, Object object1) {
                ((d)object0).setPageSize(((Number)object1).longValue());
            }
        }

    }

    @Override  // C1.d
    public String getPath() {
        return (String)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1.INSTANCE);

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.path.1() {
                super(d.class, "path", "getPath()Ljava/lang/String;", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return ((d)object0).getPath();
            }
        }

    }

    @Override  // C1.d
    public int getVersion() {
        return ((Number)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1.INSTANCE)).intValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1 extends MutablePropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.version.1() {
                super(d.class, "version", "getVersion()I", 0);
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference1Impl
            public Object get(Object object0) {
                return ((d)object0).getVersion();
            }

            @Override  // kotlin.jvm.internal.MutablePropertyReference1Impl
            public void set(Object object0, Object object1) {
                ((d)object0).setVersion(((Number)object1).intValue());
            }
        }

    }

    @Override  // C1.d
    public boolean inTransaction() {
        return this.b.getDelegateDatabase$room_runtime_release() == null ? false : ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1 extends FunctionReferenceImpl implements l {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.inTransaction.1() {
                super(1, d.class, "inTransaction", "inTransaction()Z", 0);
            }

            public final Boolean invoke(d d0) {
                A.checkNotNullParameter(d0, "p0");
                return Boolean.valueOf(d0.inTransaction());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }
        }

    }

    @Override  // C1.d
    public long insert(String s, int v, ContentValues contentValues0) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        e e0 = new e(s, v, contentValues0);
        return ((Number)this.b.executeRefCountingFunction(e0)).longValue();
    }

    @Override  // C1.d
    public boolean isDatabaseIntegrityOk() {
        return ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDatabaseIntegrityOk.1() {
                super(d.class, "isDatabaseIntegrityOk", "isDatabaseIntegrityOk()Z", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return Boolean.valueOf(((d)object0).isDatabaseIntegrityOk());
            }
        }

    }

    @Override  // C1.d
    public boolean isDbLockedByCurrentThread() {
        return this.b.getDelegateDatabase$room_runtime_release() == null ? false : ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isDbLockedByCurrentThread.1() {
                super(d.class, "isDbLockedByCurrentThread", "isDbLockedByCurrentThread()Z", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return Boolean.valueOf(((d)object0).isDbLockedByCurrentThread());
            }
        }

    }

    @Override  // C1.d
    public boolean isExecPerConnectionSQLSupported() {
        return d.super.isExecPerConnectionSQLSupported();
    }

    @Override  // C1.d
    public boolean isOpen() {
        d d0 = this.b.getDelegateDatabase$room_runtime_release();
        return d0 == null ? false : d0.isOpen();
    }

    @Override  // C1.d
    public boolean isReadOnly() {
        return ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isReadOnly.1() {
                super(d.class, "isReadOnly", "isReadOnly()Z", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return Boolean.valueOf(((d)object0).isReadOnly());
            }
        }

    }

    @Override  // C1.d
    public boolean isWriteAheadLoggingEnabled() {
        return ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1 extends PropertyReference1Impl {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.isWriteAheadLoggingEnabled.1() {
                super(d.class, "isWriteAheadLoggingEnabled", "isWriteAheadLoggingEnabled()Z", 0);
            }

            @Override  // kotlin.jvm.internal.PropertyReference1Impl
            public Object get(Object object0) {
                return Boolean.valueOf(((d)object0).isWriteAheadLoggingEnabled());
            }
        }

    }

    @Override  // C1.d
    public boolean needUpgrade(int v) {
        androidx.room.support.c c0 = new androidx.room.support.c(v, 2);
        return ((Boolean)this.b.executeRefCountingFunction(c0)).booleanValue();
    }

    public final void pokeOpen() {
        F9.d d0 = new F9.d(23);
        this.b.executeRefCountingFunction(d0);
    }

    @Override  // C1.d
    public Cursor query(m m0) {
        AutoCloser autoCloser0 = this.b;
        A.checkNotNullParameter(m0, "query");
        try {
            return new i(autoCloser0.incrementCountAndEnsureDbIsOpen().query(m0), autoCloser0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public Cursor query(m m0, CancellationSignal cancellationSignal0) {
        AutoCloser autoCloser0 = this.b;
        A.checkNotNullParameter(m0, "query");
        try {
            return new i(autoCloser0.incrementCountAndEnsureDbIsOpen().query(m0, cancellationSignal0), autoCloser0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public Cursor query(String s) {
        AutoCloser autoCloser0 = this.b;
        A.checkNotNullParameter(s, "query");
        try {
            return new i(autoCloser0.incrementCountAndEnsureDbIsOpen().query(s), autoCloser0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public Cursor query(String s, Object[] arr_object) {
        AutoCloser autoCloser0 = this.b;
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(arr_object, "bindArgs");
        try {
            return new i(autoCloser0.incrementCountAndEnsureDbIsOpen().query(s, arr_object), autoCloser0);
        }
        catch(Throwable throwable0) {
            autoCloser0.decrementCountAndScheduleClose();
            throw throwable0;
        }
    }

    @Override  // C1.d
    public void setForeignKeyConstraintsEnabled(boolean z) {
        androidx.room.support.f f0 = new androidx.room.support.f(z, 0);
        this.b.executeRefCountingFunction(f0);
    }

    @Override  // C1.d
    public void setLocale(Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        Ac.c c0 = new Ac.c(locale0, 9);
        this.b.executeRefCountingFunction(c0);
    }

    @Override  // C1.d
    public void setMaxSqlCacheSize(int v) {
        androidx.room.support.c c0 = new androidx.room.support.c(v, 0);
        this.b.executeRefCountingFunction(c0);
    }

    @Override  // C1.d
    public long setMaximumSize(long v) {
        Kb.c c0 = new Kb.c(v, 1);
        return ((Number)this.b.executeRefCountingFunction(c0)).longValue();
    }

    @Override  // C1.d
    public void setPageSize(long v) {
        Kb.c c0 = new Kb.c(v, 2);
        this.b.executeRefCountingFunction(c0);
    }

    @Override  // C1.d
    public void setTransactionSuccessful() {
        d d0 = this.b.getDelegateDatabase$room_runtime_release();
        A.checkNotNull(d0);
        d0.setTransactionSuccessful();
    }

    @Override  // C1.d
    public void setVersion(int v) {
        androidx.room.support.c c0 = new androidx.room.support.c(v, 1);
        this.b.executeRefCountingFunction(c0);
    }

    @Override  // C1.d
    public int update(String s, int v, ContentValues contentValues0, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        androidx.room.support.d d0 = new androidx.room.support.d(s, v, contentValues0, s1, arr_object);
        return ((Number)this.b.executeRefCountingFunction(d0)).intValue();
    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely() {
        return ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1 extends FunctionReferenceImpl implements l {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.1() {
                super(1, d.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            public final Boolean invoke(d d0) {
                A.checkNotNullParameter(d0, "p0");
                return Boolean.valueOf(d0.yieldIfContendedSafely());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }
        }

    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely(long v) {
        return ((Boolean)this.b.executeRefCountingFunction(androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2.INSTANCE)).booleanValue();

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
        final class androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2 extends FunctionReferenceImpl implements l {
            public static final androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2 INSTANCE;

            static {
                androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2.INSTANCE = new androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2();
            }

            public androidx.room.support.AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.yieldIfContendedSafely.2() {
                super(1, d.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            public final Boolean invoke(d d0) {
                A.checkNotNullParameter(d0, "p0");
                return Boolean.valueOf(d0.yieldIfContendedSafely());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }
        }

    }
}

