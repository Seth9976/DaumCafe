package w4;

import E4.d;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import t4.h;
import u4.j;
import u4.k;
import u4.y;

public final class q extends k {
    public final y H;

    public q(Context context0, Looper looper0, j j0, y y0, h h0, t4.q q0) {
        super(context0, looper0, 270, j0, h0, q0);
        this.H = y0;
    }

    @Override  // u4.h
    public final Bundle a() {
        return this.H.zaa();
    }

    @Override  // u4.h
    public final String c() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override  // u4.h
    public final IInterface createServiceInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterface0 instanceof w4.j ? ((w4.j)iInterface0) : new w4.j(iBinder0, "com.google.android.gms.common.internal.service.IClientTelemetryService");  // 初始化器: LE4/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }

    @Override  // u4.h
    public final boolean d() {
        return true;
    }

    @Override  // u4.h
    public final Feature[] getApiFeatures() {
        return d.zab;
    }

    @Override  // u4.h, com.google.android.gms.common.api.h
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override  // u4.h
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }
}

