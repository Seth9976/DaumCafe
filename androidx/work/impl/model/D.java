package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class d implements b {
    public final RoomDatabase a;
    public final c b;

    public d(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
        this.b = new c(roomDatabase0);  // 初始化器: Landroidx/room/n;-><init>(Landroidx/room/RoomDatabase;)V
    }

    @Override  // androidx.work.impl.model.b
    public List getDependentWorkIds(String s) {
        List list0;
        m0 m00 = m0.acquire("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = androidx.room.util.c.query(this.a, m00, false, null);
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

    @Override  // androidx.work.impl.model.b
    public List getPrerequisites(String s) {
        List list0;
        m0 m00 = m0.acquire("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = androidx.room.util.c.query(this.a, m00, false, null);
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

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // androidx.work.impl.model.b
    public boolean hasCompletedAllPrerequisites(String s) {
        boolean z = true;
        m0 m00 = m0.acquire("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z1 = false;
        Cursor cursor0 = androidx.room.util.c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst()) {
                if(cursor0.getInt(0) == 0) {
                    z = false;
                }
                goto label_17;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
    label_17:
        z1 = z;
    label_18:
        cursor0.close();
        m00.release();
        return z1;
    }

    @Override  // androidx.work.impl.model.b
    public boolean hasDependents(String s) {
        boolean z = true;
        m0 m00 = m0.acquire("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z1 = false;
        Cursor cursor0 = androidx.room.util.c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst()) {
                if(cursor0.getInt(0) == 0) {
                    z = false;
                }
                goto label_17;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
    label_17:
        z1 = z;
    label_18:
        cursor0.close();
        m00.release();
        return z1;
    }

    @Override  // androidx.work.impl.model.b
    public void insertDependency(a a0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.b.insert(a0);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }
}

