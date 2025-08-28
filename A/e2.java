package a;

import U7.a;
import a2.l;
import com.kakao.kandinsky.b;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class e2 extends Lambda implements a {
    public final b a;
    public final boolean b;

    public e2(b b0, boolean z) {
        this.a = b0;
        this.b = z;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "header", "complete", null, null, 12, null);
        l l0 = new l(this.b);
        this.a.sendIntent(l0);
        return L.INSTANCE;
    }
}

