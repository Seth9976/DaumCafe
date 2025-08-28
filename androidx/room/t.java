package androidx.room;

import A1.b;
import B1.c;
import C1.j;
import U7.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.room.support.AutoCloser;
import androidx.room.support.k;
import androidx.room.support.n;
import androidx.room.util.f;
import androidx.sqlite.db.framework.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.g;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class T {
    public c A;
    public m B;
    public boolean C;
    public final d a;
    public final Context b;
    public final String c;
    public final a d;
    public final ArrayList e;
    public X f;
    public Executor g;
    public final ArrayList h;
    public Executor i;
    public Executor j;
    public j k;
    public boolean l;
    public RoomDatabase.JournalMode m;
    public Intent n;
    public long o;
    public TimeUnit p;
    public final W q;
    public final LinkedHashSet r;
    public final LinkedHashSet s;
    public final ArrayList t;
    public boolean u;
    public boolean v;
    public boolean w;
    public String x;
    public File y;
    public Callable z;

    public T(Context context0, Class class0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(class0, "klass");
        super();
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.m = RoomDatabase.JournalMode.AUTOMATIC;
        this.o = -1L;
        this.q = new W();
        this.r = new LinkedHashSet();
        this.s = new LinkedHashSet();
        this.t = new ArrayList();
        this.u = true;
        this.C = true;
        this.a = T7.a.getKotlinClass(class0);
        this.b = context0;
        this.c = s;
        this.d = null;
    }

    public T(d d0, String s, a a0, Context context0) {
        A.checkNotNullParameter(d0, "klass");
        A.checkNotNullParameter(context0, "context");
        super();
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.m = RoomDatabase.JournalMode.AUTOMATIC;
        this.o = -1L;
        this.q = new W();
        this.r = new LinkedHashSet();
        this.s = new LinkedHashSet();
        this.t = new ArrayList();
        this.u = true;
        this.C = true;
        this.a = d0;
        this.b = context0;
        this.c = s;
        this.d = a0;
    }

    public T addAutoMigrationSpec(A1.a a0) {
        A.checkNotNullParameter(a0, "autoMigrationSpec");
        this.t.add(a0);
        return this;
    }

    public T addCallback(U u0) {
        A.checkNotNullParameter(u0, "callback");
        this.e.add(u0);
        return this;
    }

    public T addMigrations(b[] arr_b) {
        A.checkNotNullParameter(arr_b, "migrations");
        for(int v = 0; v < arr_b.length; ++v) {
            b b0 = arr_b[v];
            this.s.add(b0.startVersion);
            this.s.add(b0.endVersion);
        }
        b[] arr_b1 = (b[])Arrays.copyOf(arr_b, arr_b.length);
        this.q.addMigrations(arr_b1);
        return this;
    }

    public T addTypeConverter(Object object0) {
        A.checkNotNullParameter(object0, "typeConverter");
        this.h.add(object0);
        return this;
    }

    public T allowMainThreadQueries() {
        this.l = true;
        return this;
    }

    public RoomDatabase build() {
        RoomDatabase roomDatabase0;
        j j0;
        Executor executor0 = this.i;
        if(executor0 == null && this.j == null) {
            Executor executor1 = s.a.getIOThreadExecutor();
            this.j = executor1;
            this.i = executor1;
        }
        else if(executor0 != null && this.j == null) {
            this.j = executor0;
        }
        else if(executor0 == null) {
            this.i = this.j;
        }
        LinkedHashSet linkedHashSet0 = this.r;
        Z.validateMigrationsNotRequired(this.s, linkedHashSet0);
        c c0 = this.A;
        if(c0 == null && this.k == null) {
            j0 = new l();
        }
        else if(c0 == null) {
            j0 = this.k;
        }
        else if(this.k == null) {
            j0 = null;
        }
        else {
            throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
        }
        int v = 0;
        boolean z = Long.compare(this.o, 0L) > 0;
        boolean z1 = this.x != null || this.y != null || this.z != null;
        if(j0 == null) {
            j0 = null;
        }
        else {
            String s = this.c;
            if(z) {
                if(s == null) {
                    throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                }
                long v1 = this.o;
                TimeUnit timeUnit0 = this.p;
                if(timeUnit0 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                j0 = new k(j0, new AutoCloser(v1, timeUnit0, null, 4, null));
            }
            if(z1) {
                if(s == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                String s1 = this.x;
                File file0 = this.y;
                Callable callable0 = this.z;
                if(callable0 != null) {
                    v = 1;
                }
                if((s1 == null ? 0 : 1) + (file0 == null ? 0 : 1) + v != 1) {
                    throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                }
                j0 = new n(s1, file0, callable0, j0);
            }
        }
        if(j0 == null) {
            if(z) {
                throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
            }
            if(z1) {
                throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
            }
        }
        ArrayList arrayList0 = this.e;
        boolean z2 = this.l;
        Context context0 = this.b;
        RoomDatabase.JournalMode roomDatabase$JournalMode0 = this.m.resolve$room_runtime_release(context0);
        Executor executor2 = this.i;
        if(executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.j;
        if(executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        androidx.room.j j1 = new androidx.room.j(context0, this.c, j0, this.q, arrayList0, z2, roomDatabase$JournalMode0, executor2, executor3, this.n, this.u, this.v, linkedHashSet0, this.x, this.y, this.z, this.f, this.h, this.t, this.w, this.A, this.B);
        j1.setUseTempTrackingTable$room_runtime_release(this.C);
        a a0 = this.d;
        if(a0 == null) {
            roomDatabase0 = (RoomDatabase)f.findAndInstantiateDatabaseImpl$default(T7.a.getJavaClass(this.a), null, 2, null);
        }
        else {
            roomDatabase0 = (RoomDatabase)a0.invoke();
            if(roomDatabase0 == null) {
                roomDatabase0 = (RoomDatabase)f.findAndInstantiateDatabaseImpl$default(T7.a.getJavaClass(this.a), null, 2, null);
            }
        }
        roomDatabase0.init(j1);
        return roomDatabase0;
    }

    public T createFromAsset(String s) {
        A.checkNotNullParameter(s, "databaseFilePath");
        this.x = s;
        return this;
    }

    @SuppressLint({"BuilderSetStyle"})
    public T createFromAsset(String s, X x0) {
        A.checkNotNullParameter(s, "databaseFilePath");
        A.checkNotNullParameter(x0, "callback");
        this.f = x0;
        this.x = s;
        return this;
    }

    public T createFromFile(File file0) {
        A.checkNotNullParameter(file0, "databaseFile");
        this.y = file0;
        return this;
    }

    @SuppressLint({"BuilderSetStyle", "StreamFiles"})
    public T createFromFile(File file0, X x0) {
        A.checkNotNullParameter(file0, "databaseFile");
        A.checkNotNullParameter(x0, "callback");
        this.f = x0;
        this.y = file0;
        return this;
    }

    @SuppressLint({"BuilderSetStyle"})
    public T createFromInputStream(Callable callable0) {
        A.checkNotNullParameter(callable0, "inputStreamCallable");
        this.z = callable0;
        return this;
    }

    @SuppressLint({"BuilderSetStyle", "LambdaLast"})
    public T createFromInputStream(Callable callable0, X x0) {
        A.checkNotNullParameter(callable0, "inputStreamCallable");
        A.checkNotNullParameter(x0, "callback");
        this.f = x0;
        this.z = callable0;
        return this;
    }

    public T enableMultiInstanceInvalidation() {
        this.n = this.c == null ? null : new Intent(this.b, MultiInstanceInvalidationService.class);
        return this;
    }

    @kotlin.f
    public T fallbackToDestructiveMigration() {
        this.u = false;
        this.v = true;
        return this;
    }

    public final T fallbackToDestructiveMigration(boolean z) {
        this.u = false;
        this.v = true;
        this.w = z;
        return this;
    }

    public T fallbackToDestructiveMigrationFrom(boolean z, int[] arr_v) {
        A.checkNotNullParameter(arr_v, "startVersions");
        for(int v = 0; v < arr_v.length; ++v) {
            this.r.add(((int)arr_v[v]));
        }
        this.w = z;
        return this;
    }

    @kotlin.f
    public T fallbackToDestructiveMigrationFrom(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "startVersions");
        for(int v = 0; v < arr_v.length; ++v) {
            this.r.add(((int)arr_v[v]));
        }
        return this;
    }

    @kotlin.f
    public T fallbackToDestructiveMigrationOnDowngrade() {
        this.u = true;
        this.v = true;
        return this;
    }

    public final T fallbackToDestructiveMigrationOnDowngrade(boolean z) {
        this.u = true;
        this.v = true;
        this.w = z;
        return this;
    }

    public T openHelperFactory(j j0) {
        this.k = j0;
        return this;
    }

    public T setAutoCloseTimeout(long v, TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "autoCloseTimeUnit");
        if(v < 0L) {
            throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
        }
        this.o = v;
        this.p = timeUnit0;
        return this;
    }

    public final T setDriver(c c0) {
        A.checkNotNullParameter(c0, "driver");
        this.A = c0;
        return this;
    }

    public final T setInMemoryTrackingMode(boolean z) {
        this.C = z;
        return this;
    }

    public T setJournalMode(RoomDatabase.JournalMode roomDatabase$JournalMode0) {
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        this.m = roomDatabase$JournalMode0;
        return this;
    }

    public T setMultiInstanceInvalidationServiceIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "invalidationServiceIntent");
        if(this.c == null) {
            intent0 = null;
        }
        this.n = intent0;
        return this;
    }

    public T setQueryCallback(Y y0, Executor executor0) {
        A.checkNotNullParameter(y0, "queryCallback");
        A.checkNotNullParameter(executor0, "executor");
        this.g = executor0;
        return this;
    }

    public final T setQueryCallback(m m0, Y y0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(y0, "queryCallback");
        return this;
    }

    public final T setQueryCoroutineContext(m m0) {
        A.checkNotNullParameter(m0, "context");
        if(this.i != null || this.j != null) {
            throw new IllegalArgumentException("This builder has already been configured with an Executor. A RoomDatabase canonly be configured with either an Executor or a CoroutineContext.");
        }
        if(m0.get(g.Key) == null) {
            throw new IllegalArgumentException("It is required that the coroutine context contain a dispatcher.");
        }
        this.B = m0;
        return this;
    }

    public T setQueryExecutor(Executor executor0) {
        A.checkNotNullParameter(executor0, "executor");
        if(this.B != null) {
            throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
        }
        this.i = executor0;
        return this;
    }

    public T setTransactionExecutor(Executor executor0) {
        A.checkNotNullParameter(executor0, "executor");
        if(this.B != null) {
            throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
        }
        this.j = executor0;
        return this;
    }
}

