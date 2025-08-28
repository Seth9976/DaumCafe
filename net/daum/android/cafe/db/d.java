package net.daum.android.cafe.db;

import B1.a;
import B1.b;
import androidx.room.c0;
import androidx.room.d0;
import androidx.room.util.c;
import androidx.room.util.r;
import androidx.room.util.s;
import androidx.room.util.v;
import androidx.room.util.w;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class d extends d0 {
    public final CafeDatabase_Impl d;

    public d(CafeDatabase_Impl cafeDatabase_Impl0) {
        this.d = cafeDatabase_Impl0;
        super(5, "483e5936f84c0dab6fa8bbd8867c88a0", "e94898365e84ce784685b8ee4e91770e");
    }

    @Override  // androidx.room.d0
    public void createAllTables(b b0) {
        A.checkNotNullParameter(b0, "connection");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS `otableReadUnreadHistory` (`autoId` INTEGER PRIMARY KEY AUTOINCREMENT, `tableId` INTEGER NOT NULL, `postId` TEXT NOT NULL, `updateDate` TEXT NOT NULL, `postReadDate` TEXT, `latestReadCommentId` TEXT NOT NULL)");
        a.execSQL(b0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_otableReadUnreadHistory_tableId_postId` ON `otableReadUnreadHistory` (`tableId`, `postId`)");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS `cafeReadUnreadHistory` (`autoId` INTEGER PRIMARY KEY AUTOINCREMENT, `grpId` TEXT NOT NULL, `fldId` TEXT NOT NULL, `dataId` TEXT NOT NULL, `updateDate` TEXT NOT NULL, `postReadDate` TEXT, `latestReadCommentId` TEXT NOT NULL)");
        a.execSQL(b0, "CREATE UNIQUE INDEX IF NOT EXISTS `index_cafeReadUnreadHistory_grpId_fldId_dataId` ON `cafeReadUnreadHistory` (`grpId`, `fldId`, `dataId`)");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS `visitLog` (`userId` TEXT NOT NULL, `date` TEXT NOT NULL, `type` TEXT NOT NULL, `autoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `grpcode` TEXT, `fldid` TEXT, `dataid` TEXT, `tableid` INTEGER, `postid` TEXT)");
        a.execSQL(b0, "CREATE INDEX IF NOT EXISTS `index_visitLog_userId_date_type` ON `visitLog` (`userId`, `date`, `type`)");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.execSQL(b0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'483e5936f84c0dab6fa8bbd8867c88a0\')");
    }

    @Override  // androidx.room.d0
    public void dropAllTables(b b0) {
        A.checkNotNullParameter(b0, "connection");
        a.execSQL(b0, "DROP TABLE IF EXISTS `otableReadUnreadHistory`");
        a.execSQL(b0, "DROP TABLE IF EXISTS `cafeReadUnreadHistory`");
        a.execSQL(b0, "DROP TABLE IF EXISTS `visitLog`");
    }

    @Override  // androidx.room.d0
    public void onCreate(b b0) {
        A.checkNotNullParameter(b0, "connection");
    }

    @Override  // androidx.room.d0
    public void onOpen(b b0) {
        A.checkNotNullParameter(b0, "connection");
        this.d.internalInitInvalidationTracker(b0);
    }

    @Override  // androidx.room.d0
    public void onPostMigrate(b b0) {
        A.checkNotNullParameter(b0, "connection");
    }

    @Override  // androidx.room.d0
    public void onPreMigrate(b b0) {
        A.checkNotNullParameter(b0, "connection");
        c.dropFtsSyncTriggers(b0);
    }

    @Override  // androidx.room.d0
    public c0 onValidateSchema(b b0) {
        A.checkNotNullParameter(b0, "connection");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("autoId", new r("autoId", "INTEGER", false, 1, null, 1));
        linkedHashMap0.put("tableId", new r("tableId", "INTEGER", true, 0, null, 1));
        linkedHashMap0.put("postId", new r("postId", "TEXT", true, 0, null, 1));
        linkedHashMap0.put("updateDate", new r("updateDate", "TEXT", true, 0, null, 1));
        linkedHashMap0.put("postReadDate", new r("postReadDate", "TEXT", false, 0, null, 1));
        linkedHashMap0.put("latestReadCommentId", new r("latestReadCommentId", "TEXT", true, 0, null, 1));
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        LinkedHashSet linkedHashSet1 = new LinkedHashSet();
        linkedHashSet1.add(new v("index_otableReadUnreadHistory_tableId_postId", true, h0.listOf(new String[]{"tableId", "postId"}), h0.listOf(new String[]{"ASC", "ASC"})));
        w w0 = new w("otableReadUnreadHistory", linkedHashMap0, linkedHashSet0, linkedHashSet1);
        s s0 = w.Companion;
        w w1 = s0.read(b0, "otableReadUnreadHistory");
        if(!w0.equals(w1)) {
            return new c0(false, "otableReadUnreadHistory(net.daum.android.cafe.db.history.readunread.OtableReadUnreadHistoryEntity).\n Expected:\n" + w0 + "\n Found:\n" + w1);
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap();
        linkedHashMap1.put("autoId", new r("autoId", "INTEGER", false, 1, null, 1));
        linkedHashMap1.put("grpId", new r("grpId", "TEXT", true, 0, null, 1));
        linkedHashMap1.put("fldId", new r("fldId", "TEXT", true, 0, null, 1));
        linkedHashMap1.put("dataId", new r("dataId", "TEXT", true, 0, null, 1));
        linkedHashMap1.put("updateDate", new r("updateDate", "TEXT", true, 0, null, 1));
        linkedHashMap1.put("postReadDate", new r("postReadDate", "TEXT", false, 0, null, 1));
        linkedHashMap1.put("latestReadCommentId", new r("latestReadCommentId", "TEXT", true, 0, null, 1));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new v("index_cafeReadUnreadHistory_grpId_fldId_dataId", true, h0.listOf(new String[]{"grpId", "fldId", "dataId"}), h0.listOf(new String[]{"ASC", "ASC", "ASC"})));
        w w2 = new w("cafeReadUnreadHistory", linkedHashMap1, linkedHashSet2, linkedHashSet3);
        w w3 = s0.read(b0, "cafeReadUnreadHistory");
        if(!w2.equals(w3)) {
            return new c0(false, "cafeReadUnreadHistory(net.daum.android.cafe.db.history.readunread.CafeReadUnreadHistoryEntity).\n Expected:\n" + w2 + "\n Found:\n" + w3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("userId", new r("userId", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("date", new r("date", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("type", new r("type", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("autoId", new r("autoId", "INTEGER", true, 1, null, 1));
        linkedHashMap2.put("grpcode", new r("grpcode", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("fldid", new r("fldid", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("dataid", new r("dataid", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("tableid", new r("tableid", "INTEGER", false, 0, null, 1));
        linkedHashMap2.put("postid", new r("postid", "TEXT", false, 0, null, 1));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new v("index_visitLog_userId_date_type", false, h0.listOf(new String[]{"userId", "date", "type"}), h0.listOf(new String[]{"ASC", "ASC", "ASC"})));
        w w4 = new w("visitLog", linkedHashMap2, linkedHashSet4, linkedHashSet5);
        w w5 = s0.read(b0, "visitLog");
        return w4.equals(w5) ? new c0(true, null) : new c0(false, "visitLog(net.daum.android.cafe.db.history.visit.VisitLogEntity).\n Expected:\n" + w4 + "\n Found:\n" + w5);
    }
}

