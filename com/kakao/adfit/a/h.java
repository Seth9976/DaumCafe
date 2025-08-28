package com.kakao.adfit.a;

import Bd.g;
import U7.l;
import U7.q;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.AdParseError;
import com.kakao.adfit.common.volley.ServerError;
import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.n.f;
import com.kakao.adfit.p.b;
import com.kakao.adfit.p.d;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class h extends e {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    private final l q;
    private final int r;
    private final Map s;
    private final l t;
    private final q u;
    public static final a v;

    static {
        h.v = new a(null);
    }

    public h(String s, l l0, int v, Map map0, l l1, q q0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "createOrNull");
        A.checkNotNullParameter(map0, "headers");
        A.checkNotNullParameter(l1, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        super(0, s, new g(q0, 19));
        this.q = l0;
        this.r = v;
        this.s = map0;
        this.t = l1;
        this.u = q0;
        this.a(false);
        this.a(new com.kakao.adfit.p.a(3000, 0, 0.0f));
    }

    private final j a(String s, List list0) {
        JSONObject jSONObject0 = new JSONObject(s);
        String s1 = jSONObject0.optString("status");
        if(!A.areEqual(s1, "OK")) {
            if(!A.areEqual(s1, "NO_AD")) {
                throw s1 == null || T.isBlank(s1) ? new AdParseError(AdError.INVALID_AD, "No status", null, 4, null) : new AdParseError(AdError.INVALID_AD, "Invalid status: [status = " + s1 + ']', null, 4, null);
            }
            n n0 = o.a(jSONObject0, "options");
            throw new AdParseError(AdError.NO_AD, "No AD", n0);
        }
        String s2 = jSONObject0.optString("id");
        if(s2 == null || T.isBlank(s2)) {
            throw new AdParseError(AdError.INVALID_AD, "No id", null, 4, null);
        }
        JSONArray jSONArray0 = jSONObject0.optJSONArray("ads");
        if(jSONArray0 == null) {
            throw new AdParseError(AdError.INVALID_AD, "No ads", null, 4, null);
        }
        int v = jSONArray0.length();
        Integer integer0 = v;
        String s3 = null;
        if(v <= 0) {
            integer0 = null;
        }
        if(integer0 == null) {
            throw new AdParseError(AdError.INVALID_AD, "Empty ads", null, 4, null);
        }
        int v1 = (int)integer0;
        ArrayList arrayList0 = new ArrayList(Math.min(this.r, v1));
        for(int v2 = 0; v2 < v1; ++v2) {
            l l0 = this.q;
            JSONObject jSONObject1 = jSONArray0.optJSONObject(v2);
            if(jSONObject1 != null) {
                com.kakao.adfit.a.a a0 = (com.kakao.adfit.a.a)l0.invoke(jSONObject1);
                if(a0 != null) {
                    arrayList0.add(a0);
                }
            }
        }
        if(arrayList0.isEmpty()) {
            throw new AdParseError(AdError.INVALID_AD, "Invalid ads: [ads = " + jSONArray0 + ']', null, 4, null);
        }
        Object object0 = null;
        n n1 = o.a(jSONObject0, "options");
        for(Object object1: list0) {
            if(A.areEqual(((b)object1).a(), "X-Kakao-Ad-Inspection")) {
                object0 = object1;
                break;
            }
        }
        if(((b)object0) != null) {
            s3 = ((b)object0).b();
        }
        boolean z = A.areEqual(s3, "true");
        A.checkNotNullExpressionValue(s2, "id");
        return new j(s, s2, arrayList0, n1, z);
    }

    private static final void a(q q0, VolleyError volleyError0) {
        A.checkNotNullParameter(q0, "$onError");
        if(volleyError0 instanceof AdParseError) {
            Integer integer0 = ((AdParseError)volleyError0).a();
            String s = volleyError0.getMessage();
            A.checkNotNull(s);
            q0.invoke(integer0, s, ((AdParseError)volleyError0).b());
            return;
        }
        q0.invoke(AdError.HTTP_FAILED.getErrorCode(), "response error[" + volleyError0 + ']', null);
        if(volleyError0 instanceof ServerError) {
            d d0 = volleyError0.a;
            if(d0 != null) {
                switch(d0.a) {
                    case 400: {
                        f.b("Check your client ID, please.");
                        break;
                    }
                    case 403: {
                        f.b("Check your package name and client ID, please.");
                    }
                }
            }
        }
    }

    @Override  // com.kakao.adfit.common.volley.e
    public com.kakao.adfit.common.volley.g a(d d0) {
        com.kakao.adfit.common.volley.g g0;
        String s;
        A.checkNotNullParameter(d0, "response");
        try {
            try {
                A.checkNotNullExpressionValue(d0.b, "response.data");
                Charset charset0 = Charset.forName(com.kakao.adfit.q.e.a(d0.c));
                A.checkNotNullExpressionValue(charset0, "forName(HttpHeaderParser…harset(response.headers))");
                s = new String(d0.b, charset0);
            }
            catch(UnsupportedEncodingException unused_ex) {
                A.checkNotNullExpressionValue(d0.b, "response.data");
                s = new String(d0.b, kotlin.text.e.UTF_8);
            }
            g0 = com.kakao.adfit.common.volley.g.a(this.a(s, (d0.d == null ? h0.emptyList() : d0.d)), com.kakao.adfit.q.e.a(d0));
            A.checkNotNullExpressionValue(g0, "{\n            val data =…ders(response))\n        }");
        }
        catch(AdParseError adParseError0) {
            g0 = com.kakao.adfit.common.volley.g.a(adParseError0);
            A.checkNotNullExpressionValue(g0, "{\n            Response.error(e)\n        }");
        }
        catch(Exception exception0) {
            g0 = com.kakao.adfit.common.volley.g.a(new AdParseError(AdError.INVALID_AD, "response parsing error[" + exception0 + ']', null, 4, null));
            A.checkNotNullExpressionValue(g0, "{\n            Response.e…ng error[$e]\"))\n        }");
        }
        return g0;
    }

    public void a(j j0) {
        A.checkNotNullParameter(j0, "response");
        this.t.invoke(j0);
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a(Object object0) {
        this.a(((j)object0));
    }

    @Override  // com.kakao.adfit.common.volley.e
    public Map f() {
        return this.s;
    }
}

