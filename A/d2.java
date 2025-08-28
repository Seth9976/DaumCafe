package a;

import U7.a;
import a2.j;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class d2 extends Lambda implements a {
    public final b a;

    public d2(b b0) {
        this.a = b0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.sendIntent(j.a);
        return L.INSTANCE;
    }
}

