package o4;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import v4.a;

public final class f implements Parcelable.Creator {
    public f() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        ArrayList arrayList0 = null;
        int v1 = 0;
        boolean z = false;
        boolean z1 = false;
        boolean z2 = false;
        ArrayList arrayList1 = null;
        Account account0 = null;
        String s = null;
        String s1 = null;
        String s2 = null;
        while(parcel0.dataPosition() < v) {
            int v2 = a.readHeader(parcel0);
            switch(((char)v2)) {
                case 1: {
                    v1 = a.readInt(parcel0, v2);
                    break;
                }
                case 2: {
                    arrayList1 = a.createTypedList(parcel0, v2, Scope.CREATOR);
                    break;
                }
                case 3: {
                    account0 = (Account)a.createParcelable(parcel0, v2, Account.CREATOR);
                    break;
                }
                case 4: {
                    z = a.readBoolean(parcel0, v2);
                    break;
                }
                case 5: {
                    z1 = a.readBoolean(parcel0, v2);
                    break;
                }
                case 6: {
                    z2 = a.readBoolean(parcel0, v2);
                    break;
                }
                case 7: {
                    s = a.createString(parcel0, v2);
                    break;
                }
                case 8: {
                    s1 = a.createString(parcel0, v2);
                    break;
                }
                case 9: {
                    arrayList0 = a.createTypedList(parcel0, v2, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                }
                case 10: {
                    s2 = a.createString(parcel0, v2);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v2);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new GoogleSignInOptions(v1, arrayList1, account0, z, z1, z2, s, s1, GoogleSignInOptions.a(arrayList0), s2);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new GoogleSignInOptions[v];
    }
}

