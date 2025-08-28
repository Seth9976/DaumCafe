package e3;

import com.google.android.datatransport.cct.internal.ClientInfo.ClientType;

public abstract class x {
    public x() {
        super();
    }

    public static w builder() {
        return new m();  // 初始化器: Le3/w;-><init>()V
    }

    public abstract b getAndroidClientInfo();

    public abstract ClientInfo.ClientType getClientType();
}

