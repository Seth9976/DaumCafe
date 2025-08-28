package androidx.work.impl;

import C1.k;
import androidx.room.InvalidationTracker;
import androidx.room.i0;
import androidx.room.j;
import androidx.work.impl.model.A;
import androidx.work.impl.model.C;
import androidx.work.impl.model.G;
import androidx.work.impl.model.L;
import androidx.work.impl.model.b;
import androidx.work.impl.model.d;
import androidx.work.impl.model.f;
import androidx.work.impl.model.i;
import androidx.work.impl.model.n;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t0;
import androidx.work.impl.model.u;
import androidx.work.impl.model.w0;
import androidx.work.impl.model.y;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile p0 b;
    public volatile d c;
    public volatile w0 d;
    public volatile u e;
    public volatile A f;
    public volatile G g;
    public volatile i h;
    public volatile n i;

    public WorkDatabase_Impl() {
        super();
    }

    @Override  // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        C1.d d0 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            d0.execSQL("PRAGMA defer_foreign_keys = TRUE");
            d0.execSQL("DELETE FROM `Dependency`");
            d0.execSQL("DELETE FROM `WorkSpec`");
            d0.execSQL("DELETE FROM `WorkTag`");
            d0.execSQL("DELETE FROM `SystemIdInfo`");
            d0.execSQL("DELETE FROM `WorkName`");
            d0.execSQL("DELETE FROM `WorkProgress`");
            d0.execSQL("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            super.endTransaction();
            d0.query("PRAGMA wal_checkpoint(FULL)").close();
            if(!d0.inTransaction()) {
                d0.execSQL("VACUUM");
            }
            throw throwable0;
        }
        super.endTransaction();
        d0.query("PRAGMA wal_checkpoint(FULL)").close();
        if(!d0.inTransaction()) {
            d0.execSQL("VACUUM");
        }
    }

    @Override  // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference"});
    }

    @Override  // androidx.room.RoomDatabase
    public final k createOpenHelper(j j0) {
        i0 i00 = new i0(j0, new K(this), "7d73d21f1bd82c9e5268b6dcf9fde2cb", "3071c8717539de5d5353f4c8cd59a032");
        C1.i i0 = C1.i.builder(j0.context).name(j0.name).callback(i00).build();
        return j0.sqliteOpenHelperFactory.create(i0);
    }

    public static List d(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public b dependencyDao() {
        if(this.c != null) {
            return this.c;
        }
        __monitor_enter(this);
        try {
            if(this.c == null) {
                this.c = new d(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.c;
    }

    public static List e(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static List f(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static List g(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    @Override  // androidx.room.RoomDatabase
    public List getAutoMigrations(Map map0) {
        return Arrays.asList(new A1.b[]{new E(), new F(), new androidx.work.impl.G(), new H(), new I(), new J()});
    }

    @Override  // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override  // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        Map map0 = new HashMap();
        List list0 = p0.getRequiredConverters();
        ((HashMap)map0).put(L.class, list0);
        List list1 = d.getRequiredConverters();
        ((HashMap)map0).put(b.class, list1);
        List list2 = w0.getRequiredConverters();
        ((HashMap)map0).put(t0.class, list2);
        List list3 = u.getRequiredConverters();
        ((HashMap)map0).put(q.class, list3);
        List list4 = A.getRequiredConverters();
        ((HashMap)map0).put(y.class, list4);
        List list5 = G.getRequiredConverters();
        ((HashMap)map0).put(C.class, list5);
        List list6 = i.getRequiredConverters();
        ((HashMap)map0).put(f.class, list6);
        List list7 = n.getRequiredConverters();
        ((HashMap)map0).put(androidx.work.impl.model.j.class, list7);
        return map0;
    }

    public static List h(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static List i(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static List j(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static void k(WorkDatabase_Impl workDatabase_Impl0, C1.d d0) {
        workDatabase_Impl0.mDatabase = d0;
    }

    public static List l(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    public static List m(WorkDatabase_Impl workDatabase_Impl0) {
        return workDatabase_Impl0.mCallbacks;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public f preferenceDao() {
        if(this.h != null) {
            return this.h;
        }
        __monitor_enter(this);
        try {
            if(this.h == null) {
                this.h = new i(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.h;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.j rawWorkInfoDao() {
        if(this.i != null) {
            return this.i;
        }
        __monitor_enter(this);
        try {
            if(this.i == null) {
                this.i = new n(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.i;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public q systemIdInfoDao() {
        if(this.e != null) {
            return this.e;
        }
        __monitor_enter(this);
        try {
            if(this.e == null) {
                this.e = new u(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.e;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public y workNameDao() {
        if(this.f != null) {
            return this.f;
        }
        __monitor_enter(this);
        try {
            if(this.f == null) {
                this.f = new A(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.f;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public C workProgressDao() {
        if(this.g != null) {
            return this.g;
        }
        __monitor_enter(this);
        try {
            if(this.g == null) {
                this.g = new G(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.g;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public L workSpecDao() {
        if(this.b != null) {
            return this.b;
        }
        __monitor_enter(this);
        try {
            if(this.b == null) {
                this.b = new p0(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    @Override  // androidx.work.impl.WorkDatabase
    public t0 workTagDao() {
        if(this.d != null) {
            return this.d;
        }
        __monitor_enter(this);
        try {
            if(this.d == null) {
                this.d = new w0(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.d;
    }
}

