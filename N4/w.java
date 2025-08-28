package N4;

import com.google.android.gms.tasks.RuntimeExecutionException;

public final class w implements Runnable {
    public final j b;
    public final x c;

    public w(x x0, j j0) {
        super();
        this.c = x0;
        this.b = j0;
    }

    @Override
    public final void run() {
        j j0;
        x x0;
        try {
            x0 = this.c;
            j0 = (j)x0.c.then(this.b);
        }
        catch(RuntimeExecutionException runtimeExecutionException0) {
            if(runtimeExecutionException0.getCause() instanceof Exception) {
                x0.d.zza(((Exception)runtimeExecutionException0.getCause()));
                return;
            }
            x0.d.zza(runtimeExecutionException0);
            return;
        }
        catch(Exception exception0) {
            x0.d.zza(exception0);
            return;
        }
        if(j0 == null) {
            x0.onFailure(new NullPointerException("Continuation returned null"));
            return;
        }
        j0.addOnSuccessListener(l.a, x0);
        j0.addOnFailureListener(l.a, x0);
        j0.addOnCanceledListener(l.a, x0);
    }
}

