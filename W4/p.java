package w4;

import E4.d;
import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.TelemetryData;
import t4.z;
import u4.w;
import u4.y;

public final class p extends n implements w {
    public static final j k;
    public static final int zab;

    static {
        i i0 = new i();
        p.k = new j("ClientTelemetry.API", new o(), i0);  // 初始化器: Lcom/google/android/gms/common/api/a;-><init>()V
    }

    public p(Context context0, y y0) {
        super(context0, p.k, y0, m.DEFAULT_SETTINGS);
    }

    @Override  // u4.w
    public final N4.j log(TelemetryData telemetryData0) {
        t4.y y0 = z.builder();
        y0.setFeatures(new Feature[]{d.zaa});
        y0.setAutoResolveMissingFeatures(false);
        y0.run(new w4.n(telemetryData0));
        return this.doBestEffortWrite(y0.build());
    }
}

