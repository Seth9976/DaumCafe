package a;

import U7.a;
import a2.p;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class w1 extends Lambda implements a {
    public final b a;
    public final a2.b b;

    public w1(b b0, a2.b b1) {
        this.a = b0;
        this.b = b1;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        p p0 = new p(this.b.o.reset());
        this.a.sendIntent(p0);
        return L.INSTANCE;
    }
}

