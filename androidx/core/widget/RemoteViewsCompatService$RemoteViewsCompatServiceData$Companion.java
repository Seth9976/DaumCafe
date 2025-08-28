package androidx.core.widget;

import U7.l;
import U7.p;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import v0.b;

public final class RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion {
    public RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion(s s0) {
        super();
    }

    public final RemoteViewsCompatService.RemoteViewsCompatServiceData create(Context context0, B b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "items");
        Long long0 = this.getVersionCode$core_remoteviews_release(context0);
        if(long0 == null) {
            throw new IllegalStateException("Couldn\'t obtain version code for app");
        }
        byte[] arr_b = this.serializeToBytes$core_remoteviews_release(new p() {
            {
                super(2, object0, B.class, "writeToParcel", "writeToParcel$core_remoteviews_release(Landroid/os/Parcel;I)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Parcel)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Parcel parcel0, int v) {
                A.checkNotNullParameter(parcel0, "p0");
                ((B)this.receiver).writeToParcel$core_remoteviews_release(parcel0, v);
            }
        });
        String s = Build.VERSION.INCREMENTAL;
        A.checkNotNullExpressionValue(s, "INCREMENTAL");
        return new RemoteViewsCompatService.RemoteViewsCompatServiceData(arr_b, s, ((long)long0), null);
    }

    public final Object deserializeFromBytes$core_remoteviews_release(byte[] arr_b, l l0) {
        Object object0;
        A.checkNotNullParameter(arr_b, "bytes");
        A.checkNotNullParameter(l0, "creator");
        Parcel parcel0 = Parcel.obtain();
        A.checkNotNullExpressionValue(parcel0, "obtain()");
        try {
            parcel0.unmarshall(arr_b, 0, arr_b.length);
            parcel0.setDataPosition(0);
            object0 = l0.invoke(parcel0);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
        return object0;
    }

    public final Object deserializeFromHexString$core_remoteviews_release(String s, l l0) {
        A.checkNotNullParameter(s, "hexString");
        A.checkNotNullParameter(l0, "creator");
        byte[] arr_b = Base64.decode(s, 0);
        A.checkNotNullExpressionValue(arr_b, "decode(hexString, Base64.DEFAULT)");
        return this.deserializeFromBytes$core_remoteviews_release(arr_b, l0);
    }

    public final String getKey$core_remoteviews_release(int v, int v1) [...] // Inlined contents

    public final SharedPreferences getPrefs$core_remoteviews_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
        A.checkNotNullExpressionValue(sharedPreferences0, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
        return sharedPreferences0;
    }

    public final Long getVersionCode$core_remoteviews_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            return b.getLongVersionCode(packageManager0.getPackageInfo(context0.getPackageName(), 0));
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.e("RemoteViewsCompatServic", "Couldn\'t retrieve version code for " + context0.getPackageManager(), packageManager$NameNotFoundException0);
            return null;
        }
    }

    public final B load$core_remoteviews_release(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        String s = this.getPrefs$core_remoteviews_release(context0).getString(v + ':' + v1, null);
        if(s == null) {
            Log.w("RemoteViewsCompatServic", "No collection items were stored for widget " + v);
            return null;
        }
        RemoteViewsCompatService.RemoteViewsCompatServiceData remoteViewsCompatService$RemoteViewsCompatServiceData0 = (RemoteViewsCompatService.RemoteViewsCompatServiceData)this.deserializeFromHexString$core_remoteviews_release(s, androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1.INSTANCE);
        if(!A.areEqual(Build.VERSION.INCREMENTAL, RemoteViewsCompatService.RemoteViewsCompatServiceData.access$getMBuildVersion$p(remoteViewsCompatService$RemoteViewsCompatServiceData0))) {
            Log.w("RemoteViewsCompatServic", "Android version code has changed, not using stored collection items for widget " + v);
            return null;
        }
        Long long0 = this.getVersionCode$core_remoteviews_release(context0);
        if(long0 == null) {
            Log.w("RemoteViewsCompatServic", "Couldn\'t get version code, not using stored collection items for widget " + v);
            return null;
        }
        if(((long)long0) != RemoteViewsCompatService.RemoteViewsCompatServiceData.access$getMAppVersion$p(remoteViewsCompatService$RemoteViewsCompatServiceData0)) {
            Log.w("RemoteViewsCompatServic", "App version code has changed, not using stored collection items for widget " + v);
            return null;
        }
        try {
            return (B)this.deserializeFromBytes$core_remoteviews_release(RemoteViewsCompatService.RemoteViewsCompatServiceData.access$getMItemsBytes$p(remoteViewsCompatService$RemoteViewsCompatServiceData0), androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1.INSTANCE);
        }
        catch(Throwable throwable0) {
            Log.e("RemoteViewsCompatServic", "Unable to deserialize stored collection items for widget " + v, throwable0);
            return null;
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/os/Parcel;", "it", "Landroidx/core/widget/B;", "invoke", "(Landroid/os/Parcel;)Landroidx/core/widget/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1 extends Lambda implements l {
            public static final androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1 INSTANCE;

            static {
                androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1.INSTANCE = new androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1();
            }

            public androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.1() {
                super(1);
            }

            public final B invoke(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "it");
                return new B(parcel0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Parcel)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/core/widget/RemoteViewsCompatService$RemoteViewsCompatServiceData;", "it", "Landroid/os/Parcel;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1 extends Lambda implements l {
            public static final androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1 INSTANCE;

            static {
                androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1.INSTANCE = new androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1();
            }

            public androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.load.data.1() {
                super(1);
            }

            public final RemoteViewsCompatService.RemoteViewsCompatServiceData invoke(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "it");
                return new RemoteViewsCompatService.RemoteViewsCompatServiceData(parcel0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Parcel)object0));
            }
        }

    }

    public final byte[] serializeToBytes$core_remoteviews_release(p p0) {
        byte[] arr_b;
        A.checkNotNullParameter(p0, "parcelable");
        Parcel parcel0 = Parcel.obtain();
        A.checkNotNullExpressionValue(parcel0, "obtain()");
        try {
            parcel0.setDataPosition(0);
            p0.invoke(parcel0, 0);
            arr_b = parcel0.marshall();
            A.checkNotNullExpressionValue(arr_b, "{\n                    pa…shall()\n                }");
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
        return arr_b;
    }

    public final String serializeToHexString$core_remoteviews_release(p p0) {
        A.checkNotNullParameter(p0, "parcelable");
        String s = Base64.encodeToString(this.serializeToBytes$core_remoteviews_release(p0), 0);
        A.checkNotNullExpressionValue(s, "encodeToString(serialize…celable), Base64.DEFAULT)");
        return s;
    }
}

