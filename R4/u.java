package r4;

import N4.k;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzs;

public abstract class u {
    public final int a;
    public final k b;
    public final int c;
    public final Bundle d;

    public u(int v, int v1, Bundle bundle0) {
        super();
        this.b = new k();
        this.a = v;
        this.c = v1;
        this.d = bundle0;
    }

    public abstract void a(Bundle arg1);

    public abstract boolean b();

    public final void c(zzs zzs0) {
        if(Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + this.toString() + " with " + zzs0.toString());
        }
        this.b.setException(zzs0);
    }

    public final void d(Bundle bundle0) {
        if(Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + this.toString() + " with " + bundle0);
        }
        this.b.setResult(bundle0);
    }

    @Override
    public final String toString() {
        return "Request { what=" + this.c + " id=" + this.a + " oneWay=" + this.b() + "}";
    }
}

