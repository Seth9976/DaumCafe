package s4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import v4.a;

public final class n implements Parcelable.Creator {
    public n() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        String s = null;
        int v1 = 0;
        long v2 = -1L;
        while(parcel0.dataPosition() < v) {
            int v3 = a.readHeader(parcel0);
            switch(((char)v3)) {
                case 1: {
                    s = a.createString(parcel0, v3);
                    break;
                }
                case 2: {
                    v1 = a.readInt(parcel0, v3);
                    break;
                }
                case 3: {
                    v2 = a.readLong(parcel0, v3);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v3);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new Feature(s, v1, v2);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new Feature[v];
    }
}

