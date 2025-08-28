package androidx.work.impl.model;

import C1.n;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.m0;
import androidx.room.util.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class w0 implements t0 {
    public final RoomDatabase a;
    public final u0 b;
    public final v0 c;

    public w0(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
        this.b = new u0(roomDatabase0);  // 初始化器: Landroidx/room/n;-><init>(Landroidx/room/RoomDatabase;)V
        this.c = new v0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
    }

    @Override  // androidx.work.impl.model.t0
    public void deleteByWorkSpecId(String s) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        v0 v00 = this.c;
        n n0 = v00.acquire();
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
            v00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        v00.release(n0);
    }

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // androidx.work.impl.model.t0
    public List getTagsForWorkSpecId(String s) {
        List list0;
        m0 m00 = m0.acquire("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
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

    @Override  // androidx.work.impl.model.t0
    public List getWorkSpecIdsWithTag(String s) {
        List list0;
        m0 m00 = m0.acquire("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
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

    @Override  // androidx.work.impl.model.t0
    public void insert(r0 r00) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.b.insert(r00);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }

    @Override  // androidx.work.impl.model.t0
    public void insertTags(String s, Set set0) {
        s0.insertTags(this, s, set0);
    }
}

