package N4;

import com.google.android.gms.tasks.RuntimeExecutionException;

public final class u implements Runnable {
    public final j b;
    public final v c;

    public u(v v0, j j0) {
        super();
        this.c = v0;
        this.b = j0;
    }

    @Override
    public final void run() {
        Object object0;
        j j0 = this.b;
        boolean z = j0.isCanceled();
        v v0 = this.c;
        if(z) {
            v0.d.zzc();
            return;
        }
        try {
            object0 = v0.c.then(j0);
        }
        catch(RuntimeExecutionException runtimeExecutionException0) {
            if(runtimeExecutionException0.getCause() instanceof Exception) {
                v0.d.zza(((Exception)runtimeExecutionException0.getCause()));
                return;
            }
            v0.d.zza(runtimeExecutionException0);
            return;
        }
        catch(Exception exception0) {
            v0.d.zza(exception0);
            return;
        }
        v0.d.zzb(object0);
    }
}

