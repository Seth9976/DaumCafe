package net.daum.android.cafe.push;

import B1.a;
import B1.b;
import androidx.room.c0;
import androidx.room.d0;
import androidx.room.util.c;
import androidx.room.util.r;
import androidx.room.util.w;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.A;

public final class n extends d0 {
    public final NotificationDatabase_Impl d;

    public n(NotificationDatabase_Impl notificationDatabase_Impl0) {
        this.d = notificationDatabase_Impl0;
        super(1, "42b3ad1ecc3f7d2c84e7bdc1e0b0fab1", "237a901842f31000d0294ade45b45014");
    }

    @Override  // androidx.room.d0
    public void createAllTables(b b0) {
        A.checkNotNullParameter(b0, "connection");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS `NotificationData` (`mId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `notificationId` INTEGER NOT NULL, `pushGroup` TEXT NOT NULL, `alert` TEXT NOT NULL)");
        a.execSQL(b0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.execSQL(b0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'42b3ad1ecc3f7d2c84e7bdc1e0b0fab1\')");
    }

    @Override  // androidx.room.d0
    public void dropAllTables(b b0) {
        A.checkNotNullParameter(b0, "connection");
        a.execSQL(b0, "DROP TABLE IF EXISTS `NotificationData`");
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
        linkedHashMap0.put("mId", new r("mId", "INTEGER", true, 1, null, 1));
        linkedHashMap0.put("notificationId", new r("notificationId", "INTEGER", true, 0, null, 1));
        linkedHashMap0.put("pushGroup", new r("pushGroup", "TEXT", true, 0, null, 1));
        linkedHashMap0.put("alert", new r("alert", "TEXT", true, 0, null, 1));
        w w0 = new w("NotificationData", linkedHashMap0, new LinkedHashSet(), new LinkedHashSet());
        w w1 = w.Companion.read(b0, "NotificationData");
        return w0.equals(w1) ? new c0(true, null) : new c0(false, "NotificationData(net.daum.android.cafe.push.NotificationData).\n Expected:\n" + w0 + "\n Found:\n" + w1);
    }
}

