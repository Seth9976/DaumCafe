package r4;

import F4.a;
import N4.j;
import N4.k;
import N4.m;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.z0;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.zze;
import java.io.IOException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class b {
    public final z0 a;
    public final Context b;
    public final w c;
    public final ScheduledThreadPoolExecutor d;
    public final Messenger e;
    public Messenger f;
    public zze g;
    public static int h;
    public static PendingIntent i;
    public static final z j;
    public static final Pattern k;

    static {
        b.j = z.zza;
        b.k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    }

    public b(Context context0) {
        super();
        this.a = new z0();
        this.b = context0;
        this.c = new w(context0);
        this.e = new Messenger(new g(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor0.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor0.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor0;
    }

    public final j a(Bundle bundle0) {
        __monitor_enter(b.class);
        int v = b.h;
        b.h = v + 1;
        String s = Integer.toString(v);
        __monitor_exit(b.class);
        k k0 = new k();
        z0 z00 = this.a;
        __monitor_enter(z00);
        try {
            this.a.put(s, k0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z00);
            throw throwable0;
        }
        __monitor_exit(z00);
        Intent intent0 = new Intent();
        intent0.setPackage("com.google.android.gms");
        if(this.c.zzb() == 2) {
            intent0.setAction("com.google.iid.TOKEN_REQUEST");
        }
        else {
            intent0.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent0.putExtras(bundle0);
        Context context0 = this.b;
        Class class0 = b.class;
        __monitor_enter(class0);
        try {
            if(b.i == null) {
                Intent intent1 = new Intent();
                intent1.setPackage("com.google.example.invalidpackage");
                b.i = PendingIntent.getBroadcast(context0, 0, intent1, a.zza);
            }
            intent0.putExtra("app", b.i);
        }
        catch(Throwable throwable1) {
            __monitor_exit(class0);
            throw throwable1;
        }
        __monitor_exit(class0);
        intent0.putExtra("kid", "|ID|" + s + "|");
        if(Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending " + intent0.getExtras());
        }
        intent0.putExtra("google.messenger", this.e);
        if(this.f == null && this.g == null) {
        label_49:
            if(this.c.zzb() == 2) {
                this.b.sendBroadcast(intent0);
            }
            else {
                this.b.startService(intent0);
            }
        }
        else {
            Message message0 = Message.obtain();
            message0.obj = intent0;
            try {
                Messenger messenger0 = this.f;
                if(messenger0 == null) {
                    this.g.zzb(message0);
                }
                else {
                    messenger0.send(message0);
                }
            }
            catch(RemoteException unused_ex) {
                if(Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                goto label_49;
            }
        }
        e e0 = new e(k0);
        f f0 = new f(this, s, this.d.schedule(e0, 30L, TimeUnit.SECONDS));
        k0.getTask().addOnCompleteListener(b.j, f0);
        return k0.getTask();
    }

    public final void b(Bundle bundle0, String s) {
        k k0;
        z0 z00 = this.a;
        __monitor_enter(z00);
        try {
            k0 = (k)this.a.remove(s);
            if(k0 == null) {
                Log.w("Rpc", "Missing callback for " + s);
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(z00);
            throw throwable0;
        }
    label_5:
        __monitor_exit(z00);
        return;
        try {
        label_7:
            k0.setResult(bundle0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z00);
            throw throwable0;
        }
        __monitor_exit(z00);
    }

    public j messageHandled(CloudMessage cloudMessage0) {
        if(this.c.zza() >= 233700000) {
            Bundle bundle0 = new Bundle();
            bundle0.putString("google.message_id", cloudMessage0.getMessageId());
            Integer integer0 = cloudMessage0.b.hasExtra("google.product_id") ? cloudMessage0.b.getIntExtra("google.product_id", 0) : null;
            if(integer0 != null) {
                bundle0.putInt("google.product_id", ((int)integer0));
            }
            return v.zzb(this.b).zzc(3, bundle0);
        }
        return m.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public j send(Bundle bundle0) {
        w w0 = this.c;
        int v = w0.zza();
        z z0 = b.j;
        if(v < 12000000) {
            return w0.zzb() == 0 ? m.forException(new IOException("MISSING_INSTANCEID_SERVICE")) : this.a(bundle0).continueWithTask(z0, new A(this, bundle0));
        }
        return v.zzb(this.b).zzd(1, bundle0).continueWith(z0, d.zza);
    }
}

