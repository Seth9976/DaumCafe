package net.daum.mf.login.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlinx.coroutines.l;
import net.daum.mf.login.DaumLoginSdk;
import net.daum.mf.login.a;
import net.daum.mf.login.model.DaumLoginWebCallback;

public final class f {
    public static final f INSTANCE;
    public static final LinkedHashMap a;
    public static final Regex b;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.a = new LinkedHashMap();
        f.b = new Regex(".*kakao[0-9a-fA-F]+(-[a-z]+[0-9a-z_]*(\\.[a-z]+[0-9a-z_]*)*)?(://|%(25)*3[aA]%(25)*2[fF]%(25)*2[fF])oauth.*");
    }

    public static final Map access$getKakaoLoginSuccessMap$p() {
        return f.a;
    }

    public final Regex getOAuthRegex() {
        return f.b;
    }

    public final boolean reloadWeb(WebView webView0) {
        if(webView0 == null) {
            return false;
        }
        String s = webView0.getUrl();
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            String s1 = uri0.getHost();
            if(s1 != null && !T.isBlank(s1) && new Regex("(?:.*\\.)?(?:kakao\\.com|daum\\.net)$").matches(s1)) {
                A.checkNotNull(uri0);
                if(p.Companion.parse(uri0) == null && q.Companion.parse(uri0) == null && s.Companion.parse(uri0) == null && t.Companion.parse(uri0) == null) {
                    webView0.reload();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean shouldOverrideUrlLoading(WebView webView0, String s, DaumLoginWebCallback daumLoginWebCallback0) {
        long v;
        A.checkNotNullParameter(daumLoginWebCallback0, "callback");
        if(webView0 == null) {
            return false;
        }
        if(s != null && !T.isBlank(s)) {
            p p0 = p.Companion.parse(s);
            if(p0 != null) {
                Context context0 = webView0.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                Activity activity0 = b.INSTANCE.findActivity(context0);
                if(activity0 != null) {
                    DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1 daumLoginInternalWebViewUtils$overrideLogin$uiLogin$10 = new DaumLoginInternalWebViewUtils.overrideLogin.uiLogin.1(activity0, daumLoginWebCallback0, p0);
                    l.launch$default(a.INSTANCE.getMain(), null, null, new DaumLoginInternalWebViewUtils.overrideLogin.1(daumLoginWebCallback0, p0, daumLoginInternalWebViewUtils$overrideLogin$uiLogin$10, null), 3, null);
                    return true;
                }
            }
            q q0 = q.Companion.parse(s);
            Regex regex0 = f.b;
            String s1 = "";
            if(q0 != null) {
                LinkedHashMap linkedHashMap0 = f.a;
                Long long0 = (Long)linkedHashMap0.get(s);
                if(long0 == null) {
                    linkedHashMap0.clear();
                    v = 0L;
                }
                else {
                    v = (long)long0;
                }
                if(v == 0L || SystemClock.elapsedRealtime() >= v + 5000L) {
                    String s2 = Uri.parse(s).getEncodedQuery();
                    if(s2 == null) {
                        s2 = "";
                    }
                    if(!regex0.matches(s2)) {
                        Context context1 = webView0.getContext();
                        A.checkNotNullExpressionValue(context1, "getContext(...)");
                        Activity activity1 = b.INSTANCE.findActivity(context1);
                        if(activity1 != null) {
                            DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1 daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$10 = new DaumLoginInternalWebViewUtils.overrideKakaoLogin.uiLogin.1(activity1, daumLoginWebCallback0, q0, s);
                            l.launch$default(a.INSTANCE.getMain(), null, null, new DaumLoginInternalWebViewUtils.overrideKakaoLogin.1(s, daumLoginWebCallback0, q0, daumLoginInternalWebViewUtils$overrideKakaoLogin$uiLogin$10, null), 3, null);
                            return true;
                        }
                    }
                }
            }
            s s3 = s.Companion.parse(s);
            if(s3 != null) {
                Context context2 = webView0.getContext();
                A.checkNotNullExpressionValue(context2, "getContext(...)");
                Activity activity2 = b.INSTANCE.findActivity(context2);
                if(activity2 != null) {
                    DaumLoginInternalWebViewUtils.overrideLogout.1 daumLoginInternalWebViewUtils$overrideLogout$10 = new DaumLoginInternalWebViewUtils.overrideLogout.1(daumLoginWebCallback0, s3);
                    DaumLoginInternalWebViewUtils.overrideLogout.2 daumLoginInternalWebViewUtils$overrideLogout$20 = new DaumLoginInternalWebViewUtils.overrideLogout.2(daumLoginWebCallback0);
                    DaumLoginSdk.INSTANCE.startLogoutWithAlert(activity2, daumLoginInternalWebViewUtils$overrideLogout$10, daumLoginInternalWebViewUtils$overrideLogout$20);
                    return true;
                }
            }
            t t0 = t.Companion.parse(s);
            if(t0 != null) {
                Context context3 = webView0.getContext();
                A.checkNotNullExpressionValue(context3, "getContext(...)");
                Activity activity3 = b.INSTANCE.findActivity(context3);
                if(activity3 != null) {
                    String s4 = Uri.parse(s).getEncodedQuery();
                    if(s4 != null) {
                        s1 = s4;
                    }
                    if(!regex0.matches(s1)) {
                        DaumLoginInternalWebViewUtils.overrideAccountIntegration.1 daumLoginInternalWebViewUtils$overrideAccountIntegration$10 = new DaumLoginInternalWebViewUtils.overrideAccountIntegration.1(daumLoginWebCallback0, t0);
                        DaumLoginInternalWebViewUtils.overrideAccountIntegration.2 daumLoginInternalWebViewUtils$overrideAccountIntegration$20 = new DaumLoginInternalWebViewUtils.overrideAccountIntegration.2(daumLoginWebCallback0);
                        DaumLoginSdk.INSTANCE.startAccountIntegration(activity3, daumLoginInternalWebViewUtils$overrideAccountIntegration$10, daumLoginInternalWebViewUtils$overrideAccountIntegration$20);
                        return true;
                    }
                }
            }
            net.daum.mf.login.util.l l0 = net.daum.mf.login.util.l.Companion.parse(s);
            if(l0 != null) {
                l.launch$default(a.INSTANCE.getMain(), null, null, new DaumLoginInternalWebViewUtils.overrideGlue.1.1(daumLoginWebCallback0, l0, null), 3, null);
                return true;
            }
            if(o.INSTANCE.parse(s) != null) {
                l.launch$default(a.INSTANCE.getMain(), null, null, new DaumLoginInternalWebViewUtils.overrideGlue.2(daumLoginWebCallback0, null), 3, null);
                return true;
            }
        }
        return false;
    }
}

