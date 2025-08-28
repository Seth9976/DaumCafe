package net.daum.android.cafe.external.retrofit;

import ce.i;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.setting.l;
import okhttp3.D0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.w0;

public abstract class w implements h0 {
    public static final int $stable = 8;
    public boolean a;

    public w() {
        super();
    }

    public static w0 a(w0 w00, String s) {
        return w00.newBuilder().url(w00.url().newBuilder().host(d0.Companion.get(s).host()).build()).build();
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        w0 w00 = ((i)e00).request();
        if(this.a) {
            w00 = w.a(w00, this.serverUrl());
        }
        if(l.isDev() && SettingManager.getUseMockServerDummyData()) {
            D0 d00 = ((i)e00).proceed(w.a(w00, this.mockServerUrl()));
            if(d00.code() == 404) {
                d00.close();
                return ((i)e00).proceed(w00);
            }
            return d00;
        }
        return ((i)e00).proceed(w00);
    }

    public final boolean isBaseServerChanged() {
        return this.a;
    }

    public abstract String mockServerUrl();

    public abstract String serverUrl();

    public final void setBaseServerChanged(boolean z) {
        this.a = z;
    }
}

