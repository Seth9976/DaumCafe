package r4;

import D0.c;
import F4.d;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzs;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import u4.s;
import x4.a;

public final class r implements ServiceConnection {
    public int b;
    public final Messenger c;
    public c d;
    public final ArrayDeque e;
    public final SparseArray f;
    public final v g;

    public r(v v0) {
        super();
        this.g = v0;
        this.b = 0;
        this.c = new Messenger(new d(Looper.getMainLooper(), new p(this)));
        this.e = new ArrayDeque();
        this.f = new SparseArray();
    }

    public final void a(int v, String s) {
        __monitor_enter(this);
        try {
            this.b(v, s, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b(int v, String s, SecurityException securityException0) {
        __monitor_enter(this);
        try {
            if(Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: " + s);
            }
            int v1 = this.b;
            if(v1 == 0) {
                throw new IllegalStateException();
            }
            switch(v1) {
                case 1: 
                case 2: {
                    goto label_9;
                }
                case 3: {
                    goto label_28;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return;
        try {
        label_9:
            if(Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.b = 4;
            a.getInstance().unbindService(this.g.a, this);
            zzs zzs0 = new zzs(v, s, securityException0);
            for(Object object0: this.e) {
                ((u)object0).c(zzs0);
            }
            this.e.clear();
            for(int v2 = 0; v2 < this.f.size(); ++v2) {
                ((u)this.f.valueAt(v2)).c(zzs0);
            }
            this.f.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return;
        try {
        label_28:
            this.b = 4;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void c() {
        __monitor_enter(this);
        try {
            if(this.b == 2 && this.e.isEmpty() && this.f.size() == 0) {
                if(Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.b = 3;
                a.getInstance().unbindService(this.g.a, this);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return;
    label_12:
        __monitor_exit(this);
    }

    public final boolean d(u u0) {
        __monitor_enter(this);
        try {
            switch(this.b) {
                case 0: {
                    goto label_4;
                }
                case 1: {
                    goto label_21;
                }
                case 2: {
                    goto label_24;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
        try {
        label_4:
            this.e.add(u0);
            s.checkState(this.b == 0);
            if(Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.b = 1;
            Intent intent0 = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent0.setPackage("com.google.android.gms");
            try {
                if(a.getInstance().bindService(this.g.a, intent0, this, 1)) {
                    goto label_17;
                }
                else {
                    this.a(0, "Unable to bind to service");
                }
            }
            catch(SecurityException securityException0) {
                this.b(0, "Unable to bind to service", securityException0);
            }
            goto label_19;
        label_17:
            n n0 = new n(this);
            this.g.b.schedule(n0, 30L, TimeUnit.SECONDS);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_19:
        __monitor_exit(this);
        return true;
        try {
        label_21:
            this.e.add(u0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return true;
        try {
        label_24:
            this.e.add(u0);
            m m0 = new m(this);
            this.g.b.execute(m0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return true;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        if(Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        l l0 = new l(this, iBinder0);
        this.g.b.execute(l0);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        if(Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        o o0 = new o(this);
        this.g.b.execute(o0);
    }
}

