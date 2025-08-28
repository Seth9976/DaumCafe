package okhttp3.internal.connection;

import ce.i;
import kotlin.jvm.internal.A;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;

public final class a implements h0 {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        return i.copy$okhttp$default(((i)e00), 0, ((i)e00).getCall$okhttp().initExchange$okhttp(((i)e00)), null, 0, 0, 0, 61, null).proceed(((i)e00).getRequest$okhttp());
    }
}

