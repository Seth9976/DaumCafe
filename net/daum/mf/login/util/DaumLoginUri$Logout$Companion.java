package net.daum.mf.login.util;

import U7.l;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.mf.login.model.DaumLoginServerHost;

public final class DaumLoginUri.Logout.Companion {
    public DaumLoginUri.Logout.Companion(s s0) {
        super();
    }

    public final net.daum.mf.login.util.s parse(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        DaumLoginUri.Companion daumLoginUri$Companion0 = u.Companion;
        List list0 = h0.listOf(new String[]{"accounts", "logout.do"});
        String s = "";
        if(DaumLoginUri.Companion.access$matches(daumLoginUri$Companion0, uri0, net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1.INSTANCE, list0)) {
            String s1 = uri0.getQueryParameter("url");
            if(s1 != null) {
                s = s1;
            }
            return new net.daum.mf.login.util.s(s);
        }
        List list1 = h0.listOf(new String[]{"kakao_accounts", "logout"});
        if(!DaumLoginUri.Companion.access$matches(daumLoginUri$Companion0, uri0, net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2.INSTANCE, list1)) {
            List list2 = f0.listOf("logout");
            if(!DaumLoginUri.Companion.access$matches(daumLoginUri$Companion0, uri0, net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3.INSTANCE, list2)) {
                return null;
            }
        }
        String s2 = uri0.getQueryParameter("continue");
        if(s2 != null) {
            s = s2;
        }
        return new net.daum.mf.login.util.s(s);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1();
            }

            public net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DaumLoginServerHost)object0));
            }

            public final String invoke(DaumLoginServerHost daumLoginServerHost0) {
                A.checkNotNullParameter(daumLoginServerHost0, "it");
                return daumLoginServerHost0.getDaumLogin();
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2();
            }

            public net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DaumLoginServerHost)object0));
            }

            public final String invoke(DaumLoginServerHost daumLoginServerHost0) {
                A.checkNotNullParameter(daumLoginServerHost0, "it");
                return daumLoginServerHost0.getKakaoAccount();
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3();
            }

            public net.daum.mf.login.util.DaumLoginUri.Logout.Companion.parse.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DaumLoginServerHost)object0));
            }

            public final String invoke(DaumLoginServerHost daumLoginServerHost0) {
                A.checkNotNullParameter(daumLoginServerHost0, "it");
                return daumLoginServerHost0.getKakaoAccount();
            }
        }

    }

    public final net.daum.mf.login.util.s parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }
}

