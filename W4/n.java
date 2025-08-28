package w4;

import N4.k;
import com.google.android.gms.common.internal.TelemetryData;
import t4.u;

public final class n implements u {
    public final TelemetryData zaa;

    public n(TelemetryData telemetryData0) {
        super();
        this.zaa = telemetryData0;
    }

    @Override  // t4.u
    public final void accept(Object object0, Object object1) {
        ((j)((q)object0).getService()).zae(this.zaa);
        ((k)object1).setResult(null);
    }
}

