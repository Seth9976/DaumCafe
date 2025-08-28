package s4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.zzo;
import v4.a;

public final class u implements Parcelable.Creator {
    public u() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        String s = null;
        IBinder iBinder0 = null;
        boolean z = false;
        boolean z1 = false;
        boolean z2 = false;
        while(parcel0.dataPosition() < v) {
            int v1 = a.readHeader(parcel0);
            switch(((char)v1)) {
                case 1: {
                    s = a.createString(parcel0, v1);
                    break;
                }
                case 2: {
                    z = a.readBoolean(parcel0, v1);
                    break;
                }
                case 3: {
                    z1 = a.readBoolean(parcel0, v1);
                    break;
                }
                case 4: {
                    iBinder0 = a.readIBinder(parcel0, v1);
                    break;
                }
                case 5: {
                    z2 = a.readBoolean(parcel0, v1);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v1);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zzo(s, z, z1, iBinder0, z2);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzo[v];
    }
}

