package com.kakao.adfit.i;

import androidx.compose.animation.j0;
import com.kakao.adfit.n.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

public final class e {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final e a(JSONObject jSONObject0) {
            A.checkNotNullParameter(jSONObject0, "json");
            return new e(p.e(jSONObject0, "type"), p.e(jSONObject0, "uuid"));
        }
    }

    private String a;
    private String b;
    public static final a c;

    static {
        e.c = new a(null);
    }

    public e(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    public final JSONObject a() {
        JSONObject jSONObject0 = new JSONObject().putOpt("type", this.a).putOpt("uuid", this.b);
        A.checkNotNullExpressionValue(jSONObject0, "JSONObject()\n           …  .putOpt(KEY_UUID, uuid)");
        return jSONObject0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("MatrixDebugImage(type=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", uuid=");
        return j0.q(stringBuilder0, this.b, ')');
    }
}

