package net.daum.mf.login.util;

import B.e;
import U7.l;
import android.net.Uri.Builder;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.T;
import net.daum.mf.login.model.DaumLoginPhase;
import net.daum.mf.login.model.DaumLoginServerHost;

public final class DaumLoginUri.Companion {
    public static final DaumLoginUri.Companion a;
    public static final Regex b;

    static {
        DaumLoginUri.Companion.a = new DaumLoginUri.Companion();  // 初始化器: Ljava/lang/Object;-><init>()V
        DaumLoginUri.Companion.b = new Regex("^https?", RegexOption.IGNORE_CASE);
    }

    public static boolean a(Uri uri0, l l0, List list0) {
        String s = uri0.getScheme();
        String s1 = "";
        if(s == null) {
            s = "";
        }
        if(!DaumLoginUri.Companion.b.matches(s)) {
            return false;
        }
        a a0 = DaumLoginPhase.getEntries();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
        for(Object object0: a0) {
            arrayList0.add(((String)l0.invoke(new DaumLoginServerHost(((DaumLoginPhase)object0)))));
        }
        Regex regex0 = new Regex(e.o("^(", s0.joinToString$default(arrayList0, "|", null, null, 0, null, DaumLoginUri.Companion.matches.hosts.2.INSTANCE, 30, null), ")$"), RegexOption.IGNORE_CASE);
        String s2 = uri0.getHost();
        if(s2 != null) {
            s1 = s2;
        }
        if(!regex0.matches(s1)) {
            return false;
        }
        List list1 = uri0.getPathSegments();
        int v = 0;
        for(Object object1: list0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            A.checkNotNull(list1);
            if(!N.equals(((String)s0.getOrNull(list1, v)), ((String)object1), true)) {
                return false;
            }
            ++v;
        }
        return true;
    }

    public static final boolean access$matches(DaumLoginUri.Companion daumLoginUri$Companion0, Uri uri0, l l0, List list0) {
        daumLoginUri$Companion0.getClass();
        return DaumLoginUri.Companion.a(uri0, l0, list0);
    }

    public final String getLogoutUrl(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        String s = new Uri.Builder().scheme("https").authority(new DaumLoginServerHost(daumLoginPhase0).getDaumLogin()).path("/accounts/logout.do").toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static String getLogoutUrl$default(DaumLoginUri.Companion daumLoginUri$Companion0, DaumLoginPhase daumLoginPhase0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginPhase0 = DaumLoginPhase.PRODUCTION;
        }
        return daumLoginUri$Companion0.getLogoutUrl(daumLoginPhase0);
    }

    public final String getMailCreationUrl(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        String s = new Uri.Builder().scheme("https").authority(new DaumLoginServerHost(daumLoginPhase0).getDaumAccount()).path("/mail/create").appendQueryParameter("platform", "android").toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static String getMailCreationUrl$default(DaumLoginUri.Companion daumLoginUri$Companion0, DaumLoginPhase daumLoginPhase0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginPhase0 = DaumLoginPhase.PRODUCTION;
        }
        return daumLoginUri$Companion0.getMailCreationUrl(daumLoginPhase0);
    }

    public final String getMyInfoUrl(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        String s = new Uri.Builder().scheme("https").authority(new DaumLoginServerHost(daumLoginPhase0).getDaumMember()).path("/m/home.daum").toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static String getMyInfoUrl$default(DaumLoginUri.Companion daumLoginUri$Companion0, DaumLoginPhase daumLoginPhase0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginPhase0 = DaumLoginPhase.PRODUCTION;
        }
        return daumLoginUri$Companion0.getMyInfoUrl(daumLoginPhase0);
    }

    public final String getSsoLoginUrl(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        String s = new Uri.Builder().scheme("https").authority(new DaumLoginServerHost(daumLoginPhase0).getKakaoAccount()).path("/weblogin/sso_login.html").appendQueryParameter("token_type", "api").toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static String getSsoLoginUrl$default(DaumLoginUri.Companion daumLoginUri$Companion0, DaumLoginPhase daumLoginPhase0, int v, Object object0) {
        if((v & 1) != 0) {
            daumLoginPhase0 = DaumLoginPhase.PRODUCTION;
        }
        return daumLoginUri$Companion0.getSsoLoginUrl(daumLoginPhase0);
    }

    public final boolean isSsoTokenLoginUrl(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            List list0 = h0.listOf(new String[]{"accounts", "kakaossotokenlogin.do"});
            return DaumLoginUri.Companion.a(uri0, net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1.INSTANCE, list0);
        }
        return false;

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/mf/login/model/DaumLoginServerHost;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1 extends Lambda implements l {
            public static final net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1 INSTANCE;

            static {
                net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1.INSTANCE = new net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1();
            }

            public net.daum.mf.login.util.DaumLoginUri.Companion.isSsoTokenLoginUrl.1() {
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

    }

    public final u parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNull(uri0);
            u u0 = p.Companion.parse(uri0);
            if(u0 == null) {
                u0 = q.Companion.parse(uri0);
                if(u0 == null) {
                    u0 = t.Companion.parse(uri0);
                    if(u0 == null) {
                        u0 = s.Companion.parse(uri0);
                        if(u0 == null) {
                            u0 = h.INSTANCE.parse(uri0);
                            if(u0 == null) {
                                u0 = j.Companion.parse(uri0);
                                if(u0 == null) {
                                    u0 = o.INSTANCE.parse(uri0);
                                    if(u0 == null) {
                                        u0 = n.Companion.parse(uri0);
                                        if(u0 == null) {
                                            return net.daum.mf.login.util.l.Companion.parse(uri0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return u0;
        }
        return null;
    }
}

