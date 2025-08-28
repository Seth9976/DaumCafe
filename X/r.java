package x;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.RemoteViews;
import g.b;
import g.f;
import java.util.List;

public final class r {
    public final Object a;
    public final f b;
    public final b c;
    public final ComponentName d;
    public final PendingIntent e;

    public r(f f0, b b0, ComponentName componentName0, PendingIntent pendingIntent0) {
        super();
        this.a = new Object();
        this.b = f0;
        this.c = b0;
        this.d = componentName0;
        this.e = pendingIntent0;
    }

    public final Bundle a(Bundle bundle0) {
        Bundle bundle1 = new Bundle();
        if(bundle0 != null) {
            bundle1.putAll(bundle0);
        }
        PendingIntent pendingIntent0 = this.e;
        if(pendingIntent0 != null) {
            bundle1.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent0);
        }
        return bundle1;
    }

    public static r createMockSessionForTesting(ComponentName componentName0) {
        return new r(new p(), new s(), componentName0, null);  // 初始化器: Lg/e;-><init>()V / 初始化器: Lg/b;-><init>()V
    }

    public boolean mayLaunchUrl(Uri uri0, Bundle bundle0, List list0) {
        Bundle bundle1 = this.a(bundle0);
        try {
            return this.b.mayLaunchUrl(this.c, uri0, bundle1, list0);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    public int postMessage(String s, Bundle bundle0) {
        int v;
        Bundle bundle1 = this.a(bundle0);
        Object object0 = this.a;
        __monitor_enter(object0);
        try {
            v = this.b.postMessage(this.c, s, bundle1);
        }
        catch(RemoteException unused_ex) {
            __monitor_exit(object0);
            return -2;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return v;
    }

    public boolean receiveFile(Uri uri0, int v, Bundle bundle0) {
        Bundle bundle1 = this.a(bundle0);
        try {
            return this.b.receiveFile(this.c, uri0, v, bundle1);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    public boolean requestPostMessageChannel(Uri uri0) {
        try {
            return this.e == null ? this.b.requestPostMessageChannel(this.c, uri0) : this.b.requestPostMessageChannelWithExtras(this.c, uri0, this.a(null));
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    public boolean setActionButton(Bitmap bitmap0, String s) {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.customtabs.customaction.ICON", bitmap0);
        bundle0.putString("android.support.customtabs.customaction.DESCRIPTION", s);
        Bundle bundle1 = new Bundle();
        bundle1.putBundle("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE", bundle0);
        PendingIntent pendingIntent0 = this.e;
        if(pendingIntent0 != null) {
            bundle0.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent0);
        }
        try {
            return this.b.updateVisuals(this.c, bundle1);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    public boolean setSecondaryToolbarViews(RemoteViews remoteViews0, int[] arr_v, PendingIntent pendingIntent0) {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("android.support.customtabs.extra.EXTRA_REMOTEVIEWS", remoteViews0);
        bundle0.putIntArray("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS", arr_v);
        bundle0.putParcelable("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT", pendingIntent0);
        PendingIntent pendingIntent1 = this.e;
        if(pendingIntent1 != null) {
            bundle0.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent1);
        }
        try {
            return this.b.updateVisuals(this.c, bundle0);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    @Deprecated
    public boolean setToolbarItem(int v, Bitmap bitmap0, String s) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("android.support.customtabs.customaction.ID", v);
        bundle0.putParcelable("android.support.customtabs.customaction.ICON", bitmap0);
        bundle0.putString("android.support.customtabs.customaction.DESCRIPTION", s);
        Bundle bundle1 = new Bundle();
        bundle1.putBundle("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE", bundle0);
        PendingIntent pendingIntent0 = this.e;
        if(pendingIntent0 != null) {
            bundle1.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent0);
        }
        try {
            return this.b.updateVisuals(this.c, bundle1);
        }
        catch(RemoteException unused_ex) {
            return false;
        }
    }

    public boolean validateRelationship(int v, Uri uri0, Bundle bundle0) {
        if(v >= 1 && v <= 2) {
            Bundle bundle1 = this.a(bundle0);
            try {
                return this.b.validateRelationship(this.c, v, uri0, bundle1);
            }
            catch(RemoteException unused_ex) {
            }
        }
        return false;
    }
}

