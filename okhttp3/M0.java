package okhttp3;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m0 {
    public m0(s s0) {
        super();
    }

    public final n0 create(B0 b00) {
        A.checkNotNullParameter(b00, "body");
        return this.create(null, b00);
    }

    public final n0 create(Z z0, B0 b00) {
        A.checkNotNullParameter(b00, "body");
        if((z0 == null ? null : z0.get("Content-Type")) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if((z0 == null ? null : z0.get("Content-Length")) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        return new n0(z0, b00, null);
    }

    public final n0 createFormData(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        return this.createFormData(s, null, A0.create$default(B0.Companion, s1, null, 1, null));
    }

    public final n0 createFormData(String s, String s1, B0 b00) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(b00, "body");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("form-data; name=");
        l0 l00 = o0.Companion;
        l00.appendQuotedString$okhttp(stringBuilder0, s);
        if(s1 != null) {
            stringBuilder0.append("; filename=");
            l00.appendQuotedString$okhttp(stringBuilder0, s1);
        }
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "StringBuilder().apply(builderAction).toString()");
        return this.create(new X().addUnsafeNonAscii("Content-Disposition", s2).build(), b00);
    }
}

