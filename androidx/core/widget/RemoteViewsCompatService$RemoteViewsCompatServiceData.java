package androidx.core.widget;

import U7.p;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.os.Parcel;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class RemoteViewsCompatService.RemoteViewsCompatServiceData {
    public static final RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion Companion;
    public final byte[] a;
    public final String b;
    public final long c;

    static {
        RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion = new RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion(null);
    }

    public RemoteViewsCompatService.RemoteViewsCompatServiceData(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "parcel");
        super();
        byte[] arr_b = new byte[parcel0.readInt()];
        this.a = arr_b;
        parcel0.readByteArray(arr_b);
        String s = parcel0.readString();
        A.checkNotNull(s);
        this.b = s;
        this.c = parcel0.readLong();
    }

    public RemoteViewsCompatService.RemoteViewsCompatServiceData(byte[] arr_b, String s, long v, s s1) {
        super();
        this.a = arr_b;
        this.b = s;
        this.c = v;
    }

    public static final long access$getMAppVersion$p(RemoteViewsCompatService.RemoteViewsCompatServiceData remoteViewsCompatService$RemoteViewsCompatServiceData0) {
        return remoteViewsCompatService$RemoteViewsCompatServiceData0.c;
    }

    public static final String access$getMBuildVersion$p(RemoteViewsCompatService.RemoteViewsCompatServiceData remoteViewsCompatService$RemoteViewsCompatServiceData0) {
        return remoteViewsCompatService$RemoteViewsCompatServiceData0.b;
    }

    public static final byte[] access$getMItemsBytes$p(RemoteViewsCompatService.RemoteViewsCompatServiceData remoteViewsCompatService$RemoteViewsCompatServiceData0) {
        return remoteViewsCompatService$RemoteViewsCompatServiceData0.a;
    }

    public final void save(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        SharedPreferences.Editor sharedPreferences$Editor0 = RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.getPrefs$core_remoteviews_release(context0).edit();
        androidx.core.widget.RemoteViewsCompatService.RemoteViewsCompatServiceData.save.1 remoteViewsCompatService$RemoteViewsCompatServiceData$save$10 = new p() {
            {
                RemoteViewsCompatService.RemoteViewsCompatServiceData.this = remoteViewsCompatService$RemoteViewsCompatServiceData0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Parcel)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Parcel parcel0, int v) {
                A.checkNotNullParameter(parcel0, "parcel");
                RemoteViewsCompatService.RemoteViewsCompatServiceData.this.writeToParcel(parcel0);
            }
        };
        sharedPreferences$Editor0.putString(v + ':' + v1, RemoteViewsCompatService.RemoteViewsCompatServiceData.Companion.serializeToHexString$core_remoteviews_release(remoteViewsCompatService$RemoteViewsCompatServiceData$save$10)).apply();
    }

    public final void writeToParcel(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.a.length);
        parcel0.writeByteArray(this.a);
        parcel0.writeString(this.b);
        parcel0.writeLong(this.c);
    }
}

