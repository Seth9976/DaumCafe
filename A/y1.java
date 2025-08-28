package a;

import U7.l;
import a2.n;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class y1 extends Lambda implements l {
    public final b a;

    public y1(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((O.l)object0), "it");
        n n0 = new n(((O.l)object0));
        this.a.sendIntent(n0);
        return L.INSTANCE;
    }
}

