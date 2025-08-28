package okhttp3;

import Zd.c;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.ByteString;

public final class k0 {
    public final ByteString a;
    public j0 b;
    public final ArrayList c;

    public k0() {
        this(null, 1, null);
    }

    public k0(String s) {
        A.checkNotNullParameter(s, "boundary");
        super();
        this.a = ByteString.Companion.encodeUtf8(s);
        this.b = o0.MIXED;
        this.c = new ArrayList();
    }

    public k0(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = UUID.randomUUID().toString();
            A.checkNotNullExpressionValue(s, "randomUUID().toString()");
        }
        this(s);
    }

    public final k0 addFormDataPart(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        this.addPart(n0.Companion.createFormData(s, s1));
        return this;
    }

    public final k0 addFormDataPart(String s, String s1, B0 b00) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(b00, "body");
        this.addPart(n0.Companion.createFormData(s, s1, b00));
        return this;
    }

    public final k0 addPart(B0 b00) {
        A.checkNotNullParameter(b00, "body");
        this.addPart(n0.Companion.create(b00));
        return this;
    }

    public final k0 addPart(Z z0, B0 b00) {
        A.checkNotNullParameter(b00, "body");
        this.addPart(n0.Companion.create(z0, b00));
        return this;
    }

    public final k0 addPart(n0 n00) {
        A.checkNotNullParameter(n00, "part");
        this.c.add(n00);
        return this;
    }

    public final o0 build() {
        ArrayList arrayList0 = this.c;
        if(arrayList0.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        j0 j00 = this.b;
        List list0 = c.toImmutableList(arrayList0);
        return new o0(this.a, j00, list0);
    }

    public final k0 setType(j0 j00) {
        A.checkNotNullParameter(j00, "type");
        if(!A.areEqual(j00.type(), "multipart")) {
            throw new IllegalArgumentException(("multipart != " + j00).toString());
        }
        this.b = j00;
        return this;
    }
}

