package e3;

import com.google.android.datatransport.cct.internal.ClientInfo.ClientType;

public final class n extends x {
    public final ClientInfo.ClientType a;
    public final b b;

    public n(ClientInfo.ClientType clientInfo$ClientType0, b b0) {
        super();
        this.a = clientInfo$ClientType0;
        this.b = b0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof x) {
            ClientInfo.ClientType clientInfo$ClientType0 = this.a;
            if(clientInfo$ClientType0 == null) {
                if(((x)object0).getClientType() == null) {
                    return this.b == null ? ((x)object0).getAndroidClientInfo() == null : this.b.equals(((x)object0).getAndroidClientInfo());
                }
            }
            else if(clientInfo$ClientType0.equals(((x)object0).getClientType())) {
                return this.b == null ? ((x)object0).getAndroidClientInfo() == null : this.b.equals(((x)object0).getAndroidClientInfo());
            }
            return false;
        }
        return false;
    }

    @Override  // e3.x
    public b getAndroidClientInfo() {
        return this.b;
    }

    @Override  // e3.x
    public ClientInfo.ClientType getClientType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        b b0 = this.b;
        if(b0 != null) {
            v = b0.hashCode();
        }
        return v ^ (v1 ^ 1000003) * 1000003;
    }

    @Override
    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}

