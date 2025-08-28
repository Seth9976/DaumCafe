package com.kakao.kandinsky.history;

import C1.d;
import C1.i;
import C1.k;
import androidx.room.InvalidationTracker;
import androidx.room.i0;
import androidx.room.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t7.b;
import t7.l;

public final class HistoryDatabase_Impl extends HistoryDatabase {
    public volatile l a;

    public HistoryDatabase_Impl() {
        super();
    }

    @Override  // com.kakao.kandinsky.history.HistoryDatabase
    public final b a() {
        if(this.a != null) {
            return this.a;
        }
        __monitor_enter(this);
        try {
            if(this.a == null) {
                this.a = new l(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.a;
    }

    @Override  // androidx.room.RoomDatabase
    public final void clearAllTables() {
        this.assertNotMainThread();
        d d0 = this.getOpenHelper().getWritableDatabase();
        try {
            this.beginTransaction();
            d0.execSQL("DELETE FROM `history`");
            this.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.endTransaction();
            d0.query("PRAGMA wal_checkpoint(FULL)").close();
            if(!d0.inTransaction()) {
                d0.execSQL("VACUUM");
            }
            throw throwable0;
        }
        this.endTransaction();
        d0.query("PRAGMA wal_checkpoint(FULL)").close();
        if(!d0.inTransaction()) {
            d0.execSQL("VACUUM");
        }
    }

    @Override  // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"history"});
    }

    @Override  // androidx.room.RoomDatabase
    public final k createOpenHelper(j j0) {
        i0 i00 = new i0(j0, new a(this), "928523d466da5a04377651a9d728a2b1", "2b7db94fb044a6eb1ff0659dbdce0950");
        i i0 = i.builder(j0.context).name(j0.name).callback(i00).build();
        return j0.sqliteOpenHelperFactory.create(i0);
    }

    @Override  // androidx.room.RoomDatabase
    public final List getAutoMigrations(Map map0) {
        return new ArrayList();
    }

    @Override  // androidx.room.RoomDatabase
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override  // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverters() {
        Map map0 = new HashMap();
        List list0 = Collections.emptyList();
        ((HashMap)map0).put(b.class, list0);
        return map0;
    }
}

