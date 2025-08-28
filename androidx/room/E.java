package androidx.room;

import B1.b;
import B1.d;
import U7.p;
import androidx.room.util.h;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;
import kotlin.text.N;

public abstract class e {
    public static final int BUSY_TIMEOUT_MS = 3000;
    public static final a Companion;
    public boolean a;
    public boolean b;

    static {
        e.Companion = new a(null);
    }

    public e() {
        super();
    }

    public static void a(b b0) {
        d d0 = b0.prepare("PRAGMA busy_timeout");
        try {
            d0.step();
            long v = d0.getLong(0);
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(d0, null);
        if(v < 3000L) {
            B1.a.execSQL(b0, "PRAGMA busy_timeout = 3000");
        }
    }

    public static final void access$configurationConnection(e e0, b b0) {
        if(e0.c().journalMode == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
            B1.a.execSQL(b0, "PRAGMA synchronous = NORMAL");
        }
        else {
            B1.a.execSQL(b0, "PRAGMA synchronous = FULL");
        }
        e.a(b0);
        e0.d().onOpen(b0);
    }

    public static final void access$configureDatabase(e e0, b b0) {
        Object object0;
        long v;
        j j0 = e0.c();
        RoomDatabase.JournalMode roomDatabase$JournalMode0 = RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        if(j0.journalMode == roomDatabase$JournalMode0) {
            B1.a.execSQL(b0, "PRAGMA journal_mode = WAL");
        }
        else {
            B1.a.execSQL(b0, "PRAGMA journal_mode = TRUNCATE");
        }
        if(e0.c().journalMode == roomDatabase$JournalMode0) {
            B1.a.execSQL(b0, "PRAGMA synchronous = NORMAL");
        }
        else {
            B1.a.execSQL(b0, "PRAGMA synchronous = FULL");
        }
        e.a(b0);
        d d0 = b0.prepare("PRAGMA user_version");
        try {
            d0.step();
            v = d0.getLong(0);
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(d0, null);
        if(((int)v) != e0.d().getVersion()) {
            B1.a.execSQL(b0, "BEGIN EXCLUSIVE TRANSACTION");
            try {
                if(((int)v) == 0) {
                    e0.e(b0);
                }
                else {
                    e0.f(b0, ((int)v), e0.d().getVersion());
                }
                B1.a.execSQL(b0, "PRAGMA user_version = " + e0.d().getVersion());
                object0 = L.INSTANCE;
            }
            catch(Throwable throwable1) {
                object0 = Result.constructor-impl(r.createFailure(throwable1));
            }
            if(Result.isSuccess-impl(object0)) {
                L l0 = (L)object0;
                B1.a.execSQL(b0, "END TRANSACTION");
            }
            Throwable throwable2 = Result.exceptionOrNull-impl(object0);
            if(throwable2 != null) {
                B1.a.execSQL(b0, "ROLLBACK TRANSACTION");
                throw throwable2;
            }
        }
        e0.g(b0);
    }

    public abstract List b();

    public abstract j c();

    public abstract d0 d();

    public final void e(b b0) {
        boolean z = false;
        A.checkNotNullParameter(b0, "connection");
        d d0 = b0.prepare("SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'");
        try {
            if(d0.step() && d0.getLong(0) == 0L) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(d0, null);
        this.d().createAllTables(b0);
        if(!z) {
            c0 c00 = this.d().onValidateSchema(b0);
            if(!c00.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + c00.expectedFoundMsg).toString());
            }
        }
        this.h(b0);
        this.d().onCreate(b0);
        for(Object object0: this.b()) {
            ((U)object0).onCreate(b0);
        }
    }

    public final void f(b b0, int v, int v1) {
        A.checkNotNullParameter(b0, "connection");
        List list0 = h.findMigrationPath(this.c().migrationContainer, v, v1);
        if(list0 != null) {
            this.d().onPreMigrate(b0);
            for(Object object0: list0) {
                ((A1.b)object0).migrate(b0);
            }
            c0 c00 = this.d().onValidateSchema(b0);
            if(!c00.isValid) {
                throw new IllegalStateException(("Migration didn\'t properly handle: " + c00.expectedFoundMsg).toString());
            }
            this.d().onPostMigrate(b0);
            this.h(b0);
            return;
        }
        if(h.isMigrationRequired(this.c(), v, v1)) {
            throw new IllegalStateException(("A migration from " + v + " to " + v1 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if(this.c().allowDestructiveMigrationForAllTables) {
            d d0 = b0.prepare("SELECT name, type FROM sqlite_master WHERE type = \'table\' OR type = \'view\'");
            try {
                List list1 = f0.createListBuilder();
                while(d0.step()) {
                    String s = d0.getText(0);
                    if(!N.startsWith$default(s, "sqlite_", false, 2, null) && !A.areEqual(s, "android_metadata")) {
                        list1.add(t.to(s, Boolean.valueOf(A.areEqual(d0.getText(1), "view"))));
                    }
                }
                List list2 = f0.build(list1);
                goto label_31;
            }
            catch(Throwable throwable0) {
            }
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                S7.a.closeFinally(d0, throwable0);
                throw throwable1;
            }
        label_31:
            S7.a.closeFinally(d0, null);
            for(Object object1: list2) {
                String s1 = (String)((Pair)object1).component1();
                if(((Boolean)((Pair)object1).component2()).booleanValue()) {
                    B1.a.execSQL(b0, "DROP VIEW IF EXISTS " + s1);
                }
                else {
                    B1.a.execSQL(b0, "DROP TABLE IF EXISTS " + s1);
                }
            }
        }
        else {
            this.d().dropAllTables(b0);
        }
        for(Object object2: this.b()) {
            ((U)object2).onDestructiveMigration(b0);
        }
        this.d().createAllTables(b0);
    }

    public final void g(b b0) {
        Object object0;
        String s;
        A.checkNotNullParameter(b0, "connection");
        d d0 = b0.prepare("SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name = \'room_master_table\'");
        try {
            if(!d0.step() || d0.getLong(0) == 0L) {
                goto label_9;
            }
            else {
                goto label_7;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d0, throwable0);
            throw throwable0;
        }
    label_7:
        boolean z = true;
        goto label_10;
    label_9:
        z = false;
    label_10:
        S7.a.closeFinally(d0, null);
        if(z) {
            d d1 = b0.prepare("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                s = d1.step() ? d1.getText(0) : null;
            }
            catch(Throwable throwable1) {
                S7.a.closeFinally(d1, throwable1);
                throw throwable1;
            }
            S7.a.closeFinally(d1, null);
            if(!A.areEqual(this.d().getIdentityHash(), s) && !A.areEqual(this.d().getLegacyIdentityHash(), s)) {
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.d().getIdentityHash() + ", found: " + s).toString());
            }
            goto label_40;
        }
        B1.a.execSQL(b0, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            c0 c00 = this.d().onValidateSchema(b0);
            if(!c00.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + c00.expectedFoundMsg).toString());
            }
            this.d().onPostMigrate(b0);
            this.h(b0);
            object0 = L.INSTANCE;
        }
        catch(Throwable throwable2) {
            object0 = Result.constructor-impl(r.createFailure(throwable2));
        }
        if(Result.isSuccess-impl(object0)) {
            L l0 = (L)object0;
            B1.a.execSQL(b0, "END TRANSACTION");
        }
        Throwable throwable3 = Result.exceptionOrNull-impl(object0);
        if(throwable3 == null) {
            Result.box-impl(object0);
        label_40:
            this.d().onOpen(b0);
            for(Object object1: this.b()) {
                ((U)object1).onOpen(b0);
            }
            this.a = true;
            return;
        }
        B1.a.execSQL(b0, "ROLLBACK TRANSACTION");
        throw throwable3;
    }

    public final void h(b b0) {
        B1.a.execSQL(b0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        B1.a.execSQL(b0, b0.createInsertQuery(this.d().getIdentityHash()));
    }

    public String resolveFileName$room_runtime_release(String s) {
        A.checkNotNullParameter(s, "fileName");
        return s;
    }

    public abstract Object useConnection(boolean arg1, p arg2, kotlin.coroutines.d arg3);
}

