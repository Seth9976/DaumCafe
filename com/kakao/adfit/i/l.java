package com.kakao.adfit.i;

import androidx.compose.animation.j0;
import com.kakao.adfit.n.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

public final class l {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final l a(JSONObject jSONObject0) {
            A.checkNotNullParameter(jSONObject0, "json");
            return new l(p.e(jSONObject0, "name"), p.e(jSONObject0, "version"));
        }
    }

    private String a;
    private String b;
    public static final a c;

    static {
        l.c = new a(null);
    }

    public l(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    public final JSONObject a() {
        JSONObject jSONObject0 = new JSONObject().putOpt("name", this.a).putOpt("version", this.b);
        A.checkNotNullExpressionValue(jSONObject0, "JSONObject()\n           …Opt(KEY_VERSION, version)");
        return jSONObject0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        return A.areEqual(this.a, ((l)object0).a) ? A.areEqual(this.b, ((l)object0).b) : false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        String s = this.b;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MatrixPackage(name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", version=");
        return j0.q(stringBuilder0, this.b, ')');
    }
}

