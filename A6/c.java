package a6;

import A5.d;
import A5.i;
import F5.a;
import G5.p;
import G5.x;
import N4.j;
import N4.m;
import android.content.Context;
import androidx.core.os.w;
import com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat;
import java.util.Set;
import java.util.concurrent.Executor;

public final class c implements f, g {
    public final d a;
    public final Context b;
    public final c6.c c;
    public final Set d;
    public final Executor e;

    public c(Context context0, String s, Set set0, c6.c c0, Executor executor0) {
        d d0 = new d(context0, s);
        super();
        this.a = d0;
        this.d = set0;
        this.e = executor0;
        this.c = c0;
        this.b = context0;
    }

    public static G5.c component() {
        x x0 = x.qualified(a.class, Executor.class);
        return G5.c.builder(c.class, new Class[]{f.class, g.class}).add(p.required(Context.class)).add(p.required(i.class)).add(p.setOf(a6.d.class)).add(p.requiredProvider(n6.i.class)).add(p.required(x0)).factory(new G5.a(x0, 2)).build();
    }

    @Override  // a6.g
    public HeartBeatInfo.HeartBeat getHeartBeatCode(String s) {
        __monitor_enter(this);
        try {
            h h0 = (h)this.a.get();
            __monitor_enter(h0);
            try {
                boolean z = h0.g(System.currentTimeMillis());
            }
            catch(Throwable throwable1) {
                __monitor_exit(h0);
                throw throwable1;
            }
            __monitor_exit(h0);
            if(z) {
                __monitor_enter(h0);
                try {
                    String s1 = h0.d(System.currentTimeMillis());
                    h0.a.edit().putString("last-used-date", s1).commit();
                    h0.f(s1);
                }
                catch(Throwable throwable2) {
                    __monitor_exit(h0);
                    throw throwable2;
                }
                __monitor_exit(h0);
                goto label_23;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_23:
        __monitor_exit(this);
        return HeartBeatInfo.HeartBeat.GLOBAL;
    label_25:
        __monitor_exit(this);
        return HeartBeatInfo.HeartBeat.NONE;
    }

    @Override  // a6.f
    public j getHeartBeatsHeader() {
        if(!w.isUserUnlocked(this.b)) {
            return m.forResult("");
        }
        b b0 = new b(this, 0);
        return m.call(this.e, b0);
    }

    public j registerHeartBeat() {
        if(this.d.size() <= 0) {
            return m.forResult(null);
        }
        if(!w.isUserUnlocked(this.b)) {
            return m.forResult(null);
        }
        b b0 = new b(this, 1);
        return m.call(this.e, b0);
    }
}

