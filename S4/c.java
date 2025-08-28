package s4;

import E4.e;
import N4.m;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.n;
import java.util.ArrayList;
import java.util.Arrays;
import q4.a;
import s0.i0;
import s0.q0;
import t4.B0;
import t4.v0;
import t4.w0;
import u4.B;
import u4.F;
import u4.s;
import y4.j;

public final class c extends d {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public String b;
    public static final Object c;
    public static final c d;

    static {
        c.c = new Object();
        c.d = new c();
        c.GOOGLE_PLAY_SERVICES_VERSION_CODE = d.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public c() {
        super();
    }

    public static AlertDialog a(Context context0, int v, F f0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        AlertDialog.Builder alertDialog$Builder0 = null;
        if(v == 0) {
            return null;
        }
        TypedValue typedValue0 = new TypedValue();
        context0.getTheme().resolveAttribute(0x1010309, typedValue0, true);
        if("Theme.Dialog.Alert".equals(context0.getResources().getResourceEntryName(typedValue0.resourceId))) {
            alertDialog$Builder0 = new AlertDialog.Builder(context0, 5);
        }
        if(alertDialog$Builder0 == null) {
            alertDialog$Builder0 = new AlertDialog.Builder(context0);
        }
        alertDialog$Builder0.setMessage(B.zad(context0, v));
        if(dialogInterface$OnCancelListener0 != null) {
            alertDialog$Builder0.setOnCancelListener(dialogInterface$OnCancelListener0);
        }
        String s = B.zac(context0, v);
        if(s != null) {
            alertDialog$Builder0.setPositiveButton(s, f0);
        }
        String s1 = B.zag(context0, v);
        if(s1 != null) {
            alertDialog$Builder0.setTitle(s1);
        }
        Log.w("GoogleApiAvailability", "Creating dialog for Google Play services availability issue. ConnectionResult=" + v, new IllegalArgumentException());
        return alertDialog$Builder0.create();
    }

    public static void b(Activity activity0, Dialog dialog0, String s, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        if(activity0 instanceof O) {
            A0 a00 = ((O)activity0).getSupportFragmentManager();
            i.newInstance(dialog0, dialogInterface$OnCancelListener0).show(a00, s);
            return;
        }
        FragmentManager fragmentManager0 = activity0.getFragmentManager();
        b.newInstance(dialog0, dialogInterface$OnCancelListener0).show(fragmentManager0, s);
    }

    public final void c(Context context0, int v, PendingIntent pendingIntent0) {
        int v1;
        Log.w("GoogleApiAvailability", "GMS core API Availability. ConnectionResult=" + v + ", tag=null", new IllegalArgumentException());
        if(v == 18) {
            new l(this, context0).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if(pendingIntent0 == null) {
            if(v == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
            return;
        }
        String s = B.zaf(context0, v);
        String s1 = B.zae(context0, v);
        Resources resources0 = context0.getResources();
        NotificationManager notificationManager0 = (NotificationManager)s.checkNotNull(context0.getSystemService("notification"));
        q0 q00 = new q0(context0).setLocalOnly(true).setAutoCancel(true).setContentTitle(s).setStyle(new i0().bigText(s1));
        if(j.isWearable(context0)) {
            s.checkState(true);
            q00.setSmallIcon(context0.getApplicationInfo().icon).setPriority(2);
            if(j.isWearableWithoutPlayStore(context0)) {
                q00.addAction(a.common_full_open_on_phone, resources0.getString(q4.b.common_open_on_phone), pendingIntent0);
            }
            else {
                q00.setContentIntent(pendingIntent0);
            }
        }
        else {
            q00.setSmallIcon(0x108008A).setTicker(resources0.getString(q4.b.common_google_play_services_notification_ticker)).setWhen(System.currentTimeMillis()).setContentIntent(pendingIntent0).setContentText(s1);
        }
        s.checkState(true);
        __monitor_enter(c.c);
        String s2 = this.b;
        __monitor_exit(c.c);
        if(s2 == null) {
            s2 = "com.google.android.gms.availability";
            NotificationChannel notificationChannel0 = notificationManager0.getNotificationChannel("com.google.android.gms.availability");
            String s3 = B.zab(context0);
            if(notificationChannel0 == null) {
                notificationManager0.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", s3, 4));
            }
            else if(!s3.contentEquals(notificationChannel0.getName())) {
                notificationChannel0.setName(s3);
                notificationManager0.createNotificationChannel(notificationChannel0);
            }
        }
        q00.setChannelId(s2);
        Notification notification0 = q00.build();
        if(v == 1 || v == 2 || v == 3) {
            f.a.set(false);
            v1 = 10436;
        }
        else {
            v1 = 0x9B6D;
        }
        notificationManager0.notify(v1, notification0);
    }

    public N4.j checkApiAvailability(n n0, n[] arr_n) {
        return c.zai(n0, arr_n).onSuccessTask(k.zaa);
    }

    public N4.j checkApiAvailability(com.google.android.gms.common.api.s s0, com.google.android.gms.common.api.s[] arr_s) {
        return c.zai(s0, arr_s).onSuccessTask(s4.j.zaa);
    }

    @Override  // s4.d
    public int getClientVersion(Context context0) {
        return super.getClientVersion(context0);
    }

    public Dialog getErrorDialog(Activity activity0, int v, int v1) {
        return this.getErrorDialog(activity0, v, v1, null);
    }

    public Dialog getErrorDialog(Activity activity0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        return c.a(activity0, v, F.zab(activity0, this.getErrorResolutionIntent(activity0, v, "d"), v1), dialogInterface$OnCancelListener0);
    }

    public Dialog getErrorDialog(J j0, int v, int v1) {
        return this.getErrorDialog(j0, v, v1, null);
    }

    public Dialog getErrorDialog(J j0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        Intent intent0 = this.getErrorResolutionIntent(j0.requireContext(), v, "d");
        return c.a(j0.requireContext(), v, F.zac(j0, intent0, v1), dialogInterface$OnCancelListener0);
    }

    @Override  // s4.d
    public Intent getErrorResolutionIntent(Context context0, int v, String s) {
        return super.getErrorResolutionIntent(context0, v, s);
    }

    @Override  // s4.d
    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1) {
        return super.getErrorResolutionPendingIntent(context0, v, v1);
    }

    // 去混淆评级： 低(20)
    public PendingIntent getErrorResolutionPendingIntent(Context context0, ConnectionResult connectionResult0) {
        return connectionResult0.hasResolution() ? connectionResult0.getResolution() : this.getErrorResolutionPendingIntent(context0, connectionResult0.getErrorCode(), 0);
    }

    @Override  // s4.d
    public final String getErrorString(int v) {
        return super.getErrorString(v);
    }

    public static c getInstance() {
        return c.d;
    }

    @Override  // s4.d
    public int isGooglePlayServicesAvailable(Context context0) {
        return super.isGooglePlayServicesAvailable(context0);
    }

    @Override  // s4.d
    public int isGooglePlayServicesAvailable(Context context0, int v) {
        return super.isGooglePlayServicesAvailable(context0, v);
    }

    @Override  // s4.d
    public final boolean isUserResolvableError(int v) {
        return super.isUserResolvableError(v);
    }

    public N4.j makeGooglePlayServicesAvailable(Activity activity0) {
        s.checkMainThread("makeGooglePlayServicesAvailable must be called from the main thread");
        int v = this.isGooglePlayServicesAvailable(activity0, c.GOOGLE_PLAY_SERVICES_VERSION_CODE);
        if(v == 0) {
            return m.forResult(null);
        }
        B0 b00 = B0.zaa(activity0);
        b00.zah(new ConnectionResult(v, null), 0);
        return b00.zad();
    }

    @TargetApi(26)
    public void setDefaultNotificationChannelId(Context context0, String s) {
        s.checkNotNull(((NotificationManager)s.checkNotNull(context0.getSystemService("notification"))).getNotificationChannel(s));
        __monitor_enter(c.c);
        this.b = s;
        __monitor_exit(c.c);
    }

    public boolean showErrorDialogFragment(Activity activity0, int v, int v1) {
        return this.showErrorDialogFragment(activity0, v, v1, null);
    }

    public boolean showErrorDialogFragment(Activity activity0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        Dialog dialog0 = this.getErrorDialog(activity0, v, v1, dialogInterface$OnCancelListener0);
        if(dialog0 == null) {
            return false;
        }
        c.b(activity0, dialog0, "GooglePlayServicesErrorDialog", dialogInterface$OnCancelListener0);
        return true;
    }

    public void showErrorNotification(Context context0, int v) {
        this.c(context0, v, this.getErrorResolutionPendingIntent(context0, v, 0, "n"));
    }

    public void showErrorNotification(Context context0, ConnectionResult connectionResult0) {
        this.c(context0, connectionResult0.getErrorCode(), this.getErrorResolutionPendingIntent(context0, connectionResult0));
    }

    public final Dialog zab(Activity activity0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        ProgressBar progressBar0 = new ProgressBar(activity0, null, 0x101007A);
        progressBar0.setIndeterminate(true);
        progressBar0.setVisibility(0);
        AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(activity0);
        alertDialog$Builder0.setView(progressBar0);
        alertDialog$Builder0.setMessage(B.zad(activity0, 18));
        alertDialog$Builder0.setPositiveButton("", null);
        Dialog dialog0 = alertDialog$Builder0.create();
        c.b(activity0, dialog0, "GooglePlayServicesUpdatingDialog", dialogInterface$OnCancelListener0);
        return dialog0;
    }

    public final w0 zac(Context context0, v0 v00) {
        IntentFilter intentFilter0 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter0.addDataScheme("package");
        w0 w00 = new w0(v00);
        context0.registerReceiver(w00, intentFilter0);
        w00.zaa(context0);
        if(!this.isUninstalledAppPossiblyUpdating(context0, "com.google.android.gms")) {
            v00.zaa();
            w00.zab();
            return null;
        }
        return w00;
    }

    public final boolean zag(Activity activity0, t4.k k0, int v, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        AlertDialog alertDialog0 = c.a(activity0, v, F.zad(k0, this.getErrorResolutionIntent(activity0, v, "d"), 2), dialogInterface$OnCancelListener0);
        if(alertDialog0 == null) {
            return false;
        }
        c.b(activity0, alertDialog0, "GooglePlayServicesErrorDialog", dialogInterface$OnCancelListener0);
        return true;
    }

    public final boolean zah(Context context0, ConnectionResult connectionResult0, int v) {
        if(A4.a.isInstantApp(context0)) {
            return false;
        }
        PendingIntent pendingIntent0 = this.getErrorResolutionPendingIntent(context0, connectionResult0);
        if(pendingIntent0 != null) {
            this.c(context0, connectionResult0.getErrorCode(), e.zaa(context0, 0, GoogleApiActivity.zaa(context0, pendingIntent0, v, true), e.zaa | 0x8000000));
            return true;
        }
        return false;
    }

    public static final N4.j zai(com.google.android.gms.common.api.s s0, com.google.android.gms.common.api.s[] arr_s) {
        s.checkNotNull(s0, "Requested API must not be null.");
        for(int v = 0; v < arr_s.length; ++v) {
            s.checkNotNull(arr_s[v], "Requested API must not be null.");
        }
        ArrayList arrayList0 = new ArrayList(arr_s.length + 1);
        arrayList0.add(s0);
        arrayList0.addAll(Arrays.asList(arr_s));
        return t4.i.zal().zao(arrayList0);
    }
}

