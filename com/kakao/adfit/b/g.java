package com.kakao.adfit.b;

import U7.l;
import U7.q;
import com.kakao.adfit.a.h;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

public final class g extends h {
    public g(String s, int v, l l0, q q0) {
        static final class a extends Lambda implements l {
            public static final a a;

            static {
                a.a = new a();
            }

            public a() {
                super(1);
            }

            public final com.kakao.adfit.b.a a(JSONObject jSONObject0) {
                A.checkNotNullParameter(jSONObject0, "it");
                return d.a(jSONObject0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.a(((JSONObject)object0));
            }
        }

        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        Map map0 = Collections.emptyMap();
        A.checkNotNullExpressionValue(map0, "emptyMap()");
        super(s, a.a, v, map0, l0, q0);
    }
}

