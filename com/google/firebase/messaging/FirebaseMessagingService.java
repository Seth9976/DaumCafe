package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k6.C;
import k6.k;
import k6.m;
import k6.w;
import k6.y;
import r4.b;

public class FirebaseMessagingService extends m {
    public static final String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    public b g;
    public static final ArrayDeque h;

    static {
        FirebaseMessagingService.h = new ArrayDeque(10);
    }

    public FirebaseMessagingService() {
        super();
    }

    @Override  // k6.m
    public final Intent b(Intent intent0) {
        return (Intent)C.a().d.poll();
    }

    @Override  // k6.m
    public void handleIntent(Intent intent0) {
        String s = intent0.getAction();
        if(!"com.google.android.c2dm.intent.RECEIVE".equals(s) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(s)) {
            if("com.google.firebase.messaging.NEW_TOKEN".equals(s)) {
                this.onNewToken(intent0.getStringExtra("token"));
                return;
            }
            Log.d("FirebaseMessaging", "Unknown intent action: " + intent0.getAction());
            return;
        }
        String s1 = intent0.getStringExtra("google.message_id");
        if(TextUtils.isEmpty(s1)) {
        label_17:
            String s2 = intent0.getStringExtra("message_type");
            if(s2 == null) {
                s2 = "gcm";
            }
            switch(s2) {
                case "deleted_messages": {
                    break;
                }
                case "gcm": {
                    w.logNotificationReceived(intent0);
                    Bundle bundle0 = intent0.getExtras();
                    if(bundle0 == null) {
                        bundle0 = new Bundle();
                    }
                    bundle0.remove("androidx.content.wakelockid");
                    if(y.isNotification(bundle0)) {
                        y y0 = new y(bundle0);
                        ExecutorService executorService0 = Executors.newSingleThreadExecutor(new z4.b("Firebase-Messaging-Network-Io"));
                        k k0 = new k(this, y0, executorService0);
                        try {
                            if(k0.a()) {
                                goto label_38;
                            }
                            else {
                                goto label_40;
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            executorService0.shutdown();
                            throw throwable0;
                        }
                    label_38:
                        executorService0.shutdown();
                        break;
                    label_40:
                        executorService0.shutdown();
                        if(w.shouldUploadScionMetrics(intent0)) {
                            w.logNotificationForeground(intent0);
                        }
                    }
                    this.onMessageReceived(new RemoteMessage(bundle0));
                    break;
                }
                case "send_error": {
                    String s3 = intent0.getStringExtra("google.message_id");
                    if(s3 == null) {
                        s3 = intent0.getStringExtra("message_id");
                    }
                    this.onSendError(s3, new SendException(intent0.getStringExtra("error")));
                    break;
                }
                case "send_event": {
                    this.onMessageSent(intent0.getStringExtra("google.message_id"));
                    break;
                }
                default: {
                    Log.w("FirebaseMessaging", "Received message with unknown type: " + s2);
                }
            }
        }
        else {
            ArrayDeque arrayDeque0 = FirebaseMessagingService.h;
            if(!arrayDeque0.contains(s1)) {
                if(arrayDeque0.size() >= 10) {
                    arrayDeque0.remove();
                }
                arrayDeque0.add(s1);
                goto label_17;
            }
            else if(Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received duplicate message: " + s1);
            }
        }
        if(this.g == null) {
            this.g = new b(this.getApplicationContext());
        }
        this.g.messageHandled(new CloudMessage(intent0));
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(RemoteMessage remoteMessage0) {
    }

    public void onMessageSent(String s) {
    }

    public void onNewToken(String s) {
    }

    public void onSendError(String s, Exception exception0) {
    }
}

