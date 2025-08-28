package o4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import v4.a;

public final class d implements Parcelable.Creator {
    public d() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        int v1 = 0;
        String s = null;
        String s1 = null;
        String s2 = null;
        String s3 = null;
        Uri uri0 = null;
        String s4 = null;
        String s5 = null;
        ArrayList arrayList0 = null;
        String s6 = null;
        String s7 = null;
        long v2 = 0L;
        while(parcel0.dataPosition() < v) {
            int v3 = a.readHeader(parcel0);
            switch(((char)v3)) {
                case 1: {
                    v1 = a.readInt(parcel0, v3);
                    break;
                }
                case 2: {
                    s = a.createString(parcel0, v3);
                    break;
                }
                case 3: {
                    s1 = a.createString(parcel0, v3);
                    break;
                }
                case 4: {
                    s2 = a.createString(parcel0, v3);
                    break;
                }
                case 5: {
                    s3 = a.createString(parcel0, v3);
                    break;
                }
                case 6: {
                    uri0 = (Uri)a.createParcelable(parcel0, v3, Uri.CREATOR);
                    break;
                }
                case 7: {
                    s4 = a.createString(parcel0, v3);
                    break;
                }
                case 8: {
                    v2 = a.readLong(parcel0, v3);
                    break;
                }
                case 9: {
                    s5 = a.createString(parcel0, v3);
                    break;
                }
                case 10: {
                    arrayList0 = a.createTypedList(parcel0, v3, Scope.CREATOR);
                    break;
                }
                case 11: {
                    s6 = a.createString(parcel0, v3);
                    break;
                }
                case 12: {
                    s7 = a.createString(parcel0, v3);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v3);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new GoogleSignInAccount(v1, s, s1, s2, s3, uri0, s4, v2, s5, arrayList0, s6, s7);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new GoogleSignInAccount[v];
    }
}

