package com.kakao.adfit.common.volley;

import com.kakao.adfit.p.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

class i implements b {
    private final Map a;
    private final f b;
    private final com.kakao.adfit.common.volley.f c;
    private final com.kakao.adfit.common.volley.b d;
    private final BlockingQueue e;

    public i(com.kakao.adfit.common.volley.b b0, BlockingQueue blockingQueue0, f f0) {
        super();
        this.a = new HashMap();
        this.c = null;
        this.b = f0;
        this.d = b0;
        this.e = blockingQueue0;
    }

    @Override  // com.kakao.adfit.common.volley.e$b
    public void a(e e0) {
        __monitor_enter(this);
        try {
            String s = e0.e();
            List list0 = (List)this.a.remove(s);
            if(list0 != null && !list0.isEmpty()) {
                if(h.b) {
                    h.d("%d waiting requests for cacheKey=%s; resend to network", new Object[]{list0.size(), s});
                }
                e e1 = (e)list0.remove(0);
                this.a.put(s, list0);
                e1.a(this);
                com.kakao.adfit.common.volley.f f0 = this.c;
                if(f0 != null) {
                    f0.d(e1);
                }
                else if(this.d != null) {
                    BlockingQueue blockingQueue0 = this.e;
                    if(blockingQueue0 != null) {
                        try {
                            blockingQueue0.put(e1);
                        }
                        catch(InterruptedException interruptedException0) {
                            h.c("Couldn\'t add request to queue. %s", new Object[]{interruptedException0.toString()});
                            Thread.currentThread().interrupt();
                            this.d.b();
                        }
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.kakao.adfit.common.volley.e$b
    public void a(e e0, g g0) {
        List list0;
        if(g0.b != null && !g0.b.a()) {
            String s = e0.e();
            __monitor_enter(this);
            try {
                list0 = (List)this.a.remove(s);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            if(list0 != null) {
                if(h.b) {
                    h.d("Releasing %d waiting requests for cacheKey=%s.", new Object[]{list0.size(), s});
                }
                for(Object object0: list0) {
                    this.b.a(((e)object0), g0);
                }
            }
            return;
        }
        this.a(e0);
    }

    public boolean b(e e0) {
        String s;
        __monitor_enter(this);
        try {
            s = e0.e();
            if(this.a.containsKey(s)) {
                List list0 = (List)this.a.get(s);
                if(list0 == null) {
                    list0 = new ArrayList();
                }
                e0.a("waiting-for-response");
                list0.add(e0);
                this.a.put(s, list0);
                if(h.b) {
                    h.b("Request for cacheKey=%s is in flight, putting on hold.", new Object[]{s});
                }
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return true;
        try {
        label_13:
            this.a.put(s, null);
            e0.a(this);
            if(h.b) {
                h.b("new request, sending to network %s", new Object[]{s});
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    }
}

