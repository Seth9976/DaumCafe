package com.kakao.adfit.n;

import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.g;
import com.kakao.adfit.p.d;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import org.json.JSONObject;

public final class l extends e {
    private final U7.l q;

    public l(String s, U7.l l0, U7.l l1) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(l1, "onError");
        super(0, s, new androidx.compose.ui.graphics.colorspace.A(l1, 4));
        this.q = l0;
    }

    private static final void a(U7.l l0, VolleyError volleyError0) {
        A.checkNotNullParameter(l0, "$onError");
        l0.invoke(volleyError0.getMessage());
    }

    @Override  // com.kakao.adfit.common.volley.e
    public g a(d d0) {
        g g0;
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
            g0 = g.a(this.d(s), com.kakao.adfit.q.e.a(d0));
            A.checkNotNullExpressionValue(g0, "{\n            val data =…ders(response))\n        }");
        }
        catch(Exception exception0) {
            g0 = g.a(new VolleyError(exception0.getMessage()));
            A.checkNotNullExpressionValue(g0, "{\n            Response.e…ror(e.message))\n        }");
        }
        return g0;
    }

    public void a(n n0) {
        A.checkNotNullParameter(n0, "response");
        this.q.invoke(n0);
    }

    @Override  // com.kakao.adfit.common.volley.e
    public void a(Object object0) {
        this.a(((n)object0));
    }

    private final n d(String s) {
        JSONObject jSONObject0 = new JSONObject(s);
        String s1 = jSONObject0.optString("eacid");
        A.checkNotNullExpressionValue(s1, "eacid");
        if(T.isBlank(s1)) {
            String s2 = jSONObject0.optString("errorCode");
            A.checkNotNullExpressionValue(s2, "errorCode");
            throw T.isBlank(s2) ? new VolleyError("No eacid") : new VolleyError("No eacid [errorCode = " + s2 + ']');
        }
        return new n(s1);
    }

    public static void y(U7.l l0, VolleyError volleyError0) {
        l.a(l0, volleyError0);
    }
}

