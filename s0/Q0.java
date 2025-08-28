package s0;

import android.annotation.SuppressLint;
import android.app.Notification.Action;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.List;
import u0.o;
import v0.f;

public final class q0 {
    public String A;
    public Bundle B;
    public int C;
    public int D;
    public Notification E;
    public RemoteViews F;
    public RemoteViews G;
    public RemoteViews H;
    public String I;
    public int J;
    public String K;
    public o L;
    public long M;
    public int N;
    public int O;
    public boolean P;
    public m0 Q;
    public final Notification R;
    public boolean S;
    public Icon T;
    public final ArrayList a;
    public CharSequence b;
    public CharSequence c;
    public PendingIntent d;
    public PendingIntent e;
    public RemoteViews f;
    public IconCompat g;
    public CharSequence h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ArrayList mActions;
    public Context mContext;
    @Deprecated
    public ArrayList mPeople;
    public ArrayList mPersonList;
    public I0 n;
    public CharSequence o;
    public CharSequence p;
    public CharSequence[] q;
    public int r;
    public int s;
    public boolean t;
    public String u;
    public boolean v;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Deprecated
    public q0(Context context0) {
        this(context0, null);
    }

    public q0(Context context0, Notification notification0) {
        this(context0, J0.getChannelId(notification0));
        Bundle bundle1;
        Bundle bundle0 = notification0.extras;
        I0 i00 = I0.extractStyleFromNotification(notification0);
        q0 q00 = this.setContentTitle(J0.getContentTitle(notification0)).setContentText(J0.getContentText(notification0)).setContentInfo(J0.getContentInfo(notification0)).setSubText(J0.getSubText(notification0)).setSettingsText(J0.getSettingsText(notification0)).setStyle(i00).setGroup(J0.getGroup(notification0)).setGroupSummary(J0.isGroupSummary(notification0)).setLocusId(J0.getLocusId(notification0)).setWhen(notification0.when).setShowWhen(J0.getShowWhen(notification0)).setUsesChronometer(J0.getUsesChronometer(notification0)).setAutoCancel(J0.getAutoCancel(notification0)).setOnlyAlertOnce(J0.getOnlyAlertOnce(notification0)).setOngoing(J0.getOngoing(notification0)).setLocalOnly(J0.getLocalOnly(notification0)).setLargeIcon(notification0.largeIcon).setBadgeIconType(J0.getBadgeIconType(notification0)).setCategory(J0.getCategory(notification0)).setBubbleMetadata(J0.getBubbleMetadata(notification0)).setNumber(notification0.number).setTicker(notification0.tickerText).setContentIntent(notification0.contentIntent).setDeleteIntent(notification0.deleteIntent).setFullScreenIntent(notification0.fullScreenIntent, (notification0.flags & 0x80) != 0).setSound(notification0.sound, notification0.audioStreamType).setVibrate(notification0.vibrate).setLights(notification0.ledARGB, notification0.ledOnMS, notification0.ledOffMS).setDefaults(notification0.defaults).setPriority(notification0.priority).setColor(J0.getColor(notification0)).setVisibility(J0.getVisibility(notification0)).setPublicVersion(J0.getPublicVersion(notification0)).setSortKey(J0.getSortKey(notification0)).setTimeoutAfter(J0.getTimeoutAfter(notification0)).setShortcutId(J0.getShortcutId(notification0)).setProgress(bundle0.getInt("android.progressMax"), bundle0.getInt("android.progress"), bundle0.getBoolean("android.progressIndeterminate")).setAllowSystemGeneratedContextualActions(J0.getAllowSystemGeneratedContextualActions(notification0)).setSmallIcon(notification0.icon, notification0.iconLevel);
        if(notification0.extras == null) {
            bundle1 = null;
        }
        else {
            Bundle bundle2 = new Bundle(notification0.extras);
            bundle2.remove("android.title");
            bundle2.remove("android.text");
            bundle2.remove("android.infoText");
            bundle2.remove("android.subText");
            bundle2.remove("android.intent.extra.CHANNEL_ID");
            bundle2.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle2.remove("android.showWhen");
            bundle2.remove("android.progress");
            bundle2.remove("android.progressMax");
            bundle2.remove("android.progressIndeterminate");
            bundle2.remove("android.chronometerCountDown");
            bundle2.remove("android.colorized");
            bundle2.remove("android.people.list");
            bundle2.remove("android.people");
            bundle2.remove("android.support.sortKey");
            bundle2.remove("android.support.groupKey");
            bundle2.remove("android.support.isGroupSummary");
            bundle2.remove("android.support.localOnly");
            bundle2.remove("android.support.actionExtras");
            Bundle bundle3 = bundle2.getBundle("android.car.EXTENSIONS");
            if(bundle3 != null) {
                Bundle bundle4 = new Bundle(bundle3);
                bundle4.remove("invisible_actions");
                bundle2.putBundle("android.car.EXTENSIONS", bundle4);
            }
            if(i00 != null) {
                i00.a(bundle2);
            }
            bundle1 = bundle2;
        }
        q00.addExtras(bundle1);
        this.T = o0.b(notification0);
        Icon icon0 = o0.a(notification0);
        if(icon0 != null) {
            this.g = IconCompat.createFromIcon(icon0);
        }
        Notification.Action[] arr_notification$Action = notification0.actions;
        if(arr_notification$Action != null && arr_notification$Action.length != 0) {
            for(int v1 = 0; v1 < arr_notification$Action.length; ++v1) {
                this.addAction(V.fromAndroidAction(arr_notification$Action[v1]).build());
            }
        }
        List list0 = J0.getInvisibleActions(notification0);
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                this.addInvisibleAction(((X)object0));
            }
        }
        String[] arr_s = notification0.extras.getStringArray("android.people");
        if(arr_s != null && arr_s.length != 0) {
            for(int v = 0; v < arr_s.length; ++v) {
                this.addPerson(arr_s[v]);
            }
        }
        ArrayList arrayList0 = notification0.extras.getParcelableArrayList("android.people.list");
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            for(Object object1: arrayList0) {
                this.addPerson(o1.fromAndroidPerson(((Person)object1)));
            }
        }
        if(bundle0.containsKey("android.chronometerCountDown")) {
            this.setChronometerCountDown(bundle0.getBoolean("android.chronometerCountDown"));
        }
        if(bundle0.containsKey("android.colorized")) {
            this.setColorized(bundle0.getBoolean("android.colorized"));
        }
    }

    public q0(Context context0, String s) {
        super();
        this.mActions = new ArrayList();
        this.mPersonList = new ArrayList();
        this.a = new ArrayList();
        this.k = true;
        this.x = false;
        this.C = 0;
        this.D = 0;
        this.J = 0;
        this.N = 0;
        this.O = 0;
        Notification notification0 = new Notification();
        this.R = notification0;
        this.mContext = context0;
        this.I = s;
        notification0.when = System.currentTimeMillis();
        notification0.audioStreamType = -1;
        this.j = 0;
        this.mPeople = new ArrayList();
        this.P = true;
    }

    public static CharSequence a(CharSequence charSequence0) {
        if(charSequence0 == null) {
            return null;
        }
        return charSequence0.length() <= 0x1400 ? charSequence0 : charSequence0.subSequence(0, 0x1400);
    }

    public q0 addAction(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
        this.mActions.add(new X(v, charSequence0, pendingIntent0));
        return this;
    }

    public q0 addAction(X x0) {
        if(x0 != null) {
            this.mActions.add(x0);
        }
        return this;
    }

    public q0 addExtras(Bundle bundle0) {
        if(bundle0 != null) {
            Bundle bundle1 = this.B;
            if(bundle1 == null) {
                this.B = new Bundle(bundle0);
                return this;
            }
            bundle1.putAll(bundle0);
        }
        return this;
    }

    public q0 addInvisibleAction(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
        X x0 = new X(v, charSequence0, pendingIntent0);
        this.a.add(x0);
        return this;
    }

    public q0 addInvisibleAction(X x0) {
        if(x0 != null) {
            this.a.add(x0);
        }
        return this;
    }

    @Deprecated
    public q0 addPerson(String s) {
        if(s != null && !s.isEmpty()) {
            this.mPeople.add(s);
        }
        return this;
    }

    public q0 addPerson(o1 o10) {
        if(o10 != null) {
            this.mPersonList.add(o10);
        }
        return this;
    }

    public final void b(int v, boolean z) {
        Notification notification0 = this.R;
        if(z) {
            notification0.flags |= v;
            return;
        }
        notification0.flags &= ~v;
    }

    public Notification build() {
        return new S0(this).build();
    }

    public q0 clearActions() {
        this.mActions.clear();
        return this;
    }

    public q0 clearInvisibleActions() {
        this.a.clear();
        Bundle bundle0 = this.B.getBundle("android.car.EXTENSIONS");
        if(bundle0 != null) {
            Bundle bundle1 = new Bundle(bundle0);
            bundle1.remove("invisible_actions");
            this.B.putBundle("android.car.EXTENSIONS", bundle1);
        }
        return this;
    }

    public q0 clearPeople() {
        this.mPersonList.clear();
        this.mPeople.clear();
        return this;
    }

    @SuppressLint({"BuilderSetStyle"})
    public RemoteViews createBigContentView() {
        if(this.G != null && (this.n == null || !this.n.displayCustomViewInline())) {
            return this.G;
        }
        S0 s00 = new S0(this);
        I0 i00 = this.n;
        if(i00 != null) {
            RemoteViews remoteViews0 = i00.makeBigContentView(s00);
            if(remoteViews0 != null) {
                return remoteViews0;
            }
        }
        Notification notification0 = s00.build();
        return p0.a(p0.d(this.mContext, notification0));
    }

    @SuppressLint({"BuilderSetStyle"})
    public RemoteViews createContentView() {
        if(this.F != null && (this.n == null || !this.n.displayCustomViewInline())) {
            return this.F;
        }
        S0 s00 = new S0(this);
        I0 i00 = this.n;
        if(i00 != null) {
            RemoteViews remoteViews0 = i00.makeContentView(s00);
            if(remoteViews0 != null) {
                return remoteViews0;
            }
        }
        Notification notification0 = s00.build();
        return p0.b(p0.d(this.mContext, notification0));
    }

    @SuppressLint({"BuilderSetStyle"})
    public RemoteViews createHeadsUpContentView() {
        if(this.H != null && (this.n == null || !this.n.displayCustomViewInline())) {
            return this.H;
        }
        S0 s00 = new S0(this);
        I0 i00 = this.n;
        if(i00 != null) {
            RemoteViews remoteViews0 = i00.makeHeadsUpContentView(s00);
            if(remoteViews0 != null) {
                return remoteViews0;
            }
        }
        Notification notification0 = s00.build();
        return p0.c(p0.d(this.mContext, notification0));
    }

    public q0 extend(y0 y00) {
        y00.a();
        return this;
    }

    public RemoteViews getBigContentView() {
        return this.G;
    }

    public m0 getBubbleMetadata() {
        return this.Q;
    }

    public int getColor() {
        return this.C;
    }

    public RemoteViews getContentView() {
        return this.F;
    }

    public Bundle getExtras() {
        if(this.B == null) {
            this.B = new Bundle();
        }
        return this.B;
    }

    public int getForegroundServiceBehavior() {
        return this.O;
    }

    public RemoteViews getHeadsUpContentView() {
        return this.H;
    }

    @Deprecated
    public Notification getNotification() {
        return this.build();
    }

    public int getPriority() {
        return this.j;
    }

    // 去混淆评级： 低(20)
    public long getWhenIfShowing() {
        return this.k ? this.R.when : 0L;
    }

    public q0 setAllowSystemGeneratedContextualActions(boolean z) {
        this.P = z;
        return this;
    }

    public q0 setAutoCancel(boolean z) {
        this.b(16, z);
        return this;
    }

    public q0 setBadgeIconType(int v) {
        this.J = v;
        return this;
    }

    public q0 setBubbleMetadata(m0 m00) {
        this.Q = m00;
        return this;
    }

    public q0 setCategory(String s) {
        this.A = s;
        return this;
    }

    public q0 setChannelId(String s) {
        this.I = s;
        return this;
    }

    public q0 setChronometerCountDown(boolean z) {
        this.m = z;
        this.getExtras().putBoolean("android.chronometerCountDown", z);
        return this;
    }

    public q0 setColor(int v) {
        this.C = v;
        return this;
    }

    public q0 setColorized(boolean z) {
        this.y = z;
        this.z = true;
        return this;
    }

    public q0 setContent(RemoteViews remoteViews0) {
        this.R.contentView = remoteViews0;
        return this;
    }

    public q0 setContentInfo(CharSequence charSequence0) {
        this.h = q0.a(charSequence0);
        return this;
    }

    public q0 setContentIntent(PendingIntent pendingIntent0) {
        this.d = pendingIntent0;
        return this;
    }

    public q0 setContentText(CharSequence charSequence0) {
        this.c = q0.a(charSequence0);
        return this;
    }

    public q0 setContentTitle(CharSequence charSequence0) {
        this.b = q0.a(charSequence0);
        return this;
    }

    public q0 setCustomBigContentView(RemoteViews remoteViews0) {
        this.G = remoteViews0;
        return this;
    }

    public q0 setCustomContentView(RemoteViews remoteViews0) {
        this.F = remoteViews0;
        return this;
    }

    public q0 setCustomHeadsUpContentView(RemoteViews remoteViews0) {
        this.H = remoteViews0;
        return this;
    }

    public q0 setDefaults(int v) {
        Notification notification0 = this.R;
        notification0.defaults = v;
        if((v & 4) != 0) {
            notification0.flags |= 1;
        }
        return this;
    }

    public q0 setDeleteIntent(PendingIntent pendingIntent0) {
        this.R.deleteIntent = pendingIntent0;
        return this;
    }

    public q0 setExtras(Bundle bundle0) {
        this.B = bundle0;
        return this;
    }

    public q0 setForegroundServiceBehavior(int v) {
        this.O = v;
        return this;
    }

    public q0 setFullScreenIntent(PendingIntent pendingIntent0, boolean z) {
        this.e = pendingIntent0;
        this.b(0x80, z);
        return this;
    }

    public q0 setGroup(String s) {
        this.u = s;
        return this;
    }

    public q0 setGroupAlertBehavior(int v) {
        this.N = v;
        return this;
    }

    public q0 setGroupSummary(boolean z) {
        this.v = z;
        return this;
    }

    public q0 setLargeIcon(Bitmap bitmap0) {
        this.g = bitmap0 == null ? null : IconCompat.createWithBitmap(bitmap0);
        return this;
    }

    public q0 setLargeIcon(Icon icon0) {
        this.g = icon0 == null ? null : IconCompat.createFromIcon(icon0);
        return this;
    }

    public q0 setLights(int v, int v1, int v2) {
        this.R.ledARGB = v;
        this.R.ledOnMS = v1;
        this.R.ledOffMS = v2;
        this.R.flags = (v1 == 0 || v2 == 0 ? 0 : 1) | this.R.flags & -2;
        return this;
    }

    public q0 setLocalOnly(boolean z) {
        this.x = z;
        return this;
    }

    public q0 setLocusId(o o0) {
        this.L = o0;
        return this;
    }

    @Deprecated
    public q0 setNotificationSilent() {
        this.S = true;
        return this;
    }

    public q0 setNumber(int v) {
        this.i = v;
        return this;
    }

    public q0 setOngoing(boolean z) {
        this.b(2, z);
        return this;
    }

    public q0 setOnlyAlertOnce(boolean z) {
        this.b(8, z);
        return this;
    }

    public q0 setPriority(int v) {
        this.j = v;
        return this;
    }

    public q0 setProgress(int v, int v1, boolean z) {
        this.r = v;
        this.s = v1;
        this.t = z;
        return this;
    }

    public q0 setPublicVersion(Notification notification0) {
        this.E = notification0;
        return this;
    }

    public q0 setRemoteInputHistory(CharSequence[] arr_charSequence) {
        this.q = arr_charSequence;
        return this;
    }

    public q0 setSettingsText(CharSequence charSequence0) {
        this.p = q0.a(charSequence0);
        return this;
    }

    public q0 setShortcutId(String s) {
        this.K = s;
        return this;
    }

    public q0 setShortcutInfo(f f0) {
        if(f0 == null) {
            return this;
        }
        this.K = f0.getId();
        if(this.L == null) {
            if(f0.getLocusId() != null) {
                this.L = f0.getLocusId();
            }
            else if(f0.getId() != null) {
                this.L = new o(f0.getId());
            }
        }
        if(this.b == null) {
            this.setContentTitle(f0.getShortLabel());
        }
        return this;
    }

    public q0 setShowWhen(boolean z) {
        this.k = z;
        return this;
    }

    public q0 setSilent(boolean z) {
        this.S = z;
        return this;
    }

    public q0 setSmallIcon(int v) {
        this.R.icon = v;
        return this;
    }

    public q0 setSmallIcon(int v, int v1) {
        this.R.icon = v;
        this.R.iconLevel = v1;
        return this;
    }

    public q0 setSmallIcon(IconCompat iconCompat0) {
        this.T = iconCompat0.toIcon(this.mContext);
        return this;
    }

    public q0 setSortKey(String s) {
        this.w = s;
        return this;
    }

    public q0 setSound(Uri uri0) {
        this.R.sound = uri0;
        this.R.audioStreamType = -1;
        this.R.audioAttributes = n0.a(n0.e(n0.c(n0.b(), 4), 5));
        return this;
    }

    public q0 setSound(Uri uri0, int v) {
        this.R.sound = uri0;
        this.R.audioStreamType = v;
        this.R.audioAttributes = n0.a(n0.d(n0.c(n0.b(), 4), v));
        return this;
    }

    public q0 setStyle(I0 i00) {
        if(this.n != i00) {
            this.n = i00;
            if(i00 != null) {
                i00.setBuilder(this);
            }
        }
        return this;
    }

    public q0 setSubText(CharSequence charSequence0) {
        this.o = q0.a(charSequence0);
        return this;
    }

    public q0 setTicker(CharSequence charSequence0) {
        this.R.tickerText = q0.a(charSequence0);
        return this;
    }

    @Deprecated
    public q0 setTicker(CharSequence charSequence0, RemoteViews remoteViews0) {
        this.R.tickerText = q0.a(charSequence0);
        this.f = remoteViews0;
        return this;
    }

    public q0 setTimeoutAfter(long v) {
        this.M = v;
        return this;
    }

    public q0 setUsesChronometer(boolean z) {
        this.l = z;
        return this;
    }

    public q0 setVibrate(long[] arr_v) {
        this.R.vibrate = arr_v;
        return this;
    }

    public q0 setVisibility(int v) {
        this.D = v;
        return this;
    }

    public q0 setWhen(long v) {
        this.R.when = v;
        return this;
    }
}

