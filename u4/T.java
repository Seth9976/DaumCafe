package u4;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

public final class t {
    public RootTelemetryConfiguration a;
    public static t b;
    public static final RootTelemetryConfiguration c;

    static {
        t.c = new RootTelemetryConfiguration(0, false, false, 0, 0);
    }

    public RootTelemetryConfiguration getConfig() {
        return this.a;
    }

    public static t getInstance() {
        Class class0 = t.class;
        __monitor_enter(class0);
        try {
            if(t.b == null) {
                t.b = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return t.b;
    }

    public final void zza(RootTelemetryConfiguration rootTelemetryConfiguration0) {
        __monitor_enter(this);
        try {
            if(rootTelemetryConfiguration0 == null) {
                this.a = t.c;
                goto label_3;
            }
            goto label_5;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_3:
        __monitor_exit(this);
        return;
        try {
        label_5:
            if(this.a == null || this.a.getVersion() < rootTelemetryConfiguration0.getVersion()) {
                this.a = rootTelemetryConfiguration0;
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }
}

