package okhttp3;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class w {
    public final String a;
    public final Map b;

    @f
    public final Map -deprecated_authParams() {
        return this.b;
    }

    @f
    public final Charset -deprecated_charset() {
        return this.charset();
    }

    @f
    public final String -deprecated_realm() {
        return this.realm();
    }

    @f
    public final String -deprecated_scheme() {
        return this.a;
    }

    public w(String s, String s1) {
        A.checkNotNullParameter(s, "scheme");
        A.checkNotNullParameter(s1, "realm");
        Map map0 = Collections.singletonMap("realm", s1);
        A.checkNotNullExpressionValue(map0, "singletonMap(\"realm\", realm)");
        this(s, map0);
    }

    public w(String s, Map map0) {
        A.checkNotNullParameter(s, "scheme");
        A.checkNotNullParameter(map0, "authParams");
        super();
        this.a = s;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            String s1 = (String)((Map.Entry)object0).getKey();
            String s2 = (String)((Map.Entry)object0).getValue();
            linkedHashMap0.put((s1 == null ? null : z.m(Locale.US, "US", s1, Locale.US, "this as java.lang.String).toLowerCase(locale)")), s2);
        }
        Map map1 = Collections.unmodifiableMap(linkedHashMap0);
        A.checkNotNullExpressionValue(map1, "unmodifiableMap<String?, String>(newAuthParams)");
        this.b = map1;
    }

    public final Map authParams() {
        return this.b;
    }

    public final Charset charset() {
        String s = (String)this.b.get("charset");
        if(s != null) {
            try {
                Charset charset0 = Charset.forName(s);
                A.checkNotNullExpressionValue(charset0, "forName(charset)");
                return charset0;
            }
            catch(Exception unused_ex) {
            }
        }
        Charset charset1 = StandardCharsets.ISO_8859_1;
        A.checkNotNullExpressionValue(charset1, "ISO_8859_1");
        return charset1;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof w && A.areEqual(((w)object0).a, this.a) && A.areEqual(((w)object0).b, this.b);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + j0.e(899, 0x1F, this.a);
    }

    public final String realm() {
        return (String)this.b.get("realm");
    }

    public final String scheme() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.a + " authParams=" + this.b;
    }

    public final w withCharset(Charset charset0) {
        A.checkNotNullParameter(charset0, "charset");
        Map map0 = G0.toMutableMap(this.b);
        String s = charset0.name();
        A.checkNotNullExpressionValue(s, "charset.name()");
        map0.put("charset", s);
        return new w(this.a, map0);
    }
}

