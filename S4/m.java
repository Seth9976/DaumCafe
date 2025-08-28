package s4;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import v4.a;

public final class m implements Parcelable.Creator {
    public m() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        PendingIntent pendingIntent0 = null;
        String s = null;
        int v2 = 0;
        while(parcel0.dataPosition() < v) {
            int v3 = a.readHeader(parcel0);
            switch(((char)v3)) {
                case 1: {
                    v1 = a.readInt(parcel0, v3);
                    break;
                }
                case 2: {
                    v2 = a.readInt(parcel0, v3);
                    break;
                }
                case 3: {
                    pendingIntent0 = (PendingIntent)a.createParcelable(parcel0, v3, PendingIntent.CREATOR);
                    break;
                }
                case 4: {
                    s = a.createString(parcel0, v3);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v3);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new ConnectionResult(v1, v2, pendingIntent0, s);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new ConnectionResult[v];
    }
}

