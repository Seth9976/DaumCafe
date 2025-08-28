package net.daum.android.cafe.external.retrofit;

import java.util.concurrent.TimeUnit;
import okhttp3.r0;
import okhttp3.t0;

public final class a {
    public static final int $stable;

    public a() {
        super();
    }

    public final t0 createForCafe(boolean z, boolean z1) {
        r0 r00 = new r0().addInterceptor(new HeaderInterceptor(LoginStatus.Companion.from(z)));
        if(net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse()) {
            r00.addInterceptor(e.INSTANCE);
        }
        if(z1) {
            r00.addInterceptor(new b());
        }
        return r00.build();
    }

    public static t0 createForCafe$default(a a0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        return a0.createForCafe(z, z1);
    }

    public final t0 createForOtable(boolean z) {
        r0 r00 = new r0().addInterceptor(new HeaderInterceptor(LoginStatus.Companion.from(z)));
        if(net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse()) {
            r00.addInterceptor(k.INSTANCE);
        }
        return r00.build();
    }

    public static t0 createForOtable$default(a a0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return a0.createForOtable(z);
    }

    public final t0 createForUpload() {
        r0 r00 = new r0().addInterceptor(new HeaderInterceptor(null, 1, null));
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        return r00.connectTimeout(10L, timeUnit0).readTimeout(60L, timeUnit0).writeTimeout(60L, timeUnit0).build();
    }
}

