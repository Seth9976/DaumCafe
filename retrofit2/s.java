package retrofit2;

import java.lang.reflect.Method;
import java.util.Objects;
import okio.l;

public final class S extends m0 {
    public final Method b;
    public final int c;
    public final String d;
    public final s e;
    public final boolean f;

    public S(Method method0, int v, String s, s s1, boolean z) {
        super();
        this.b = method0;
        this.c = v;
        Objects.requireNonNull(s, "name == null");
        this.d = s;
        this.e = s1;
        this.f = z;
    }

    @Override  // retrofit2.m0
    public final void a(a0 a00, Object object0) {
        String s2;
        String s = this.d;
        if(object0 == null) {
            throw m0.k(this.b, this.c, "Path parameter \"" + s + "\" value must not be null.", new Object[0]);
        }
        String s1 = (String)this.e.convert(object0);
        if(a00.c == null) {
            throw new AssertionError();
        }
        int v = s1.length();
        int v1 = 0;
        while(v1 < v) {
            int v2 = s1.codePointAt(v1);
            boolean z = this.f;
            if(v2 >= 0x20 && v2 < 0x7F && " \"<>^`{}|\\?#".indexOf(v2) == -1 && (z || v2 != 37 && v2 != 0x2F)) {
                v1 += Character.charCount(v2);
                continue;
            }
            l l0 = new l();
            l0.writeUtf8(s1, 0, v1);
            l l1 = null;
            while(v1 < v) {
                int v3 = s1.codePointAt(v1);
                if(!z || v3 != 9 && v3 != 10 && v3 != 12 && v3 != 13) {
                    if(v3 < 0x20 || v3 >= 0x7F || " \"<>^`{}|\\?#".indexOf(v3) != -1 || !z && (v3 == 0x2F || v3 == 37)) {
                        if(l1 == null) {
                            l1 = new l();
                        }
                        l1.writeUtf8CodePoint(v3);
                        while(!l1.exhausted()) {
                            int v4 = l1.readByte();
                            l0.writeByte(37);
                            l0.writeByte(((int)a0.l[(v4 & 0xFF) >> 4 & 15]));
                            l0.writeByte(((int)a0.l[v4 & 15]));
                        }
                    }
                    else {
                        l0.writeUtf8CodePoint(v3);
                    }
                }
                v1 += Character.charCount(v3);
            }
            s2 = l0.readUtf8();
            goto label_35;
        }
        s2 = s1;
    label_35:
        String s3 = a00.c.replace("{" + s + "}", s2);
        if(a0.m.matcher(s3).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn\'t perform path traversal (\'.\' or \'..\'): " + s1);
        }
        a00.c = s3;
    }
}

