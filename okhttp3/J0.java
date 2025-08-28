package okhttp3;

import P7.d;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class j0 {
    public static final i0 Companion;
    public final String a;
    public final String b;
    public final String c;
    public final String[] d;
    public static final Pattern e;
    public static final Pattern f;

    @f
    public final String -deprecated_subtype() {
        return this.c;
    }

    @f
    public final String -deprecated_type() {
        return this.b;
    }

    static {
        j0.Companion = new i0(null);
        j0.e = Pattern.compile("([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)");
        j0.f = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&\'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }

    public j0(String s, String s1, String s2, String[] arr_s, s s3) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = arr_s;
    }

    public static final Pattern access$getPARAMETER$cp() {
        return j0.f;
    }

    public static final Pattern access$getTYPE_SUBTYPE$cp() {
        return j0.e;
    }

    public final Charset charset() {
        return j0.charset$default(this, null, 1, null);
    }

    public final Charset charset(Charset charset0) {
        String s = this.parameter("charset");
        if(s == null) {
            return charset0;
        }
        try {
            return Charset.forName(s);
        }
        catch(IllegalArgumentException unused_ex) {
            return charset0;
        }
    }

    public static Charset charset$default(j0 j00, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = null;
        }
        return j00.charset(charset0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j0 && A.areEqual(((j0)object0).a, this.a);
    }

    public static final j0 get(String s) {
        return j0.Companion.get(s);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final String parameter(String s) {
        A.checkNotNullParameter(s, "name");
        String[] arr_s = this.d;
        int v1 = d.getProgressionLastElement(0, arr_s.length - 1, 2);
        if(v1 >= 0) {
            for(int v = 0; true; v += 2) {
                if(N.equals(arr_s[v], s, true)) {
                    return arr_s[v + 1];
                }
                if(v == v1) {
                    break;
                }
            }
        }
        return null;
    }

    public static final j0 parse(String s) {
        return j0.Companion.parse(s);
    }

    public final String subtype() {
        return this.c;
    }

    @Override
    public String toString() {
        return this.a;
    }

    public final String type() {
        return this.b;
    }
}

