package s4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.zzs;
import v4.a;

public final class w implements Parcelable.Creator {
    public w() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        String s = null;
        boolean z = false;
        boolean z1 = false;
        IBinder iBinder0 = null;
        while(parcel0.dataPosition() < v) {
            int v1 = a.readHeader(parcel0);
            switch(((char)v1)) {
                case 1: {
                    s = a.createString(parcel0, v1);
                    break;
                }
                case 2: {
                    iBinder0 = a.readIBinder(parcel0, v1);
                    break;
                }
                case 3: {
                    z = a.readBoolean(parcel0, v1);
                    break;
                }
                case 4: {
                    z1 = a.readBoolean(parcel0, v1);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v1);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zzs(s, iBinder0, z, z1);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zzs[v];
    }
}

