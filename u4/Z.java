package u4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.List;
import v4.a;

public final class z implements Parcelable.Creator {
    public z() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        List list0 = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 2: {
                    list0 = a.createTypedList(parcel0, v2, MethodInvocation.CREATOR);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new TelemetryData(v1, list0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new TelemetryData[v];
    }
}

