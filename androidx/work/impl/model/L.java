package androidx.work.impl.model;

import C1.m;
import android.database.Cursor;
import androidx.room.util.b;
import androidx.room.util.c;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkInfo.State;
import androidx.work.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import jeb.synthetic.TWR;

public final class l implements Callable {
    public final m b;
    public final n c;

    public l(n n0, m m0) {
        super();
        this.c = n0;
        this.b = m0;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public List call() {
        int v35;
        int v34;
        int v33;
        long v32;
        int v31;
        List list0;
        int v22;
        n n0 = this.c;
        Cursor cursor0 = c.query(n0.a, this.b, true, null);
        try {
            int v = b.getColumnIndex(cursor0, "id");
            int v1 = b.getColumnIndex(cursor0, "state");
            int v2 = b.getColumnIndex(cursor0, "output");
            int v3 = b.getColumnIndex(cursor0, "initial_delay");
            int v4 = b.getColumnIndex(cursor0, "interval_duration");
            int v5 = b.getColumnIndex(cursor0, "flex_duration");
            int v6 = b.getColumnIndex(cursor0, "run_attempt_count");
            int v7 = b.getColumnIndex(cursor0, "backoff_policy");
            int v8 = b.getColumnIndex(cursor0, "backoff_delay_duration");
            int v9 = b.getColumnIndex(cursor0, "last_enqueue_time");
            int v10 = b.getColumnIndex(cursor0, "period_count");
            int v11 = b.getColumnIndex(cursor0, "generation");
            int v12 = b.getColumnIndex(cursor0, "next_schedule_time_override");
            int v13 = b.getColumnIndex(cursor0, "stop_reason");
            int v14 = b.getColumnIndex(cursor0, "required_network_type");
            int v15 = b.getColumnIndex(cursor0, "requires_charging");
            int v16 = b.getColumnIndex(cursor0, "requires_device_idle");
            int v17 = b.getColumnIndex(cursor0, "requires_battery_not_low");
            int v18 = b.getColumnIndex(cursor0, "requires_storage_not_low");
            int v19 = b.getColumnIndex(cursor0, "trigger_content_update_delay");
            int v20 = b.getColumnIndex(cursor0, "trigger_max_content_delay");
            int v21 = b.getColumnIndex(cursor0, "content_uri_triggers");
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s = cursor0.getString(v);
                if(((ArrayList)hashMap0.get(s)) == null) {
                    v22 = v10;
                    hashMap0.put(s, new ArrayList());
                }
                else {
                    v22 = v10;
                }
                String s1 = cursor0.getString(v);
                if(((ArrayList)hashMap1.get(s1)) == null) {
                    hashMap1.put(s1, new ArrayList());
                }
                v10 = v22;
            }
            int v23 = v11;
            int v24 = v10;
            cursor0.moveToPosition(-1);
            n0.b(hashMap0);
            n0.a(hashMap1);
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s2 = v == -1 || cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = v1 == -1 ? null : y0.intToState(cursor0.getInt(v1));
                androidx.work.m m0 = v2 == -1 ? null : androidx.work.m.fromByteArray((cursor0.isNull(v2) ? null : cursor0.getBlob(v2)));
                long v25 = 0L;
                long v26 = v3 == -1 ? 0L : cursor0.getLong(v3);
                long v27 = v4 == -1 ? 0L : cursor0.getLong(v4);
                long v28 = v5 == -1 ? 0L : cursor0.getLong(v5);
                int v29 = v6 == -1 ? 0 : cursor0.getInt(v6);
                BackoffPolicy backoffPolicy0 = v7 == -1 ? null : y0.intToBackoffPolicy(cursor0.getInt(v7));
                long v30 = v8 == -1 ? 0L : cursor0.getLong(v8);
                if(v9 == -1) {
                    v31 = v24;
                    v32 = 0L;
                }
                else {
                    v32 = cursor0.getLong(v9);
                    v31 = v24;
                }
                if(v31 == -1) {
                    v33 = v1;
                    v34 = v23;
                    v35 = 0;
                }
                else {
                    v33 = v1;
                    v34 = v23;
                    v35 = cursor0.getInt(v31);
                }
                int v36 = v34 == -1 ? 0 : cursor0.getInt(v34);
                long v37 = v12 == -1 ? 0L : cursor0.getLong(v12);
                int v38 = v13 == -1 ? 0 : cursor0.getInt(v13);
                NetworkType networkType0 = v14 == -1 ? null : y0.intToNetworkType(cursor0.getInt(v14));
                boolean z = v15 == -1 ? false : cursor0.getInt(v15) != 0;
                boolean z1 = v16 == -1 ? false : cursor0.getInt(v16) != 0;
                boolean z2 = v17 == -1 ? false : cursor0.getInt(v17) != 0;
                boolean z3 = v18 == -1 ? false : cursor0.getInt(v18) != 0;
                long v39 = v19 == -1 ? 0L : cursor0.getLong(v19);
                if(v20 != -1) {
                    v25 = cursor0.getLong(v20);
                }
                k k0 = new k(networkType0, z, z1, z2, z3, v39, v25, (v21 == -1 ? null : y0.byteArrayToSetOfTriggers((cursor0.isNull(v21) ? null : cursor0.getBlob(v21)))));
                ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(v));
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                ArrayList arrayList1 = (ArrayList)hashMap1.get(cursor0.getString(v));
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                ((ArrayList)list0).add(new J(s2, workInfo$State0, m0, v26, v27, v28, k0, v29, backoffPolicy0, v30, v32, v35, v36, v37, v38, arrayList0, arrayList1));
                v24 = v31;
                v23 = v34;
                v1 = v33;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return list0;
    }
}

