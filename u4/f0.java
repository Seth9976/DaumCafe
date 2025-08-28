package u4;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import v4.a;
import v4.b;

public final class f0 implements Parcelable.Creator {
    public f0() {
        super();
    }

    public static void a(GetServiceRequest getServiceRequest0, Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, getServiceRequest0.b);
        b.writeInt(parcel0, 2, getServiceRequest0.c);
        b.writeInt(parcel0, 3, getServiceRequest0.d);
        b.writeString(parcel0, 4, getServiceRequest0.e, false);
        b.writeIBinder(parcel0, 5, getServiceRequest0.f, false);
        b.writeTypedArray(parcel0, 6, getServiceRequest0.g, v, false);
        b.writeBundle(parcel0, 7, getServiceRequest0.h, false);
        b.writeParcelable(parcel0, 8, getServiceRequest0.i, v, false);
        b.writeTypedArray(parcel0, 10, getServiceRequest0.j, v, false);
        b.writeTypedArray(parcel0, 11, getServiceRequest0.k, v, false);
        b.writeBoolean(parcel0, 12, getServiceRequest0.l);
        b.writeInt(parcel0, 13, getServiceRequest0.m);
        b.writeBoolean(parcel0, 14, getServiceRequest0.n);
        b.writeString(parcel0, 15, getServiceRequest0.zza(), false);
        b.finishObjectHeader(parcel0, v1);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        Bundle bundle0 = new Bundle();
        Scope[] arr_scope = GetServiceRequest.p;
        Bundle bundle1 = bundle0;
        Feature[] arr_feature = GetServiceRequest.q;
        Feature[] arr_feature1 = arr_feature;
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        boolean z = false;
        int v4 = 0;
        boolean z1 = false;
        String s = null;
        IBinder iBinder0 = null;
        Account account0 = null;
        String s1 = null;
        while(parcel0.dataPosition() < v) {
            int v5 = a.readHeader(parcel0);
            switch(((char)v5)) {
                case 1: {
                    v1 = a.readInt(parcel0, v5);
                    break;
                }
                case 2: {
                    v2 = a.readInt(parcel0, v5);
                    break;
                }
                case 3: {
                    v3 = a.readInt(parcel0, v5);
                    break;
                }
                case 4: {
                    s = a.createString(parcel0, v5);
                    break;
                }
                case 5: {
                    iBinder0 = a.readIBinder(parcel0, v5);
                    break;
                }
                case 6: {
                    arr_scope = (Scope[])a.createTypedArray(parcel0, v5, Scope.CREATOR);
                    break;
                }
                case 7: {
                    bundle1 = a.createBundle(parcel0, v5);
                    break;
                }
                case 8: {
                    account0 = (Account)a.createParcelable(parcel0, v5, Account.CREATOR);
                    break;
                }
                case 10: {
                    arr_feature = (Feature[])a.createTypedArray(parcel0, v5, Feature.CREATOR);
                    break;
                }
                case 11: {
                    arr_feature1 = (Feature[])a.createTypedArray(parcel0, v5, Feature.CREATOR);
                    break;
                }
                case 12: {
                    z = a.readBoolean(parcel0, v5);
                    break;
                }
                case 13: {
                    v4 = a.readInt(parcel0, v5);
                    break;
                }
                case 14: {
                    z1 = a.readBoolean(parcel0, v5);
                    break;
                }
                case 15: {
                    s1 = a.createString(parcel0, v5);
                    break;
                }
                default: {
                    a.skipUnknownField(parcel0, v5);
                }
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new GetServiceRequest(v1, v2, v3, s, iBinder0, arr_scope, bundle1, account0, arr_feature, arr_feature1, z, v4, z1, s1);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new GetServiceRequest[v];
    }
}

