package m3;

import G5.t;
import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendResponse.Status;
import f3.E;
import f3.s;
import f3.u;
import g3.f;
import g3.h;
import g3.i;
import g3.m;
import g3.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import n3.c;
import n3.d;
import o3.b;
import p3.a;

public final class n {
    public final Context a;
    public final f b;
    public final d c;
    public final r d;
    public final Executor e;
    public final b f;
    public final a g;
    public final a h;
    public final c i;

    public n(Context context0, f f0, d d0, r r0, Executor executor0, b b0, a a0, a a1, c c0) {
        super();
        this.a = context0;
        this.b = f0;
        this.c = d0;
        this.d = r0;
        this.e = executor0;
        this.f = b0;
        this.g = a0;
        this.h = a1;
        this.i = c0;
    }

    public u createMetricsEvent(o o0) {
        Objects.requireNonNull(this.i);
        k k0 = new k(this.i, 0);
        i3.b b0 = (i3.b)((n3.r)this.f).runCriticalSection(k0);
        return ((d3.d)o0).decorate(u.builder().setEventMillis(this.g.getTime()).setUptimeMillis(this.h.getTime()).setTransportName("GDT_CLIENT_METRICS").setEncodedPayload(new s(c3.c.of("proto"), b0.toByteArray())).build());
    }

    public i logAndUpdateState(E e0, int v) {
        i i1;
        n3.r r0;
        String s = e0.getBackendName();
        o o0 = ((m)this.b).get(s);
        i i0 = i.ok(0L);
        long v1 = 0L;
        while(true) {
            l l0 = new l(this, e0, 0);
            r0 = (n3.r)this.f;
            if(!((Boolean)r0.runCriticalSection(l0)).booleanValue()) {
                break;
            }
            Iterable iterable0 = (Iterable)r0.runCriticalSection(new l(this, e0, 1));
            if(!iterable0.iterator().hasNext()) {
                return i0;
            }
            if(o0 == null) {
                j3.a.d("Uploader", "Unknown backend for %s, deleting event batch for it...", e0);
                i1 = i.fatalError();
            }
            else {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    arrayList0.add(((n3.m)object0).getEvent());
                }
                if(e0.shouldUploadClientHealthMetrics()) {
                    arrayList0.add(this.createMetricsEvent(o0));
                }
                i1 = ((d3.d)o0).send(h.builder().setEvents(arrayList0).setExtras(e0.getExtras()).build());
            }
            i0 = i1;
            if(i0.getStatus() == BackendResponse.Status.TRANSIENT_ERROR) {
                r0.runCriticalSection(new I5.b(this, iterable0, e0, v1));
                this.d.schedule(e0, v + 1, true);
                return i0;
            }
            r0.runCriticalSection(new t(3, this, iterable0));
            if(i0.getStatus() == BackendResponse.Status.OK) {
                long v2 = Math.max(v1, i0.getNextRequestWaitMillis());
                if(e0.shouldUploadClientHealthMetrics()) {
                    r0.runCriticalSection(new k(this, 1));
                }
                v1 = v2;
            }
            else if(i0.getStatus() == BackendResponse.Status.INVALID_PAYLOAD) {
                HashMap hashMap0 = new HashMap();
                for(Object object1: iterable0) {
                    String s1 = ((n3.m)object1).getEvent().getTransportName();
                    if(hashMap0.containsKey(s1)) {
                        hashMap0.put(s1, ((int)(((int)(((Integer)hashMap0.get(s1)))) + 1)));
                    }
                    else {
                        hashMap0.put(s1, 1);
                    }
                }
                r0.runCriticalSection(new t(4, this, hashMap0));
            }
        }
        r0.runCriticalSection(new m3.m(v1, this, e0));
        return i0;
    }

    public void upload(E e0, int v, Runnable runnable0) {
        Qd.b b0 = new Qd.b(this, e0, v, runnable0);
        this.e.execute(b0);
    }
}

