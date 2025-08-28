package r4;

import android.content.BroadcastReceiver.PendingResult;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;

public final class k implements Runnable {
    public final a zza;
    public final Intent zzb;
    public final Context zzc;
    public final boolean zzd;
    public final BroadcastReceiver.PendingResult zze;

    public k(a a0, Intent intent0, Context context0, boolean z, BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0) {
        super();
        this.zza = a0;
        this.zzb = intent0;
        this.zzc = context0;
        this.zzd = z;
        this.zze = broadcastReceiver$PendingResult0;
    }

    @Override
    public final void run() {
        BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0 = this.zze;
        this.zza.getClass();
        try {
            Parcelable parcelable0 = this.zzb.getParcelableExtra("wrapped_intent");
            Intent intent0 = parcelable0 instanceof Intent ? ((Intent)parcelable0) : null;
            int v = intent0 == null ? this.zza.c(this.zzc, this.zzb) : this.zza.d(this.zzc, intent0);
            if(this.zzd) {
                broadcastReceiver$PendingResult0.setResultCode(v);
            }
        }
        catch(Throwable throwable0) {
            broadcastReceiver$PendingResult0.finish();
            throw throwable0;
        }
        broadcastReceiver$PendingResult0.finish();
    }
}

