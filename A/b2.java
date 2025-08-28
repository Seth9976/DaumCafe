package a;

import U7.l;
import a2.o;
import com.kakao.kandinsky.b;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class b2 extends Lambda implements l {
    public final b a;

    public b2(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((List)object0), "it");
        o o0 = new o(((List)object0));
        this.a.sendIntent(o0);
        return L.INSTANCE;
    }
}

