package m4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

public abstract class b extends b3.b implements c {
    public b() {
        super();
        this.attachInterface(this, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    public static c a(IBinder iBinder0) {
        if(iBinder0 != null) {
            IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterface0 instanceof c ? ((c)iInterface0) : new a(iBinder0);  // 初始化器: Lb3/a;-><init>(Landroid/os/IBinder;)V
        }
        return null;
    }

    @Override  // m4.c
    public abstract Bundle a(Bundle arg1);
}

