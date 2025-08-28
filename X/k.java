package x;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import g.f;
import java.util.ArrayList;
import java.util.List;

public abstract class k {
    public final f a;
    public final ComponentName b;
    public final Context c;

    public k(f f0, ComponentName componentName0, Context context0) {
        super();
        this.a = f0;
        this.b = componentName0;
        this.c = context0;
    }

    public final r a(c c0, PendingIntent pendingIntent0) {
        j j0 = new j(c0);
        f f0 = this.a;
        try {
            if(pendingIntent0 != null) {
                Bundle bundle0 = new Bundle();
                bundle0.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent0);
                return f0.newSessionWithExtras(j0, bundle0) ? new r(f0, j0, this.b, pendingIntent0) : null;
            }
            return f0.newSession(j0) ? new r(f0, j0, this.b, null) : null;
        }
        catch(RemoteException unused_ex) {
            return null;
        }
    }

    public r attachSession(q q0) {
        return this.a(q0.a, q0.b);
    }

    public static boolean bindCustomTabsService(Context context0, String s, o o0) {
        o0.setApplicationContext(context0.getApplicationContext());
        Intent intent0 = new Intent("android.support.customtabs.action.CustomTabsService");
        if(!TextUtils.isEmpty(s)) {
            intent0.setPackage(s);
        }
        return context0.bindService(intent0, o0, 33);
    }

    public static boolean bindCustomTabsServicePreservePriority(Context context0, String s, o o0) {
        o0.setApplicationContext(context0.getApplicationContext());
        Intent intent0 = new Intent("android.support.customtabs.action.CustomTabsService");
        if(!TextUtils.isEmpty(s)) {
            intent0.setPackage(s);
        }
        return context0.bindService(intent0, o0, 1);
    }

    public static boolean connectAndInitialize(Context context0, String s) {
        if(s == null) {
            return false;
        }
        Context context1 = context0.getApplicationContext();
        d d0 = new d(context1);
        try {
            return k.bindCustomTabsService(context1, s, d0);
        }
        catch(SecurityException unused_ex) {
            return false;
        }
    }

    public Bundle extraCommand(String s, Bundle bundle0) {
        try {
            return this.a.extraCommand(s, bundle0);
        }
        catch(RemoteException unused_ex) {
            return null;
        }
    }

    public static String getPackageName(Context context0, List list0) {
        return k.getPackageName(context0, list0, false);
    }

    public static String getPackageName(Context context0, List list0, boolean z) {
        PackageManager packageManager0 = context0.getPackageManager();
        List list1 = list0 == null ? new ArrayList() : list0;
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if(!z) {
            ResolveInfo resolveInfo0 = packageManager0.resolveActivity(intent0, 0);
            if(resolveInfo0 != null) {
                String s = resolveInfo0.activityInfo.packageName;
                ArrayList arrayList0 = new ArrayList(list1.size() + 1);
                arrayList0.add(s);
                if(list0 != null) {
                    arrayList0.addAll(list0);
                }
                list1 = arrayList0;
            }
        }
        Intent intent1 = new Intent("android.support.customtabs.action.CustomTabsService");
        for(Object object0: list1) {
            String s1 = (String)object0;
            intent1.setPackage(s1);
            if(packageManager0.resolveService(intent1, 0) != null) {
                return s1;
            }
            if(false) {
                break;
            }
        }
        if(Build.VERSION.SDK_INT >= 30) {
            Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        }
        return null;
    }

    public static q newPendingSession(Context context0, c c0, int v) {
        return new q(c0, PendingIntent.getActivity(context0, v, new Intent(), 0x4000000));
    }

    public r newSession(c c0) {
        return this.a(c0, null);
    }

    public r newSession(c c0, int v) {
        Intent intent0 = new Intent();
        return this.a(c0, PendingIntent.getActivity(this.c, v, intent0, 0x4000000));
    }

    public boolean warmup(long v) {
        try {
            return this.a.warmup(v);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }
}

