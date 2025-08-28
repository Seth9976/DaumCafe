package com.kakao.adfit.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.graphics.Point;
import android.net.Uri.Builder;
import android.net.Uri;
import android.view.Display;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.AdException;
import com.kakao.adfit.f.f;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.d;
import com.kakao.adfit.n.e;
import com.kakao.adfit.n.i;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.q;
import com.kakao.adfit.n.t;
import com.kakao.adfit.n.w;
import com.kakao.adfit.n.x;
import com.kakao.adfit.n.z;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;
import org.json.JSONObject;

public final class k {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    static final class b {
        private final Uri.Builder a;

        public b(String s) {
            A.checkNotNullParameter(s, "baseUrl");
            super();
            Uri.Builder uri$Builder0 = Uri.parse(s).buildUpon();
            A.checkNotNull(uri$Builder0);
            this.a = uri$Builder0;
        }

        public final void a(String s, String s1) {
            A.checkNotNullParameter(s, "key");
            Uri.Builder uri$Builder0 = this.a;
            if(s1 == null) {
                return;
            }
            uri$Builder0.appendQueryParameter(s, s1);
        }

        @Override
        public String toString() {
            String s = this.a.toString();
            A.checkNotNullExpressionValue(s, "builder.toString()");
            return s;
        }
    }

    private final String A;
    public static final a B;
    private static String C;
    private static String D;
    private final Context a;
    private String b;
    private String c;
    private final String d;
    private final String e;
    private int f;
    private final boolean g;
    private boolean h;
    private Map i;
    private int j;
    private int k;
    private String l;
    private String m;
    private final String n;
    private final boolean o;
    private final String p;
    private final String q;
    private final String r;
    private final String s;
    private final String t;
    private final long u;
    private Boolean v;
    private final boolean w;
    private final String x;
    private final String y;
    private final String z;

    static {
        k.B = new a(null);
    }

    public k(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.d = "android";
        this.e = "3.15.3";
        this.f = 1;
        boolean z = i.n();
        this.g = z;
        this.i = G0.emptyMap();
        String s = context0.getPackageName();
        A.checkNotNullExpressionValue(s, "context.packageName");
        this.l = s;
        this.m = x.b(context0);
        b0 b00 = b0.a;
        String s1 = null;
        if(A.areEqual(b00.c(), Boolean.TRUE) || A.areEqual(b00.b(), Boolean.FALSE)) {
            this.n = null;
            this.o = true;
        }
        else if(z) {
            this.n = "emulator";
            this.o = false;
        }
        else {
            e e0 = d.b(context0);
            A.checkNotNullExpressionValue(e0, "getInfo(context)");
            this.n = e0.b() ? null : e0.a();
            this.o = e0.b();
        }
        this.p = i.i();
        this.q = "Android";
        this.r = w.d();
        this.s = String.valueOf(this.a(context0));
        this.t = b00.c(context0);
        this.u = b00.b(context0);
        this.w = z.c(context0);
        q q0 = q.a;
        this.x = q0.c();
        Long long0 = q0.d();
        if(long0 != null) {
            s1 = long0.toString();
        }
        this.y = s1;
        this.z = q0.b();
        this.A = q0.e();
    }

    public k(com.kakao.adfit.a.b b0) {
        A.checkNotNullParameter(b0, "config");
        this(b0.a());
        this.b(b0.c());
        this.c(b0.h());
        this.a(b0.g());
        this.a(b0.j());
        this.v = (Boolean)b0.f().invoke();
        if(b0.b() > 0) {
            this.j = b0.b();
            this.k = (int)(b0.e() / 1000L);
        }
        if(!b0.d().isEmpty()) {
            this.i = b0.d();
        }
    }

    private final int a(Context context0) {
        switch(t.b(context0)) {
            case 1: {
                switch(t.a(context0)) {
                    case 1: {
                        return 4;
                    }
                    case 2: {
                        return 5;
                    }
                    case 3: {
                        return 6;
                    }
                    case 4: {
                        return 7;
                    }
                    default: {
                        return 3;
                    }
                }
            }
            case 2: {
                return 2;
            }
            case 3: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }

    public static String a(k k0, boolean z, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = "Y";
        }
        if((v & 2) != 0) {
            s1 = "N";
        }
        return k0.a(z, s, s1);
    }

