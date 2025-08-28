package com.kakao.kandinsky.signature.database;

import C1.d;
import C1.i;
import C1.k;
import androidx.room.InvalidationTracker;
import androidx.room.U;
import androidx.room.g0;
import androidx.room.h0;
import androidx.room.i0;
import androidx.room.j;
import androidx.room.util.c;
import androidx.room.util.r;
import androidx.room.util.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SignatureDatabase_Impl extends SignatureDatabase {
    private volatile SignatureDao _signatureDao;

    public SignatureDatabase_Impl() {
        super();
    }

    @Override  // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        d d0 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            d0.execSQL("DELETE FROM `signature`");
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
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"signature"});
    }

    @Override  // androidx.room.RoomDatabase
    public k createOpenHelper(j j0) {
        i0 i00 = new i0(j0, new g0(3) {
            {
                SignatureDatabase_Impl.this = signatureDatabase_Impl0;
                super(v);
            }

            @Override  // androidx.room.g0
            public void createAllTables(d d0) {
                d0.execSQL("CREATE TABLE IF NOT EXISTS `signature` (`uid` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` TEXT NOT NULL, `updatedTime` INTEGER NOT NULL, `data` TEXT NOT NULL, `size` REAL NOT NULL, `angle` REAL NOT NULL, `horizontalPaddingRatio` REAL NOT NULL, `verticalPaddingRatio` REAL NOT NULL, `originalSize` TEXT NOT NULL, `fontSize` REAL NOT NULL, `lineHeight` REAL NOT NULL, `color` INTEGER NOT NULL, `alpha` REAL NOT NULL, `background` INTEGER NOT NULL, `backgroundAlpha` REAL NOT NULL, `boundsSize` TEXT NOT NULL, `textPadding` TEXT NOT NULL, `bold` INTEGER NOT NULL, `italic` INTEGER NOT NULL, `underLine` INTEGER NOT NULL, `align` INTEGER NOT NULL, `font` INTEGER, `watermark` INTEGER NOT NULL)");
                d0.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                d0.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'8b865e17a56a7d591c40edcc366a9ef2\')");
            }

            @Override  // androidx.room.g0
            public void dropAllTables(d d0) {
                d0.execSQL("DROP TABLE IF EXISTS `signature`");
                List list0 = SignatureDatabase_Impl.this.mCallbacks;
                if(list0 != null) {
                    for(Object object0: list0) {
                        ((U)object0).onDestructiveMigration(d0);
                    }
                }
            }

            @Override  // androidx.room.g0
            public void onCreate(d d0) {
                List list0 = SignatureDatabase_Impl.this.mCallbacks;
                if(list0 != null) {
                    for(Object object0: list0) {
                        ((U)object0).onCreate(d0);
                    }
                }
            }

            @Override  // androidx.room.g0
            public void onOpen(d d0) {
                SignatureDatabase_Impl.this.mDatabase = d0;
                SignatureDatabase_Impl.this.internalInitInvalidationTracker(d0);
                List list0 = SignatureDatabase_Impl.this.mCallbacks;
                if(list0 != null) {
                    for(Object object0: list0) {
                        ((U)object0).onOpen(d0);
                    }
                }
            }

            @Override  // androidx.room.g0
            public void onPostMigrate(d d0) {
            }

            @Override  // androidx.room.g0
            public void onPreMigrate(d d0) {
                c.dropFtsSyncTriggers(d0);
            }

            @Override  // androidx.room.g0
            public h0 onValidateSchema(d d0) {
                HashMap hashMap0 = new HashMap(23);
                hashMap0.put("uid", new r("uid", "INTEGER", true, 1, null, 1));
                hashMap0.put("type", new r("type", "TEXT", true, 0, null, 1));
                hashMap0.put("updatedTime", new r("updatedTime", "INTEGER", true, 0, null, 1));
                hashMap0.put("data", new r("data", "TEXT", true, 0, null, 1));
                hashMap0.put("size", new r("size", "REAL", true, 0, null, 1));
                hashMap0.put("angle", new r("angle", "REAL", true, 0, null, 1));
                hashMap0.put("horizontalPaddingRatio", new r("horizontalPaddingRatio", "REAL", true, 0, null, 1));
                hashMap0.put("verticalPaddingRatio", new r("verticalPaddingRatio", "REAL", true, 0, null, 1));
                hashMap0.put("originalSize", new r("originalSize", "TEXT", true, 0, null, 1));
                hashMap0.put("fontSize", new r("fontSize", "REAL", true, 0, null, 1));
                hashMap0.put("lineHeight", new r("lineHeight", "REAL", true, 0, null, 1));
                hashMap0.put("color", new r("color", "INTEGER", true, 0, null, 1));
                hashMap0.put("alpha", new r("alpha", "REAL", true, 0, null, 1));
                hashMap0.put("background", new r("background", "INTEGER", true, 0, null, 1));
                hashMap0.put("backgroundAlpha", new r("backgroundAlpha", "REAL", true, 0, null, 1));
                hashMap0.put("boundsSize", new r("boundsSize", "TEXT", true, 0, null, 1));
                hashMap0.put("textPadding", new r("textPadding", "TEXT", true, 0, null, 1));
                hashMap0.put("bold", new r("bold", "INTEGER", true, 0, null, 1));
                hashMap0.put("italic", new r("italic", "INTEGER", true, 0, null, 1));
                hashMap0.put("underLine", new r("underLine", "INTEGER", true, 0, null, 1));
                hashMap0.put("align", new r("align", "INTEGER", true, 0, null, 1));
                hashMap0.put("font", new r("font", "INTEGER", false, 0, null, 1));
                hashMap0.put("watermark", new r("watermark", "INTEGER", true, 0, null, 1));
                w w0 = new w("signature", hashMap0, new HashSet(0), new HashSet(0));
                w w1 = w.read(d0, "signature");
                return w0.equals(w1) ? new h0(true, null) : new h0(false, "signature(com.kakao.kandinsky.signature.database.SignatureEntity).\n Expected:\n" + w0 + "\n Found:\n" + w1);
            }
        }, "8b865e17a56a7d591c40edcc366a9ef2", "b94d592015446523e61c7d780b06b965");
        i i0 = i.builder(j0.context).name(j0.name).callback(i00).build();
        return j0.sqliteOpenHelperFactory.create(i0);
    }

    @Override  // androidx.room.RoomDatabase
    public List getAutoMigrations(Map map0) {
        return new ArrayList();
    }

    @Override  // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override  // androidx.room.RoomDatabase
    public Map getRequiredTypeConverters() {
        Map map0 = new HashMap();
        List list0 = SignatureDao_Impl.getRequiredConverters();
        ((HashMap)map0).put(SignatureDao.class, list0);
        return map0;
    }

    @Override  // com.kakao.kandinsky.signature.database.SignatureDatabase
    public SignatureDao signatureDao() {
        if(this._signatureDao != null) {
            return this._signatureDao;
        }
        __monitor_enter(this);
        try {
            if(this._signatureDao == null) {
                this._signatureDao = new SignatureDao_Impl(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this._signatureDao;
    }
}

