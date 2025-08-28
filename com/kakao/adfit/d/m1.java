package com.kakao.adfit.d;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import com.kakao.adfit.a.d;
import com.kakao.adfit.a.n;
import com.kakao.adfit.a.o;
import com.kakao.adfit.n.d0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import org.json.JSONArray;
import org.json.JSONObject;

public final class m1 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final m1 a(Context context0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "adUnitId");
            return new m1(context0, "com.kakao.adfit.preference.diskbasedcache." + s, null);
        }

        public final m1 b(Context context0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "adUnitId");
            return new m1(context0, "com.kakao.adfit.preference.diskbasedcache.housead." + s, null);
        }
    }

    public static final class b {
        private final String a;
        private final r0 b;
        private final n c;
        private final boolean d;
        private final d e;
        private final d f;

        public b(String s, r0 r00, n n0, boolean z, d d0, d d1) {
            A.checkNotNullParameter(s, "id");
            A.checkNotNullParameter(r00, "nativeAd");
            A.checkNotNullParameter(d0, "timestamps");
            super();
            this.a = s;
            this.b = r00;
            this.c = n0;
            this.d = z;
            this.e = d0;
            this.f = d1;
        }

        public b(String s, r0 r00, n n0, boolean z, d d0, d d1, int v, s s1) {
            if((v & 0x20) != 0) {
                d1 = null;
            }
            this(s, r00, n0, z, d0, d1);
        }

        public final d a() {
            return this.f;
        }

        public final boolean b() {
            return this.d;
        }

        public final String c() {
            return this.a;
        }

        public final r0 d() {
            return this.b;
        }

        public final n e() {
            return this.c;
        }

        public final d f() {
            return this.e;
        }
    }

    private final SharedPreferences a;
    public static final a b;

    static {
        m1.b = new a(null);
    }

    private m1(Context context0, String s) {
        super();
        this.a = context0.getSharedPreferences(s, 0);
    }

    public m1(Context context0, String s, s s1) {
        this(context0, s);
    }

    private final JSONObject a(SharedPreferences sharedPreferences0, String s) {
        String s1 = this.b(sharedPreferences0, s);
        if(s1 != null) {
            try {
                return new JSONObject(s1);
            }
            catch(Exception unused_ex) {
            }
        }
        return null;
    }

    public final void a() {
        this.a.edit().clear().apply();
    }

    public final void a(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("expandableExposedTime")) {
            this.a.edit().putString("expandableExposedTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void a(String s, String s1, boolean z) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(s1, "response");
        SharedPreferences.Editor sharedPreferences$Editor0 = this.a.edit().clear().putString("id", s).putString("response", s1);
        if(z) {
            sharedPreferences$Editor0.putBoolean("hasAdInspectionHeader", true);
        }
        sharedPreferences$Editor0.putString("downloadedTime", String.valueOf(d0.a.a().a())).apply();
    }

    private final String b(SharedPreferences sharedPreferences0, String s) {
        return sharedPreferences0.getString(s, null);
    }

    public final b b() {
        boolean z;
        A.checkNotNullExpressionValue(this.a, "pref");
        String s = this.b(this.a, "id");
        if(s != null && s.length() != 0) {
            A.checkNotNullExpressionValue(this.a, "pref");
            JSONObject jSONObject0 = this.a(this.a, "response");
            if(jSONObject0 != null && jSONObject0.length() != 0) {
                if(!A.areEqual(s, jSONObject0.optString("id"))) {
                    this.a();
                    return null;
                }
                JSONArray jSONArray0 = jSONObject0.optJSONArray("ads");
                int v = jSONArray0 == null ? 0 : jSONArray0.length();
                r0 r00 = null;
                for(int v1 = 0; v1 < v; ++v1) {
                    A.checkNotNullExpressionValue(jSONArray0, "adsArray");
                    JSONObject jSONObject1 = jSONArray0.optJSONObject(v1);
                    if(jSONObject1 == null) {
                        r00 = null;
                    }
                    else {
                        A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(index)");
                        r00 = w0.j(jSONObject1);
                    }
                    if(r00 != null) {
                        break;
                    }
                }
                if(r00 == null) {
                    this.h(s);
                    return null;
                }
                n n0 = o.a(jSONObject0, "options");
                try {
                    z = false;
                    z = this.a.getBoolean("hasAdInspectionHeader", false);
                }
                catch(Exception unused_ex) {
                }
                A.checkNotNullExpressionValue(this.a, "pref");
                String s1 = this.b(this.a, "downloadedTime");
                Long long0 = s1 == null ? null : M.toLongOrNull(s1);
                if(long0 != null) {
                    com.kakao.adfit.n.d0.a d0$a0 = d0.a;
                    if(((long)long0) <= d0$a0.a().a()) {
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s2 = this.b(this.a, "renderedTime");
                        Long long1 = s2 == null ? null : M.toLongOrNull(s2);
                        if(long1 != null && (((long)long1) > d0$a0.a().a() || ((long)long0) > ((long)long1))) {
                            this.h(s);
                            return null;
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s3 = this.b(this.a, "exposedTime");
                        Long long2 = s3 == null ? null : M.toLongOrNull(s3);
                        if(long2 != null && (((long)long2) > d0$a0.a().a() || ((long)long0) > ((long)long2) || long1 == null || ((long)long1) > ((long)long2))) {
                            this.h(s);
                            return null;
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s4 = this.b(this.a, "viewableTime");
                        Long long3 = s4 == null ? null : M.toLongOrNull(s4);
                        if(long3 != null && (((long)long3) > d0$a0.a().a() || ((long)long0) > ((long)long3) || long1 == null || ((long)long1) > ((long)long3) || long2 == null || ((long)long2) > ((long)long3))) {
                            this.h(s);
                            return null;
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s5 = this.b(this.a, "firstClickTime");
                        Long long4 = s5 == null ? null : M.toLongOrNull(s5);
                        if(long4 != null && (((long)long4) > d0$a0.a().a() || ((long)long0) > ((long)long4) || long1 == null || ((long)long1) > ((long)long4))) {
                            this.h(s);
                            return null;
                        }
                        d d0 = new d(((long)long0), long1, long2, long3, long4);
                        if(r00.n() == null) {
                            return new b(s, r00, n0, z, d0, null, 0x20, null);
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s6 = this.b(this.a, "expandableRenderedTime");
                        Long long5 = s6 == null ? null : M.toLongOrNull(s6);
                        if(long5 != null && (((long)long5) > d0$a0.a().a() || ((long)long0) > ((long)long5))) {
                            this.h(s);
                            return null;
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s7 = this.b(this.a, "expandableExposedTime");
                        Long long6 = s7 == null ? null : M.toLongOrNull(s7);
                        if(long6 != null && (((long)long6) > d0$a0.a().a() || ((long)long0) > ((long)long6) || long5 == null || ((long)long5) > ((long)long6))) {
                            this.h(s);
                            return null;
                        }
                        A.checkNotNullExpressionValue(this.a, "pref");
                        String s8 = this.b(this.a, "expandableViewableTime");
                        Long long7 = s8 == null ? null : M.toLongOrNull(s8);
                        if(long7 != null && (((long)long7) > d0$a0.a().a() || ((long)long0) > ((long)long7) || long5 == null || ((long)long5) > ((long)long7) || long6 == null || ((long)long6) > ((long)long7))) {
                            this.h(s);
                            return null;
                        }
                        return new b(s, r00, n0, z, d0, new d(((long)long0), long5, long6, long7, null));
                    }
                }
                this.h(s);
                return null;
            }
            this.a();
        }
        return null;
    }

    public final void b(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("expandableRenderedTime")) {
            this.a.edit().putString("expandableRenderedTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void c(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("expandableViewableTime")) {
            this.a.edit().putString("expandableViewableTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void d(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("exposedTime")) {
            this.a.edit().putString("exposedTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void e(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("firstClickTime")) {
            this.a.edit().putString("firstClickTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void f(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("renderedTime")) {
            this.a.edit().putString("renderedTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void g(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id")) && !this.a.contains("viewableTime")) {
            this.a.edit().putString("viewableTime", String.valueOf(d0.a.a().a())).apply();
        }
    }

    public final void h(String s) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullExpressionValue(this.a, "pref");
        if(A.areEqual(s, this.b(this.a, "id"))) {
            this.a.edit().clear().apply();
        }
    }
}

