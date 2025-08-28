package t4;

import N4.j;
import N4.k;
import androidx.collection.f;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.s;
import java.util.Set;

public final class g1 {
    public final f a;
    public final f b;
    public final k c;
    public int d;
    public boolean e;

    public g1(Iterable iterable0) {
        super();
        this.b = new f();
        this.c = new k();
        this.e = false;
        this.a = new f();
        for(Object object0: iterable0) {
            b b0 = ((n)(((s)object0))).getApiKey();
            this.a.put(b0, null);
        }
        this.d = this.a.keySet().size();
    }

    public final j zaa() {
        return this.c.getTask();
    }

    public final Set zab() {
        return this.a.keySet();
    }

    public final void zac(b b0, ConnectionResult connectionResult0, String s) {
        f f0 = this.a;
        f0.put(b0, connectionResult0);
        f f1 = this.b;
        f1.put(b0, s);
        --this.d;
        if(!connectionResult0.isSuccess()) {
            this.e = true;
        }
        if(this.d == 0) {
            k k0 = this.c;
            if(this.e) {
                k0.setException(new AvailabilityException(f0));
                return;
            }
            k0.setResult(f1);
        }
    }
}