    private final String a(Map map0) {
        if(!map0.isEmpty()) {
            JSONObject jSONObject0 = new JSONObject();
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                String s = (String)map$Entry0.getKey();
                if(!A.areEqual(s, "ukeyword") && !A.areEqual(s, "exckeywords")) {
                    try {
                        jSONObject0.put(((String)map$Entry0.getKey()), map$Entry0.getValue());
                    }
                    catch(Throwable unused_ex) {
                    }
                }
            }
            return jSONObject0.length() <= 0 ? null : jSONObject0.toString();
        }
        return null;
    }

    private final String a(boolean z, String s, String s1) {
        return z ? s : s1;
    }

    public final String a() {
        String s6;
        String s = this.b;
        if(s == null) {
            throw new AdException(AdError.SDK_EXCEPTION, "\"baseUrl\" is null");
        }
        String s1 = this.c;
        if(s1 == null) {
            throw new AdException(AdError.UNKNOWN_CLIENT_ID, "\"clientId\" is null");
        }
        Boolean boolean0 = this.v;
        if(boolean0 == null) {
            throw new AdException(AdError.SDK_EXCEPTION, "\"isForeground\" is null");
        }
        b k$b0 = new b(s);
        k$b0.a("id", s1);
        k$b0.a("sdktype", this.d);
        k$b0.a("sdkver", this.e);
        k$b0.a("cnt", String.valueOf(this.f));
        k$b0.a("test", this.a(this.h, "Y", null));
        k$b0.a("ctag", this.a(this.i));
        k$b0.a("ukeyword", ((String)this.i.get("ukeyword")));
        k$b0.a("exckeywords", ((String)this.i.get("exckeywords")));
        k$b0.a("rfseq", (this.j <= 0 ? null : String.valueOf(this.j)));
        k$b0.a("rfinterval", (this.k <= 0 ? null : String.valueOf(this.k)));
        k$b0.a("appid", this.l);
        k$b0.a("appver", this.m);
        k$b0.a("adid", this.n);
        k$b0.a("lmt", k.a(this, this.o, null, null, 3, null));
        k$b0.a("dev", this.p);
        k$b0.a("os", this.q);
        k$b0.a("osver", this.r);
        k$b0.a("network", this.s);
        k$b0.a("sdkid", this.t);
        k$b0.a("b", this.a(boolean0.booleanValue(), "F", "B"));
        k$b0.a("r", this.a(this.w, "R", "N"));
        k$b0.a("rwbdt", (this.u <= 0L ? null : String.valueOf(this.u)));
        k$b0.a("appkey", this.x);
        k$b0.a("appuserid", this.y);
        k$b0.a("accid", this.z);
        k$b0.a("eacid", this.A);
        b0 b00 = b0.a;
        if(!A.areEqual(b00.c(), Boolean.TRUE) && !A.areEqual(b00.b(), Boolean.FALSE)) {
            k$b0.a("appkey", this.x);
            k$b0.a("appuserid", this.y);
            k$b0.a("accid", this.z);
            k$b0.a("eacid", this.A);
        }
        Boolean boolean1 = b00.c();
        if(boolean1 != null) {
            k$b0.a("coppa", k.a(this, boolean1.booleanValue(), null, null, 3, null));
        }
        Boolean boolean2 = b00.b();
        if(boolean2 != null) {
            k$b0.a("gdpr", k.a(this, boolean2.booleanValue(), null, null, 3, null));
        }
        try {
            String s2 = "unknown";
            String s3 = this.a.getPackageName();
            String s4 = k.C;
            String s5 = k.D;
            if(s4 == null || s5 == null) {
                A.checkNotNullExpressionValue(s3, "packageName");
                Signature signature0 = x.b(this.a, s3);
                if(signature0 != null) {
                    if(s4 == null) {
                        s4 = x.a(signature0, "MD5");
                        if(!A.areEqual(s4, "unknown")) {
                            k.C = s4;
                        }
                    }
                    if(s5 == null) {
                        s5 = x.a(signature0, "SHA-1");
                        if(!A.areEqual(s5, "unknown")) {
                            k.D = s5;
                        }
                    }
                }
            }
            k$b0.a("apkhash", s4);
            k$b0.a("certificatehash", s5);
            A.checkNotNullExpressionValue(s3, "packageName");
            if(x.d(this.a, s3)) {
                k$b0.a("appactive", "Y");
            }
            k$b0.a("appinstaller", x.a(this.a, s3));
            k$b0.a("cpucount", String.valueOf(i.c()));
            k$b0.a("deviceuptime", String.valueOf(i.m()));
            k$b0.a("systemtimezone", i.l());
            if(i.g(this.a)) {
                k$b0.a("adbenabled", "Y");
            }
            if(i.j(this.a)) {
                k$b0.a("usbconnected", "Y");
            }
            Intent intent0 = i.b(this.a);
            if(intent0 != null) {
                float f = i.a(intent0);
                if(Float.compare(f, 0.0f) >= 0) {
                    s6 = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{f}, 1));
                    A.checkNotNullExpressionValue(s6, "format(locale, this, *args)");
                }
                else {
                    s6 = "unknown";
                }
                k$b0.a("batterylevel", s6);
                switch(i.b(intent0)) {
                    case 2: {
                        s2 = "charging";
                        break;
                    }
                    case 3: {
                        s2 = "unplugged";
                        break;
                    }
                    case 4: {
                        s2 = "notcharging";
                        break;
                    }
                    case 5: {
                        s2 = "full";
                    }
                }
                k$b0.a("batterystate", s2);
            }
            Display display0 = j.a(this.a);
            Point point0 = j.b(display0, null, 2, null);
            k$b0.a("screensize", point0.x + 'x' + point0.y);
            k$b0.a("deviceorientation", String.valueOf(j.a(display0)));
        }
        catch(Throwable throwable0) {
            f.a.a(throwable0);
        }
        String s7 = i.b();
        if(N.startsWith$default(this.p, s7, false, 2, null)) {
            k$b0.a("hwv", this.p);
        }
        else {
            k$b0.a("hwv", s7 + ' ' + this.p);
        }
        k$b0.a("language", i.f());
        k$b0.a("make", i.g());
        return k$b0.toString();
    }

    public final void a(int v) {
        this.f = v;
    }

    public final void a(String s) {
        A.checkNotNullParameter(s, "appId");
    }

    public final void a(boolean z) {
        this.h = z || this.g;
    }

    public final void b(String s) {
        if(s != null && !T.isBlank(s) == 1) {
            this.b = s;
        }
    }

    public final void c(String s) {
        if(s != null && !T.isBlank(s) == 1) {
            this.c = s;
        }
    }
}

