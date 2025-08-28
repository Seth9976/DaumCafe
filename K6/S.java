package k6;

import N4.i;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.E;
import f3.t;
import f3.u;
import i3.d;
import i3.f;
import i3.h;
import i3.j;
import i3.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import jeb.synthetic.TWR;
import kotlin.jvm.internal.A;
import n3.e;
import n3.m;
import n3.p;
import n3.r;
import net.daum.android.cafe.util.x0;
import o3.a;

public final class s implements i, c, p, a {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    @Override  // n3.p
    public Object apply(Object object0) {
        l l0;
        i3.a a0;
        HashMap hashMap0;
        byte[] arr_b3;
        long v7;
        switch(this.b) {
            case 2: {
                r r1 = (r)this.c;
                long v5 = r1.b();
                long v6 = r1.a().compileStatement("PRAGMA page_size").simpleQueryForLong();
                n3.a a1 = (n3.a)r1.e;
                u u0 = (u)this.d;
                if(Long.compare(v6 * v5, a1.b) >= 0) {
                    String s1 = u0.getTransportName();
                    r1.recordLogEventDropped(1L, LogEventDropped.Reason.CACHE_FULL, s1);
                    return -1L;
                }
                E e0 = (E)this.e;
                Long long0 = r.c(((SQLiteDatabase)object0), e0);
                if(long0 == null) {
                    ContentValues contentValues0 = new ContentValues();
                    contentValues0.put("backend_name", e0.getBackendName());
                    contentValues0.put("priority", q3.a.toInt(e0.getPriority()));
                    contentValues0.put("next_request_ms", 0);
                    if(e0.getExtras() != null) {
                        contentValues0.put("extras", Base64.encodeToString(e0.getExtras(), 0));
                    }
                    v7 = ((SQLiteDatabase)object0).insert("transport_contexts", null, contentValues0);
                }
                else {
                    v7 = (long)long0;
                }
                byte[] arr_b = u0.getEncodedPayload().getBytes();
                int v9 = a1.f;
                boolean z2 = arr_b.length <= v9;
                ContentValues contentValues1 = new ContentValues();
                contentValues1.put("context_id", v7);
                contentValues1.put("transport_name", u0.getTransportName());
                contentValues1.put("timestamp_ms", u0.getEventMillis());
                contentValues1.put("uptime_ms", u0.getUptimeMillis());
                contentValues1.put("payload_encoding", u0.getEncodedPayload().getEncoding().getName());
                contentValues1.put("code", u0.getCode());
                contentValues1.put("num_attempts", 0);
                contentValues1.put("inline", Boolean.valueOf(z2));
                contentValues1.put("payload", (z2 ? arr_b : new byte[0]));
                long v10 = ((SQLiteDatabase)object0).insert("events", null, contentValues1);
                if(!z2) {
                    int v11 = (int)Math.ceil(((double)arr_b.length) / ((double)v9));
                    for(int v8 = 1; v8 <= v11; ++v8) {
                        byte[] arr_b1 = Arrays.copyOfRange(arr_b, (v8 - 1) * v9, Math.min(v8 * v9, arr_b.length));
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("event_id", v10);
                        contentValues2.put("sequence_num", v8);
                        contentValues2.put("bytes", arr_b1);
                        ((SQLiteDatabase)object0).insert("event_payloads", null, contentValues2);
                    }
                }
                for(Object object2: u0.getMetadata().entrySet()) {
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("event_id", v10);
                    contentValues3.put("name", ((String)((Map.Entry)object2).getKey()));
                    contentValues3.put("value", ((String)((Map.Entry)object2).getValue()));
                    ((SQLiteDatabase)object0).insert("event_metadata", null, contentValues3);
                }
                return v10;
            }
            case 3: {
                r r2 = (r)this.c;
                r2.getClass();
                while(((Cursor)object0).moveToNext()) {
                    long v12 = ((Cursor)object0).getLong(0);
                    boolean z3 = ((Cursor)object0).getInt(7) != 0;
                    t t0 = u.builder().setTransportName(((Cursor)object0).getString(1)).setEventMillis(((Cursor)object0).getLong(2)).setUptimeMillis(((Cursor)object0).getLong(3));
                    if(z3) {
                        String s2 = ((Cursor)object0).getString(4);
                        t0.setEncodedPayload(new f3.s((s2 == null ? r.g : c3.c.of(s2)), ((Cursor)object0).getBlob(5)));
                    }
                    else {
                        String s3 = ((Cursor)object0).getString(4);
                        c3.c c1 = s3 == null ? r.g : c3.c.of(s3);
                        Cursor cursor1 = r2.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(v12)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList0 = new ArrayList();
                            int v13;
                            for(v13 = 0; cursor1.moveToNext(); v13 += arr_b2.length) {
                                byte[] arr_b2 = cursor1.getBlob(0);
                                arrayList0.add(arr_b2);
                            }
                            arr_b3 = new byte[v13];
                            int v15 = 0;
                            for(int v14 = 0; v14 < arrayList0.size(); ++v14) {
                                byte[] arr_b4 = (byte[])arrayList0.get(v14);
                                System.arraycopy(arr_b4, 0, arr_b3, v15, arr_b4.length);
                                v15 += arr_b4.length;
                            }
                        }
                        catch(Throwable throwable2) {
                            TWR.safeClose$NT(cursor1, throwable2);
                            throw throwable2;
                        }
                        cursor1.close();
                        t0.setEncodedPayload(new f3.s(c1, arr_b3));
                    }
                    if(!((Cursor)object0).isNull(6)) {
                        t0.setCode(((Cursor)object0).getInt(6));
                    }
                    u u1 = t0.build();
                    m m0 = m.create(v12, ((E)this.e), u1);
                    ((ArrayList)this.d).add(m0);
                }
                return null;
            }
            default: {
                r r0 = (r)this.c;
                r0.getClass();
                while(true) {
                    boolean z = ((Cursor)object0).moveToNext();
                    hashMap0 = (HashMap)this.d;
                    if(!z) {
                        break;
                    }
                    String s = ((Cursor)object0).getString(0);
                    int v = ((Cursor)object0).getInt(1);
                    LogEventDropped.Reason logEventDropped$Reason0 = LogEventDropped.Reason.REASON_UNKNOWN;
                    if(v != logEventDropped$Reason0.getNumber()) {
                        LogEventDropped.Reason logEventDropped$Reason1 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
                        if(v != logEventDropped$Reason1.getNumber()) {
                            LogEventDropped.Reason logEventDropped$Reason2 = LogEventDropped.Reason.CACHE_FULL;
                            if(v == logEventDropped$Reason2.getNumber()) {
                                logEventDropped$Reason1 = logEventDropped$Reason2;
                            }
                            else {
                                LogEventDropped.Reason logEventDropped$Reason3 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
                                if(v == logEventDropped$Reason3.getNumber()) {
                                    logEventDropped$Reason1 = logEventDropped$Reason3;
                                }
                                else {
                                    LogEventDropped.Reason logEventDropped$Reason4 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
                                    if(v == logEventDropped$Reason4.getNumber()) {
                                        logEventDropped$Reason1 = logEventDropped$Reason4;
                                    }
                                    else {
                                        LogEventDropped.Reason logEventDropped$Reason5 = LogEventDropped.Reason.INVALID_PAYLOD;
                                        if(v == logEventDropped$Reason5.getNumber()) {
                                            logEventDropped$Reason1 = logEventDropped$Reason5;
                                        }
                                        else {
                                            LogEventDropped.Reason logEventDropped$Reason6 = LogEventDropped.Reason.SERVER_ERROR;
                                            if(v == logEventDropped$Reason6.getNumber()) {
                                                logEventDropped$Reason1 = logEventDropped$Reason6;
                                            }
                                            else {
                                                j3.a.d("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", v);
                                                goto label_35;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        logEventDropped$Reason0 = logEventDropped$Reason1;
                    }
                label_35:
                    long v1 = ((Cursor)object0).getLong(2);
                    if(!hashMap0.containsKey(s)) {
                        hashMap0.put(s, new ArrayList());
                    }
                    ((List)hashMap0.get(s)).add(f.newBuilder().setReason(logEventDropped$Reason0).setEventsDroppedCount(v1).build());
                }
                Iterator iterator0 = hashMap0.entrySet().iterator();
                while(true) {
                    boolean z1 = iterator0.hasNext();
                    a0 = (i3.a)this.e;
                    if(!z1) {
                        break;
                    }
                    Object object1 = iterator0.next();
                    a0.addLogSourceMetrics(h.newBuilder().setLogSource(((String)((Map.Entry)object1).getKey())).setLogEventDroppedList(((List)((Map.Entry)object1).getValue())).build());
                }
                long v2 = r0.c.getTime();
                SQLiteDatabase sQLiteDatabase0 = r0.a();
                sQLiteDatabase0.beginTransaction();
                try {
                    Cursor cursor0 = sQLiteDatabase0.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursor0.moveToNext();
                        long v3 = cursor0.getLong(0);
                        l0 = l.newBuilder().setStartMs(v3).setEndMs(v2).build();
                    }
                    catch(Throwable throwable1) {
                        cursor0.close();
                        throw throwable1;
                    }
                    cursor0.close();
                    sQLiteDatabase0.setTransactionSuccessful();
                }
                catch(Throwable throwable0) {
                    sQLiteDatabase0.endTransaction();
                    throw throwable0;
                }
                sQLiteDatabase0.endTransaction();
                a0.setWindow(l0);
                i3.c c0 = d.newBuilder();
                i3.i i0 = j.newBuilder();
                long v4 = r0.b();
                a0.setGlobalMetrics(c0.setStorageMetrics(i0.setCurrentCacheSizeBytes(r0.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * v4).setMaxCacheSizeBytes(e.a.b).build()).build());
                a0.setAppNamespace(((String)r0.f.get()));
                return a0.build();
            }
        }
    }

    @Override  // o3.a
    public Object execute() {
        ((r)((l3.a)this.c).d).persist(((E)this.d), ((u)this.e));
        ((l3.a)this.c).a.schedule(((E)this.d), 1);
        return null;
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        switch(this.b) {
            case 5: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                net.daum.android.cafe.activity.webbrowser.a.INSTANCE.getClass();
                if(((ActivityResult)object0).getResultCode() == -1) {
                    U7.a a0 = (U7.a)this.d;
                    if(a0 != null) {
                        a0.invoke();
                        return;
                    }
                    x0.showToast(((O)this.c), "실명인증 되었습니다.");
                    return;
                }
                U7.a a1 = (U7.a)this.e;
                if(a1 != null) {
                    a1.invoke();
                }
                return;
            }
            case 6: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                Context context0 = ((J)this.c).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                net.daum.android.cafe.activity.webbrowser.a.INSTANCE.getClass();
                if(((ActivityResult)object0).getResultCode() == -1) {
                    U7.a a2 = (U7.a)this.d;
                    if(a2 != null) {
                        a2.invoke();
                        return;
                    }
                    x0.showToast(context0, "실명인증 되었습니다.");
                    return;
                }
                U7.a a3 = (U7.a)this.e;
                if(a3 != null) {
                    a3.invoke();
                }
                return;
            }
            default: {
                U7.l l0 = (U7.l)this.e;
                ActivityResult activityResult0 = (ActivityResult)object0;
                A.checkNotNullParameter(activityResult0, "result");
                if(activityResult0.getResultCode() == -1) {
                    try {
                        Intent intent0 = activityResult0.getData();
                        if(intent0 != null) {
                            ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
                            if(arrayList0 != null) {
                                l0.invoke(arrayList0);
                                return;
                            }
                        }
                    }
                    catch(Exception exception0) {
                        ((U7.l)this.c).invoke(exception0);
                        return;
                    }
                }
                else if(activityResult0.getResultCode() == 0) {
                    ((U7.a)this.d).invoke();
                }
                try {
                }
                catch(Exception exception0) {
                    ((U7.l)this.c).invoke(exception0);
                }
            }
        }
    }

    @Override  // N4.i
    public N4.j then(Object object0) {
        FirebaseMessaging firebaseMessaging0 = (FirebaseMessaging)this.c;
        F f0 = FirebaseMessaging.c(firebaseMessaging0.b);
        String s = firebaseMessaging0.d();
        String s1 = firebaseMessaging0.j.a();
        f0.saveToken(s, ((String)this.d), ((String)object0), s1);
        k6.E e0 = (k6.E)this.e;
        if(e0 == null || !((String)object0).equals(e0.a)) {
            A5.i i0 = firebaseMessaging0.a;
            if("[DEFAULT]".equals(i0.getName())) {
                if(Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + i0.getName());
                }
                Intent intent0 = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent0.putExtra("token", ((String)object0));
                new o(firebaseMessaging0.b).process(intent0);
            }
        }
        return N4.m.forResult(((String)object0));
    }
}

