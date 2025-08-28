package com.kakao.kandinsky.history;

import C1.d;
import androidx.room.U;
import androidx.room.g0;
import androidx.room.h0;
import androidx.room.util.c;
import androidx.room.util.r;
import androidx.room.util.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public final class a extends g0 {
    public final HistoryDatabase_Impl a;

    public a(HistoryDatabase_Impl historyDatabase_Impl0) {
        this.a = historyDatabase_Impl0;
        super(1);
    }

    @Override  // androidx.room.g0
    public final void createAllTables(d d0) {
        d0.execSQL("CREATE TABLE IF NOT EXISTS `history` (`id` INTEGER NOT NULL, `uri` TEXT NOT NULL, `step` INTEGER NOT NULL, `lastUpdatedTime` INTEGER NOT NULL, `json` TEXT NOT NULL, PRIMARY KEY(`id`, `uri`, `step`))");
        d0.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        d0.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'928523d466da5a04377651a9d728a2b1\')");
    }

    @Override  // androidx.room.g0
    public final void dropAllTables(d d0) {
        d0.execSQL("DROP TABLE IF EXISTS `history`");
        List list0 = this.a.mCallbacks;
        if(list0 != null) {
            for(Object object0: list0) {
                ((U)object0).onDestructiveMigration(d0);
            }
        }
    }

    @Override  // androidx.room.g0
    public final void onCreate(d d0) {
        List list0 = this.a.mCallbacks;
        if(list0 != null) {
            for(Object object0: list0) {
                ((U)object0).onCreate(d0);
            }
        }
    }

    @Override  // androidx.room.g0
    public final void onOpen(d d0) {
        this.a.mDatabase = d0;
        this.a.internalInitInvalidationTracker(d0);
        List list0 = this.a.mCallbacks;
        if(list0 != null) {
            for(Object object0: list0) {
                ((U)object0).onOpen(d0);
            }
        }
    }

    @Override  // androidx.room.g0
    public final void onPostMigrate(d d0) {
    }

    @Override  // androidx.room.g0
    public final void onPreMigrate(d d0) {
        c.dropFtsSyncTriggers(d0);
    }

    @Override  // androidx.room.g0
    public final h0 onValidateSchema(d d0) {
        HashMap hashMap0 = new HashMap(5);
        hashMap0.put("id", new r("id", "INTEGER", true, 1, null, 1));
        hashMap0.put("uri", new r("uri", "TEXT", true, 2, null, 1));
        hashMap0.put("step", new r("step", "INTEGER", true, 3, null, 1));
        hashMap0.put("lastUpdatedTime", new r("lastUpdatedTime", "INTEGER", true, 0, null, 1));
        hashMap0.put("json", new r("json", "TEXT", true, 0, null, 1));
        w w0 = new w("history", hashMap0, new HashSet(0), new HashSet(0));
        w w1 = w.read(d0, "history");
        return w0.equals(w1) ? new h0(true, null) : new h0(false, "history(com.kakao.kandinsky.history.HistoryEntity).\n Expected:\n" + w0 + "\n Found:\n" + w1);
    }
}

