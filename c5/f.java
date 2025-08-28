package C5;

import A5.i;
import D5.b;
import D5.e;
import G5.q;
import J4.c;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.H0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import u4.s;

public final class f implements d {
    public final c a;
    public final ConcurrentHashMap b;
    public static volatile f c;

    public f(c c0) {
        super();
        s.checkNotNull(c0);
        this.a = c0;
        this.b = new ConcurrentHashMap();
    }

    // 去混淆评级： 低(20)
    public final boolean a(String s) {
        return !s.isEmpty() && (this.b.containsKey(s) && this.b.get(s) != null);
    }

    @Override  // C5.d
    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
        if(s1 != null && !b.zza(s1, bundle0)) {
            return;
        }
        this.a.clearConditionalUserProperty(s, s1, bundle0);
    }

    @Override  // C5.d
    public List getConditionalUserProperties(String s, String s1) {
        List list0 = new ArrayList();
        for(Object object0: this.a.getConditionalUserProperties(s, s1)) {
            ((ArrayList)list0).add(b.zza(((Bundle)object0)));
        }
        return list0;
    }

    public static d getInstance() {
        return f.getInstance(i.getInstance());
    }

    public static d getInstance(i i0) {
        return (d)i0.get(d.class);
    }

    public static d getInstance(i i0, Context context0, Z5.d d0) {
        s.checkNotNull(i0);
        s.checkNotNull(context0);
        s.checkNotNull(d0);
        s.checkNotNull(context0.getApplicationContext());
        if(f.c == null) {
            Class class0 = f.class;
            __monitor_enter(class0);
            try {
                if(f.c == null) {
                    Bundle bundle0 = new Bundle(1);
                    if(i0.isDefaultApp()) {
                        ((q)d0).subscribe(A5.b.class, g.zza, h.zza);
                        bundle0.putBoolean("dataCollectionDefaultEnabled", i0.isDataCollectionDefaultEnabled());
                    }
                    f.c = new f(H0.zza(context0, null, null, null, bundle0).zzb());
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return f.c;
    }

    @Override  // C5.d
    public int getMaxUserProperties(String s) {
        return this.a.getMaxUserProperties(s);
    }

    @Override  // C5.d
    public Map getUserProperties(boolean z) {
        return this.a.getUserProperties(null, null, z);
    }

    @Override  // C5.d
    public void logEvent(String s, String s1, Bundle bundle0) {
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        if(!b.zzf(s)) {
            return;
        }
        if(!b.zza(s1, bundle0)) {
            return;
        }
        if(!b.zzb(s, s1, bundle0)) {
            return;
        }
        b.zza(s, s1, bundle0);
        this.a.logEvent(s, s1, bundle0);
    }

    @Override  // C5.d
    public a registerAnalyticsConnectorListener(String s, C5.b b0) {
        e e0;
        s.checkNotNull(b0);
        if(!b.zzf(s)) {
            return null;
        }
        if(this.a(s)) {
            return null;
        }
        c c0 = this.a;
        if("fiam".equals(s)) {
            e0 = new e(c0, b0);
        }
        else if("clx".equals(s)) {
            e0 = new D5.g(c0, b0);
        }
        else {
            e0 = null;
        }
        if(e0 != null) {
            this.b.put(s, e0);
            return new C5.e(this, s);
        }
        return null;
    }

    @Override  // C5.d
    public void setConditionalUserProperty(C5.c c0) {
        if(!b.zzb(c0)) {
            return;
        }
        Bundle bundle0 = b.zza(c0);
        this.a.setConditionalUserProperty(bundle0);
    }

    @Override  // C5.d
    public void setUserProperty(String s, String s1, Object object0) {
        if(!b.zzf(s)) {
            return;
        }
        if(!b.zza(s, s1)) {
            return;
        }
        this.a.setUserProperty(s, s1, object0);
    }
}

