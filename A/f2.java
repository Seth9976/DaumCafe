package a;

import U7.a;
import a2.f;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class f2 extends Lambda implements a {
    public final b a;

    public f2(b b0) {
        this.a = b0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.sendIntent(f.a);
        return L.INSTANCE;
    }
}

