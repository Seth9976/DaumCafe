package p4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import v4.a;

public final class c implements Parcelable.Creator {
    public c() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        Bundle bundle0 = null;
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
                    bundle0 = a.createBundle(parcel0, v3);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v3);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new GoogleSignInOptionsExtensionParcelable(v1, v2, bundle0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new GoogleSignInOptionsExtensionParcelable[v];
    }
}

