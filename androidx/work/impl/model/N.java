package androidx.work.impl.model;

import android.database.Cursor;
import androidx.lifecycle.S;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.i;
import androidx.room.m0;
import androidx.room.util.b;
import androidx.room.util.c;
import androidx.room.util.p;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkInfo.State;
import androidx.work.k;
import androidx.work.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jeb.synthetic.TWR;
import kotlinx.coroutines.flow.h;

public final class n implements j {
    public final RoomDatabase a;

    public n(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
    }

    public final void a(HashMap hashMap0) {
        Set set0 = hashMap0.keySet();
        if(set0.isEmpty()) {
            return;
        }
        if(hashMap0.size() > 999) {
            HashMap hashMap1 = new HashMap(999);
            Iterator iterator0 = set0.iterator();
        alab1:
            while(true) {
                int v;
                for(v = 0; true; ++v) {
                    if(!iterator0.hasNext()) {
                        break alab1;
                    }
                    Object object0 = iterator0.next();
                    hashMap1.put(((String)object0), ((ArrayList)hashMap0.get(((String)object0))));
                    if(v + 1 == 999) {
                        this.a(hashMap1);
                        hashMap1 = new HashMap(999);
                        break;
                    }
                }
            }
            if(v > 0) {
                this.a(hashMap1);
            }
            return;
        }
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int v1 = set0.size();
        p.appendPlaceholders(stringBuilder0, v1);
        stringBuilder0.append(")");
        m0 m00 = m0.acquire(stringBuilder0.toString(), v1);
        int v2 = 1;
        for(Object object1: set0) {
            String s = (String)object1;
            if(s == null) {
                m00.bindNull(v2);
            }
            else {
                m00.bindString(v2, s);
            }
            ++v2;
        }
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v3 = b.getColumnIndex(cursor0, "work_spec_id");
            if(v3 != -1) {
                while(true) {
                    if(!cursor0.moveToNext()) {
                        goto label_47;
                    }
                    ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(v3));
                    if(arrayList0 != null) {
                        arrayList0.add(m.fromByteArray((cursor0.isNull(0) ? null : cursor0.getBlob(0))));
                    }
                }
            }
            goto label_49;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_47:
        cursor0.close();
        return;
    label_49:
        cursor0.close();
    }

    public final void b(HashMap hashMap0) {
        Set set0 = hashMap0.keySet();
        if(set0.isEmpty()) {
            return;
        }
        if(hashMap0.size() > 999) {
            HashMap hashMap1 = new HashMap(999);
            Iterator iterator0 = set0.iterator();
        alab1:
            while(true) {
                int v;
                for(v = 0; true; ++v) {
                    if(!iterator0.hasNext()) {
                        break alab1;
                    }
                    Object object0 = iterator0.next();
                    hashMap1.put(((String)object0), ((ArrayList)hashMap0.get(((String)object0))));
                    if(v + 1 == 999) {
                        this.b(hashMap1);
                        hashMap1 = new HashMap(999);
                        break;
                    }
                }
            }
            if(v > 0) {
                this.b(hashMap1);
            }
            return;
        }
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int v1 = set0.size();
        p.appendPlaceholders(stringBuilder0, v1);
        stringBuilder0.append(")");
        m0 m00 = m0.acquire(stringBuilder0.toString(), v1);
        int v2 = 1;
        for(Object object1: set0) {
            String s = (String)object1;
            if(s == null) {
                m00.bindNull(v2);
            }
            else {
                m00.bindString(v2, s);
            }
            ++v2;
        }
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v3 = b.getColumnIndex(cursor0, "work_spec_id");
            if(v3 != -1) {
                while(true) {
                    if(!cursor0.moveToNext()) {
                        goto label_47;
                    }
                    ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(v3));
                    if(arrayList0 != null) {
                        arrayList0.add((cursor0.isNull(0) ? null : cursor0.getString(0)));
                    }
                }
            }
            goto label_49;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
    label_47:
        cursor0.close();
        return;
    label_49:
        cursor0.close();
    }

    public static List getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override  // androidx.work.impl.model.j
    public List getWorkInfoPojos(C1.m m0) {
        long v31;
        int v30;
        List list0;
        int v22;
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m0, true, null);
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
            int v23 = v10;
            cursor0.moveToPosition(-1);
            this.b(hashMap0);
            this.a(hashMap1);
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s2 = v == -1 || cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = v1 == -1 ? null : y0.intToState(cursor0.getInt(v1));
                m m1 = v2 == -1 ? null : m.fromByteArray((cursor0.isNull(v2) ? null : cursor0.getBlob(v2)));
                long v24 = 0L;
                long v25 = v3 == -1 ? 0L : cursor0.getLong(v3);
                long v26 = v4 == -1 ? 0L : cursor0.getLong(v4);
                long v27 = v5 == -1 ? 0L : cursor0.getLong(v5);
                boolean z = false;
                int v28 = v6 == -1 ? 0 : cursor0.getInt(v6);
                BackoffPolicy backoffPolicy0 = v7 == -1 ? null : y0.intToBackoffPolicy(cursor0.getInt(v7));
                long v29 = v8 == -1 ? 0L : cursor0.getLong(v8);
                if(v9 == -1) {
                    v30 = v23;
                    v31 = 0L;
                }
                else {
                    v31 = cursor0.getLong(v9);
                    v30 = v23;
                }
                int v32 = v30 == -1 ? 0 : cursor0.getInt(v30);
                int v33 = v11 == -1 ? 0 : cursor0.getInt(v11);
                long v34 = v12 == -1 ? 0L : cursor0.getLong(v12);
                int v35 = v13 == -1 ? 0 : cursor0.getInt(v13);
                NetworkType networkType0 = v14 == -1 ? null : y0.intToNetworkType(cursor0.getInt(v14));
                boolean z1 = v15 == -1 ? false : cursor0.getInt(v15) != 0;
                boolean z2 = v16 == -1 ? false : cursor0.getInt(v16) != 0;
                boolean z3 = v17 == -1 ? false : cursor0.getInt(v17) != 0;
                if(v18 != -1 && cursor0.getInt(v18) != 0) {
                    z = true;
                }
                long v36 = v19 == -1 ? 0L : cursor0.getLong(v19);
                if(v20 != -1) {
                    v24 = cursor0.getLong(v20);
                }
                k k0 = new k(networkType0, z1, z2, z3, z, v36, v24, (v21 == -1 ? null : y0.byteArrayToSetOfTriggers((cursor0.isNull(v21) ? null : cursor0.getBlob(v21)))));
                ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(v));
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                ArrayList arrayList1 = (ArrayList)hashMap1.get(cursor0.getString(v));
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                ((ArrayList)list0).add(new J(s2, workInfo$State0, m1, v25, v26, v27, k0, v28, backoffPolicy0, v29, v31, v32, v33, v34, v35, arrayList0, arrayList1));
                v23 = v30;
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return list0;
    }

    @Override  // androidx.work.impl.model.j
    public h getWorkInfoPojosFlow(C1.m m0) {
        androidx.work.impl.model.m m1 = new androidx.work.impl.model.m(this, m0);
        return i.createFlow(this.a, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, m1);
    }

    @Override  // androidx.work.impl.model.j
    public S getWorkInfoPojosLiveData(C1.m m0) {
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        l l0 = new l(this, m0);
        return invalidationTracker0.createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, l0);
    }
}

