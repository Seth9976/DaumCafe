package D5;

import G5.d;
import G5.i;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;

public final class c implements i {
    public static final c zza;

    static {
        c.zza = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // G5.i
    public final Object create(d d0) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(d0);
    }
}

