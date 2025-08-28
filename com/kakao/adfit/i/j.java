package com.kakao.adfit.i;

import androidx.compose.animation.j0;
import com.kakao.adfit.n.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

public final class j {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final j a(JSONObject jSONObject0) {
            A.checkNotNullParameter(jSONObject0, "json");
            return new j(p.e(jSONObject0, "formatted"));
        }
    }

    private String a;
    public static final a b;

    static {
        j.b = new a(null);
    }

    public j(String s) {
        super();
        this.a = s;
    }

    public final JSONObject a() {
        JSONObject jSONObject0 = new JSONObject().putOpt("formatted", this.a);
        A.checkNotNullExpressionValue(jSONObject0, "JSONObject()\n           …KEY_FORMATTED, formatted)");
        return jSONObject0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? A.areEqual(this.a, ((j)object0).a) : false;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("MatrixMessage(formatted="), this.a, ')');
    }
}

