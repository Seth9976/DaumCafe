package androidx.work.impl.model;

import C1.n;
import android.database.Cursor;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.i;
import androidx.room.util.b;
import androidx.room.util.c;
import androidx.room.util.p;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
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

public final class p0 implements L {
    public final RoomDatabase a;
    public final a0 b;
    public final h0 c;
    public final i0 d;
    public final j0 e;
    public final k0 f;
    public final l0 g;
    public final m0 h;
    public final n0 i;
    public final o0 j;
    public final P k;
    public final Q l;
    public final S m;
    public final T n;
    public final U o;
    public final V p;
    public final W q;
    public final X r;

    public p0(RoomDatabase roomDatabase0) {
        super();
        this.a = roomDatabase0;
        this.b = new a0(roomDatabase0);  // 初始化器: Landroidx/room/n;-><init>(Landroidx/room/RoomDatabase;)V
        this.c = new h0(roomDatabase0);  // 初始化器: Landroidx/room/l;-><init>(Landroidx/room/RoomDatabase;)V
        this.d = new i0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.e = new j0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.f = new k0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.g = new l0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.h = new m0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.i = new n0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.j = new o0(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.k = new P(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.l = new Q(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.m = new S(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.n = new T(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.o = new U(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.p = new V(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.q = new W(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
        this.r = new X(roomDatabase0);  // 初始化器: Landroidx/room/p0;-><init>(Landroidx/room/RoomDatabase;)V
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
        androidx.room.m0 m00 = androidx.room.m0.acquire(stringBuilder0.toString(), v1);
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
        androidx.room.m0 m00 = androidx.room.m0.acquire(stringBuilder0.toString(), v1);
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

    @Override  // androidx.work.impl.model.L
    public int countNonFinishedContentUriTriggerWorkers() {
        int v = 0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst()) {
                v = cursor0.getInt(0);
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public void delete(String s) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        i0 i00 = this.d;
        n n0 = i00.acquire();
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
            i00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        i00.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public List getAllEligibleWorkSpecsForScheduling(int v) {
        boolean z4;
        int v48;
        boolean z3;
        int v47;
        boolean z2;
        int v46;
        boolean z1;
        int v45;
        boolean z;
        int v39;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        m00.bindLong(1, ((long)v));
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v1 = b.getColumnIndexOrThrow(cursor0, "id");
            int v2 = b.getColumnIndexOrThrow(cursor0, "state");
            int v3 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v5 = b.getColumnIndexOrThrow(cursor0, "input");
            int v6 = b.getColumnIndexOrThrow(cursor0, "output");
            int v7 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v8 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v10 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v12 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v13 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v14 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v15 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v16 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v17 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v18 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v19 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v21 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v22 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v23 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v30 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v1) ? null : cursor0.getString(v1);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v2));
                String s1 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                String s2 = cursor0.isNull(v4) ? null : cursor0.getString(v4);
                m m0 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                m m1 = m.fromByteArray((cursor0.isNull(v6) ? null : cursor0.getBlob(v6)));
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                long v33 = cursor0.getLong(v9);
                int v34 = cursor0.getInt(v10);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v11));
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                long v38 = cursor0.getLong(v15);
                if(cursor0.getInt(v16) == 0) {
                    v39 = v17;
                    z = false;
                }
                else {
                    v39 = v17;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v39));
                v17 = v39;
                int v40 = cursor0.getInt(v18);
                int v41 = cursor0.getInt(v19);
                long v42 = cursor0.getLong(v20);
                int v43 = cursor0.getInt(v21);
                int v44 = cursor0.getInt(v22);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v23));
                if(cursor0.getInt(v24) == 0) {
                    v45 = v25;
                    z1 = false;
                }
                else {
                    v45 = v25;
                    z1 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z2 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z2 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z3 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z3 = true;
                }
                if(cursor0.getInt(v47) == 0) {
                    v27 = v47;
                    v48 = v28;
                    z4 = false;
                }
                else {
                    v27 = v47;
                    v48 = v28;
                    z4 = true;
                }
                v28 = v48;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v31, v32, v33, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v48), cursor0.getLong(v29), y0.byteArrayToSetOfTriggers((cursor0.isNull(v30) ? null : cursor0.getBlob(v30)))), v34, backoffPolicy0, v35, v36, v37, v38, z, outOfQuotaPolicy0, v40, v41, v42, v43, v44));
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

    @Override  // androidx.work.impl.model.L
    public List getAllUnfinishedWork() {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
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

    @Override  // androidx.work.impl.model.L
    public List getAllWorkSpecIds() {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id FROM workspec", 0);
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

    @Override  // androidx.work.impl.model.L
    public androidx.lifecycle.S getAllWorkSpecIdsLiveData() {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id FROM workspec", 0);
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        Y y0 = new Y(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"workspec"}, true, y0);
    }

    @Override  // androidx.work.impl.model.L
    public List getEligibleWorkForScheduling(int v) {
        boolean z4;
        int v48;
        boolean z3;
        int v47;
        boolean z2;
        int v46;
        boolean z1;
        int v45;
        boolean z;
        int v39;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        m00.bindLong(1, ((long)v));
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v1 = b.getColumnIndexOrThrow(cursor0, "id");
            int v2 = b.getColumnIndexOrThrow(cursor0, "state");
            int v3 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v5 = b.getColumnIndexOrThrow(cursor0, "input");
            int v6 = b.getColumnIndexOrThrow(cursor0, "output");
            int v7 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v8 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v10 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v12 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v13 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v14 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v15 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v16 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v17 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v18 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v19 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v21 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v22 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v23 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v30 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v1) ? null : cursor0.getString(v1);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v2));
                String s1 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                String s2 = cursor0.isNull(v4) ? null : cursor0.getString(v4);
                m m0 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                m m1 = m.fromByteArray((cursor0.isNull(v6) ? null : cursor0.getBlob(v6)));
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                long v33 = cursor0.getLong(v9);
                int v34 = cursor0.getInt(v10);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v11));
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                long v38 = cursor0.getLong(v15);
                if(cursor0.getInt(v16) == 0) {
                    v39 = v17;
                    z = false;
                }
                else {
                    v39 = v17;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v39));
                v17 = v39;
                int v40 = cursor0.getInt(v18);
                int v41 = cursor0.getInt(v19);
                long v42 = cursor0.getLong(v20);
                int v43 = cursor0.getInt(v21);
                int v44 = cursor0.getInt(v22);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v23));
                if(cursor0.getInt(v24) == 0) {
                    v45 = v25;
                    z1 = false;
                }
                else {
                    v45 = v25;
                    z1 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z2 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z2 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z3 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z3 = true;
                }
                if(cursor0.getInt(v47) == 0) {
                    v27 = v47;
                    v48 = v28;
                    z4 = false;
                }
                else {
                    v27 = v47;
                    v48 = v28;
                    z4 = true;
                }
                v28 = v48;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v31, v32, v33, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v48), cursor0.getLong(v29), y0.byteArrayToSetOfTriggers((cursor0.isNull(v30) ? null : cursor0.getBlob(v30)))), v34, backoffPolicy0, v35, v36, v37, v38, z, outOfQuotaPolicy0, v40, v41, v42, v43, v44));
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

    @Override  // androidx.work.impl.model.L
    public List getEligibleWorkForSchedulingWithContentUris() {
        boolean z4;
        int v47;
        boolean z3;
        int v46;
        boolean z2;
        int v45;
        boolean z1;
        int v44;
        boolean z;
        int v38;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "id");
            int v1 = b.getColumnIndexOrThrow(cursor0, "state");
            int v2 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v3 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input");
            int v5 = b.getColumnIndexOrThrow(cursor0, "output");
            int v6 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v7 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v8 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v10 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v12 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v13 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v14 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v15 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v16 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v17 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v18 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v19 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v21 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v22 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v23 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v1));
                String s1 = cursor0.isNull(v2) ? null : cursor0.getString(v2);
                String s2 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                m m0 = m.fromByteArray((cursor0.isNull(v4) ? null : cursor0.getBlob(v4)));
                m m1 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                long v30 = cursor0.getLong(v6);
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                int v33 = cursor0.getInt(v9);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v10));
                long v34 = cursor0.getLong(v11);
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                if(cursor0.getInt(v15) == 0) {
                    v38 = v16;
                    z = false;
                }
                else {
                    v38 = v16;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v38));
                v16 = v38;
                int v39 = cursor0.getInt(v17);
                int v40 = cursor0.getInt(v18);
                long v41 = cursor0.getLong(v19);
                int v42 = cursor0.getInt(v20);
                int v43 = cursor0.getInt(v21);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v22));
                if(cursor0.getInt(v23) == 0) {
                    v44 = v24;
                    z1 = false;
                }
                else {
                    v44 = v24;
                    z1 = true;
                }
                if(cursor0.getInt(v44) == 0) {
                    v24 = v44;
                    v45 = v25;
                    z2 = false;
                }
                else {
                    v24 = v44;
                    v45 = v25;
                    z2 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z3 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z3 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z4 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z4 = true;
                }
                v27 = v47;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v30, v31, v32, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v47), cursor0.getLong(v28), y0.byteArrayToSetOfTriggers((cursor0.isNull(v29) ? null : cursor0.getBlob(v29)))), v33, backoffPolicy0, v34, v35, v36, v37, z, outOfQuotaPolicy0, v39, v40, v41, v42, v43));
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

    @Override  // androidx.work.impl.model.L
    public List getInputsFromPrerequisites(String s) {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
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
                ((ArrayList)list0).add(m.fromByteArray((cursor0.isNull(0) ? null : cursor0.getBlob(0))));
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

    @Override  // androidx.work.impl.model.L
    public List getRecentlyCompletedWork(long v) {
        boolean z4;
        int v48;
        boolean z3;
        int v47;
        boolean z2;
        int v46;
        boolean z1;
        int v45;
        boolean z;
        int v39;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        m00.bindLong(1, v);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v1 = b.getColumnIndexOrThrow(cursor0, "id");
            int v2 = b.getColumnIndexOrThrow(cursor0, "state");
            int v3 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v5 = b.getColumnIndexOrThrow(cursor0, "input");
            int v6 = b.getColumnIndexOrThrow(cursor0, "output");
            int v7 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v8 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v10 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v12 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v13 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v14 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v15 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v16 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v17 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v18 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v19 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v21 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v22 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v23 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v30 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v1) ? null : cursor0.getString(v1);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v2));
                String s1 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                String s2 = cursor0.isNull(v4) ? null : cursor0.getString(v4);
                m m0 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                m m1 = m.fromByteArray((cursor0.isNull(v6) ? null : cursor0.getBlob(v6)));
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                long v33 = cursor0.getLong(v9);
                int v34 = cursor0.getInt(v10);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v11));
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                long v38 = cursor0.getLong(v15);
                if(cursor0.getInt(v16) == 0) {
                    v39 = v17;
                    z = false;
                }
                else {
                    v39 = v17;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v39));
                v17 = v39;
                int v40 = cursor0.getInt(v18);
                int v41 = cursor0.getInt(v19);
                long v42 = cursor0.getLong(v20);
                int v43 = cursor0.getInt(v21);
                int v44 = cursor0.getInt(v22);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v23));
                if(cursor0.getInt(v24) == 0) {
                    v45 = v25;
                    z1 = false;
                }
                else {
                    v45 = v25;
                    z1 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z2 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z2 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z3 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z3 = true;
                }
                if(cursor0.getInt(v47) == 0) {
                    v27 = v47;
                    v48 = v28;
                    z4 = false;
                }
                else {
                    v27 = v47;
                    v48 = v28;
                    z4 = true;
                }
                v28 = v48;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v31, v32, v33, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v48), cursor0.getLong(v29), y0.byteArrayToSetOfTriggers((cursor0.isNull(v30) ? null : cursor0.getBlob(v30)))), v34, backoffPolicy0, v35, v36, v37, v38, z, outOfQuotaPolicy0, v40, v41, v42, v43, v44));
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

    @Override  // androidx.work.impl.model.L
    public List getRunningWork() {
        boolean z4;
        int v47;
        boolean z3;
        int v46;
        boolean z2;
        int v45;
        boolean z1;
        int v44;
        boolean z;
        int v38;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "id");
            int v1 = b.getColumnIndexOrThrow(cursor0, "state");
            int v2 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v3 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input");
            int v5 = b.getColumnIndexOrThrow(cursor0, "output");
            int v6 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v7 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v8 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v10 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v12 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v13 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v14 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v15 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v16 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v17 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v18 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v19 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v21 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v22 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v23 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v1));
                String s1 = cursor0.isNull(v2) ? null : cursor0.getString(v2);
                String s2 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                m m0 = m.fromByteArray((cursor0.isNull(v4) ? null : cursor0.getBlob(v4)));
                m m1 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                long v30 = cursor0.getLong(v6);
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                int v33 = cursor0.getInt(v9);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v10));
                long v34 = cursor0.getLong(v11);
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                if(cursor0.getInt(v15) == 0) {
                    v38 = v16;
                    z = false;
                }
                else {
                    v38 = v16;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v38));
                v16 = v38;
                int v39 = cursor0.getInt(v17);
                int v40 = cursor0.getInt(v18);
                long v41 = cursor0.getLong(v19);
                int v42 = cursor0.getInt(v20);
                int v43 = cursor0.getInt(v21);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v22));
                if(cursor0.getInt(v23) == 0) {
                    v44 = v24;
                    z1 = false;
                }
                else {
                    v44 = v24;
                    z1 = true;
                }
                if(cursor0.getInt(v44) == 0) {
                    v24 = v44;
                    v45 = v25;
                    z2 = false;
                }
                else {
                    v24 = v44;
                    v45 = v25;
                    z2 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z3 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z3 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z4 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z4 = true;
                }
                v27 = v47;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v30, v31, v32, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v47), cursor0.getLong(v28), y0.byteArrayToSetOfTriggers((cursor0.isNull(v29) ? null : cursor0.getBlob(v29)))), v33, backoffPolicy0, v34, v35, v36, v37, z, outOfQuotaPolicy0, v39, v40, v41, v42, v43));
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

    @Override  // androidx.work.impl.model.L
    public androidx.lifecycle.S getScheduleRequestedAtLiveData(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT schedule_requested_at FROM workspec WHERE id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        g0 g00 = new g0(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"workspec"}, false, g00);
    }

    @Override  // androidx.work.impl.model.L
    public List getScheduledWork() {
        boolean z4;
        int v47;
        boolean z3;
        int v46;
        boolean z2;
        int v45;
        boolean z1;
        int v44;
        boolean z;
        int v38;
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "id");
            int v1 = b.getColumnIndexOrThrow(cursor0, "state");
            int v2 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v3 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input");
            int v5 = b.getColumnIndexOrThrow(cursor0, "output");
            int v6 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v7 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v8 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v10 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v12 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v13 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v14 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v15 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v16 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v17 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v18 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v19 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v21 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v22 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v23 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s = cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v1));
                String s1 = cursor0.isNull(v2) ? null : cursor0.getString(v2);
                String s2 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                m m0 = m.fromByteArray((cursor0.isNull(v4) ? null : cursor0.getBlob(v4)));
                m m1 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                long v30 = cursor0.getLong(v6);
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                int v33 = cursor0.getInt(v9);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v10));
                long v34 = cursor0.getLong(v11);
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                if(cursor0.getInt(v15) == 0) {
                    v38 = v16;
                    z = false;
                }
                else {
                    v38 = v16;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v38));
                v16 = v38;
                int v39 = cursor0.getInt(v17);
                int v40 = cursor0.getInt(v18);
                long v41 = cursor0.getLong(v19);
                int v42 = cursor0.getInt(v20);
                int v43 = cursor0.getInt(v21);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v22));
                if(cursor0.getInt(v23) == 0) {
                    v44 = v24;
                    z1 = false;
                }
                else {
                    v44 = v24;
                    z1 = true;
                }
                if(cursor0.getInt(v44) == 0) {
                    v24 = v44;
                    v45 = v25;
                    z2 = false;
                }
                else {
                    v24 = v44;
                    v45 = v25;
                    z2 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v25 = v45;
                    v46 = v26;
                    z3 = false;
                }
                else {
                    v25 = v45;
                    v46 = v26;
                    z3 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v26 = v46;
                    v47 = v27;
                    z4 = false;
                }
                else {
                    v26 = v46;
                    v47 = v27;
                    z4 = true;
                }
                v27 = v47;
                ((ArrayList)list0).add(new K(s, workInfo$State0, s1, s2, m0, m1, v30, v31, v32, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v47), cursor0.getLong(v28), y0.byteArrayToSetOfTriggers((cursor0.isNull(v29) ? null : cursor0.getBlob(v29)))), v33, backoffPolicy0, v34, v35, v36, v37, z, outOfQuotaPolicy0, v39, v40, v41, v42, v43));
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

    @Override  // androidx.work.impl.model.L
    public WorkInfo.State getState(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT state FROM workspec WHERE id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        WorkInfo.State workInfo$State0 = null;
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst()) {
                Integer integer0 = cursor0.isNull(0) ? null : cursor0.getInt(0);
                if(integer0 != null) {
                    workInfo$State0 = y0.intToState(((int)integer0));
                }
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return workInfo$State0;
    }

    @Override  // androidx.work.impl.model.L
    public List getUnfinishedWorkWithName(String s) {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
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

    @Override  // androidx.work.impl.model.L
    public List getUnfinishedWorkWithTag(String s) {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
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

    @Override  // androidx.work.impl.model.L
    public K getWorkSpec(String s) {
        K k0;
        boolean z4;
        int v47;
        boolean z3;
        int v46;
        boolean z2;
        int v45;
        boolean z1;
        int v44;
        boolean z;
        int v38;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT * FROM workspec WHERE id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            int v = b.getColumnIndexOrThrow(cursor0, "id");
            int v1 = b.getColumnIndexOrThrow(cursor0, "state");
            int v2 = b.getColumnIndexOrThrow(cursor0, "worker_class_name");
            int v3 = b.getColumnIndexOrThrow(cursor0, "input_merger_class_name");
            int v4 = b.getColumnIndexOrThrow(cursor0, "input");
            int v5 = b.getColumnIndexOrThrow(cursor0, "output");
            int v6 = b.getColumnIndexOrThrow(cursor0, "initial_delay");
            int v7 = b.getColumnIndexOrThrow(cursor0, "interval_duration");
            int v8 = b.getColumnIndexOrThrow(cursor0, "flex_duration");
            int v9 = b.getColumnIndexOrThrow(cursor0, "run_attempt_count");
            int v10 = b.getColumnIndexOrThrow(cursor0, "backoff_policy");
            int v11 = b.getColumnIndexOrThrow(cursor0, "backoff_delay_duration");
            int v12 = b.getColumnIndexOrThrow(cursor0, "last_enqueue_time");
            int v13 = b.getColumnIndexOrThrow(cursor0, "minimum_retention_duration");
            int v14 = b.getColumnIndexOrThrow(cursor0, "schedule_requested_at");
            int v15 = b.getColumnIndexOrThrow(cursor0, "run_in_foreground");
            int v16 = b.getColumnIndexOrThrow(cursor0, "out_of_quota_policy");
            int v17 = b.getColumnIndexOrThrow(cursor0, "period_count");
            int v18 = b.getColumnIndexOrThrow(cursor0, "generation");
            int v19 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override");
            int v20 = b.getColumnIndexOrThrow(cursor0, "next_schedule_time_override_generation");
            int v21 = b.getColumnIndexOrThrow(cursor0, "stop_reason");
            int v22 = b.getColumnIndexOrThrow(cursor0, "required_network_type");
            int v23 = b.getColumnIndexOrThrow(cursor0, "requires_charging");
            int v24 = b.getColumnIndexOrThrow(cursor0, "requires_device_idle");
            int v25 = b.getColumnIndexOrThrow(cursor0, "requires_battery_not_low");
            int v26 = b.getColumnIndexOrThrow(cursor0, "requires_storage_not_low");
            int v27 = b.getColumnIndexOrThrow(cursor0, "trigger_content_update_delay");
            int v28 = b.getColumnIndexOrThrow(cursor0, "trigger_max_content_delay");
            int v29 = b.getColumnIndexOrThrow(cursor0, "content_uri_triggers");
            if(cursor0.moveToFirst()) {
                String s1 = cursor0.isNull(v) ? null : cursor0.getString(v);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(v1));
                String s2 = cursor0.isNull(v2) ? null : cursor0.getString(v2);
                String s3 = cursor0.isNull(v3) ? null : cursor0.getString(v3);
                m m0 = m.fromByteArray((cursor0.isNull(v4) ? null : cursor0.getBlob(v4)));
                m m1 = m.fromByteArray((cursor0.isNull(v5) ? null : cursor0.getBlob(v5)));
                long v30 = cursor0.getLong(v6);
                long v31 = cursor0.getLong(v7);
                long v32 = cursor0.getLong(v8);
                int v33 = cursor0.getInt(v9);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(v10));
                long v34 = cursor0.getLong(v11);
                long v35 = cursor0.getLong(v12);
                long v36 = cursor0.getLong(v13);
                long v37 = cursor0.getLong(v14);
                if(cursor0.getInt(v15) == 0) {
                    v38 = v16;
                    z = false;
                }
                else {
                    v38 = v16;
                    z = true;
                }
                OutOfQuotaPolicy outOfQuotaPolicy0 = y0.intToOutOfQuotaPolicy(cursor0.getInt(v38));
                int v39 = cursor0.getInt(v17);
                int v40 = cursor0.getInt(v18);
                long v41 = cursor0.getLong(v19);
                int v42 = cursor0.getInt(v20);
                int v43 = cursor0.getInt(v21);
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(v22));
                if(cursor0.getInt(v23) == 0) {
                    v44 = v24;
                    z1 = false;
                }
                else {
                    v44 = v24;
                    z1 = true;
                }
                if(cursor0.getInt(v44) == 0) {
                    v45 = v25;
                    z2 = false;
                }
                else {
                    v45 = v25;
                    z2 = true;
                }
                if(cursor0.getInt(v45) == 0) {
                    v46 = v26;
                    z3 = false;
                }
                else {
                    v46 = v26;
                    z3 = true;
                }
                if(cursor0.getInt(v46) == 0) {
                    v47 = v27;
                    z4 = false;
                }
                else {
                    v47 = v27;
                    z4 = true;
                }
                k0 = new K(s1, workInfo$State0, s2, s3, m0, m1, v30, v31, v32, new k(networkType0, z1, z2, z3, z4, cursor0.getLong(v47), cursor0.getLong(v28), y0.byteArrayToSetOfTriggers((cursor0.isNull(v29) ? null : cursor0.getBlob(v29)))), v33, backoffPolicy0, v34, v35, v36, v37, z, outOfQuotaPolicy0, v39, v40, v41, v42, v43);
            }
            else {
                k0 = null;
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return k0;
    }

    @Override  // androidx.work.impl.model.L
    public List getWorkSpecIdAndStatesForName(String s) {
        List list0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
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
                ((ArrayList)list0).add(new I((cursor0.isNull(0) ? null : cursor0.getString(0)), y0.intToState(cursor0.getInt(1))));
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

    @Override  // androidx.work.impl.model.L
    public h getWorkStatusPojoFlowDataForIds(List list0) {
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int v = list0.size();
        p.appendPlaceholders(stringBuilder0, v);
        stringBuilder0.append(")");
        androidx.room.m0 m00 = androidx.room.m0.acquire(stringBuilder0.toString(), v);
        int v1 = 1;
        for(Object object0: list0) {
            String s = (String)object0;
            if(s == null) {
                m00.bindNull(v1);
            }
            else {
                m00.bindString(v1, s);
            }
            ++v1;
        }
        b0 b00 = new b0(this, m00);
        return i.createFlow(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, b00);
    }

    @Override  // androidx.work.impl.model.L
    public h getWorkStatusPojoFlowForName(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        f0 f00 = new f0(this, m00);
        return i.createFlow(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, f00);
    }

    @Override  // androidx.work.impl.model.L
    public h getWorkStatusPojoFlowForTag(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        c0 c00 = new c0(this, m00);
        return i.createFlow(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, c00);
    }

    @Override  // androidx.work.impl.model.L
    public J getWorkStatusPojoForId(String s) {
        Cursor cursor0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        J j0 = null;
        try {
            cursor0 = c.query(roomDatabase0, m00, true, null);
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        try {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s1 = cursor0.getString(0);
                if(((ArrayList)hashMap0.get(s1)) == null) {
                    hashMap0.put(s1, new ArrayList());
                }
                String s2 = cursor0.getString(0);
                if(((ArrayList)hashMap1.get(s2)) == null) {
                    hashMap1.put(s2, new ArrayList());
                }
            }
            cursor0.moveToPosition(-1);
            this.b(hashMap0);
            this.a(hashMap1);
            if(cursor0.moveToFirst()) {
                String s3 = cursor0.isNull(0) ? null : cursor0.getString(0);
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
                NetworkType networkType0 = y0.intToNetworkType(cursor0.getInt(5));
                boolean z = cursor0.getInt(6) != 0;
                boolean z1 = cursor0.getInt(7) != 0;
                boolean z2 = cursor0.getInt(8) != 0;
                boolean z3 = cursor0.getInt(9) != 0;
                long v10 = cursor0.getLong(10);
                long v11 = cursor0.getLong(11);
                if(!cursor0.isNull(12)) {
                    j0 = cursor0.getBlob(12);
                }
                k k0 = new k(networkType0, z, z1, z2, z3, v10, v11, y0.byteArrayToSetOfTriggers(((byte[])j0)));
                ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(0));
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                ArrayList arrayList1 = (ArrayList)hashMap1.get(cursor0.getString(0));
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                j0 = new J(s3, workInfo$State0, m0, v2, v3, v4, k0, v, backoffPolicy0, v5, v6, v7, v1, v8, v9, arrayList0, arrayList1);
            }
            roomDatabase0.setTransactionSuccessful();
            goto label_61;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            m00.release();
            throw throwable1;
        label_61:
            cursor0.close();
            m00.release();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        return j0;
    }

    @Override  // androidx.work.impl.model.L
    public List getWorkStatusPojoForIds(List list0) {
        List list1;
        Cursor cursor0;
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int v = list0.size();
        p.appendPlaceholders(stringBuilder0, v);
        stringBuilder0.append(")");
        androidx.room.m0 m00 = androidx.room.m0.acquire(stringBuilder0.toString(), v);
        int v1 = 1;
        for(Object object0: list0) {
            String s = (String)object0;
            if(s == null) {
                m00.bindNull(v1);
            }
            else {
                m00.bindString(v1, s);
            }
            ++v1;
        }
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            cursor0 = c.query(roomDatabase0, m00, true, null);
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        try {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s1 = cursor0.getString(0);
                if(((ArrayList)hashMap0.get(s1)) == null) {
                    hashMap0.put(s1, new ArrayList());
                }
                String s2 = cursor0.getString(0);
                if(((ArrayList)hashMap1.get(s2)) == null) {
                    hashMap1.put(s2, new ArrayList());
                }
            }
            cursor0.moveToPosition(-1);
            this.b(hashMap0);
            this.a(hashMap1);
            list1 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s3 = cursor0.isNull(0) ? null : cursor0.getString(0);
                WorkInfo.State workInfo$State0 = y0.intToState(cursor0.getInt(1));
                m m0 = m.fromByteArray((cursor0.isNull(2) ? null : cursor0.getBlob(2)));
                int v2 = cursor0.getInt(3);
                int v3 = cursor0.getInt(4);
                long v4 = cursor0.getLong(13);
                long v5 = cursor0.getLong(14);
                long v6 = cursor0.getLong(15);
                BackoffPolicy backoffPolicy0 = y0.intToBackoffPolicy(cursor0.getInt(16));
                long v7 = cursor0.getLong(17);
                long v8 = cursor0.getLong(18);
                int v9 = cursor0.getInt(19);
                long v10 = cursor0.getLong(20);
                int v11 = cursor0.getInt(21);
                k k0 = new k(y0.intToNetworkType(cursor0.getInt(5)), cursor0.getInt(6) != 0, cursor0.getInt(7) != 0, cursor0.getInt(8) != 0, cursor0.getInt(9) != 0, cursor0.getLong(10), cursor0.getLong(11), y0.byteArrayToSetOfTriggers((cursor0.isNull(12) ? null : cursor0.getBlob(12))));
                ArrayList arrayList0 = (ArrayList)hashMap0.get(cursor0.getString(0));
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                ArrayList arrayList1 = (ArrayList)hashMap1.get(cursor0.getString(0));
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                }
                ((ArrayList)list1).add(new J(s3, workInfo$State0, m0, v4, v5, v6, k0, v2, backoffPolicy0, v7, v8, v9, v3, v10, v11, arrayList0, arrayList1));
            }
            roomDatabase0.setTransactionSuccessful();
            goto label_65;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            m00.release();
            throw throwable1;
        label_65:
            cursor0.close();
            m00.release();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        return list1;
    }

    @Override  // androidx.work.impl.model.L
    public List getWorkStatusPojoForName(String s) {
        List list0;
        Cursor cursor0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            cursor0 = c.query(roomDatabase0, m00, true, null);
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        try {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s1 = cursor0.getString(0);
                if(((ArrayList)hashMap0.get(s1)) == null) {
                    hashMap0.put(s1, new ArrayList());
                }
                String s2 = cursor0.getString(0);
                if(((ArrayList)hashMap1.get(s2)) == null) {
                    hashMap1.put(s2, new ArrayList());
                }
            }
            cursor0.moveToPosition(-1);
            this.b(hashMap0);
            this.a(hashMap1);
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s3 = cursor0.isNull(0) ? null : cursor0.getString(0);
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
                ((ArrayList)list0).add(new J(s3, workInfo$State0, m0, v2, v3, v4, k0, v, backoffPolicy0, v5, v6, v7, v1, v8, v9, arrayList0, arrayList1));
            }
            roomDatabase0.setTransactionSuccessful();
            goto label_53;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            m00.release();
            throw throwable1;
        label_53:
            cursor0.close();
            m00.release();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        return list0;
    }

    @Override  // androidx.work.impl.model.L
    public List getWorkStatusPojoForTag(String s) {
        List list0;
        Cursor cursor0;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            cursor0 = c.query(roomDatabase0, m00, true, null);
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        try {
            HashMap hashMap0 = new HashMap();
            HashMap hashMap1 = new HashMap();
            while(cursor0.moveToNext()) {
                String s1 = cursor0.getString(0);
                if(((ArrayList)hashMap0.get(s1)) == null) {
                    hashMap0.put(s1, new ArrayList());
                }
                String s2 = cursor0.getString(0);
                if(((ArrayList)hashMap1.get(s2)) == null) {
                    hashMap1.put(s2, new ArrayList());
                }
            }
            cursor0.moveToPosition(-1);
            this.b(hashMap0);
            this.a(hashMap1);
            list0 = new ArrayList(cursor0.getCount());
            while(cursor0.moveToNext()) {
                String s3 = cursor0.isNull(0) ? null : cursor0.getString(0);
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
                ((ArrayList)list0).add(new J(s3, workInfo$State0, m0, v2, v3, v4, k0, v, backoffPolicy0, v5, v6, v7, v1, v8, v9, arrayList0, arrayList1));
            }
            roomDatabase0.setTransactionSuccessful();
            goto label_53;
        }
        catch(Throwable throwable1) {
        }
        try {
            cursor0.close();
            m00.release();
            throw throwable1;
        label_53:
            cursor0.close();
            m00.release();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        return list0;
    }

    @Override  // androidx.work.impl.model.L
    public androidx.lifecycle.S getWorkStatusPojoLiveDataForIds(List list0) {
        StringBuilder stringBuilder0 = p.newStringBuilder();
        stringBuilder0.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int v = list0.size();
        p.appendPlaceholders(stringBuilder0, v);
        stringBuilder0.append(")");
        androidx.room.m0 m00 = androidx.room.m0.acquire(stringBuilder0.toString(), v);
        int v1 = 1;
        for(Object object0: list0) {
            String s = (String)object0;
            if(s == null) {
                m00.bindNull(v1);
            }
            else {
                m00.bindString(v1, s);
            }
            ++v1;
        }
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        Z z0 = new Z(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, z0);
    }

    @Override  // androidx.work.impl.model.L
    public androidx.lifecycle.S getWorkStatusPojoLiveDataForName(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        e0 e00 = new e0(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, e00);
    }

    @Override  // androidx.work.impl.model.L
    public androidx.lifecycle.S getWorkStatusPojoLiveDataForTag(String s) {
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if(s == null) {
            m00.bindNull(1);
        }
        else {
            m00.bindString(1, s);
        }
        InvalidationTracker invalidationTracker0 = this.a.getInvalidationTracker();
        d0 d00 = new d0(this, m00);
        return invalidationTracker0.createLiveData(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, d00);
    }

    @Override  // androidx.work.impl.model.L
    public boolean hasUnfinishedWork() {
        boolean z = false;
        androidx.room.m0 m00 = androidx.room.m0.acquire("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursor0 = c.query(this.a, m00, false, null);
        try {
            if(cursor0.moveToFirst() && cursor0.getInt(0) != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            cursor0.close();
            m00.release();
            throw throwable0;
        }
        cursor0.close();
        m00.release();
        return z;
    }

    @Override  // androidx.work.impl.model.L
    public void incrementGeneration(String s) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        W w0 = this.q;
        n n0 = w0.acquire();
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
            w0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        w0.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public void incrementPeriodCount(String s) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        l0 l00 = this.g;
        n n0 = l00.acquire();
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
            l00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        l00.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public int incrementWorkSpecRunAttemptCount(String s) {
        int v;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        o0 o00 = this.j;
        n n0 = o00.acquire();
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        roomDatabase0.beginTransaction();
        try {
            v = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            o00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        o00.release(n0);
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public void insertWorkSpec(K k0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.b.insert(k0);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }

    @Override  // androidx.work.impl.model.L
    public int markWorkSpecScheduled(String s, long v) {
        int v1;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        T t0 = this.n;
        n n0 = t0.acquire();
        n0.bindLong(1, v);
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            v1 = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            t0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        t0.release(n0);
        return v1;
    }

    @Override  // androidx.work.impl.model.L
    public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        V v0 = this.p;
        n n0 = v0.acquire();
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            v0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        v0.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public int resetScheduledState() {
        int v;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        U u0 = this.o;
        n n0 = u0.acquire();
        roomDatabase0.beginTransaction();
        try {
            v = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            u0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        u0.release(n0);
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public void resetWorkSpecNextScheduleTimeOverride(String s, int v) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        S s1 = this.m;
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

    @Override  // androidx.work.impl.model.L
    public int resetWorkSpecRunAttemptCount(String s) {
        int v;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        P p0 = this.k;
        n n0 = p0.acquire();
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        roomDatabase0.beginTransaction();
        try {
            v = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            p0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        p0.release(n0);
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public int setCancelledState(String s) {
        int v;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        k0 k00 = this.f;
        n n0 = k00.acquire();
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        roomDatabase0.beginTransaction();
        try {
            v = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            k00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        k00.release(n0);
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public void setLastEnqueueTime(String s, long v) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        n0 n00 = this.i;
        n n0 = n00.acquire();
        n0.bindLong(1, v);
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            n00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        n00.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public void setNextScheduleTimeOverride(String s, long v) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        Q q0 = this.l;
        n n0 = q0.acquire();
        n0.bindLong(1, v);
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            q0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        q0.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public void setOutput(String s, m m0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        m0 m00 = this.h;
        n n0 = m00.acquire();
        byte[] arr_b = m.toByteArrayInternal(m0);
        if(arr_b == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindBlob(1, arr_b);
        }
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            m00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        m00.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public int setState(WorkInfo.State workInfo$State0, String s) {
        int v;
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        j0 j00 = this.e;
        n n0 = j00.acquire();
        n0.bindLong(1, ((long)y0.stateToInt(workInfo$State0)));
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            v = n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            j00.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        j00.release(n0);
        return v;
    }

    @Override  // androidx.work.impl.model.L
    public void setStopReason(String s, int v) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        X x0 = this.r;
        n n0 = x0.acquire();
        n0.bindLong(1, ((long)v));
        if(s == null) {
            n0.bindNull(2);
        }
        else {
            n0.bindString(2, s);
        }
        roomDatabase0.beginTransaction();
        try {
            n0.executeUpdateDelete();
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            x0.release(n0);
            throw throwable0;
        }
        roomDatabase0.endTransaction();
        x0.release(n0);
    }

    @Override  // androidx.work.impl.model.L
    public void updateWorkSpec(K k0) {
        RoomDatabase roomDatabase0 = this.a;
        roomDatabase0.assertNotSuspendingTransaction();
        roomDatabase0.beginTransaction();
        try {
            this.c.handle(k0);
            roomDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            roomDatabase0.endTransaction();
            throw throwable0;
        }
        roomDatabase0.endTransaction();
    }
}

