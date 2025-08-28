package w4;

import E4.a;
import E4.c;
import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;

public final class j extends a {
    public final void zae(TelemetryData telemetryData0) {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken(this.b);
        c.zac(parcel0, telemetryData0);
        try {
            this.a.transact(1, parcel0, null, 1);
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
    }
}

