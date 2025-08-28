package v2;

import com.airbnb.lottie.j;
import com.airbnb.lottie.parser.moshi.b;
import r2.a;
import r2.f;

public abstract class d {
    public static a a(b b0, j j0) {
        return new a(v.a(b0, j0, 1.0f, g.INSTANCE, false));
    }

    public static r2.d b(b b0, j j0) {
        return new r2.d(v.a(b0, j0, 1.0f, r.INSTANCE, false));
    }

    public static f c(b b0, j j0) {
        return new f(v.a(b0, j0, w2.j.dpScale(), B.INSTANCE, true));
    }

    public static r2.b parseFloat(b b0, j j0) {
        return d.parseFloat(b0, j0, true);
    }

    // 去混淆评级： 低(20)
    public static r2.b parseFloat(b b0, j j0, boolean z) {
        return z ? new r2.b(v.a(b0, j0, w2.j.dpScale(), l.INSTANCE, false)) : new r2.b(v.a(b0, j0, 1.0f, l.INSTANCE, false));
    }
}

