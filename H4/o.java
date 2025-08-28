package h4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.kakao.keditor.widget.extention.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class o extends BroadcastReceiver {
    public final Handler a;
    public final ArrayList b;
    public static o c;

    public o() {
        super();
        this.a = new Handler(Looper.getMainLooper());
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList0 = this.b;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            if(((p)((WeakReference)arrayList0.get(v)).get()) == null) {
                arrayList0.remove(v);
            }
        }
    }

    public static o getInstance(Context context0) {
        Class class0 = o.class;
        __monitor_enter(class0);
        try {
            if(o.c == null) {
                o.c = new o();
                IntentFilter intentFilter0 = new IntentFilter();
                intentFilter0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context0.registerReceiver(o.c, intentFilter0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return o.c;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        __monitor_enter(this);
        try {
            if(!this.isInitialStickyBroadcast()) {
                this.a();
                int v = 0;
                while(true) {
                    if(v >= this.b.size()) {
                        goto label_13;
                    }
                    p p0 = (p)((WeakReference)this.b.get(v)).get();
                    if(p0 != null) {
                        p0.b();
                    }
                    ++v;
                }
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        return;
    label_15:
        __monitor_exit(this);
    }

    public void register(p p0) {
        __monitor_enter(this);
        try {
            this.a();
            WeakReference weakReference0 = new WeakReference(p0);
            this.b.add(weakReference0);
            a a0 = new a(3, this, p0);
            this.a.post(a0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

