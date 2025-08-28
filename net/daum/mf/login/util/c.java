package net.daum.mf.login.util;

import android.webkit.CookieManager;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.T;
import kotlin.text.e;
import okhttp3.G;
import okhttp3.d0;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static String a(String s) {
        Object object0;
        byte[] arr_b = s.getBytes(e.UTF_8);
        A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
        byte[] arr_b1 = MessageDigest.getInstance("SHA-256").digest(arr_b);
        try {
            char[] arr_c = new char[arr_b1.length * 2];
            for(int v = 0; v < arr_b1.length; ++v) {
                int v1 = arr_b1[v];
                arr_c[v * 2] = "0123456789abcdef".charAt((v1 & 0xFF) >>> 4);
                arr_c[v * 2 + 1] = "0123456789abcdef".charAt(v1 & 15);
            }
            object0 = new String(arr_c);
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return ((String)object0) == null ? "" : ((String)object0);
    }

    public final void expireLoginCookies() {
        try {
            CookieManager cookieManager0 = CookieManager.getInstance();
            cookieManager0.setCookie("https://daum.net", "TS=0; max-age=0; domain=daum.net; path=/; secure; httponly");
            cookieManager0.setCookie("https://daum.net", "HTS=\"\"; max-age=0; domain=daum.net; path=/; secure; httponly");
            cookieManager0.setCookie("https://daum.net", "HM_CU=\"\"; max-age=0; domain=daum.net; path=/; secure");
            cookieManager0.setCookie("https://daum.net", "PROF=\"\"; max-age=0; domain=daum.net; path=/; secure; httponly");
            cookieManager0.setCookie("https://daum.net", "ALID=\"\"; max-age=0; domain=daum.net; path=/; secure; httponly");
            cookieManager0.setCookie("https://daum.net", "LSID=\"\"; max-age=0; domain=daum.net; path=/; secure; httponly");
            cookieManager0.setCookie("https://daum.net", "ENAI=\"\"; max-age=0; domain=daum.net; path=/; secure; httponly");
        }
        catch(Throwable throwable0) {
            r.createFailure(throwable0);
        }
        try {
            CookieManager cookieManager1 = CookieManager.getInstance();
            cookieManager1.setCookie("https://kakao.com", "_kahai=0; max-age=0; domain=kakao.com; path=/; secure; httponly");
            cookieManager1.setCookie("https://kakao.com", "_kawlt=; max-age=0; domain=kakao.com; path=/; secure; httponly");
            cookieManager1.setCookie("https://kakao.com", "_kawltea=; max-age=0; domain=kakao.com; path=/; secure; httponly");
            cookieManager1.setCookie("https://kakao.com", "_karmt=; max-age=0; domain=kakao.com; path=/; secure; httponly");
            cookieManager1.setCookie("https://kakao.com", "_karmtea=; max-age=0; domain=kakao.com; path=/; secure; httponly");
        }
        catch(Throwable throwable1) {
            r.createFailure(throwable1);
        }
    }

    public final String getDaumLoginCookieString() {
        Object object0;
        try {
            object0 = Result.constructor-impl(CookieManager.getInstance().getCookie("https://daum.net"));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return (String)object0;
    }

    public final List getKakaoLoginCookies() {
        Object object1;
        List list1;
        try {
            String s = CookieManager.getInstance().getCookie("https://kakao.com");
            if(s == null) {
                list1 = null;
            }
            else {
                List list0 = T.split$default(s, new String[]{";"}, false, 0, 6, null);
                if(list0 == null) {
                    list1 = null;
                }
                else {
                    list1 = new ArrayList();
                    for(Object object0: list0) {
                        d0 d00 = d0.Companion.get("https://kakao.com");
                        G g0 = G.Companion.parse(d00, ((String)object0));
                        if(g0 != null) {
                            list1.add(g0);
                        }
                    }
                }
            }
            if(list1 == null) {
                list1 = h0.emptyList();
            }
            object1 = list1;
        }
        catch(Throwable throwable0) {
            object1 = Result.constructor-impl(r.createFailure(throwable0));
        }
        List list2 = h0.emptyList();
        if(Result.isFailure-impl(object1)) {
            object1 = list2;
        }
        return (List)object1;
    }

    public final boolean hasDaumLoginCookie() {
        Object object1;
        List list1;
        try {
            String s = CookieManager.getInstance().getCookie("https://daum.net");
            if(s == null) {
                list1 = null;
            }
            else {
                List list0 = T.split$default(s, new String[]{";"}, false, 0, 6, null);
                if(list0 == null) {
                    list1 = null;
                }
                else {
                    list1 = new ArrayList();
                    for(Object object0: list0) {
                        d0 d00 = d0.Companion.get("https://daum.net");
                        G g0 = G.Companion.parse(d00, ((String)object0));
                        if(g0 != null) {
                            ((ArrayList)list1).add(g0);
                        }
                    }
                }
            }
            if(list1 == null) {
                list1 = h0.emptyList();
            }
            object1 = list1;
        }
        catch(Throwable throwable0) {
            object1 = Result.constructor-impl(r.createFailure(throwable0));
        }
        List list2 = h0.emptyList();
        if(Result.isFailure-impl(object1)) {
            object1 = list2;
        }
        for(Object object2: ((List)object1)) {
            if(N.equals("HM_CU", ((G)object2).name(), true)) {
                return object2 != null;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public final boolean hasKakaoLoginCookie() {
        Object object4;
        boolean z;
        Object object1;
        try {
            Object object0 = null;
            List list0 = this.getKakaoLoginCookies();
            Iterator iterator0 = list0.iterator();
            while(true) {
                object1 = null;
                z = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object2 = iterator0.next();
                if(N.equals(((G)object2).name(), "_kawlt", true)) {
                    object0 = object2;
                    break;
                }
            }
            boolean z1 = false;
            if(object0 != null) {
                for(Object object3: list0) {
                    if(N.equals(((G)object3).name(), "_kawltea", true)) {
                        object1 = object3;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(((G)object1) == null || System.currentTimeMillis() / 1000L > Long.parseLong(((G)object1).value())) {
                    z = false;
                }
                z1 = z;
            }
            object4 = Boolean.valueOf(z1);
        }
        catch(Throwable throwable0) {
            object4 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object4)) {
            object4 = Boolean.FALSE;
        }
        return ((Boolean)object4).booleanValue();
    }

    public final boolean isKakaoAccountIdMatch(String s) {
        Object object2;
        boolean z;
        A.checkNotNullParameter(s, "accountId");
        try {
            Object object0 = null;
            Iterator iterator0 = this.getKakaoLoginCookies().iterator();
            while(true) {
                z = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object1 = iterator0.next();
                if(N.equals(((G)object1).name(), "_kahai", true)) {
                    object0 = object1;
                    break;
                }
            }
            if(((G)object0) == null) {
                z = false;
            }
            else {
                Locale locale0 = Locale.ROOT;
                String s1 = ((G)object0).value().toLowerCase(locale0);
                A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
                String s2 = c.a(s).toLowerCase(locale0);
                A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
                if(!A.areEqual(s1, s2)) {
                    z = false;
                }
            }
            object2 = Boolean.valueOf(z);
        }
        catch(Throwable throwable0) {
            object2 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object2)) {
            object2 = Boolean.FALSE;
        }
        return ((Boolean)object2).booleanValue();
    }
}

