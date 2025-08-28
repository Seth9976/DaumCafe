package m4;

import android.os.Bundle;
import android.os.Parcel;

public final class a extends b3.a implements c {
    @Override  // m4.c
    public final Bundle a(Bundle bundle0) {
        Parcel parcel0 = Parcel.obtain();
        parcel0.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        b3.c.a(parcel0, bundle0);
        Parcel parcel1 = Parcel.obtain();
        try {
            try {
                this.a.transact(1, parcel0, parcel1, 0);
                parcel1.readException();
            }
            catch(RuntimeException runtimeException0) {
                parcel1.recycle();
                throw runtimeException0;
            }
        }
        catch(Throwable throwable0) {
            parcel0.recycle();
            throw throwable0;
        }
        parcel0.recycle();
        Bundle bundle1 = (Bundle)b3.c.a(parcel1, Bundle.CREATOR);
        parcel1.recycle();
        return bundle1;
    }
}

