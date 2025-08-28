package L4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import v4.a;

public final class i implements Parcelable.Creator {
    public i() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        ConnectionResult connectionResult0 = null;
        zav zav0 = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 2: {
                    connectionResult0 = (ConnectionResult)a.createParcelable(parcel0, v2, ConnectionResult.CREATOR);
                    break;
                }
                case 3: {
                    zav0 = (zav)a.createParcelable(parcel0, v2, zav.CREATOR);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new zak(v1, connectionResult0, zav0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new zak[v];
    }
}

