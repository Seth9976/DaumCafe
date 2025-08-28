package r4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.cloudmessaging.CloudMessage;
import v4.a;

public final class h implements Parcelable.Creator {
    public h() {
        super();
    }

    @Override  // android.os.Parcelable$Creator
    public final Object createFromParcel(Parcel parcel0) {
        int v = a.validateObjectHeader(parcel0);
        Intent intent0 = null;
        while(parcel0.dataPosition() < v) {
            int v1 = a.readHeader(parcel0);
            if(((char)v1) == 1) {
                intent0 = (Intent)a.createParcelable(parcel0, v1, Intent.CREATOR);
            }
            else {
                a.skipUnknownField(parcel0, v1);
            }
        }
        a.ensureAtEnd(parcel0, v);
        return new CloudMessage(intent0);
    }

    @Override  // android.os.Parcelable$Creator
    public final Object[] newArray(int v) {
        return new CloudMessage[v];
    }
}

