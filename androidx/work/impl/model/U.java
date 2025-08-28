package androidx.work.impl.model;

import C1.n;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.m0;
import androidx.room.util.b;
import androidx.room.util.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class u implements q {
    public final RoomDatabase a;
    public final r b;
    public final s c;
    public final t d;

    public u(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
        this.b = new r(roomDatabase0);  // 初始化器: Landroidx/room/n;-><init>(Landroidx/room/RoomDatabase;)V
        this.c = new s(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.d = new t(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
    }

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // androidx.work.impl.model.q
    public o getSystemIdInfo(w w0) {
        return p.getSystemIdInfo(this, w0);
    }

    @Override  // androidx.work.impl.model.q
    public o getSystemIdInfo(String s, int v) {
        m0 m00 = m0.acquire("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        m00.bindLong(2, ((long)v));
        this.a.assertNotSuspendingTransaction();
        o o0 = null;
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v1 = b.getColumnIndexOrThrow(cursor0, "work_spec_id");
            int v2 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v3 = b.getColumnIndexOrThrow(cursor0, "system_id");
            if(cursor0.moveToFirst()) {
                if(!cursor0.isNull(v1)) {
                    o0 = cursor0.getString(v1);
                }
                o0 = new o(((String)o0), cursor0.getInt(v2), cursor0.getInt(v3));
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return o0;
    }

    @Override  // androidx.work.impl.model.q
    public List getWorkSpecIds() {
        List list0;
        m0 m00 = m0.acquire("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                ((ArrayList)list0).add((cursor0.isNull(0) ? null : cursor0.getString(0)));
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return list0;
    }

    @Override  // androidx.work.impl.model.q
    public void insertSystemIdInfo(o o0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.b.insert(o0);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }

    @Override  // androidx.work.impl.model.q
    public void removeSystemIdInfo(w w0) {
        p.removeSystemIdInfo(this, w0);
    }

    @Override  // androidx.work.impl.model.q
    public void removeSystemIdInfo(String s) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        t t0 = this.d;
        n n0 = t0.acquire();
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            t0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        t0.release(n0);
    }

    @Override  // androidx.work.impl.model.q
    public void removeSystemIdInfo(String s, int v) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        s s1 = this.c;
        n n0 = s1.acquire();
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        n0.bindLong(2, ((long)v));
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            s1.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        s1.release(n0);
    }
}

