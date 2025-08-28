package retrofit2;

import java.util.regex.Pattern;
import okhttp3.B0;
import okhttp3.U;
import okhttp3.X;
import okhttp3.Z;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.o0;
import okhttp3.v0;

public final class a0 {
    public final String a;
    public final d0 b;
    public String c;
    public b0 d;
    public final v0 e;
    public final X f;
    public j0 g;
    public final boolean h;
    public final k0 i;
    public final U j;
    public B0 k;
    public static final char[] l;
    public static final Pattern m;

    static {
        a0.l = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        a0.m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    }

    public a0(String s, d0 d00, String s1, Z z0, j0 j00, boolean z1, boolean z2, boolean z3) {
        super();
        this.a = s;
        this.b = d00;
        this.c = s1;
        this.e = new v0();
        this.g = j00;
        this.h = z1;
        this.f = z0 == null ? new X() : z0.newBuilder();
        if(z2) {
            this.j = new U();
            return;
        }
        if(z3) {
            k0 k00 = new k0();
            this.i = k00;
            k00.setType(o0.FORM);
        }
    }

    public final void a(String s, String s1) {
        if("Content-Type".equalsIgnoreCase(s)) {
            try {
                this.g = j0.get(s1);
                return;
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw new IllegalArgumentException("Malformed content type: " + s1, illegalArgumentException0);
            }
        }
        this.f.add(s, s1);
    }

    public final void b(String s, String s1, boolean z) {
        String s2 = this.c;
        if(s2 != null) {
            d0 d00 = this.b;
            b0 b00 = d00.newBuilder(s2);
            this.d = b00;
            if(b00 == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + d00 + ", Relative: " + this.c);
            }
            this.c = null;
        }
        if(z) {
            this.d.addEncodedQueryParameter(s, s1);
            return;
        }
        this.d.addQueryParameter(s, s1);
    }
}

