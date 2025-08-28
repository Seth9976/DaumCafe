package C5;

import Z5.a;
import Z5.b;
import u4.s;

public final class h implements b {
    public static final h zza;

    static {
        h.zza = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // Z5.b
    public final void handle(a a0) {
        boolean z = ((A5.b)a0.getPayload()).enabled;
        Class class0 = f.class;
        __monitor_enter(class0);
        try {
            ((f)s.checkNotNull(f.c)).a.zza(z);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }
}

