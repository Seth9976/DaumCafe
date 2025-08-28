package com.google.android.gms.measurement;

import android.content.BroadcastReceiver.PendingResult;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.k2;
import com.google.android.gms.measurement.internal.l2;
import l1.a;

public final class AppMeasurementReceiver extends a implements k2 {
    public l2 d;

    public AppMeasurementReceiver() {
        super();
    }

    public final BroadcastReceiver.PendingResult doGoAsync() {
        return this.goAsync();
    }

    @Override  // com.google.android.gms.measurement.internal.k2
    public final void doStartService(Context context0, Intent intent0) {
        a.startWakefulService(context0, intent0);
    }

    @Override  // android.content.BroadcastReceiver
    public final void onReceive(Context context0, Intent intent0) {
        if(this.d == null) {
            this.d = new l2(this);
        }
        this.d.zza(context0, intent0);
    }
}

