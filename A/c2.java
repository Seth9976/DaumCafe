package a;

import U7.l;
import a2.e;
import b.s;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class c2 extends Lambda implements l {
    public final b a;

    public c2(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((s)object0), "it");
        e e0 = new e(((s)object0));
        this.a.sendIntent(e0);
        return L.INSTANCE;
    }
}

