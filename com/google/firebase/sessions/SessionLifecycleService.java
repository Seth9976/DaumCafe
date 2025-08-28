package com.google.firebase.sessions;

import A6.a;
import android.app.Service;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001B\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u000B\u0010\u0003R\u001A\u0010\u0011\u001A\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", "Lkotlin/L;", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "Landroid/os/HandlerThread;", "b", "Landroid/os/HandlerThread;", "getHandlerThread$com_google_firebase_firebase_sessions", "()Landroid/os/HandlerThread;", "handlerThread", "Companion", "com/google/firebase/sessions/O", "com/google/firebase/sessions/P", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class SessionLifecycleService extends Service {
    public static final int BACKGROUNDED = 2;
    public static final String CLIENT_CALLBACK_MESSENGER = "ClientCallbackMessenger";
    public static final O Companion = null;
    public static final int FOREGROUNDED = 1;
    public static final int SESSION_UPDATED = 3;
    public static final String SESSION_UPDATE_EXTRA = "SessionUpdateExtra";
    public static final String TAG = "SessionLifecycleService";
    public final HandlerThread b;
    public P c;
    public Messenger d;

    static {
        SessionLifecycleService.Companion = new O(null);
    }

    public SessionLifecycleService() {
        super();
        this.b = new HandlerThread("FirebaseSessions_HandlerThread");
    }

    public final HandlerThread getHandlerThread$com_google_firebase_firebase_sessions() {
        return this.b;
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        if(intent0 == null) {
            Log.d("SessionLifecycleService", "Service bound with null intent. Ignoring.");
            return null;
        }
        Log.d("SessionLifecycleService", "Service bound to new client on process " + intent0.getAction());
        Messenger messenger0 = Build.VERSION.SDK_INT < 33 ? ((Messenger)intent0.getParcelableExtra("ClientCallbackMessenger")) : ((Messenger)a.u(intent0));
        if(messenger0 != null) {
            Message message0 = Message.obtain(null, 4, 0, 0);
            message0.replyTo = messenger0;
            P p0 = this.c;
            if(p0 != null) {
                p0.sendMessage(message0);
            }
        }
        return this.d == null ? null : this.d.getBinder();
    }

    @Override  // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.b.start();
        Looper looper0 = this.b.getLooper();
        A.checkNotNullExpressionValue(looper0, "handlerThread.looper");
        this.c = new P(looper0);
        this.d = new Messenger(this.c);
    }

    @Override  // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.b.quit();
    }
}

