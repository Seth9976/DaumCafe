package e3;

import V5.d;
import V5.e;
import V5.f;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo.NetworkType;

public final class h implements e {
    public static final h a;
    public static final d b;
    public static final d c;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.b = d.of("networkType");
        h.c = d.of("mobileSubtype");
    }

    public void encode(E e0, f f0) {
        NetworkConnectionInfo.NetworkType networkConnectionInfo$NetworkType0 = e0.getNetworkType();
        f0.add(h.b, networkConnectionInfo$NetworkType0);
        NetworkConnectionInfo.MobileSubtype networkConnectionInfo$MobileSubtype0 = e0.getMobileSubtype();
        f0.add(h.c, networkConnectionInfo$MobileSubtype0);
    }

    @Override  // V5.e
    public void encode(Object object0, Object object1) {
        this.encode(((E)object0), ((f)object1));
    }
}

