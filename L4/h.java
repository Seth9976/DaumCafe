package L4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.signin.internal.zai;
import v4.a;

public final class h implements Parcelable.Creator {
    public h() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        zat zat0 = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 2: {
                    zat0 = (zat)a.createParcelable(parcel0, v2, zat.CREATOR);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zai(v1, zat0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zai[v];
    }
}

