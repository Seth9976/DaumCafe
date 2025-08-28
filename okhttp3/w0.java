package okhttp3;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class w0 {
    public final d0 a;
    public final String b;
    public final Z c;
    public final B0 d;
    public final Map e;
    public p f;

    @f
    public final B0 -deprecated_body() {
        return this.d;
    }

    @f
    public final p -deprecated_cacheControl() {
        return this.cacheControl();
    }

    @f
    public final Z -deprecated_headers() {
        return this.c;
    }

    @f
    public final String -deprecated_method() {
        return this.b;
    }

    @f
    public final d0 -deprecated_url() {
        return this.a;
    }

    public w0(d0 d00, String s, Z z0, B0 b00, Map map0) {
        A.checkNotNullParameter(d00, "url");
        A.checkNotNullParameter(s, "method");
        A.checkNotNullParameter(z0, "headers");
        A.checkNotNullParameter(map0, "tags");
        super();
        this.a = d00;
        this.b = s;
        this.c = z0;
        this.d = b00;
        this.e = map0;
    }

    public final B0 body() {
        return this.d;
    }

    public final p cacheControl() {
        p p0 = this.f;
        if(p0 == null) {
            p0 = p.Companion.parse(this.c);
            this.f = p0;
        }
        return p0;
    }

    public final Map getTags$okhttp() {
        return this.e;
    }

    public final String header(String s) {
        A.checkNotNullParameter(s, "name");
        return this.c.get(s);
    }

    public final List headers(String s) {
        A.checkNotNullParameter(s, "name");
        return this.c.values(s);
    }

    public final Z headers() {
        return this.c;
    }

    public final boolean isHttps() {
        return this.a.isHttps();
    }

    public final String method() {
        return this.b;
    }

    public final v0 newBuilder() {
        return new v0(this);
    }

    public final Object tag() {
        return this.tag(Object.class);
    }

    public final Object tag(Class class0) {
        A.checkNotNullParameter(class0, "type");
        return class0.cast(this.e.get(class0));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Request{method=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", url=");
        stringBuilder0.append(this.a);
        Z z0 = this.c;
        if(z0.size() != 0) {
            stringBuilder0.append(", headers=[");
            int v = 0;
            for(Object object0: z0) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                String s = (String)((Pair)object0).component1();
                String s1 = (String)((Pair)object0).component2();
                if(v > 0) {
                    stringBuilder0.append(", ");
                }
                stringBuilder0.append(s);
                stringBuilder0.append(':');
                stringBuilder0.append(s1);
                ++v;
            }
            stringBuilder0.append(']');
        }
        Map map0 = this.e;
        if(!map0.isEmpty()) {
            stringBuilder0.append(", tags=");
            stringBuilder0.append(map0);
        }
        stringBuilder0.append('}');
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "StringBuilder().apply(builderAction).toString()");
        return s2;
    }

    public final d0 url() {
        return this.a;
    }
}

