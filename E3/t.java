package e3;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.NetworkType;

public final class t extends D {
    public NetworkConnectionInfo.NetworkType a;
    public NetworkConnectionInfo.MobileSubtype b;

    @Override  // e3.D
    public E build() {
        return new u(this.a, this.b);
    }

    @Override  // e3.D
    public D setMobileSubtype(NetworkConnectionInfo.MobileSubtype networkConnectionInfo$MobileSubtype0) {
        this.b = networkConnectionInfo$MobileSubtype0;
        return this;
    }

    @Override  // e3.D
    public D setNetworkType(NetworkConnectionInfo.NetworkType networkConnectionInfo$NetworkType0) {
        this.a = networkConnectionInfo$NetworkType0;
        return this;
    }
}

