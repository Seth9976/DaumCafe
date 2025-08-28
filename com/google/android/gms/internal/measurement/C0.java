package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

public abstract class c0 extends Z implements a0 {
    public static a0 zza(IBinder iBinder0) {
        if(iBinder0 == null) {
            return null;
        }
        IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return iInterface0 instanceof a0 ? ((a0)iInterface0) : new b0(iBinder0, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");  // 初始化器: Lcom/google/android/gms/internal/measurement/X;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V
    }
}

