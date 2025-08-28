package v;

import android.util.Log;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import java.util.concurrent.Executor;

public final class l implements Y {
    public final z b;

    public l(z z0) {
        super();
        this.b = z0;
    }

    public void onChanged(Boolean boolean0) {
        if(boolean0.booleanValue()) {
            z z0 = this.b;
            if(z0.i()) {
                z0.n(z0.getString(m0.fingerprint_not_recognized));
            }
            Q q0 = z0.c;
            if(q0.o) {
                Executor executor0 = q0.e;
                if(executor0 == null) {
                    executor0 = new O();
                }
                executor0.execute(new h(z0));
            }
            else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            Q q1 = z0.c;
            if(q1.v == null) {
                q1.v = new X();
            }
            Q.f(q1.v, Boolean.FALSE);
        }
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((Boolean)object0));
    }
}

