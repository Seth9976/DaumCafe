package net.daum.mf.login.util;

import U7.l;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.mf.login.model.DaumLoginServerHost;

public final class DaumLoginUri.Unify.Companion {
    public DaumLoginUri.Unify.Companion(s s0) {
        super();
    }

    public final t parse(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        DaumLoginUri.Companion daumLoginUri$Companion0 = u.Companion;
        List list0 = h0.listOf(new String[]{"integration", "start"});
        if(!DaumLoginUri.Companion.access$matches(daumLoginUri$Companion0, uri0, net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1.INSTANCE, list0)) {
            List list1 = h0.listOf(new String[]{"weblogin", "unify_campaign"});
            if(!DaumLoginUri.Companion.access$matches(daumLoginUri$Companion0, uri0, net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2.INSTANCE, list1)) {
                return null;
            }
        }
        String s = uri0.getQueryParameter("continue");
        if(s == null) {
            s = uri0.getQueryParameter("rtnUrl");
        }
        if(s == null) {
            s = "";
        }
        return new t(s);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1();
            }

            public net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DaumLoginServerHost)object0));
            }

            public final String invoke(DaumLoginServerHost daumLoginServerHost0) {
                A.checkNotNullParameter(daumLoginServerHost0, "it");
                return daumLoginServerHost0.getDaumAccount();
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2();
            }

            public net.daum.mf.login.util.DaumLoginUri.Unify.Companion.parse.2() {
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

    public final t parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            return this.parse(uri0);
        }
        return null;
    }
}

