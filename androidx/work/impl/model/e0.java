package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.m0;
import androidx.room.util.c;
import androidx.work.BackoffPolicy;
import androidx.work.WorkInfo.State;
import androidx.work.k;
import androidx.work.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

public final class e0 implements Callable {
    public final m0 b;
    public final p0 c;

    public e0(p0 p00, m0 m00) {
        super();
        this.c = p00;
        this.b = m00;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public List call() {
        List list0;
        Cursor cursor0;
        p0 p00 = this.c;
        p00.a.beginTransaction();
        try {
            cursor0 = c.query(p00.a, this.b, true, null);
        }
        catch(Throwable throwable0) {
            p00.a.endTransaction();
            throw throwable0;
        }
        try {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s = cursor0.getString(0);
                if(((ArrayList)hashMap0.get(s)) == null) {
                    hashMap0.put(s, new ArrayList());
                }
                String s1 = cursor0.getString(0);
                if(((ArrayList)hashMap1.get(s1)) == null) {
                    hashMap1.put(s1, new ArrayList());
                }
            }
            cursor0.moveToPosition(-1);
            p00.b(hashMap0);
            p00.a(hashMap1);
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s2 = cursor0.isNull(0) ? null : cursor0.getString(0);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(1));
                m m0 = m.fromByteArray((cursor0.isNull(2) ? null : cursor0.getBlob(2)));
                int v = cursor0.getInt(3);
                int v1 = cursor0.getInt(4);
                long v2 = cursor0.getLong(13);
                long v3 = cursor0.getLong(14);
                long v4 = cursor0.getLong(15);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(16));
                long v5 = cursor0.getLong(17);
                long v6 = cursor0.getLong(18);
                int v7 = cursor0.getInt(19);
                long v8 = cursor0.getLong(20);
                int v9 = cursor0.getInt(21);
                k k0 = new k(y0.intToNetworkType(cursor0.getInt(5)), cursor0.getInt(6) != 0, cursor0.getInt(7) != 0, cursor0.getInt(8) != 0, cursor0.getInt(9) != 0, cursor0.getLong(10), cursor0.getLong(11), y0.byteArrayToSetOfTriggers((cursor0.isNull(12) ? null : cursor0.getBlob(12))));
                ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(0));
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                ArrayList arrayList1 = (ArrayList)hashMap1.get(cursor0.getString(0));
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                ((ArrayList)list0).add(new J(s2, workInfo$State0, m0, v2, v3, v4, k0, v, backoffPolicy0, v5, v6, v7, v1, v8, v9, arrayList0, arrayList1));
            }
            p00.a.setTransactionSuccessful();
            goto label_46;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            throw throwable1;
        label_46:
            cursor0.close();
        }
        catch(Throwable throwable0) {
            p00.a.endTransaction();
            throw throwable0;
        }
        p00.a.endTransaction();
        return list0;
    }

    @Override
    public final void finalize() {
        this.b.release();
    }
}

