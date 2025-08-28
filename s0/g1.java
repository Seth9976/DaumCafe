package s0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.provider.Settings.Secure;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class g1 {
    public static final String ACTION_BIND_SIDE_CHANNEL = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    public static final String EXTRA_USE_SIDE_CHANNEL = "android.support.useSideChannel";
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MAX = 5;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_ALARMS = 4;
    public static final int INTERRUPTION_FILTER_ALL = 1;
    public static final int INTERRUPTION_FILTER_NONE = 3;
    public static final int INTERRUPTION_FILTER_PRIORITY = 2;
    public static final int INTERRUPTION_FILTER_UNKNOWN;
    public final Context a;
    public final NotificationManager b;
    public static final Object c;
    public static String d;
    public static HashSet e;
    public static final Object f;
    public static e1 g;

    static {
        g1.c = new Object();
        g1.e = new HashSet();
        g1.f = new Object();
    }

    public g1(Context context0) {
        super();
        this.a = context0;
        this.b = (NotificationManager)context0.getSystemService("notification");
    }

    public boolean areNotificationsEnabled() {
        return V0.a(this.b);
    }

    public boolean canUseFullScreenIntent() {
        int v = Build.VERSION.SDK_INT;
        if(v < 29) {
            return true;
        }
        return v >= 34 ? Z0.a(this.b) : this.a.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0;
    }

    public void cancel(int v) {
        this.cancel(null, v);
    }

    public void cancel(String s, int v) {
        this.b.cancel(s, v);
    }

    public void cancelAll() {
        this.b.cancelAll();
    }

    public void createNotificationChannel(NotificationChannel notificationChannel0) {
        W0.a(this.b, notificationChannel0);
    }

    public void createNotificationChannel(J j0) {
        this.createNotificationChannel(j0.a());
    }

    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup0) {
        W0.b(this.b, notificationChannelGroup0);
    }

    public void createNotificationChannelGroup(N n0) {
        NotificationChannelGroup notificationChannelGroup0 = K.a(n0.a, n0.b);
        L.c(notificationChannelGroup0, n0.c);
        this.createNotificationChannelGroup(notificationChannelGroup0);
    }

    public void createNotificationChannelGroups(List list0) {
        W0.c(this.b, list0);
    }

    public void createNotificationChannelGroupsCompat(List list0) {
        if(!list0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList(list0.size());
            for(Object object0: list0) {
                NotificationChannelGroup notificationChannelGroup0 = K.a(((N)object0).a, ((N)object0).b);
                L.c(notificationChannelGroup0, ((N)object0).c);
                arrayList0.add(notificationChannelGroup0);
            }
            W0.c(this.b, arrayList0);
        }
    }

    public void createNotificationChannels(List list0) {
        W0.d(this.b, list0);
    }

    public void createNotificationChannelsCompat(List list0) {
        if(!list0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList(list0.size());
            for(Object object0: list0) {
                arrayList0.add(((J)object0).a());
            }
            W0.d(this.b, arrayList0);
        }
    }

    public void deleteNotificationChannel(String s) {
        W0.e(this.b, s);
    }

    public void deleteNotificationChannelGroup(String s) {
        W0.f(this.b, s);
    }

    public void deleteUnlistedNotificationChannels(Collection collection0) {
        NotificationManager notificationManager0 = this.b;
        for(Object object0: W0.k(notificationManager0)) {
            NotificationChannel notificationChannel0 = (NotificationChannel)object0;
            if(!collection0.contains(W0.g(notificationChannel0)) && (Build.VERSION.SDK_INT < 30 || !collection0.contains(Y0.b(notificationChannel0)))) {
                W0.e(notificationManager0, W0.g(notificationChannel0));
            }
        }
    }

    public static g1 from(Context context0) {
        return new g1(context0);
    }

    public List getActiveNotifications() {
        return U0.a(this.b);
    }

    public int getCurrentInterruptionFilter() {
        return U0.b(this.b);
    }

    public static Set getEnabledListenerPackages(Context context0) {
        String s = Settings.Secure.getString(context0.getContentResolver(), "enabled_notification_listeners");
        Object object0 = g1.c;
        __monitor_enter(object0);
        try {
            if(s != null && !s.equals(g1.d)) {
                String[] arr_s = s.split(":", -1);
                HashSet hashSet0 = new HashSet(arr_s.length);
                for(int v = 0; v < arr_s.length; ++v) {
                    ComponentName componentName0 = ComponentName.unflattenFromString(arr_s[v]);
                    if(componentName0 != null) {
                        hashSet0.add(componentName0.getPackageName());
                    }
                }
                g1.e = hashSet0;
                g1.d = s;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return g1.e;
    }

    public int getImportance() {
        return V0.b(this.b);
    }

    public NotificationChannel getNotificationChannel(String s) {
        return W0.i(this.b, s);
    }

    public NotificationChannel getNotificationChannel(String s, String s1) {
        return Build.VERSION.SDK_INT < 30 ? this.getNotificationChannel(s) : Y0.a(this.b, s, s1);
    }

    public J getNotificationChannelCompat(String s) {
        NotificationChannel notificationChannel0 = this.getNotificationChannel(s);
        return notificationChannel0 == null ? null : new J(notificationChannel0);
    }

    public J getNotificationChannelCompat(String s, String s1) {
        NotificationChannel notificationChannel0 = this.getNotificationChannel(s, s1);
        return notificationChannel0 == null ? null : new J(notificationChannel0);
    }

    public NotificationChannelGroup getNotificationChannelGroup(String s) {
        return X0.a(this.b, s);
    }

    public N getNotificationChannelGroupCompat(String s) {
        NotificationChannelGroup notificationChannelGroup0 = this.getNotificationChannelGroup(s);
        return notificationChannelGroup0 == null ? null : new N(notificationChannelGroup0);
    }

    public List getNotificationChannelGroups() {
        return W0.j(this.b);
    }

    public List getNotificationChannelGroupsCompat() {
        List list0 = this.getNotificationChannelGroups();
        if(!list0.isEmpty()) {
            Collections.emptyList();
            List list1 = new ArrayList(list0.size());
            for(Object object0: list0) {
                ((ArrayList)list1).add(new N(((NotificationChannelGroup)object0)));
            }
            return list1;
        }
        return Collections.emptyList();
    }

    public List getNotificationChannels() {
        return W0.k(this.b);
    }

    public List getNotificationChannelsCompat() {
        List list0 = this.getNotificationChannels();
        if(!list0.isEmpty()) {
            List list1 = new ArrayList(list0.size());
            for(Object object0: list0) {
                ((ArrayList)list1).add(new J(((NotificationChannel)object0)));
            }
            return list1;
        }
        return Collections.emptyList();
    }

    public void notify(int v, Notification notification0) {
        this.notify(null, v, notification0);
    }

    public void notify(String s, int v, Notification notification0) {
        Bundle bundle0 = J0.getExtras(notification0);
        NotificationManager notificationManager0 = this.b;
        if(bundle0 != null && bundle0.getBoolean("android.support.useSideChannel")) {
            b1 b10 = new b1(this.a.getPackageName(), v, s, notification0);
            Object object0 = g1.f;
            __monitor_enter(object0);
            try {
                if(g1.g == null) {
                    g1.g = new e1(this.a.getApplicationContext());
                }
                g1.g.queueTask(b10);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            notificationManager0.cancel(s, v);
            return;
        }
        notificationManager0.notify(s, v, notification0);
    }

    public void notify(List list0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            a1 a10 = (a1)list0.get(v1);
            this.notify(a10.a, a10.b, a10.c);
        }
    }
}

