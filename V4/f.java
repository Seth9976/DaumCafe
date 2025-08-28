package V4;

import android.view.View;
import com.google.android.material.internal.V;
import q5.a;
import q5.c;

public final class f {
    public final c a;
    public final c b;
    public final c c;
    public final c d;
    public static final a e;

    static {
        f.e = new a(0.0f);
    }

    public f(c c0, c c1, c c2, c c3) {
        super();
        this.a = c0;
        this.b = c2;
        this.c = c3;
        this.d = c1;
    }

    public static f bottom(f f0) {
        return new f(f.e, f0.d, f.e, f0.c);
    }

    // 去混淆评级： 低(20)
    public static f end(f f0, View view0) {
        return V.isLayoutRtl(view0) ? f.left(f0) : f.right(f0);
    }

    public static f left(f f0) {
        return new f(f0.a, f0.d, f.e, f.e);
    }

    public static f right(f f0) {
        return new f(f.e, f.e, f0.b, f0.c);
    }

    // 去混淆评级： 低(20)
    public static f start(f f0, View view0) {
        return V.isLayoutRtl(view0) ? f.right(f0) : f.left(f0);
    }

    public static f top(f f0) {
        return new f(f0.a, f.e, f0.b, f.e);
    }
}

