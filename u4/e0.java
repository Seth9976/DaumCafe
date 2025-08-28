package u4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import v4.a;

public final class e0 implements Parcelable.Creator {
    public e0() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        RootTelemetryConfiguration rootTelemetryConfiguration0 = null;
        int[] arr_v = null;
        int[] arr_v1 = null;
        boolean z = false;
        boolean z1 = false;
        int v1 = 0;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    rootTelemetryConfiguration0 = (RootTelemetryConfiguration)a.createParcelable(parcel0, v2, RootTelemetryConfiguration.CREATOR);
                    break;
                }
                case 2: {
                    z = a.readBoolean(parcel0, v2);
                    break;
                }
                case 3: {
                    z1 = a.readBoolean(parcel0, v2);
                    break;
                }
                case 4: {
                    arr_v = a.createIntArray(parcel0, v2);
                    break;
                }
                case 5: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 6: {
                    arr_v1 = a.createIntArray(parcel0, v2);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration0, z, z1, arr_v, v1, arr_v1);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new ConnectionTelemetryConfiguration[v];
    }
}

