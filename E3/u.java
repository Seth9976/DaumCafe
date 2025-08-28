package e3;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.NetworkType;

public final class u extends E {
    public final NetworkConnectionInfo.NetworkType a;
    public final NetworkConnectionInfo.MobileSubtype b;

    public u(NetworkConnectionInfo.NetworkType networkConnectionInfo$NetworkType0, NetworkConnectionInfo.MobileSubtype networkConnectionInfo$MobileSubtype0) {
        super();
        this.a = networkConnectionInfo$NetworkType0;
        this.b = networkConnectionInfo$MobileSubtype0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof E) {
            NetworkConnectionInfo.NetworkType networkConnectionInfo$NetworkType0 = this.a;
            if(networkConnectionInfo$NetworkType0 == null) {
                if(((E)object0).getNetworkType() == null) {
                    return this.b == null ? ((E)object0).getMobileSubtype() == null : this.b.equals(((E)object0).getMobileSubtype());
                }
            }
            else if(networkConnectionInfo$NetworkType0.equals(((E)object0).getNetworkType())) {
                return this.b == null ? ((E)object0).getMobileSubtype() == null : this.b.equals(((E)object0).getMobileSubtype());
            }
            return false;
        }
        return false;
    }

    @Override  // e3.E
    public NetworkConnectionInfo.MobileSubtype getMobileSubtype() {
        return this.b;
    }

    @Override  // e3.E
    public NetworkConnectionInfo.NetworkType getNetworkType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        NetworkConnectionInfo.MobileSubtype networkConnectionInfo$MobileSubtype0 = this.b;
        if(networkConnectionInfo$MobileSubtype0 != null) {
            v = networkConnectionInfo$MobileSubtype0.hashCode();
        }
        return v ^ (v1 ^ 1000003) * 1000003;
    }

    @Override
    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}

