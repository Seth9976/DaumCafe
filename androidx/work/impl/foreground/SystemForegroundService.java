package androidx.work.impl.foreground;

import V1.b;
import V1.c;
import V1.d;
import V1.e;
import V1.f;
import V1.g;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.L;
import androidx.work.z;
import java.util.UUID;

public class SystemForegroundService extends L implements c {
    public Handler c;
    public boolean d;
    public d e;
    public NotificationManager f;
    public static final String g;
    public static SystemForegroundService h;

    static {
        SystemForegroundService.g = z.tagWithPrefix("SystemFgService");
        SystemForegroundService.h = null;
    }

    public SystemForegroundService() {
        super();
    }

    public final void a() {
        this.c = new Handler(Looper.getMainLooper());
        this.f = (NotificationManager)this.getApplicationContext().getSystemService("notification");
        d d0 = new d(this.getApplicationContext());
        this.e = d0;
        if(d0.j != null) {
            z.get().error(d.k, "A callback already exists.");
            return;
        }
        d0.j = this;
    }

    @Override  // V1.c
    public void cancelNotification(int v) {
        this.c.post(new g(this, v));
    }

    public static SystemForegroundService getInstance() {
        return SystemForegroundService.h;
    }

    @Override  // V1.c
    public void notify(int v, Notification notification0) {
        this.c.post(new f(this, v, notification0));
    }

    @Override  // androidx.lifecycle.L
    public void onCreate() {
        super.onCreate();
        SystemForegroundService.h = this;
        this.a();
    }

    @Override  // androidx.lifecycle.L
    public void onDestroy() {
        super.onDestroy();
        this.e.b();
    }

    @Override  // androidx.lifecycle.L
    public int onStartCommand(Intent intent0, int v, int v1) {
        super.onStartCommand(intent0, v, v1);
        if(this.d) {
            z.get().info(SystemForegroundService.g, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.e.b();
            this.a();
            this.d = false;
        }
        if(intent0 != null) {
            d d0 = this.e;
            d0.getClass();
            String s = intent0.getAction();
            String s1 = d.k;
            if("ACTION_START_FOREGROUND".equals(s)) {
                z.get().info(s1, "Started foreground service " + intent0);
                b b0 = new b(d0, intent0.getStringExtra("KEY_WORKSPEC_ID"));
                ((X1.d)d0.c).executeOnTaskThread(b0);
                d0.a(intent0);
                return 3;
            }
            if("ACTION_NOTIFY".equals(s)) {
                d0.a(intent0);
                return 3;
            }
            if("ACTION_CANCEL_WORK".equals(s)) {
                z.get().info(s1, "Stopping foreground work for " + intent0);
                String s2 = intent0.getStringExtra("KEY_WORKSPEC_ID");
                if(s2 != null && !TextUtils.isEmpty(s2)) {
                    UUID uUID0 = UUID.fromString(s2);
                    d0.b.cancelWorkById(uUID0);
                    return 3;
                }
            }
            else if("ACTION_STOP_FOREGROUND".equals(s)) {
                z.get().info(s1, "Stopping foreground service");
                SystemForegroundService systemForegroundService0 = d0.j;
                if(systemForegroundService0 != null) {
                    systemForegroundService0.stop();
                }
            }
        }
        return 3;
    }

    @Override  // V1.c
    public void startForeground(int v, int v1, Notification notification0) {
        this.c.post(new e(this, v, notification0, v1));
    }

    @Override  // V1.c
    public void stop() {
        this.d = true;
        z.get().debug(SystemForegroundService.g, "All commands completed.");
        this.stopForeground(true);
        SystemForegroundService.h = null;
        this.stopSelf();
    }
}

