package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.S;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.m0;
import androidx.room.util.c;
import java.util.Collections;
import java.util.List;

public final class i implements f {
    public final RoomDatabase a;
    public final g b;

    public i(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
        this.b = new g(roomDatabase0);  // 初始化器: Landroidx/room/n;-><init>(Landroidx/room/RoomDatabase;)V
    }

    @Override  // androidx.work.impl.model.f
    public Long getLongValue(String s) {
        m0 m00 = m0.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        Long long0 = null;
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst() && !cursor0.isNull(0)) {
                long0 = cursor0.getLong(0);
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return long0;
    }

    @Override  // androidx.work.impl.model.f
    public S getObservableLongValue(String s) {
        m0 m00 = m0.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        h h0 = new h(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"Preference"}, false, h0);
    }

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // androidx.work.impl.model.f
    public void insertPreference(e e0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.b.insert(e0);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }
}

