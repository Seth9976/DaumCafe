package x4;

import A4.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager.NameNotFoundException;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import u4.i0;
import u4.s;
import y4.m;

public final class a {
    public static final Object a;
    public static volatile a b;
    public ConcurrentHashMap zza;

    static {
        a.a = new Object();
    }

    public final boolean a(Context context0, String s, Intent intent0, ServiceConnection serviceConnection0, int v, Executor executor0) {
        ComponentName componentName0 = intent0.getComponent();
        if(componentName0 != null) {
            String s1 = componentName0.getPackageName();
            "com.google.android.gms".equals(s1);
            try {
                if((c.packageManager(context0).getApplicationInfo(s1, 0).flags & 0x200000) != 0) {
                    goto label_5;
                }
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
            }
            goto label_7;
        label_5:
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        }
    label_7:
        if(!(serviceConnection0 instanceof i0)) {
            ServiceConnection serviceConnection1 = (ServiceConnection)this.zza.putIfAbsent(serviceConnection0, serviceConnection0);
            if(serviceConnection1 != null && serviceConnection0 != serviceConnection1) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection0, s, intent0.getAction()));
            }
            try {
                if(!(!m.isAtLeastQ() || executor0 == null ? context0.bindService(intent0, serviceConnection0, v) : context0.bindService(intent0, v, executor0, serviceConnection0))) {
                    goto label_16;
                }
                return true;
            }
            catch(Throwable throwable0) {
                this.zza.remove(serviceConnection0, serviceConnection0);
                throw throwable0;
            }
        label_16:
            this.zza.remove(serviceConnection0, serviceConnection0);
            return false;
        }
        return !m.isAtLeastQ() || executor0 == null ? context0.bindService(intent0, serviceConnection0, v) : context0.bindService(intent0, v, executor0, serviceConnection0);
    }

    public boolean bindService(Context context0, Intent intent0, ServiceConnection serviceConnection0, int v) {
        return this.a(context0, context0.getClass().getName(), intent0, serviceConnection0, v, null);
    }

    public static a getInstance() {
        if(a.b == null) {
            Object object0 = a.a;
            __monitor_enter(object0);
            try {
                if(a.b == null) {
                    a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
                    a0.zza = new ConcurrentHashMap();
                    a.b = a0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        a a1 = a.b;
        s.checkNotNull(a1);
        return a1;
    }

    public void unbindService(Context context0, ServiceConnection serviceConnection0) {
        if(!(serviceConnection0 instanceof i0) && this.zza.containsKey(serviceConnection0)) {
            try {
                ServiceConnection serviceConnection1 = (ServiceConnection)this.zza.get(serviceConnection0);
                try {
                    context0.unbindService(serviceConnection1);
                }
                catch(IllegalArgumentException | IllegalStateException | NoSuchElementException unused_ex) {
                }
            }
            catch(Throwable throwable0) {
                this.zza.remove(serviceConnection0);
                throw throwable0;
            }
            this.zza.remove(serviceConnection0);
            return;
        }
        try {
            context0.unbindService(serviceConnection0);
        }
        catch(IllegalArgumentException | IllegalStateException | NoSuchElementException unused_ex) {
        }
    }

    public void unbindServiceSafe(Context context0, ServiceConnection serviceConnection0) {
        try {
            this.unbindService(context0, serviceConnection0);
        }
        catch(IllegalArgumentException unused_ex) {
        }
    }

    public final boolean zza(Context context0, String s, Intent intent0, ServiceConnection serviceConnection0, int v, Executor executor0) {
        return this.a(context0, s, intent0, serviceConnection0, v, executor0);
    }
}

