package x;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import android.widget.RemoteViews;
import java.util.ArrayList;
import s0.w;

public final class l {
    public final Intent a;
    public final a b;
    public ArrayList c;
    public Bundle d;
    public ArrayList e;
    public SparseArray f;
    public Bundle g;
    public int h;
    public boolean i;

    public l() {
        super();
        this.a = new Intent("android.intent.action.VIEW");
        this.b = new a();
        this.h = 0;
        this.i = true;
    }

    public l(r r0) {
        super();
        this.a = new Intent("android.intent.action.VIEW");
        this.b = new a();
        this.h = 0;
        this.i = true;
        if(r0 != null) {
            this.setSession(r0);
        }
    }

    public final void a(IBinder iBinder0, PendingIntent pendingIntent0) {
        Bundle bundle0 = new Bundle();
        w.putBinder(bundle0, "android.support.customtabs.extra.SESSION", iBinder0);
        if(pendingIntent0 != null) {
            bundle0.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent0);
        }
        this.a.putExtras(bundle0);
    }

    @Deprecated
    public l addDefaultShareMenuItem() {
        this.setShareState(1);
        return this;
    }

    public l addMenuItem(String s, PendingIntent pendingIntent0) {
        if(this.c == null) {
            this.c = new ArrayList();
        }
        Bundle bundle0 = new Bundle();
        bundle0.putString("android.support.customtabs.customaction.MENU_ITEM_TITLE", s);
        bundle0.putParcelable("android.support.customtabs.customaction.PENDING_INTENT", pendingIntent0);
        this.c.add(bundle0);
        return this;
    }

    @Deprecated
    public l addToolbarItem(int v, Bitmap bitmap0, String s, PendingIntent pendingIntent0) {
        if(this.e == null) {
            this.e = new ArrayList();
        }
        if(this.e.size() >= 5) {
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        }
        Bundle bundle0 = new Bundle();
        bundle0.putInt("android.support.customtabs.customaction.ID", v);
        bundle0.putParcelable("android.support.customtabs.customaction.ICON", bitmap0);
        bundle0.putString("android.support.customtabs.customaction.DESCRIPTION", s);
        bundle0.putParcelable("android.support.customtabs.customaction.PENDING_INTENT", pendingIntent0);
        this.e.add(bundle0);
        return this;
    }

    public m build() {
        Intent intent0 = this.a;
        if(!intent0.hasExtra("android.support.customtabs.extra.SESSION")) {
            this.a(null, null);
        }
        ArrayList arrayList0 = this.c;
        if(arrayList0 != null) {
            intent0.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList0);
        }
        ArrayList arrayList1 = this.e;
        if(arrayList1 != null) {
            intent0.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList1);
        }
        intent0.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.i);
        intent0.putExtras(this.b.build().b());
        Bundle bundle0 = this.g;
        if(bundle0 != null) {
            intent0.putExtras(bundle0);
        }
        if(this.f != null) {
            Bundle bundle1 = new Bundle();
            bundle1.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f);
            intent0.putExtras(bundle1);
        }
        intent0.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.h);
        return new m(intent0, this.d);
    }

    @Deprecated
    public l enableUrlBarHiding() {
        this.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
        return this;
    }

    public l setActionButton(Bitmap bitmap0, String s, PendingIntent pendingIntent0) {
        return this.setActionButton(bitmap0, s, pendingIntent0, false);
    }

    public l setActionButton(Bitmap bitmap0, String s, PendingIntent pendingIntent0, boolean z) {
        Bundle bundle0 = new Bundle();
        bundle0.putInt("android.support.customtabs.customaction.ID", 0);
        bundle0.putParcelable("android.support.customtabs.customaction.ICON", bitmap0);
        bundle0.putString("android.support.customtabs.customaction.DESCRIPTION", s);
        bundle0.putParcelable("android.support.customtabs.customaction.PENDING_INTENT", pendingIntent0);
        this.a.putExtra("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE", bundle0);
        this.a.putExtra("android.support.customtabs.extra.TINT_ACTION_BUTTON", z);
        return this;
    }

    public l setCloseButtonIcon(Bitmap bitmap0) {
        this.a.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap0);
        return this;
    }

    public l setColorScheme(int v) {
        if(v < 0 || v > 2) {
            throw new IllegalArgumentException("Invalid value for the colorScheme argument");
        }
        this.a.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", v);
        return this;
    }

    public l setColorSchemeParams(int v, b b0) {
        if(v < 0 || v > 2 || v == 0) {
            throw new IllegalArgumentException("Invalid colorScheme: " + v);
        }
        if(this.f == null) {
            this.f = new SparseArray();
        }
        this.f.put(v, b0.b());
        return this;
    }

    public l setDefaultColorSchemeParams(b b0) {
        this.g = b0.b();
        return this;
    }

    @Deprecated
    public l setDefaultShareMenuItemEnabled(boolean z) {
        if(z) {
            this.setShareState(1);
            return this;
        }
        this.setShareState(2);
        return this;
    }

    public l setExitAnimations(Context context0, int v, int v1) {
        Bundle bundle0 = s0.r.makeCustomAnimation(context0, v, v1).toBundle();
        this.a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", bundle0);
        return this;
    }

    public l setInstantAppsEnabled(boolean z) {
        this.i = z;
        return this;
    }

    @Deprecated
    public l setNavigationBarColor(int v) {
        this.b.setNavigationBarColor(v);
        return this;
    }

    @Deprecated
    public l setNavigationBarDividerColor(int v) {
        this.b.setNavigationBarDividerColor(v);
        return this;
    }

    public l setPendingSession(q q0) {
        this.a(null, q0.b);
        return this;
    }

    @Deprecated
    public l setSecondaryToolbarColor(int v) {
        this.b.setSecondaryToolbarColor(v);
        return this;
    }

    public l setSecondaryToolbarViews(RemoteViews remoteViews0, int[] arr_v, PendingIntent pendingIntent0) {
        this.a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS", remoteViews0);
        this.a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS", arr_v);
        this.a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT", pendingIntent0);
        return this;
    }

    public l setSession(r r0) {
        String s = r0.d.getPackageName();
        this.a.setPackage(s);
        this.a(r0.c.asBinder(), r0.e);
        return this;
    }

    public l setShareState(int v) {
        if(v < 0 || v > 2) {
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }
        this.h = v;
        Intent intent0 = this.a;
        if(v == 1) {
            intent0.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            return this;
        }
        if(v == 2) {
            intent0.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            return this;
        }
        intent0.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        return this;
    }

    public l setShowTitle(boolean z) {
        this.a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", ((int)z));
        return this;
    }

    public l setStartAnimations(Context context0, int v, int v1) {
        this.d = s0.r.makeCustomAnimation(context0, v, v1).toBundle();
        return this;
    }

    @Deprecated
    public l setToolbarColor(int v) {
        this.b.setToolbarColor(v);
        return this;
    }

    public l setUrlBarHidingEnabled(boolean z) {
        this.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z);
        return this;
    }
}

