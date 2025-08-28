package n3;

import G5.t;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import f3.E;
import f3.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jeb.synthetic.TWR;
import k6.s;
import o3.b;
import p3.a;

public final class r implements c, d, b {
    public final v b;
    public final a c;
    public final a d;
    public final e e;
    public final I7.a f;
    public static final c3.c g;

    static {
        r.g = c3.c.of("proto");
    }

    public r(a a0, a a1, e e0, v v0, I7.a a2) {
        super();
        this.b = v0;
        this.c = a0;
        this.d = a1;
        this.e = e0;
        this.f = a2;
    }

    public final SQLiteDatabase a() {
        v v0 = this.b;
        Objects.requireNonNull(v0);
        a a0 = this.d;
        long v1 = a0.getTime();
        while(true) {
            try {
                return v0.getWritableDatabase();
            }
            catch(SQLiteDatabaseLockedException sQLiteDatabaseLockedException0) {
            }
            if(a0.getTime() >= ((long)((n3.a)this.e).d) + v1) {
                break;
            }
            SystemClock.sleep(50L);
        }
        throw new SynchronizationException("Timed out while trying to open db.", sQLiteDatabaseLockedException0);
    }

    public final long b() {
        return this.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static Long c(SQLiteDatabase sQLiteDatabase0, E e0) {
        Long long0;
        StringBuilder stringBuilder0 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList0 = new ArrayList(Arrays.asList(new String[]{e0.getBackendName(), String.valueOf(q3.a.toInt(e0.getPriority()))}));
        if(e0.getExtras() == null) {
            stringBuilder0.append(" and extras is null");
        }
        else {
            stringBuilder0.append(" and extras = ?");
            arrayList0.add(Base64.encodeToString(e0.getExtras(), 0));
        }
        Object[] arr_object = arrayList0.toArray(new String[0]);
        Cursor cursor0 = sQLiteDatabase0.query("transport_contexts", new String[]{"_id"}, stringBuilder0.toString(), ((String[])arr_object), null, null, null);
        try {
            long0 = cursor0.moveToNext() ? cursor0.getLong(0) : null;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return long0;
    }

    @Override  // n3.d
    public int cleanUp() {
        int v1;
        long v = this.c.getTime() - ((n3.a)this.e).e;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            String[] arr_s = {String.valueOf(v)};
            r.g(sQLiteDatabase0.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", arr_s), new o(this, 1));
            v1 = sQLiteDatabase0.delete("events", "timestamp_ms < ?", arr_s);
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return v1;
    }

    public void clearDb() {
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            sQLiteDatabase0.delete("events", null, new String[0]);
            sQLiteDatabase0.delete("transport_contexts", null, new String[0]);
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
    }

    @Override
    public void close() {
        this.b.close();
    }

    public final Object d(p p0) {
        Object object0;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            object0 = p0.apply(sQLiteDatabase0);
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return object0;
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase0, E e0, int v) {
        ArrayList arrayList0 = new ArrayList();
        Long long0 = r.c(sQLiteDatabase0, e0);
        if(long0 == null) {
            return arrayList0;
        }
        r.g(sQLiteDatabase0.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{long0.toString()}, null, null, null, String.valueOf(v)), new s(this, 3, arrayList0, e0));
        return arrayList0;
    }

    public static String f(Iterable iterable0) {
        StringBuilder stringBuilder0 = new StringBuilder("(");
        Iterator iterator0 = iterable0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuilder0.append(((m)object0).getId());
            if(iterator0.hasNext()) {
                stringBuilder0.append(',');
            }
        }
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public static Object g(Cursor cursor0, p p0) {
        Object object0;
        try {
            object0 = p0.apply(cursor0);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return object0;
    }

    @Override  // n3.d
    public long getNextCallTime(E e0) {
        Long long0;
        Cursor cursor0 = this.a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{e0.getBackendName(), String.valueOf(q3.a.toInt(e0.getPriority()))});
        try {
            long0 = cursor0.moveToNext() ? cursor0.getLong(0) : 0L;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return (long)long0;
    }

    @Override  // n3.d
    public boolean hasPendingEventsFor(E e0) {
        Boolean boolean1;
        Boolean boolean0;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            Long long0 = r.c(sQLiteDatabase0, e0);
            if(long0 == null) {
                boolean0 = Boolean.FALSE;
            }
            else {
                Cursor cursor0 = this.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{long0.toString()});
                try {
                    boolean1 = Boolean.valueOf(cursor0.moveToNext());
                }
                catch(Throwable throwable1) {
                    cursor0.close();
                    throw throwable1;
                }
                cursor0.close();
                boolean0 = boolean1;
            }
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return boolean0.booleanValue();
    }

    @Override  // n3.d
    public Iterable loadActiveContexts() {
        List list0;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            list0 = (List)r.g(sQLiteDatabase0.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new androidx.glance.session.m(17));
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return list0;
    }

    @Override  // n3.d
    public Iterable loadBatch(E e0) {
        return (Iterable)this.d(new t(5, this, e0));
    }

    @Override  // n3.c
    public i3.b loadClientMetrics() {
        i3.b b0;
        i3.a a0 = i3.b.newBuilder();
        HashMap hashMap0 = new HashMap();
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            b0 = (i3.b)r.g(sQLiteDatabase0.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new s(this, 4, hashMap0, a0));
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return b0;
    }

    @Override  // n3.d
    public m persist(E e0, u u0) {
        j3.a.d("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", new Object[]{e0.getPriority(), u0.getTransportName(), e0.getBackendName()});
        long v = (long)(((Long)this.d(new s(this, 2, u0, e0))));
        return v >= 1L ? m.create(v, e0, u0) : null;
    }

    @Override  // n3.d
    public void recordFailure(Iterable iterable0) {
        if(!iterable0.iterator().hasNext()) {
            return;
        }
        String s = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + r.f(iterable0);
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            sQLiteDatabase0.compileStatement(s).execute();
            r.g(sQLiteDatabase0.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null), new o(this, 0));
            sQLiteDatabase0.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
    }

    @Override  // n3.c
    public void recordLogEventDropped(long v, LogEventDropped.Reason logEventDropped$Reason0, String s) {
        this.d(new m3.m(v, s, logEventDropped$Reason0));
    }

    @Override  // n3.d
    public void recordNextCallTime(E e0, long v) {
        this.d(new n(e0, v));
    }

    @Override  // n3.d
    public void recordSuccess(Iterable iterable0) {
        if(!iterable0.iterator().hasNext()) {
            return;
        }
        this.a().compileStatement("DELETE FROM events WHERE _id in " + r.f(iterable0)).execute();
    }

    @Override  // n3.c
    public void resetClientMetrics() {
        SQLiteDatabase sQLiteDatabase0 = this.a();
        sQLiteDatabase0.beginTransaction();
        try {
            sQLiteDatabase0.compileStatement("DELETE FROM log_event_dropped").execute();
            sQLiteDatabase0.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.c.getTime()).execute();
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
    }

    @Override  // o3.b
    public Object runCriticalSection(o3.a a0) {
        Object object0;
        SQLiteDatabase sQLiteDatabase0 = this.a();
        a a1 = this.d;
        long v = a1.getTime();
        while(true) {
            try {
                sQLiteDatabase0.beginTransaction();
                break;
            }
            catch(SQLiteDatabaseLockedException sQLiteDatabaseLockedException0) {
                if(a1.getTime() >= ((long)((n3.a)this.e).d) + v) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", sQLiteDatabaseLockedException0);
                }
                SystemClock.sleep(50L);
            }
        }
        try {
            object0 = a0.execute();
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        return object0;
    }
}

