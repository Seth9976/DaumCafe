package D5;

import C5.b;
import J4.c;
import java.util.Set;

public final class g implements a {
    public final b a;

    public g(c c0, b b0) {
        super();
        this.a = b0;
        c0.registerOnMeasurementEventListener(new f(this));
    }

    @Override  // D5.a
    public final b zza() {
        return this.a;
    }

    @Override  // D5.a
    public final void zza(Set set0) {
    }

    @Override  // D5.a
    public final void zzb() {
    }
}

