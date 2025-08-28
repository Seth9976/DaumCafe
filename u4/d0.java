package u4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;
import v4.a;

public final class d0 implements Parcelable.Creator {
    public d0() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        Bundle bundle0 = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration0 = null;
        int v1 = 0;
        Feature[] arr_feature = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    bundle0 = a.createBundle(parcel0, v2);
                    break;
                }
                case 2: {
                    arr_feature = (Feature[])a.createTypedArray(parcel0, v2, Feature.CREATOR);
                    break;
                }
                case 3: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 4: {
                    connectionTelemetryConfiguration0 = (ConnectionTelemetryConfiguration)a.createParcelable(parcel0, v2, ConnectionTelemetryConfiguration.CREATOR);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        Object object0 = new zzj();  // 初始化器: Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V
        object0.b = bundle0;
        object0.c = arr_feature;
        object0.d = v1;
        object0.e = connectionTelemetryConfiguration0;
        return object0;
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzj[v];
    }
}

