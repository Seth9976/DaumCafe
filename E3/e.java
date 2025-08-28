package e3;

import V5.d;
import V5.f;
import com.google.android.datatransport.cct.internal.ClientInfo.ClientType;

public final class e implements V5.e {
    public static final e a;
    public static final d b;
    public static final d c;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.b = d.of("clientType");
        e.c = d.of("androidClientInfo");
    }

    public void encode(x x0, f f0) {
        ClientInfo.ClientType clientInfo$ClientType0 = x0.getClientType();
        f0.add(e.b, clientInfo$ClientType0);
        b b0 = x0.getAndroidClientInfo();
        f0.add(e.c, b0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((x)object0), ((f)object1));
    }
}

