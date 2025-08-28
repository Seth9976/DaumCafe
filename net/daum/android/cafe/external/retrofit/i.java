package net.daum.android.cafe.external.retrofit;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.B0;
import net.daum.android.cafe.util.b;
import net.daum.android.cafe.util.c0;
import okhttp3.e0;
import okhttp3.v0;

public abstract class i {
    public static final v0 access$createRequestBuilder(e0 e00) {
        v0 v00 = ((ce.i)e00).request().newBuilder();
        v0 v01 = v00.header("X-Daumcafe-OS-Name", "android");
        A.checkNotNullExpressionValue("6.5.1", "getVersionName(...)");
        v0 v02 = v01.header("AppVersion", "6.5.1");
        String s = B0.getUserAgent();
        A.checkNotNullExpressionValue(s, "getUserAgent(...)");
        v0 v03 = v02.header("User-Agent", s).header("Connection", "close");
        String s1 = c0.getDefaultLocaleListString();
        A.checkNotNullExpressionValue(s1, "getDefaultLocaleListString(...)");
        v0 v04 = v03.header("Accept-Language", s1);
        String s2 = LoginFacade.INSTANCE.getDaumLoginCookieString();
        String s3 = "";
        if(s2 == null) {
            s2 = "";
        }
        v04.header("Cookie", s2).method(((ce.i)e00).request().method(), ((ce.i)e00).request().body());
        if(b.isReady()) {
            String s4 = b.getGoogleAdid().getId();
            if(s4 != null) {
                s3 = s4;
            }
            v00.header("X-ADID", s3).header("X-ADID-LIMIT-TRACKING", String.valueOf(b.getGoogleAdid().isLimitAdTrackingEnabled()));
        }
        return v00;
    }
}

