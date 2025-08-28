package r4;

import N4.j;
import N4.m;
import android.app.PendingIntent.CanceledException;
import android.app.PendingIntent;
import android.content.BroadcastReceiver.PendingResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import java.lang.ref.SoftReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import z4.b;

public abstract class a extends BroadcastReceiver {
    public static SoftReference a;

    public a() {
        super();
    }

    public abstract int a(Context arg1, CloudMessage arg2);

    public void b(Bundle bundle0) {
    }

    public final int c(Context context0, Intent intent0) {
        j j0;
        if(intent0.getExtras() == null) {
            return 500;
        }
        CloudMessage cloudMessage0 = new CloudMessage(intent0);
        Integer integer0 = null;
        if(TextUtils.isEmpty(cloudMessage0.getMessageId())) {
            j0 = m.forResult(null);
        }
        else {
            Bundle bundle0 = new Bundle();
            bundle0.putString("google.message_id", cloudMessage0.getMessageId());
            Intent intent1 = cloudMessage0.b;
            if(intent1.hasExtra("google.product_id")) {
                integer0 = intent1.getIntExtra("google.product_id", 0);
            }
            if(integer0 != null) {
                bundle0.putInt("google.product_id", ((int)integer0));
            }
            bundle0.putBoolean("supports_message_handled", true);
            j0 = v.zzb(context0).zzc(2, bundle0);
        }
        int v = this.a(context0, cloudMessage0);
        try {
            m.await(j0, TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS);
        }
        catch(ExecutionException | InterruptedException | TimeoutException executionException0) {
            Log.w("CloudMessagingReceiver", "Message ack failed: " + executionException0.toString());
        }
        return v;
    }

    public final int d(Context context0, Intent intent0) {
        PendingIntent pendingIntent0 = (PendingIntent)intent0.getParcelableExtra("pending_intent");
        if(pendingIntent0 != null) {
            try {
                pendingIntent0.send();
            }
            catch(PendingIntent.CanceledException unused_ex) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle bundle0 = intent0.getExtras();
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        else {
            bundle0.remove("pending_intent");
        }
        String s = intent0.getAction();
        switch(s) {
            case 0: {
                Log.e("CloudMessagingReceiver", "Unknown notification action");
                return 500;
            }
            case 76262: {
                break;
            }
            default: {
                if(!s.equals("com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
                    Log.e("CloudMessagingReceiver", "Unknown notification action");
                    return 500;
                }
            }
        }
        this.b(bundle0);
        return -1;
    }

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        ExecutorService executorService0;
        if(intent0 == null) {
            return;
        }
        boolean z = this.isOrderedBroadcast();
        BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0 = this.goAsync();
        Class class0 = a.class;
        __monitor_enter(class0);
        try {
            executorService0 = a.a == null ? null : ((ExecutorService)a.a.get());
            if(executorService0 == null) {
                executorService0 = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new b("firebase-iid-executor")));
                a.a = new SoftReference(executorService0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        executorService0.execute(new k(this, intent0, context0, z, broadcastReceiver$PendingResult0));
    }
}

