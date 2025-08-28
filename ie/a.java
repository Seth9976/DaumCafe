package ie;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import kotlin.collections.f0;

public final class a extends ProxySelector {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/net/ProxySelector;-><init>()V
    }

    @Override
    public void connectFailed(URI uRI0, SocketAddress socketAddress0, IOException iOException0) {
    }

    @Override
    public List select(URI uRI0) {
        if(uRI0 == null) {
            throw new IllegalArgumentException("uri must not be null");
        }
        return f0.listOf(Proxy.NO_PROXY);
    }
}

