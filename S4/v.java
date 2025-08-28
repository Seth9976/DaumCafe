package s4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.zzq;
import v4.a;

public final class v implements Parcelable.Creator {
    public v() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        boolean z = false;
        int v1 = 0;
        String s = null;
        int v2 = 0;
        while(parcel0.dataPosition() < v) {
            int v3 = a.readHeader(parcel0);
            switch(((char)v3)) {
                case 1: {
                    z = a.readBoolean(parcel0, v3);
                    break;
                }
                case 2: {
                    s = a.createString(parcel0, v3);
                    break;
                }
                case 3: {
                    v2 = a.readInt(parcel0, v3);
                    break;
                }
                case 4: {
                    v1 = a.readInt(parcel0, v3);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v3);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zzq(s, v2, v1, z);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzq[v];
    }
}

