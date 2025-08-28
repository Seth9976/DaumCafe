package w4;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import u4.j;
import u4.k;

public final class i extends k {
    public i(Context context0, Looper looper0, j j0, p p0, q q0) {
        super(context0, looper0, 39, j0, p0, q0);
    }

    @Override  // u4.h
    public final String c() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override  // u4.h
    public final IInterface createServiceInterface(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.service.ICommonService");
        return iInterface0 instanceof m ? ((m)iInterface0) : new m(iBinder0, "com.google.android.gms.common.internal.service.ICommonService");  // 初始化器: LE4/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }

    @Override  // u4.h
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.service.START";
    }
}

