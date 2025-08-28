package ce;

import java.net.Proxy.Type;
import kotlin.jvm.internal.A;
import okhttp3.d0;
import okhttp3.w0;

public final class k {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String get(w0 w00, Proxy.Type proxy$Type0) {
        A.checkNotNullParameter(w00, "request");
        A.checkNotNullParameter(proxy$Type0, "proxyType");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(w00.method());
        stringBuilder0.append(' ');
        k k0 = k.INSTANCE;
        k0.getClass();
        if(w00.isHttps() || proxy$Type0 != Proxy.Type.HTTP) {
            stringBuilder0.append(k0.requestPath(w00.url()));
        }
        else {
            stringBuilder0.append(w00.url());
        }
        stringBuilder0.append(" HTTP/1.1");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final String requestPath(d0 d00) {
        A.checkNotNullParameter(d00, "url");
        String s = d00.encodedPath();
        String s1 = d00.encodedQuery();
        return s1 == null ? s : s + '?' + s1;
    }
}

