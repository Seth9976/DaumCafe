package Q3;

import android.os.Handler;
import h4.N;
import h4.b;
import j4.Y;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import r3.j0;

public final class q extends h {
    public final ArrayList i;
    public final HashSet j;
    public Handler k;
    public final ArrayList l;
    public final IdentityHashMap m;
    public final HashMap n;
    public final HashSet o;
    public final boolean p;
    public final boolean q;
    public boolean r;
    public HashSet s;
    public l0 t;

    public q(boolean z, l0 l00, F[] arr_f) {
        this(z, false, l00, arr_f);
    }

    public q(boolean z, boolean z1, l0 l00, F[] arr_f) {
        super();
        for(int v = 0; v < arr_f.length; ++v) {
            a.checkNotNull(arr_f[v]);
        }
        l0 l01 = (k0)l00;
        if(((k0)l01).getLength() > 0) {
            l01 = ((k0)l01).cloneAndClear();
        }
        this.t = l01;
        this.m = new IdentityHashMap();
        this.n = new HashMap();
        this.i = new ArrayList();
        this.l = new ArrayList();
        this.s = new HashSet();
        this.j = new HashSet();
        this.o = new HashSet();
        this.p = z;
        this.q = z1;
        this.addMediaSources(Arrays.asList(arr_f));
    }

    public q(boolean z, F[] arr_f) {
        this(z, new k0(0), arr_f);
    }

    public q(F[] arr_f) {
        this(false, arr_f);
    }

    @Override  // Q3.h
    public final void a() {
        super.a();
        this.o.clear();
    }

