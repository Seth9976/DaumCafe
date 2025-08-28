package com.google.firebase.iid;

import N4.m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import java.util.concurrent.ExecutionException;
import k6.o;
import k6.w;
import r4.a;

public final class FirebaseInstanceIdReceiver extends a {
    public FirebaseInstanceIdReceiver() {
        super();
    }

    @Override  // r4.a
    public final int a(Context context0, CloudMessage cloudMessage0) {
        try {
            return (int)(((Integer)m.await(new o(context0).process(cloudMessage0.getIntent()))));
        }
        catch(ExecutionException | InterruptedException executionException0) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", executionException0);
            return 500;
        }
    }

    @Override  // r4.a
    public final void b(Bundle bundle0) {
        Intent intent0 = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle0);
        if(w.shouldUploadScionMetrics(intent0)) {
            w.logNotificationDismiss(intent0);
        }
    }
}

