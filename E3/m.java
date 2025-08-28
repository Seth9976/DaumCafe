package e3;

import com.google.android.datatransport.cct.internal.ClientInfo.ClientType;

public final class m extends w {
    public ClientInfo.ClientType a;
    public b b;

    @Override  // e3.w
    public x build() {
        return new n(this.a, this.b);
    }

    @Override  // e3.w
    public w setAndroidClientInfo(b b0) {
        this.b = b0;
        return this;
    }

    @Override  // e3.w
    public w setClientType(ClientInfo.ClientType clientInfo$ClientType0) {
        this.a = clientInfo$ClientType0;
        return this;
    }
}

