package com.kakao.adfit.d;

import U7.l;
import U7.q;
import com.kakao.adfit.a.h;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

public final class z0 extends h {
    public z0(String s, int v, Map map0, l l0, q q0) {
        static final class a extends Lambda implements l {
            public static final a a;

            static {
                a.a = new a();
            }

            public a() {
                super(1);
            }

            public final r0 a(JSONObject jSONObject0) {
                A.checkNotNullParameter(jSONObject0, "it");
                return w0.j(jSONObject0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.a(((JSONObject)object0));
            }
        }

        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(map0, "headers");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        super(s, a.a, v, map0, l0, q0);
    }
}

