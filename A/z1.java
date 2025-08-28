package a;

import U7.l;
import a2.m;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class z1 extends Lambda implements l {
    public final b a;

    public z1(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        m m0 = new m(((Number)object0).intValue());
        this.a.sendIntent(m0);
        return L.INSTANCE;
    }
}

