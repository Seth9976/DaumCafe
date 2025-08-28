package a;

import U7.a;
import a2.b;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class x0 extends Lambda implements a {
    public final b a;

    public x0(b b0) {
        this.a = b0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "header", "cancel", null, null, 12, null);
        this.a.n.invoke();
        return L.INSTANCE;
    }
}