    public void addMediaSource(int v, F f0) {
        __monitor_enter(this);
        try {
            this.j(v, Collections.singletonList(f0), null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSource(int v, F f0, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.j(v, Collections.singletonList(f0), handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSource(F f0) {
        __monitor_enter(this);
        try {
            this.addMediaSource(this.i.size(), f0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSource(F f0, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.addMediaSource(this.i.size(), f0, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSources(int v, Collection collection0) {
        __monitor_enter(this);
        try {
            this.j(v, collection0, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSources(int v, Collection collection0, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.j(v, collection0, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSources(Collection collection0) {
        __monitor_enter(this);
        try {
            this.j(this.i.size(), collection0, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void addMediaSources(Collection collection0, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.j(this.i.size(), collection0, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // Q3.h
    public final void b() {
    }

    public void clear() {
        __monitor_enter(this);
        try {
            this.removeMediaSourceRange(0, this.getSize());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void clear(Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.removeMediaSourceRange(0, this.getSize(), handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // Q3.h
    public C createPeriod(D d0, b b0, long v) {
        Object object0 = Q3.a.getChildTimelineUidFromConcatenatedUid(d0.periodUid);
        D d1 = d0.copyWithPeriodUid(Q3.a.getChildPeriodUidFromConcatenatedUid(d0.periodUid));
        o o0 = (o)this.n.get(object0);
        if(o0 == null) {
            o0 = new o(new m(), this.q);  // 初始化器: LQ3/b;-><init>()V
            o0.isRemoved = true;
            this.g(o0, o0.mediaSource);
        }
        this.o.add(o0);
        g g0 = (g)a.checkNotNull(this.f.get(o0));
        ((Q3.b)g0.mediaSource).enable(g0.caller);
        o0.activeMediaPeriodIds.add(d1);
        C c0 = o0.mediaSource.createPeriod(d1, b0, v);
        this.m.put(c0, o0);
        this.m();
        return c0;
    }

    @Override  // Q3.h
    public final D d(Object object0, D d0) {
        for(int v = 0; v < ((o)object0).activeMediaPeriodIds.size(); ++v) {
            if(((D)((o)object0).activeMediaPeriodIds.get(v)).windowSequenceNumber == d0.windowSequenceNumber) {
                return d0.copyWithPeriodUid(Q3.a.getConcatenatedUid(((o)object0).uid, d0.periodUid));
            }
        }
        return null;
    }

    @Override  // Q3.h
    public final int e(int v, Object object0) {
        return v + ((o)object0).firstWindowIndexInChild;
    }

    @Override  // Q3.h
    public final void f(o o0, j0 j00) {
        if(o0 == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList0 = this.l;
        if(o0.childIndex + 1 < arrayList0.size()) {
            o o1 = (o)arrayList0.get(o0.childIndex + 1);
            int v = j00.getWindowCount() - (o1.firstWindowIndexInChild - o0.firstWindowIndexInChild);
            if(v != 0) {
                this.k(o0.childIndex + 1, 0, v);
            }
        }
        this.r(null);
    }

    public F getMediaSource(int v) {
        F f0;
        __monitor_enter(this);
        try {
            f0 = ((o)this.i.get(v)).mediaSource;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return f0;
    }

    public int getSize() {
        int v;
        __monitor_enter(this);
        try {
            v = this.i.size();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v;
    }

    @Override  // Q3.h
    public Object getTag() {
        return null;
    }

    public final void i(int v, Collection collection0) {
        for(Object object0: collection0) {
            o o0 = (o)object0;
            ArrayList arrayList0 = this.l;
            if(v > 0) {
                o o1 = (o)arrayList0.get(v - 1);
                int v1 = o1.firstWindowIndexInChild;
                o0.reset(v, o1.mediaSource.getTimeline().getWindowCount() + v1);
            }
            else {
                o0.reset(v, 0);
            }
            this.k(v, 1, o0.mediaSource.getTimeline().getWindowCount());
            arrayList0.add(v, o0);
            this.n.put(o0.uid, o0);
            this.g(o0, o0.mediaSource);
            if(this.b.isEmpty() || !this.m.isEmpty()) {
                g g0 = (g)a.checkNotNull(this.f.get(o0));
                ((Q3.b)g0.mediaSource).disable(g0.caller);
            }
            else {
                this.o.add(o0);
            }
            ++v;
        }
    }

    public final void j(int v, Collection collection0, Handler handler0, Runnable runnable0) {
        a.checkArgument((handler0 == null ? 1 : 0) == (runnable0 == null ? 1 : 0));
        Handler handler1 = this.k;
        for(Object object0: collection0) {
            a.checkNotNull(((F)object0));
        }
        ArrayList arrayList0 = new ArrayList(collection0.size());
        for(Object object1: collection0) {
            arrayList0.add(new o(((F)object1), this.q));
        }
        this.i.addAll(v, arrayList0);
        if(handler1 != null && !collection0.isEmpty()) {
            handler1.obtainMessage(0, new p(v, arrayList0, this.l(handler0, runnable0))).sendToTarget();
            return;
        }
        if(runnable0 != null && handler0 != null) {
            handler0.post(runnable0);
        }
    }

    public final void k(int v, int v1, int v2) {
        while(true) {
            ArrayList arrayList0 = this.l;
            if(v >= arrayList0.size()) {
                break;
            }
            o o0 = (o)arrayList0.get(v);
            o0.childIndex += v1;
            o0.firstWindowIndexInChild += v2;
            ++v;
        }
    }

    public final n l(Handler handler0, Runnable runnable0) {
        if(handler0 != null && runnable0 != null) {
            n n0 = new n(handler0, runnable0);
            this.j.add(n0);
            return n0;
        }
        return null;
    }

    public final void m() {
        Iterator iterator0 = this.o.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            o o0 = (o)object0;
            if(o0.activeMediaPeriodIds.isEmpty()) {
                g g0 = (g)a.checkNotNull(this.f.get(o0));
                ((Q3.b)g0.mediaSource).disable(g0.caller);
                iterator0.remove();
            }
        }
    }

    public void moveMediaSource(int v, int v1) {
        __monitor_enter(this);
        try {
            this.p(v, v1, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void moveMediaSource(int v, int v1, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.p(v, v1, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void n(Set set0) {
        __monitor_enter(this);
        try {
            for(Object object0: set0) {
                ((n)object0).dispatch();
            }
            this.j.removeAll(set0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void o(o o0) {
        if(o0.isRemoved && o0.activeMediaPeriodIds.isEmpty()) {
            this.o.remove(o0);
            g g0 = (g)a.checkNotNull(this.f.remove(o0));
            ((Q3.b)g0.mediaSource).releaseSource(g0.caller);
            ((Q3.b)g0.mediaSource).removeEventListener(g0.eventListener);
        }
    }

    public final void p(int v, int v1, Handler handler0, Runnable runnable0) {
        a.checkArgument((handler0 == null ? 1 : 0) == (runnable0 == null ? 1 : 0));
        Handler handler1 = this.k;
        Object object0 = this.i.remove(v);
        this.i.add(v1, object0);
        if(handler1 != null) {
            handler1.obtainMessage(2, new p(v, v1, this.l(handler0, runnable0))).sendToTarget();
            return;
        }
        if(runnable0 != null && handler0 != null) {
            handler0.post(runnable0);
        }
    }

    @Override  // Q3.b
    public final void prepareSourceInternal(N n0) {
        __monitor_enter(this);
        try {
            this.h = n0;
            this.g = new Handler();
            this.k = new Handler(new k(this, 0));
            if(this.i.isEmpty()) {
                this.t();
            }
            else {
                this.t = ((k0)this.t).cloneAndInsert(0, this.i.size());
                this.i(0, this.i);
                this.r(null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void q(int v, int v1, Handler handler0, Runnable runnable0) {
        a.checkArgument((handler0 == null ? 1 : 0) == (runnable0 == null ? 1 : 0));
        Handler handler1 = this.k;
        Y.removeRange(this.i, v, v1);
        if(handler1 != null) {
            handler1.obtainMessage(1, new p(v, v1, this.l(handler0, runnable0))).sendToTarget();
            return;
        }
        if(runnable0 != null && handler0 != null) {
            handler0.post(runnable0);
        }
    }

    public final void r(n n0) {
        if(!this.r) {
            ((Handler)a.checkNotNull(this.k)).obtainMessage(4).sendToTarget();
            this.r = true;
        }
        if(n0 != null) {
            this.s.add(n0);
        }
    }

    @Override  // Q3.h
    public void releasePeriod(C c0) {
        o o0 = (o)a.checkNotNull(this.m.remove(c0));
        o0.mediaSource.releasePeriod(c0);
        o0.activeMediaPeriodIds.remove(((x)c0).id);
        if(!this.m.isEmpty()) {
            this.m();
        }
        this.o(o0);
    }

    @Override  // Q3.h
    public final void releaseSourceInternal() {
        __monitor_enter(this);
        try {
            super.releaseSourceInternal();
            this.l.clear();
            this.o.clear();
            this.n.clear();
            this.t = ((k0)this.t).cloneAndClear();
            Handler handler0 = this.k;
            if(handler0 != null) {
                handler0.removeCallbacksAndMessages(null);
                this.k = null;
            }
            this.r = false;
            this.s.clear();
            this.n(this.j);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public F removeMediaSource(int v) {
        F f0;
        __monitor_enter(this);
        try {
            f0 = this.getMediaSource(v);
            this.q(v, v + 1, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return f0;
    }

    public F removeMediaSource(int v, Handler handler0, Runnable runnable0) {
        F f0;
        __monitor_enter(this);
        try {
            f0 = this.getMediaSource(v);
            this.q(v, v + 1, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return f0;
    }

    public void removeMediaSourceRange(int v, int v1) {
        __monitor_enter(this);
        try {
            this.q(v, v1, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void removeMediaSourceRange(int v, int v1, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.q(v, v1, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void s(l0 l00, Handler handler0, Runnable runnable0) {
        a.checkArgument((handler0 == null ? 1 : 0) == (runnable0 == null ? 1 : 0));
        Handler handler1 = this.k;
        if(handler1 != null) {
            int v = this.getSize();
            l0 l01 = (k0)l00;
            if(((k0)l01).getLength() != v) {
                l01 = ((k0)((k0)l01).cloneAndClear()).cloneAndInsert(0, v);
            }
            handler1.obtainMessage(3, new p(0, l01, this.l(handler0, runnable0))).sendToTarget();
            return;
        }
        l0 l02 = (k0)l00;
        if(((k0)l02).getLength() > 0) {
            l02 = ((k0)l02).cloneAndClear();
        }
        this.t = l02;
        if(runnable0 != null && handler0 != null) {
            handler0.post(runnable0);
        }
    }

    public void setShuffleOrder(l0 l00) {
        __monitor_enter(this);
        try {
            this.s(l00, null, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void setShuffleOrder(l0 l00, Handler handler0, Runnable runnable0) {
        __monitor_enter(this);
        try {
            this.s(l00, handler0, runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void t() {
        this.r = false;
        HashSet hashSet0 = this.s;
        this.s = new HashSet();
        this.c(new l(this.l, this.t, this.p));
        ((Handler)a.checkNotNull(this.k)).obtainMessage(5, hashSet0).sendToTarget();
    }
}

